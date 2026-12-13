package p390k8;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: k8.p, reason: use source file name */
/* JADX INFO: compiled from: LiteralByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class LiteralByteString extends ByteString4 {

    /* JADX INFO: renamed from: i */
    public final byte[] f36644i;

    /* JADX INFO: renamed from: j */
    public int f36645j = 0;

    /* JADX INFO: renamed from: k8.p$b */
    /* JADX INFO: compiled from: LiteralByteString.java */
    public class b implements ByteString4.a {

        /* JADX INFO: renamed from: e */
        public int f36646e;

        /* JADX INFO: renamed from: i */
        public final int f36647i;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36646e < this.f36647i;
        }

        @Override // p390k8.ByteString4.a
        public byte nextByte() {
            try {
                byte[] bArr = LiteralByteString.this.f36644i;
                int i10 = this.f36646e;
                this.f36646e = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public b() {
            this.f36646e = 0;
            this.f36647i = LiteralByteString.this.size();
        }
    }

    public LiteralByteString(byte[] bArr) {
        this.f36644i = bArr;
    }

    /* JADX INFO: renamed from: F */
    public static int m34119F(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: A */
    public void mo33882A(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f36644i, mo33872E() + i10, i11);
    }

    /* JADX INFO: renamed from: B */
    public byte mo33871B(int i10) {
        return this.f36644i[i10];
    }

    /* JADX INFO: renamed from: C */
    public boolean m34120C(LiteralByteString literalByteString, int i10, int i11) {
        if (i11 > literalByteString.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i11);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i10 + i11 > literalByteString.size()) {
            int size2 = literalByteString.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i10);
            sb2.append(", ");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f36644i;
        byte[] bArr2 = literalByteString.f36644i;
        int iMo33872E = mo33872E() + i11;
        int iMo33872E2 = mo33872E();
        int iMo33872E3 = literalByteString.mo33872E() + i10;
        while (iMo33872E2 < iMo33872E) {
            if (bArr[iMo33872E2] != bArr2[iMo33872E3]) {
                return false;
            }
            iMo33872E2++;
            iMo33872E3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public int mo33872E() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString4) || size() != ((ByteString4) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof LiteralByteString) {
            return m34120C((LiteralByteString) obj, 0, size());
        }
        if (obj instanceof RopeByteString) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
        sb.append("Has a new type of ByteString been created? Found ");
        sb.append(strValueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    public int hashCode() {
        int iMo33889s = this.f36645j;
        if (iMo33889s == 0) {
            int size = size();
            iMo33889s = mo33889s(size, 0, size);
            if (iMo33889s == 0) {
                iMo33889s = 1;
            }
            this.f36645j = iMo33889s;
        }
        return iMo33889s;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: j */
    public void mo33873j(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f36644i, i10, bArr, i11, i12);
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: k */
    public int mo33885k() {
        return 0;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: l */
    public boolean mo33886l() {
        return true;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: m */
    public boolean mo33887m() {
        int iMo33872E = mo33872E();
        return Utf84.m34177f(this.f36644i, iMo33872E, size() + iMo33872E);
    }

    @Override // p390k8.ByteString4, java.lang.Iterable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ByteString4.a iterator() {
        return new b();
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: q */
    public CodedInputStream2 mo33888q() {
        return CodedInputStream2.m33905h(this);
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: s */
    public int mo33889s(int i10, int i11, int i12) {
        return m34119F(i10, this.f36644i, mo33872E() + i11, i12);
    }

    @Override // p390k8.ByteString4
    public int size() {
        return this.f36644i.length;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: t */
    public int mo33890t(int i10, int i11, int i12) {
        int iMo33872E = mo33872E() + i11;
        return Utf84.m34178g(i10, this.f36644i, iMo33872E, i12 + iMo33872E);
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: u */
    public int mo33891u() {
        return this.f36645j;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: x */
    public String mo33893x(String str) {
        return new String(this.f36644i, mo33872E(), size(), str);
    }
}
