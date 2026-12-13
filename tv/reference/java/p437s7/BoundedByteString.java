package p437s7;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: s7.c, reason: use source file name */
/* JADX INFO: compiled from: BoundedByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class BoundedByteString extends LiteralByteString {

    /* JADX INFO: renamed from: k */
    public final int f20251k;

    /* JADX INFO: renamed from: l */
    public final int f20252l;

    /* JADX INFO: renamed from: s7.c$b */
    /* JADX INFO: compiled from: BoundedByteString.java */
    public class b implements ByteString4.a {

        /* JADX INFO: renamed from: e */
        public int f20253e;

        /* JADX INFO: renamed from: i */
        public final int f20254i;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20253e < this.f20254i;
        }

        @Override // p437s7.ByteString4.a
        public byte nextByte() {
            int i9 = this.f20253e;
            if (i9 >= this.f20254i) {
                throw new NoSuchElementException();
            }
            byte[] bArr = BoundedByteString.this.f20323i;
            this.f20253e = i9 + 1;
            return bArr[i9];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public b() {
            int iMo23932E = BoundedByteString.this.mo23932E();
            this.f20253e = iMo23932E;
            this.f20254i = iMo23932E + BoundedByteString.this.size();
        }
    }

    public BoundedByteString(byte[] bArr, int i9, int i10) {
        super(bArr);
        if (i9 < 0) {
            StringBuilder sb = new StringBuilder(29);
            sb.append("Offset too small: ");
            sb.append(i9);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Length too small: ");
            sb2.append(i9);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (((long) i9) + ((long) i10) <= bArr.length) {
            this.f20251k = i9;
            this.f20252l = i10;
            return;
        }
        StringBuilder sb3 = new StringBuilder(48);
        sb3.append("Offset+Length too large: ");
        sb3.append(i9);
        sb3.append("+");
        sb3.append(i10);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // p437s7.LiteralByteString
    /* JADX INFO: renamed from: C */
    public byte mo23931C(int i9) {
        if (i9 < 0) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("Index too small: ");
            sb.append(i9);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        if (i9 < size()) {
            return this.f20323i[this.f20251k + i9];
        }
        int size = size();
        StringBuilder sb2 = new StringBuilder(41);
        sb2.append("Index too large: ");
        sb2.append(i9);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // p437s7.LiteralByteString
    /* JADX INFO: renamed from: E */
    public int mo23932E() {
        return this.f20251k;
    }

    @Override // p437s7.LiteralByteString, p437s7.ByteString4
    /* JADX INFO: renamed from: j */
    public void mo23933j(byte[] bArr, int i9, int i10, int i11) {
        System.arraycopy(this.f20323i, mo23932E() + i9, bArr, i10, i11);
    }

    @Override // p437s7.LiteralByteString, p437s7.ByteString4, java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public ByteString4.a iterator() {
        return new b();
    }

    @Override // p437s7.LiteralByteString, p437s7.ByteString4
    public int size() {
        return this.f20252l;
    }
}
