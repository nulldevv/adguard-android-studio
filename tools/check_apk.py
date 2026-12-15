"""Check source coverage and direct references at the Java/DEX boundary. Python 3.10+."""
import hashlib
import json
import re
import struct
import sys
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
            require(suffix not in {'.dex', '.apk', '.class', '.aar', '.smali'}, f'Compiled input: {file}')
            if suffix == '.jar':
                require(file.relative_to(ROOT).as_posix() in {
                    'gradle/wrapper/gradle-wrapper.jar'
                }, f'Unexpected JAR: {file}')
                with ZipFile(file) as jar:
                    require(not any(n.lower().endswith(('.dex', '.apk')) for n in jar.namelist()),
                            f'Embedded Android binary: {file}')


def jar_types(path):
    with ZipFile(path) as jar:
        return {('L' + n[:-6] + ';').encode() for n in jar.namelist() if n.endswith('.class')}


def check(tag):
    module = ROOT / tag
    rows = (module / 'sources.tsv').read_text(encoding='utf8').splitlines()[1:]
    names = {}
    for line in (module / 'functions.tsv').read_text(encoding='utf8').splitlines():
        name, java_name, *_ = line.split('\t')
        require(name not in names, f'Duplicate Java name binding {name}')
        names[name] = java_name
    owned, ported, lowered, java_files = set(), set(), set(), set()
    for row in rows:
        name, _, source = row.split('\t')
        typ = descriptor(name)
        require(typ not in owned, f'Duplicate source mapping {name}')
        require(source.endswith('.java'), f'Expected Java for {name}')
        owned.add(typ)
        java_files.add(source)
        binary = name.replace('.', '/')
        if source.startswith('src/lowered'):
            lowered.add(typ)
            expected = names[name] + '.java'
            require(source.split('/java/', 1)[1] == expected, f'Invalid translated path for {name}')
        elif source.startswith(('src/ported', 'src/readable')):
            ported.add(typ)
            require(source.split('/java/', 1)[1] == binary + '.java', f'Invalid ported mapping for {name}')
        else:
            candidates = {binary.split('$', 1)[0] + '.java', binary + '.java'}
            require(source.split('main/java/')[1] in candidates, f'Invalid Java mapping for {name}')

    expected_java = {f.relative_to(module).as_posix() for f in (module / 'src').rglob('*.java')}
    expected_java.update('../' + f.relative_to(ROOT).as_posix()
                         for f in (ROOT / 'shared/src/main/java').rglob('*.java'))
    # Windows reports the spelling of the first package directory created.
    # Check each declared path as well, so collisions cannot hide a missing file.
    if sys.platform == 'win32':
        require(len(expected_java) == len(java_files), 'Case collision in Java paths')
        expected_java = {path.casefold() for path in expected_java}
        java_files = {path.casefold() for path in java_files}
    require(expected_java == java_files, f'Java source list mismatch {sorted(expected_java ^ java_files)[:5]}')
    require(set(map(descriptor, names)) == lowered, 'Incorrect class bindings')
    definitions = {(json.loads(line)['type']).encode()
                   for line in (module / 'definitions.jsonl').read_text(encoding='utf8').splitlines()}
    require(definitions == lowered, 'Incorrect class definitions for linking')
    direct = {row.split('\t')[0].replace('.', '/') for row in rows
              if row.split('\t')[2].startswith('src/readable')}
    restored = {json.loads(line)['name']
                for line in (module / 'attributes.jsonl').read_text(encoding='utf8').splitlines()}
    require(direct.isdisjoint(restored), 'Direct Java classes must have no metadata patches')
    generated = module / 'build/generated'
    raw = jar_types(generated / 'lowered/Debug/raw.jar')
    require(raw == set(map(descriptor, names.values())), 'Missing javac output before linking')
    blobs = {}
    for group, expected in [('ported', ported), ('lowered', lowered)]:
        path = generated / group / 'Debug'
        require(jar_types(path / 'classes.jar') == expected, f'Incorrect Java output in {group}')
        files = list((path / 'dex').glob('classes*.dex'))
        require(files, f'Missing D8 output for {group}')
        for file in files:
            digest = hashlib.sha256(file.read_bytes()).digest()
            require(digest not in blobs, 'Repeated DEX output')
            blobs[digest] = group

    apk = module / 'build/outputs/apk/debug' / (tag + '-debug.apk')
    seen, translated, compiled, declared, refs = set(), set(), set(), set(), set()
    with ZipFile(apk) as z:
        require(z.testzip() is None, f'Bad APK checksum {apk}')
        for name in z.namelist():
            if not re.fullmatch(r'classes[0-9]*\.dex', name):
                continue
            data = z.read(name)
            dex = Dex(data)
            require(seen.isdisjoint(dex.classes), 'Duplicate class in ' + name)
            seen.update(dex.classes)
            group = blobs.pop(hashlib.sha256(data).digest(), None)
            if group == 'lowered':
                translated.update(dex.classes)
                refs.update(dex.references(owned - lowered))
            else:
                if group == 'ported':
                    compiled.update(dex.classes)
                declared.update(dex.declarations(owned - lowered))
            require(not any(t.lstrip(b'[').startswith((b'Lapi/', b'Lbridge/', b'Lcaught/', b'Llowered/'))
                            for t in dex.types), 'Compile-only symbols leaked into ' + name)
    require(not blobs, 'Java DEX partition missing from APK')
    require(translated == lowered, 'Incorrect set of translated types in APK')
    require(ported <= compiled, 'Incorrect set of ported types in APK')
    require(owned <= seen, f'Missing Java types {sorted(owned - seen)[:5]}')
    require(refs <= declared, f'Missing direct members {sorted(refs - declared)[:5]}')
    print(f'{tag}: {len(java_files)} Java files, {len(owned)} original Java types, '
          f'{len(direct)} direct in readable, {len(refs)} cross-references, {len(seen)} total types')


if __name__ == '__main__':
    check_inputs()
    for module in ('mobile', 'tv'):
        check(module)
