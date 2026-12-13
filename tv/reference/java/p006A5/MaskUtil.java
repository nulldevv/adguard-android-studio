package p006A5;

/* JADX INFO: renamed from: A5.d, reason: use source file name */
/* JADX INFO: compiled from: MaskUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MaskUtil {
    /* JADX INFO: renamed from: a */
    public static int m150a(ByteMatrix byteMatrix) {
        return m151b(byteMatrix, true) + m151b(byteMatrix, false);
    }

    /* JADX INFO: renamed from: b */
    public static int m151b(ByteMatrix byteMatrix, boolean z9) {
        int iM124d = z9 ? byteMatrix.m124d() : byteMatrix.m125e();
        int iM125e = z9 ? byteMatrix.m125e() : byteMatrix.m124d();
        byte[][] bArrM123c = byteMatrix.m123c();
        int i9 = 0;
        for (int i10 = 0; i10 < iM124d; i10++) {
            byte b9 = -1;
            int i11 = 0;
            for (int i12 = 0; i12 < iM125e; i12++) {
                byte b10 = z9 ? bArrM123c[i10][i12] : bArrM123c[i12][i10];
                if (b10 == b9) {
                    i11++;
                } else {
                    if (i11 >= 5) {
                        i9 += i11 - 2;
                    }
                    i11 = 1;
                    b9 = b10;
                }
            }
            if (i11 >= 5) {
                i9 += i11 - 2;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: c */
    public static int m152c(ByteMatrix byteMatrix) {
        byte[][] bArrM123c = byteMatrix.m123c();
        int iM125e = byteMatrix.m125e();
        int iM124d = byteMatrix.m124d();
        int i9 = 0;
        for (int i10 = 0; i10 < iM124d - 1; i10++) {
            byte[] bArr = bArrM123c[i10];
            int i11 = 0;
            while (i11 < iM125e - 1) {
                byte b9 = bArr[i11];
                int i12 = i11 + 1;
                if (b9 == bArr[i12]) {
                    byte[] bArr2 = bArrM123c[i10 + 1];
                    if (b9 == bArr2[i11] && b9 == bArr2[i12]) {
                        i9++;
                    }
                }
                i11 = i12;
            }
        }
        return i9 * 3;
    }

    /* JADX INFO: renamed from: d */
    public static int m153d(ByteMatrix byteMatrix) {
        byte[][] bArrM123c = byteMatrix.m123c();
        int iM125e = byteMatrix.m125e();
        int iM124d = byteMatrix.m124d();
        int i9 = 0;
        for (int i10 = 0; i10 < iM124d; i10++) {
            for (int i11 = 0; i11 < iM125e; i11++) {
                byte[] bArr = bArrM123c[i10];
                int i12 = i11 + 6;
                if (i12 < iM125e && bArr[i11] == 1 && bArr[i11 + 1] == 0 && bArr[i11 + 2] == 1 && bArr[i11 + 3] == 1 && bArr[i11 + 4] == 1 && bArr[i11 + 5] == 0 && bArr[i12] == 1 && (m156g(bArr, i11 - 4, i11) || m156g(bArr, i11 + 7, i11 + 11))) {
                    i9++;
                }
                int i13 = i10 + 6;
                if (i13 < iM124d && bArrM123c[i10][i11] == 1 && bArrM123c[i10 + 1][i11] == 0 && bArrM123c[i10 + 2][i11] == 1 && bArrM123c[i10 + 3][i11] == 1 && bArrM123c[i10 + 4][i11] == 1 && bArrM123c[i10 + 5][i11] == 0 && bArrM123c[i13][i11] == 1 && (m157h(bArrM123c, i11, i10 - 4, i10) || m157h(bArrM123c, i11, i10 + 7, i10 + 11))) {
                    i9++;
                }
            }
        }
        return i9 * 40;
    }

    /* JADX INFO: renamed from: e */
    public static int m154e(ByteMatrix byteMatrix) {
        byte[][] bArrM123c = byteMatrix.m123c();
        int iM125e = byteMatrix.m125e();
        int iM124d = byteMatrix.m124d();
        int i9 = 0;
        for (int i10 = 0; i10 < iM124d; i10++) {
            byte[] bArr = bArrM123c[i10];
            for (int i11 = 0; i11 < iM125e; i11++) {
                if (bArr[i11] == 1) {
                    i9++;
                }
            }
        }
        int iM124d2 = byteMatrix.m124d() * byteMatrix.m125e();
        return ((Math.abs((i9 * 2) - iM124d2) * 10) / iM124d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    public static boolean m155f(int i9, int i10, int i11) {
        int i12;
        int i13;
        switch (i9) {
            case 0:
                i11 += i10;
                i12 = i11 & 1;
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 1:
                i12 = i11 & 1;
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 2:
                i12 = i10 % 3;
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 3:
                i12 = (i11 + i10) % 3;
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 4:
                i11 /= 2;
                i10 /= 3;
                i11 += i10;
                i12 = i11 & 1;
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i14 = i11 * i10;
                i12 = (i14 & 1) + (i14 % 3);
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i15 = i11 * i10;
                i13 = (i15 & 1) + (i15 % 3);
                i12 = i13 & 1;
                if (i12 == 0) {
                    return true;
                }
                return false;
            case 7:
                i13 = ((i11 * i10) % 3) + ((i11 + i10) & 1);
                i12 = i13 & 1;
                if (i12 == 0) {
                    return true;
                }
                return false;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i9);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m156g(byte[] bArr, int i9, int i10) {
        if (i9 < 0 || bArr.length < i10) {
            return false;
        }
        while (i9 < i10) {
            if (bArr[i9] == 1) {
                return false;
            }
            i9++;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m157h(byte[][] bArr, int i9, int i10, int i11) {
        if (i10 < 0 || bArr.length < i11) {
            return false;
        }
        while (i10 < i11) {
            if (bArr[i10][i9] == 1) {
                return false;
            }
            i10++;
        }
        return true;
    }
}
