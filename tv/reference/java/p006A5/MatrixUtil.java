package p006A5;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.net.SyslogConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p395o5.WriterException;
import p425r5.BitArray;
import p505z5.ErrorCorrectionLevel;
import p505z5.Version3;

/* JADX INFO: renamed from: A5.e, reason: use source file name */
/* JADX INFO: compiled from: MatrixUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MatrixUtil {

    /* JADX INFO: renamed from: a */
    public static final int[][] f107a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b */
    public static final int[][] f108b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c */
    public static final int[][] f109c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 134, -1}, new int[]{6, 34, 60, 86, SyslogConstants.LOG_ALERT, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 126, 150}, new int[]{6, 24, 50, 76, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, SyslogConstants.LOG_LOCAL1, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};

    /* JADX INFO: renamed from: d */
    public static final int[][] f110d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* JADX INFO: renamed from: a */
    public static void m158a(BitArray bitArray, ErrorCorrectionLevel errorCorrectionLevel, Version3 version3, int i9, ByteMatrix byteMatrix) throws WriterException {
        m160c(byteMatrix);
        m161d(version3, byteMatrix);
        m169l(errorCorrectionLevel, i9, byteMatrix);
        m176s(version3, byteMatrix);
        m163f(bitArray, i9, byteMatrix);
    }

    /* JADX INFO: renamed from: b */
    public static int m159b(int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM171n = m171n(i10);
        int iM171n2 = i9 << (iM171n - 1);
        while (m171n(iM171n2) >= iM171n) {
            iM171n2 ^= i10 << (m171n(iM171n2) - iM171n);
        }
        return iM171n2;
    }

    /* JADX INFO: renamed from: c */
    public static void m160c(ByteMatrix byteMatrix) {
        byteMatrix.m121a((byte) -1);
    }

    /* JADX INFO: renamed from: d */
    public static void m161d(Version3 version3, ByteMatrix byteMatrix) throws WriterException {
        m167j(byteMatrix);
        m162e(byteMatrix);
        m175r(version3, byteMatrix);
        m168k(byteMatrix);
    }

    /* JADX INFO: renamed from: e */
    public static void m162e(ByteMatrix byteMatrix) throws WriterException {
        if (byteMatrix.m122b(8, byteMatrix.m124d() - 8) == 0) {
            throw new WriterException();
        }
        byteMatrix.m126f(8, byteMatrix.m124d() - 8, 1);
    }

    /* JADX INFO: renamed from: f */
    public static void m163f(BitArray bitArray, int i9, ByteMatrix byteMatrix) throws WriterException {
        boolean zM23739f;
        int iM125e = byteMatrix.m125e() - 1;
        int iM124d = byteMatrix.m124d() - 1;
        int i10 = 0;
        int i11 = -1;
        while (iM125e > 0) {
            if (iM125e == 6) {
                iM125e--;
            }
            while (iM124d >= 0 && iM124d < byteMatrix.m124d()) {
                for (int i12 = 0; i12 < 2; i12++) {
                    int i13 = iM125e - i12;
                    if (m172o(byteMatrix.m122b(i13, iM124d))) {
                        if (i10 < bitArray.m23740g()) {
                            zM23739f = bitArray.m23739f(i10);
                            i10++;
                        } else {
                            zM23739f = false;
                        }
                        if (i9 != -1 && MaskUtil.m155f(i9, i13, iM124d)) {
                            zM23739f = !zM23739f;
                        }
                        byteMatrix.m127g(i13, iM124d, zM23739f);
                    }
                }
                iM124d += i11;
            }
            i11 = -i11;
            iM124d += i11;
            iM125e -= 2;
        }
        if (i10 == bitArray.m23740g()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i10 + JsonPointer.SEPARATOR + bitArray.m23740g());
    }

    /* JADX INFO: renamed from: g */
    public static void m164g(int i9, int i10, ByteMatrix byteMatrix) throws WriterException {
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = i9 + i11;
            if (!m172o(byteMatrix.m122b(i12, i10))) {
                throw new WriterException();
            }
            byteMatrix.m126f(i12, i10, 0);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m165h(int i9, int i10, ByteMatrix byteMatrix) {
        for (int i11 = 0; i11 < 5; i11++) {
            int[] iArr = f108b[i11];
            for (int i12 = 0; i12 < 5; i12++) {
                byteMatrix.m126f(i9 + i12, i10 + i11, iArr[i12]);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m166i(int i9, int i10, ByteMatrix byteMatrix) {
        for (int i11 = 0; i11 < 7; i11++) {
            int[] iArr = f107a[i11];
            for (int i12 = 0; i12 < 7; i12++) {
                byteMatrix.m126f(i9 + i12, i10 + i11, iArr[i12]);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m167j(ByteMatrix byteMatrix) throws WriterException {
        int length = f107a[0].length;
        m166i(0, 0, byteMatrix);
        m166i(byteMatrix.m125e() - length, 0, byteMatrix);
        m166i(0, byteMatrix.m125e() - length, byteMatrix);
        m164g(0, 7, byteMatrix);
        m164g(byteMatrix.m125e() - 8, 7, byteMatrix);
        m164g(0, byteMatrix.m125e() - 8, byteMatrix);
        m170m(7, 0, byteMatrix);
        m170m(byteMatrix.m124d() - 8, 0, byteMatrix);
        m170m(7, byteMatrix.m124d() - 7, byteMatrix);
    }

    /* JADX INFO: renamed from: k */
    public static void m168k(ByteMatrix byteMatrix) {
        int i9 = 8;
        while (i9 < byteMatrix.m125e() - 8) {
            int i10 = i9 + 1;
            int i11 = i10 % 2;
            if (m172o(byteMatrix.m122b(i9, 6))) {
                byteMatrix.m126f(i9, 6, i11);
            }
            if (m172o(byteMatrix.m122b(6, i9))) {
                byteMatrix.m126f(6, i9, i11);
            }
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m169l(ErrorCorrectionLevel errorCorrectionLevel, int i9, ByteMatrix byteMatrix) throws WriterException {
        int iM124d;
        BitArray bitArray = new BitArray();
        m173p(errorCorrectionLevel, i9, bitArray);
        for (int i10 = 0; i10 < bitArray.m23740g(); i10++) {
            boolean zM23739f = bitArray.m23739f((bitArray.m23740g() - 1) - i10);
            int[] iArr = f110d[i10];
            byteMatrix.m127g(iArr[0], iArr[1], zM23739f);
            int iM125e = 8;
            if (i10 < 8) {
                iM124d = 8;
                iM125e = (byteMatrix.m125e() - i10) - 1;
            } else {
                iM124d = (byteMatrix.m124d() - 7) + (i10 - 8);
            }
            byteMatrix.m127g(iM125e, iM124d, zM23739f);
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m170m(int i9, int i10, ByteMatrix byteMatrix) throws WriterException {
        for (int i11 = 0; i11 < 7; i11++) {
            int i12 = i10 + i11;
            if (!m172o(byteMatrix.m122b(i9, i12))) {
                throw new WriterException();
            }
            byteMatrix.m126f(i9, i12, 0);
        }
    }

    /* JADX INFO: renamed from: n */
    public static int m171n(int i9) {
        return 32 - Integer.numberOfLeadingZeros(i9);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m172o(int i9) {
        return i9 == -1;
    }

    /* JADX INFO: renamed from: p */
    public static void m173p(ErrorCorrectionLevel errorCorrectionLevel, int i9, BitArray bitArray) throws WriterException {
        if (!QRCode.m211b(i9)) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i9;
        bitArray.m23736c(bits, 5);
        bitArray.m23736c(m159b(bits, 1335), 10);
        BitArray bitArray2 = new BitArray();
        bitArray2.m23736c(21522, 15);
        bitArray.m23743k(bitArray2);
        if (bitArray.m23740g() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + bitArray.m23740g());
    }

    /* JADX INFO: renamed from: q */
    public static void m174q(Version3 version3, BitArray bitArray) throws WriterException {
        bitArray.m23736c(version3.m26376f(), 6);
        bitArray.m23736c(m159b(version3.m26376f(), 7973), 12);
        if (bitArray.m23740g() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + bitArray.m23740g());
    }

    /* JADX INFO: renamed from: r */
    public static void m175r(Version3 version3, ByteMatrix byteMatrix) {
        if (version3.m26376f() < 2) {
            return;
        }
        int[] iArr = f109c[version3.m26376f() - 1];
        for (int i9 : iArr) {
            if (i9 >= 0) {
                for (int i10 : iArr) {
                    if (i10 >= 0 && m172o(byteMatrix.m122b(i10, i9))) {
                        m165h(i10 - 2, i9 - 2, byteMatrix);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m176s(Version3 version3, ByteMatrix byteMatrix) throws WriterException {
        if (version3.m26376f() < 7) {
            return;
        }
        BitArray bitArray = new BitArray();
        m174q(version3, bitArray);
        int i9 = 17;
        for (int i10 = 0; i10 < 6; i10++) {
            for (int i11 = 0; i11 < 3; i11++) {
                boolean zM23739f = bitArray.m23739f(i9);
                i9--;
                byteMatrix.m127g(i10, (byteMatrix.m124d() - 11) + i11, zM23739f);
                byteMatrix.m127g((byteMatrix.m124d() - 11) + i11, i10, zM23739f);
            }
        }
    }
}
