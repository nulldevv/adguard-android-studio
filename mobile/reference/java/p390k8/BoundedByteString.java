package p390k8;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: k8.c, reason: use source file name */
/* JADX INFO: compiled from: BoundedByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class BoundedByteString extends LiteralByteString {

    /* JADX INFO: renamed from: k */
    public final int f36572k;

    /* JADX INFO: renamed from: l */
    public final int f36573l;

    /* JADX INFO: renamed from: k8.c$b */
    /* JADX INFO: compiled from: BoundedByteString.java */
    public class b implements ByteString4.a {

        /* JADX INFO: renamed from: e */
        public int f36574e;

        /* JADX INFO: renamed from: i */
        public final int f36575i;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36574e < this.f36575i;
        }

        @Override // p390k8.ByteString4.a
        public byte nextByte() {
            int i10 = this.f36574e;
            if (i10 >= this.f36575i) {
                throw new NoSuchElementException();
            }
            byte[] bArr = BoundedByteString.this.f36644i;
            this.f36574e = i10 + 1;
            return bArr[i10];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public b() {
            int iMo33872E = BoundedByteString.this.mo33872E();
            this.f36574e = iMo33872E;
            this.f36575i = iMo33872E + BoundedByteString.this.size();
        }
    }

    public BoundedByteString(byte[] bArr, int i10, int i11) {
        super(bArr);
        if (i10 < 0) {
            StringBuilder sb = new StringBuilder(29);
            sb.append("Offset too small: ");
            sb.append(i10);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Length too small: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (((long) i10) + ((long) i11) <= bArr.length) {
            this.f36572k = i10;
            this.f36573l = i11;
            return;
        }
        StringBuilder sb3 = new StringBuilder(48);
        sb3.append("Offset+Length too large: ");
        sb3.append(i10);
        sb3.append("+");
        sb3.append(i11);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // p390k8.LiteralByteString
    /* JADX INFO: renamed from: B */
    public byte mo33871B(int i10) {
        if (i10 < 0) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("Index too small: ");
            sb.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        if (i10 < size()) {
            return this.f36644i[this.f36572k + i10];
        }
        int size = size();
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("Index too large: ");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // p390k8.LiteralByteString
    /* JADX INFO: renamed from: E */
    public int mo33872E() {
        return this.f36572k;
    }

    @Override // p390k8.LiteralByteString, p390k8.ByteString4
    /* JADX INFO: renamed from: j */
    public void mo33873j(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f36644i, mo33872E() + i10, bArr, i11, i12);
    }

    @Override // p390k8.LiteralByteString, p390k8.ByteString4, java.lang.Iterable
    /* JADX INFO: renamed from: o */
    public ByteString4.a iterator() {
        return new b();
    }

    @Override // p390k8.LiteralByteString, p390k8.ByteString4
    public int size() {
        return this.f36573l;
    }
}
