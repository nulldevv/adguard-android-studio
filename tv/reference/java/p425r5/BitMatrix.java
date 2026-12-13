package p425r5;

import java.util.Arrays;

/* JADX INFO: renamed from: r5.b, reason: use source file name */
/* JADX INFO: compiled from: BitMatrix.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BitMatrix implements Cloneable {

    /* JADX INFO: renamed from: e */
    public int f20099e;

    /* JADX INFO: renamed from: i */
    public int f20100i;

    /* JADX INFO: renamed from: j */
    public int f20101j;

    /* JADX INFO: renamed from: k */
    public int[] f20102k;

    public BitMatrix(int i9) {
        this(i9, i9);
    }

    /* JADX INFO: renamed from: a */
    public final String m23744a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f20100i * (this.f20099e + 1));
        for (int i9 = 0; i9 < this.f20100i; i9++) {
            for (int i10 = 0; i10 < this.f20099e; i10++) {
                sb.append(m23747d(i10, i9) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public void m23745b() {
        int length = this.f20102k.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.f20102k[i9] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitMatrix clone() {
        return new BitMatrix(this.f20099e, this.f20100i, this.f20101j, (int[]) this.f20102k.clone());
    }

    /* JADX INFO: renamed from: d */
    public boolean m23747d(int i9, int i10) {
        return ((this.f20102k[(i10 * this.f20101j) + (i9 / 32)] >>> (i9 & 31)) & 1) != 0;
    }

    /* JADX INFO: renamed from: e */
    public int m23748e() {
        return this.f20100i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bitMatrix = (BitMatrix) obj;
        return this.f20099e == bitMatrix.f20099e && this.f20100i == bitMatrix.f20100i && this.f20101j == bitMatrix.f20101j && Arrays.equals(this.f20102k, bitMatrix.f20102k);
    }

    /* JADX INFO: renamed from: f */
    public int m23749f() {
        return this.f20099e;
    }

    /* JADX INFO: renamed from: g */
    public void m23750g(int i9, int i10) {
        int i11 = (i10 * this.f20101j) + (i9 / 32);
        int[] iArr = this.f20102k;
        iArr[i11] = (1 << (i9 & 31)) | iArr[i11];
    }

    /* JADX INFO: renamed from: h */
    public void m23751h(int i9, int i10, int i11, int i12) {
        if (i10 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i12 < 1 || i11 < 1) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i13 = i11 + i9;
        int i14 = i12 + i10;
        if (i14 > this.f20100i || i13 > this.f20099e) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i10 < i14) {
            int i15 = this.f20101j * i10;
            for (int i16 = i9; i16 < i13; i16++) {
                int[] iArr = this.f20102k;
                int i17 = (i16 / 32) + i15;
                iArr[i17] = iArr[i17] | (1 << (i16 & 31));
            }
            i10++;
        }
    }

    public int hashCode() {
        int i9 = this.f20099e;
        return (((((((i9 * 31) + i9) * 31) + this.f20100i) * 31) + this.f20101j) * 31) + Arrays.hashCode(this.f20102k);
    }

    /* JADX INFO: renamed from: i */
    public String m23752i(String str, String str2) {
        return m23744a(str, str2, "\n");
    }

    public String toString() {
        return m23752i("X ", "  ");
    }

    public BitMatrix(int i9, int i10) {
        if (i9 < 1 || i10 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f20099e = i9;
        this.f20100i = i10;
        int i11 = (i9 + 31) / 32;
        this.f20101j = i11;
        this.f20102k = new int[i11 * i10];
    }

    public BitMatrix(int i9, int i10, int i11, int[] iArr) {
        this.f20099e = i9;
        this.f20100i = i10;
        this.f20101j = i11;
        this.f20102k = iArr;
    }
}
