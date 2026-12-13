package p425r5;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: r5.a, reason: use source file name */
/* JADX INFO: compiled from: BitArray.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BitArray implements Cloneable {

    /* JADX INFO: renamed from: j */
    public static final int[] f20096j = new int[0];

    /* JADX INFO: renamed from: e */
    public int[] f20097e;

    /* JADX INFO: renamed from: i */
    public int f20098i;

    public BitArray() {
        this.f20098i = 0;
        this.f20097e = f20096j;
    }

    /* JADX INFO: renamed from: i */
    public static int[] m23733i(int i9) {
        return new int[(i9 + 31) / 32];
    }

    /* JADX INFO: renamed from: a */
    public void m23734a(boolean z9) {
        m23738e(this.f20098i + 1);
        if (z9) {
            int[] iArr = this.f20097e;
            int i9 = this.f20098i;
            int i10 = i9 / 32;
            iArr[i10] = (1 << (i9 & 31)) | iArr[i10];
        }
        this.f20098i++;
    }

    /* JADX INFO: renamed from: b */
    public void m23735b(BitArray bitArray) {
        int i9 = bitArray.f20098i;
        m23738e(this.f20098i + i9);
        for (int i10 = 0; i10 < i9; i10++) {
            m23734a(bitArray.m23739f(i10));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23736c(int i9, int i10) {
        if (i10 < 0 || i10 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i11 = this.f20098i;
        m23738e(i11 + i10);
        for (int i12 = i10 - 1; i12 >= 0; i12--) {
            if (((1 << i12) & i9) != 0) {
                int[] iArr = this.f20097e;
                int i13 = i11 / 32;
                iArr[i13] = iArr[i13] | (1 << (i11 & 31));
            }
            i11++;
        }
        this.f20098i = i11;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public BitArray clone() {
        return new BitArray((int[]) this.f20097e.clone(), this.f20098i);
    }

    /* JADX INFO: renamed from: e */
    public final void m23738e(int i9) {
        if (i9 > this.f20097e.length * 32) {
            int[] iArrM23733i = m23733i((int) Math.ceil(i9 / 0.75f));
            int[] iArr = this.f20097e;
            System.arraycopy(iArr, 0, iArrM23733i, 0, iArr.length);
            this.f20097e = iArrM23733i;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitArray)) {
            return false;
        }
        BitArray bitArray = (BitArray) obj;
        return this.f20098i == bitArray.f20098i && Arrays.equals(this.f20097e, bitArray.f20097e);
    }

    /* JADX INFO: renamed from: f */
    public boolean m23739f(int i9) {
        return ((1 << (i9 & 31)) & this.f20097e[i9 / 32]) != 0;
    }

    /* JADX INFO: renamed from: g */
    public int m23740g() {
        return this.f20098i;
    }

    /* JADX INFO: renamed from: h */
    public int m23741h() {
        return (this.f20098i + 7) / 8;
    }

    public int hashCode() {
        return (this.f20098i * 31) + Arrays.hashCode(this.f20097e);
    }

    /* JADX INFO: renamed from: j */
    public void m23742j(int i9, byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < 8; i14++) {
                if (m23739f(i9)) {
                    i13 |= 1 << (7 - i14);
                }
                i9++;
            }
            bArr[i10 + i12] = (byte) i13;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m23743k(BitArray bitArray) {
        if (this.f20098i != bitArray.f20098i) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i9 = 0;
        while (true) {
            int[] iArr = this.f20097e;
            if (i9 >= iArr.length) {
                return;
            }
            iArr[i9] = iArr[i9] ^ bitArray.f20097e[i9];
            i9++;
        }
    }

    public String toString() {
        int i9 = this.f20098i;
        StringBuilder sb = new StringBuilder(i9 + (i9 / 8) + 1);
        for (int i10 = 0; i10 < this.f20098i; i10++) {
            if ((i10 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(m23739f(i10) ? 'X' : CoreConstants.DOT);
        }
        return sb.toString();
    }

    public BitArray(int[] iArr, int i9) {
        this.f20097e = iArr;
        this.f20098i = i9;
    }
}
