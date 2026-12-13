package p465v5;

import p395o5.FormatException;

/* JADX INFO: renamed from: v5.t, reason: use source file name */
/* JADX INFO: compiled from: UPCEANReader.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UPCEANReader extends OneDReader {

    /* JADX INFO: renamed from: d */
    public static final int[] f21143d = {1, 1, 1};

    /* JADX INFO: renamed from: e */
    public static final int[] f21144e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f */
    public static final int[] f21145f = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: g */
    public static final int[][] f21146g;

    /* JADX INFO: renamed from: h */
    public static final int[][] f21147h;

    /* JADX INFO: renamed from: a */
    public final StringBuilder f21148a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    public final UPCEANExtensionSupport f21149b = new UPCEANExtensionSupport();

    /* JADX INFO: renamed from: c */
    public final EANManufacturerOrgSupport f21150c = new EANManufacturerOrgSupport();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f21146g = iArr;
        int[][] iArr2 = new int[20][];
        f21147h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i9 = 10; i9 < 20; i9++) {
            int[] iArr3 = f21146g[i9 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i10 = 0; i10 < iArr3.length; i10++) {
                iArr4[i10] = iArr3[(iArr3.length - i10) - 1];
            }
            f21147h[i9] = iArr4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25457a(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i9 = length - 1;
        return m25458b(charSequence.subSequence(0, i9)) == Character.digit(charSequence.charAt(i9), 10);
    }

    /* JADX INFO: renamed from: b */
    public static int m25458b(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i9 = 0;
        for (int i10 = length - 1; i10 >= 0; i10 -= 2) {
            int iCharAt = charSequence.charAt(i10) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.m22641a();
            }
            i9 += iCharAt;
        }
        int i11 = i9 * 3;
        for (int i12 = length - 2; i12 >= 0; i12 -= 2) {
            int iCharAt2 = charSequence.charAt(i12) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.m22641a();
            }
            i11 += iCharAt2;
        }
        return (1000 - i11) % 10;
    }
}
