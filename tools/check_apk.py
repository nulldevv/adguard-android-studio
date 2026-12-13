"""Check source coverage and direct references at the Java/DEX boundary. Python 3.10+."""
import hashlib
import re
import struct
from pathlib import Path
from zipfile import ZipFile

ROOT = Path(__file__).resolve().parents[1]


def require(condition, message):
    if not condition:
        raise RuntimeError(message)


class Dex:
    def __init__(self, data):
        self.data = data
        require(data.startswith(b'dex\n'), 'Not a DEX file')
        self.types = [self.string(self.u32(i)) for i in self.table(64, 4)]
        self.protos = [self.proto(i) for i in self.table(72, 12)]
        self.classes = {self.types[self.u32(i)]: i for i in self.table(96, 32)}

    def u32(self, pos):
        return struct.unpack_from('<I', self.data, pos)[0]

    def table(self, pos, size):
        start = self.u32(pos + 4)
        return range(start, start + size * self.u32(pos), size)

    def string(self, idx):
        start = self.u32(self.u32(60) + idx * 4)
        while self.data[start] & 128:
            start += 1
        start += 1
        return self.data[start:self.data.index(0, start)]

    def proto(self, pos):
        args = self.u32(pos + 8)
        ids = struct.unpack_from('<' + 'H' * self.u32(args), self.data, args + 4) if args else ()
        return self.types[self.u32(pos + 4)], tuple(self.types[i] for i in ids)

    def member(self, pos, method):
        owner, kind, name = struct.unpack_from('<HHI', self.data, pos)
        return self.types[owner], self.string(name), (self.protos if method else self.types)[kind]

    def references(self, owners):
        for method in (False, True):
            for offset in self.table(88 if method else 80, 8):
                owner = self.types[struct.unpack_from('<H', self.data, offset)[0]]
                if owner in owners:
                    yield self.member(offset, method)

    def declarations(self, owners):
        def read():
            nonlocal pos
            value = shift = 0
            while True:
                b = self.data[pos]
                pos += 1
                value |= (b & 127) << shift
                if not b & 128:
                    return value
                shift += 7

        for owner in owners.intersection(self.classes):
            pos = self.u32(self.classes[owner] + 24)
            if not pos:
                continue
            # Static fields, instance fields, direct methods, virtual methods.
            for group, count in enumerate([read() for _ in range(4)]):
                idx = 0
                for _ in range(count):
                    idx += read()
                    read()  # Access flags
                    if group >= 2:
                        read()  # Code offset
                    yield self.member(self.u32(92 if group >= 2 else 84) + idx * 8, group >= 2)


def check(tag):
    module = ROOT / tag
    library = module / 'prebuilt'
    manifest = (library / 'migrated.txt').read_text(encoding='utf8').splitlines()
    owned = {('L' + name.replace('.', '/') + ';').encode() for name in manifest}
    sources = set()
    for root in [ROOT / 'shared/src/main/java', module / 'src/main/java']:
        for path in root.rglob('*.java'):
            sources.add(('L' + path.relative_to(root).with_suffix('').as_posix() + ';').encode())
    require(owned and sources == {k for k in owned if b'$' not in k}, 'Source list differs from migrated types')
    files = sorted((library / 'dex').glob('*.dex'))
    require(len(files) == 3, 'Expected three runtime partitions')
    blobs = {hashlib.sha256(f.read_bytes()).digest() for f in files}
    apk = module / 'build/outputs/apk/debug' / (tag + '-debug.apk')
    seen, compiled, declared, refs = set(), set(), set(), set()
    with ZipFile(apk) as z:
        for name in z.namelist():
            if not re.fullmatch(r'classes[0-9]*\.dex', name):
                continue
            data = z.read(name)
            dex = Dex(data)
            require(seen.isdisjoint(dex.classes), 'Duplicate class in ' + name)
            seen.update(dex.classes)
            digest = hashlib.sha256(data).digest()
            if digest in blobs:
                blobs.remove(digest)
                require(owned.isdisjoint(dex.classes), 'Java type in prebuilt DEX')
                refs.update(dex.references(owned))
            else:
                compiled.update(dex.classes)
                declared.update(dex.declarations(owned))
    require(not blobs, 'Runtime partition missing from APK')
    require(owned <= compiled, f'Missing Java types: {owned - compiled}')
    require(refs <= declared, f'Missing members: {refs - declared}')
    print(f'{tag}: {len(sources)} Java files, {len(owned)} migrated types, '
          f'{len(refs)} resolved cross-references, {len(seen)} total types')


if __name__ == '__main__':
    for module in ('mobile', 'tv'):
        check(module)
