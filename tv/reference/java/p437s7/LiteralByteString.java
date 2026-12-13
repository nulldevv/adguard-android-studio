package p437s7;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: s7.p, reason: use source file name */
/* JADX INFO: compiled from: LiteralByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class LiteralByteString extends ByteString4 {

    /* JADX INFO: renamed from: i */
    public final byte[] f20323i;

    /* JADX INFO: renamed from: j */
    public int f20324j = 0;

    /* JADX INFO: renamed from: s7.p$b */
    /* JADX INFO: compiled from: LiteralByteString.java */
    public class b implements ByteString4.a {

        /* JADX INFO: renamed from: e */
        public int f20325e;

        /* JADX INFO: renamed from: i */
        public final int f20326i;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20325e < this.f20326i;
        }

        @Override // p437s7.ByteString4.a
        public byte nextByte() {
            try {
                byte[] bArr = LiteralByteString.this.f20323i;
                int i9 = this.f20325e;
                this.f20325e = i9 + 1;
                return bArr[i9];
            } catch (ArrayIndexOutOfBoundsException e9) {
                throw new NoSuchElementException(e9.getMessage());
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public b() {
            this.f20325e = 0;
            this.f20326i = LiteralByteString.this.size();
        }
    }

    public LiteralByteString(byte[] bArr) {
        this.f20323i = bArr;
    }

    /* JADX INFO: renamed from: F */
    public static int m24179F(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            i9 = (i9 * 31) + bArr[i12];
        }
        return i9;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: A */
    public void mo23942A(OutputStream outputStream, int i9, int i10) throws IOException {
        outputStream.write(this.f20323i, mo23932E() + i9, i10);
    }

    /* JADX INFO: renamed from: C */
    public byte mo23931C(int i9) {
        return this.f20323i[i9];
    }

    /* JADX INFO: renamed from: D */
    public boolean m24180D(LiteralByteString literalByteString, int i9, int i10) {
        if (i10 > literalByteString.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i10);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i9 + i10 > literalByteString.size()) {
            int size2 = literalByteString.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(i9);
            sb2.append(", ");
            sb2.append(i10);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f20323i;
        byte[] bArr2 = literalByteString.f20323i;
        int iMo23932E = mo23932E() + i10;
        int iMo23932E2 = mo23932E();
        int iMo23932E3 = literalByteString.mo23932E() + i9;
        while (iMo23932E2 < iMo23932E) {
            if (bArr[iMo23932E2] != bArr2[iMo23932E3]) {
                return false;
            }
            iMo23932E2++;
            iMo23932E3++;
        }
        return true;
    }

    /* JADX INFO: renamed from: E */
    public int mo23932E() {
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
            return m24180D((LiteralByteString) obj, 0, size());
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
        int iMo23949s = this.f20324j;
        if (iMo23949s == 0) {
            int size = size();
            iMo23949s = mo23949s(size, 0, size);
            if (iMo23949s == 0) {
                iMo23949s = 1;
            }
            this.f20324j = iMo23949s;
        }
        return iMo23949s;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: j */
    public void mo23933j(byte[] bArr, int i9, int i10, int i11) {
        System.arraycopy(this.f20323i, i9, bArr, i10, i11);
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: k */
    public int mo23945k() {
        return 0;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: l */
    public boolean mo23946l() {
        return true;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: n */
    public boolean mo23947n() {
        int iMo23932E = mo23932E();
        return Utf84.m24237f(this.f20323i, iMo23932E, size() + iMo23932E);
    }

    @Override // p437s7.ByteString4, java.lang.Iterable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ByteString4.a iterator() {
        return new b();
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: q */
    public CodedInputStream2 mo23948q() {
        return CodedInputStream2.m23965h(this);
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: s */
    public int mo23949s(int i9, int i10, int i11) {
        return m24179F(i9, this.f20323i, mo23932E() + i10, i11);
    }

    @Override // p437s7.ByteString4
    public int size() {
        return this.f20323i.length;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: t */
    public int mo23950t(int i9, int i10, int i11) {
        int iMo23932E = mo23932E() + i10;
        return Utf84.m24238g(i9, this.f20323i, iMo23932E, i11 + iMo23932E);
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: v */
    public int mo23951v() {
        return this.f20324j;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: x */
    public String mo23953x(String str) {
        return new String(this.f20323i, mo23932E(), size(), str);
    }
}
