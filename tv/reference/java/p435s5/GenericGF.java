package p435s5;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: s5.a, reason: use source file name */
/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes2.dex */
public final class GenericGF {

    /* JADX INFO: renamed from: h */
    public static final GenericGF f20219h = new GenericGF(4201, 4096, 1);

    /* JADX INFO: renamed from: i */
    public static final GenericGF f20220i = new GenericGF(1033, 1024, 1);

    /* JADX INFO: renamed from: j */
    public static final GenericGF f20221j;

    /* JADX INFO: renamed from: k */
    public static final GenericGF f20222k;

    /* JADX INFO: renamed from: l */
    public static final GenericGF f20223l;

    /* JADX INFO: renamed from: m */
    public static final GenericGF f20224m;

    /* JADX INFO: renamed from: n */
    public static final GenericGF f20225n;

    /* JADX INFO: renamed from: o */
    public static final GenericGF f20226o;

    /* JADX INFO: renamed from: a */
    public final int[] f20227a;

    /* JADX INFO: renamed from: b */
    public final int[] f20228b;

    /* JADX INFO: renamed from: c */
    public final GenericGFPoly f20229c;

    /* JADX INFO: renamed from: d */
    public final GenericGFPoly f20230d;

    /* JADX INFO: renamed from: e */
    public final int f20231e;

    /* JADX INFO: renamed from: f */
    public final int f20232f;

    /* JADX INFO: renamed from: g */
    public final int f20233g;

    static {
        GenericGF genericGF = new GenericGF(67, 64, 1);
        f20221j = genericGF;
        f20222k = new GenericGF(19, 16, 1);
        f20223l = new GenericGF(285, 256, 0);
        GenericGF genericGF2 = new GenericGF(301, 256, 1);
        f20224m = genericGF2;
        f20225n = genericGF2;
        f20226o = genericGF;
    }

    public GenericGF(int i9, int i10, int i11) {
        this.f20232f = i9;
        this.f20231e = i10;
        this.f20233g = i11;
        this.f20227a = new int[i10];
        this.f20228b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f20227a[i13] = i12;
            i12 *= 2;
            if (i12 >= i10) {
                i12 = (i12 ^ i9) & (i10 - 1);
            }
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f20228b[this.f20227a[i14]] = i14;
        }
        this.f20229c = new GenericGFPoly(this, new int[]{0});
        this.f20230d = new GenericGFPoly(this, new int[]{1});
    }

    /* JADX INFO: renamed from: a */
    public static int m23891a(int i9, int i10) {
        return i9 ^ i10;
    }

    /* JADX INFO: renamed from: b */
    public GenericGFPoly m23892b(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
        if (i10 == 0) {
            return this.f20229c;
        }
        int[] iArr = new int[i9 + 1];
        iArr[0] = i10;
        return new GenericGFPoly(this, iArr);
    }

    /* JADX INFO: renamed from: c */
    public int m23893c(int i9) {
        return this.f20227a[i9];
    }

    /* JADX INFO: renamed from: d */
    public int m23894d() {
        return this.f20233g;
    }

    /* JADX INFO: renamed from: e */
    public GenericGFPoly m23895e() {
        return this.f20229c;
    }

    /* JADX INFO: renamed from: f */
    public int m23896f(int i9) {
        if (i9 != 0) {
            return this.f20227a[(this.f20231e - this.f20228b[i9]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: renamed from: g */
    public int m23897g(int i9) {
        if (i9 != 0) {
            return this.f20228b[i9];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: h */
    public int m23898h(int i9, int i10) {
        if (i9 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f20227a;
        int[] iArr2 = this.f20228b;
        return iArr[(iArr2[i9] + iArr2[i10]) % (this.f20231e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f20232f) + CoreConstants.COMMA_CHAR + this.f20231e + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
