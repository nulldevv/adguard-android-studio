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


def descriptor(name):
    return ('L' + name.replace('.', '/') + ';').encode()


def check_inputs():
    # Build outputs are allowed only in build directories. Check tools as well:
    # a JAR used by the project must never contain an embedded DEX or APK.
    import os
    for folder, dirs, files in os.walk(ROOT):
        path = Path(folder)
        dirs[:] = [d for d in dirs if d not in {'.git', '.gradle', '.idea', '.kotlin'}]
        if path in (ROOT, ROOT / 'mobile', ROOT / 'tv'):
            dirs[:] = [d for d in dirs if d != 'build']
        for filename in files:
            file = path / filename
            suffix = file.suffix.lower()
            require(suffix not in {'.dex', '.apk', '.class', '.aar'}, f'Compiled input: {file}')
            if suffix == '.jar':
                require(file.relative_to(ROOT).as_posix() in {
                    'tools/apktool.jar', 'gradle/wrapper/gradle-wrapper.jar'
                }, f'Unexpected JAR: {file}')
                with ZipFile(file) as jar:
                    require(not any(n.lower().endswith(('.dex', '.apk')) for n in jar.namelist()),
                            f'Embedded Android binary: {file}')


def check(tag):
    module = ROOT / tag
    rows = (module / 'sources.tsv').read_text(encoding='utf8').splitlines()[1:]
    owned, assembly, java_files = set(), set(), set()
    for row in rows:
        name, _, source = row.split('\t')
        typ = descriptor(name)
        require(typ not in owned and typ not in assembly, f'Duplicate source mapping: {name}')
        if source.endswith('.java'):
            owned.add(typ)
            java_files.add(source)
            # A nested 'a' inside 'a' is illegal in Java. Its binary name can be a top-level class.
            binary = name.replace('.', '/')
            candidates = {binary.split('$', 1)[0] + '.java', binary + '.java'}
            if source.startswith('src/ported'):
                require(source.split('/java/', 1)[1] == binary + '.java', f'Invalid ported mapping: {name}')
            else:
                require(source.split('main/java/')[1] in candidates, f'Invalid Java mapping: {name}')
        else:
            require(source.endswith('.smali'), f'Invalid Smali mapping: {name}')
            assembly.add(typ)
    expected_java = {f.relative_to(module).as_posix() for f in (module / 'src/main/java').rglob('*.java')}
    expected_java.update(f.relative_to(module).as_posix()
                         for f in (module / 'src').glob('ported*/java/**/*.java'))
    expected_java.update('../' + f.relative_to(ROOT).as_posix()
                         for f in (ROOT / 'shared/src/main/java').rglob('*.java'))
    require(expected_java == java_files, f'Java source list mismatch: {expected_java ^ java_files}')
    expected_smali = {f.relative_to(module).as_posix() for f in (module / 'src/main').glob('smali*/**/*.smali')}
    listed_smali = {row.split('\t')[2] for row in rows if row.endswith('.smali')}
    require(expected_smali == listed_smali and len(expected_smali) == len(assembly),
            f'Smali source list mismatch: {expected_smali ^ listed_smali}')
    files = sorted((module / 'build/generated/smali').glob('classes*.dex'))
    require(len(files) == 3, 'Build the three Smali partitions with assembleDebug first')
    blobs = {hashlib.sha256(f.read_bytes()).digest() for f in files}
    ported = {descriptor(r.split('\t')[0]) for r in rows if '\tsrc/ported' in r}
    port_dir = module / 'build/generated/ported/Debug'
    with ZipFile(port_dir / 'classes.jar') as jar:
        types = {('L' + n[:-6] + ';').encode() for n in jar.namelist() if n.endswith('.class')}
        require(types == ported, f'Ported Java class list mismatch: {types ^ ported}')
    port_blobs = {hashlib.sha256(f.read_bytes()).digest() for f in (port_dir / 'dex').glob('classes*.dex')}
    require(port_blobs, 'Missing D8 output for ported classes')
    apk = module / 'build/outputs/apk/debug' / (tag + '-debug.apk')
    seen, compiled, assembled, declared, refs = set(), set(), set(), set(), set()
    with ZipFile(apk) as z:
        require(z.testzip() is None, f'Bad APK checksum: {apk}')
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
                assembled.update(dex.classes)
                refs.update(dex.references(owned))
            else:
                if digest in port_blobs:
                    port_blobs.remove(digest)
                compiled.update(dex.classes)
                declared.update(dex.declarations(owned))
    require(not port_blobs, 'D8 output missing from APK')
    require(not blobs, 'Smali partition missing from APK')
    require(assembled == assembly, f'Incorrect assembly output: {assembled ^ assembly}')
    require(owned <= compiled, f'Missing Java types: {owned - compiled}')
    require(refs <= declared, f'Missing members: {refs - declared}')
    print(f'{tag}: {len(java_files)} Java files, {len(owned)} Java types, {len(assembly)} Smali types, '
          f'{len(refs)} cross-references, {len(seen)} total types')


if __name__ == '__main__':
    check_inputs()
    for module in ('mobile', 'tv'):
        check(module)
