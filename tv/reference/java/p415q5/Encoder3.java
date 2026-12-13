package p415q5;

import ch.qos.logback.core.net.SyslogConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import p425r5.BitArray;
import p425r5.BitMatrix;
import p435s5.GenericGF;
import p435s5.ReedSolomonEncoder;

/* JADX INFO: renamed from: q5.c, reason: use source file name */
/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Encoder3 {

    /* JADX INFO: renamed from: a */
    public static final int[] f19865a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* JADX INFO: renamed from: a */
    public static int[] m23505a(BitArray bitArray, int i9, int i10) {
        int[] iArr = new int[i10];
        int iM23740g = bitArray.m23740g() / i9;
        for (int i11 = 0; i11 < iM23740g; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                i12 |= bitArray.m23739f((i11 * i9) + i13) ? 1 << ((i9 - i13) - 1) : 0;
            }
            iArr[i11] = i12;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static void m23506b(BitMatrix bitMatrix, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11 += 2) {
            int i12 = i9 - i11;
            int i13 = i12;
            while (true) {
                int i14 = i9 + i11;
                if (i13 <= i14) {
                    bitMatrix.m23750g(i13, i12);
                    bitMatrix.m23750g(i13, i14);
                    bitMatrix.m23750g(i12, i13);
                    bitMatrix.m23750g(i14, i13);
                    i13++;
                }
            }
        }
        int i15 = i9 - i10;
        bitMatrix.m23750g(i15, i15);
        int i16 = i15 + 1;
        bitMatrix.m23750g(i16, i15);
        bitMatrix.m23750g(i15, i16);
        int i17 = i9 + i10;
        bitMatrix.m23750g(i17, i15);
        bitMatrix.m23750g(i17, i16);
        bitMatrix.m23750g(i17, i17 - 1);
    }

    /* JADX INFO: renamed from: c */
    public static void m23507c(BitMatrix bitMatrix, boolean z9, int i9, BitArray bitArray) {
        int i10 = i9 / 2;
        int i11 = 0;
        if (z9) {
            while (i11 < 7) {
                int i12 = (i10 - 3) + i11;
                if (bitArray.m23739f(i11)) {
                    bitMatrix.m23750g(i12, i10 - 5);
                }
                if (bitArray.m23739f(i11 + 7)) {
                    bitMatrix.m23750g(i10 + 5, i12);
                }
                if (bitArray.m23739f(20 - i11)) {
                    bitMatrix.m23750g(i12, i10 + 5);
                }
                if (bitArray.m23739f(27 - i11)) {
                    bitMatrix.m23750g(i10 - 5, i12);
                }
                i11++;
            }
            return;
        }
        while (i11 < 10) {
            int i13 = (i10 - 5) + i11 + (i11 / 5);
            if (bitArray.m23739f(i11)) {
                bitMatrix.m23750g(i13, i10 - 7);
            }
            if (bitArray.m23739f(i11 + 10)) {
                bitMatrix.m23750g(i10 + 7, i13);
            }
            if (bitArray.m23739f(29 - i11)) {
                bitMatrix.m23750g(i13, i10 + 7);
            }
            if (bitArray.m23739f(39 - i11)) {
                bitMatrix.m23750g(i10 - 7, i13);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static AztecCode m23508d(String str, int i9, int i10, Charset charset) {
        return m23509e(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i9, i10, charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static AztecCode m23509e(byte[] bArr, int i9, int i10, Charset charset) {
        BitArray bitArrayM23513i;
        int i11;
        boolean z9;
        int iAbs;
        int iM23514j;
        int i12;
        BitArray bitArrayM23518a = new HighLevelEncoder(bArr, charset).m23518a();
        int iM23740g = ((bitArrayM23518a.m23740g() * i9) / 100) + 11;
        int iM23740g2 = bitArrayM23518a.m23740g() + iM23740g;
        int i13 = 4;
        int i14 = 1;
        if (i10 != 0) {
            boolean z10 = i10 < 0;
            iAbs = Math.abs(i10);
            if (iAbs > (z10 ? 4 : 32)) {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i10)));
            }
            iM23514j = m23514j(iAbs, z10);
            i11 = f19865a[iAbs];
            int i15 = iM23514j - (iM23514j % i11);
            bitArrayM23513i = m23513i(bitArrayM23518a, i11);
            z9 = z10;
            if (bitArrayM23513i.m23740g() + iM23740g > i15) {
                throw new IllegalArgumentException("Data to large for user specified layer");
            }
            if (z10) {
                z9 = z10;
                if (bitArrayM23513i.m23740g() > i11 * 64) {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            }
        } else {
            BitArray bitArrayM23513i2 = null;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i16 > 32) {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
                boolean z11 = i16 <= 3 ? i14 : 0;
                int i18 = z11 != 0 ? i16 + 1 : i16;
                int iM23514j2 = m23514j(i18, z11);
                if (iM23740g2 <= iM23514j2) {
                    if (bitArrayM23513i2 == null || i17 != f19865a[i18]) {
                        int i19 = f19865a[i18];
                        i17 = i19;
                        bitArrayM23513i2 = m23513i(bitArrayM23518a, i19);
                    }
                    int i20 = iM23514j2 - (iM23514j2 % i17);
                    if ((z11 == 0 || bitArrayM23513i2.m23740g() <= i17 * 64) && bitArrayM23513i2.m23740g() + iM23740g <= i20) {
                        bitArrayM23513i = bitArrayM23513i2;
                        i11 = i17;
                        z9 = z11;
                        iAbs = i18;
                        iM23514j = iM23514j2;
                        break;
                    }
                }
                i16++;
                i14 = i14;
                i13 = 4;
            }
        }
        BitArray bitArrayM23510f = m23510f(bitArrayM23513i, iM23514j, i11);
        int iM23740g3 = bitArrayM23513i.m23740g() / i11;
        BitArray bitArrayM23511g = m23511g(z9, iAbs, iM23740g3);
        int i21 = (z9 ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i21];
        int i22 = 2;
        if (z9) {
            for (int i23 = 0; i23 < i21; i23++) {
                iArr[i23] = i23;
            }
            i12 = i21;
        } else {
            int i24 = i21 / 2;
            i12 = i21 + 1 + (((i24 - 1) / 15) * 2);
            int i25 = i12 / 2;
            for (int i26 = 0; i26 < i24; i26++) {
                int i27 = (i26 / 15) + i26;
                iArr[(i24 - i26) - 1] = (i25 - i27) - 1;
                iArr[i24 + i26] = i27 + i25 + i14;
            }
        }
        BitMatrix bitMatrix = new BitMatrix(i12);
        int i28 = 0;
        int i29 = 0;
        while (i28 < iAbs) {
            int i30 = ((iAbs - i28) * i13) + (z9 ? 9 : 12);
            int i31 = 0;
            while (i31 < i30) {
                int i32 = i31 * 2;
                int i33 = 0;
                while (i33 < i22) {
                    if (bitArrayM23510f.m23739f(i29 + i32 + i33)) {
                        int i34 = i28 * 2;
                        bitMatrix.m23750g(iArr[i34 + i33], iArr[i34 + i31]);
                    }
                    if (bitArrayM23510f.m23739f((i30 * 2) + i29 + i32 + i33)) {
                        int i35 = i28 * 2;
                        bitMatrix.m23750g(iArr[i35 + i31], iArr[((i21 - 1) - i35) - i33]);
                    }
                    if (bitArrayM23510f.m23739f((i30 * 4) + i29 + i32 + i33)) {
                        int i36 = (i21 - 1) - (i28 * 2);
                        bitMatrix.m23750g(iArr[i36 - i33], iArr[i36 - i31]);
                    }
                    if (bitArrayM23510f.m23739f((i30 * 6) + i29 + i32 + i33)) {
                        int i37 = i28 * 2;
                        bitMatrix.m23750g(iArr[((i21 - 1) - i37) - i31], iArr[i37 + i33]);
                    }
                    i33++;
                    i22 = 2;
                }
                i31++;
                i22 = 2;
            }
            i29 += i30 * 8;
            i28++;
            i13 = 4;
            i22 = 2;
        }
        m23507c(bitMatrix, z9, i12, bitArrayM23511g);
        if (z9) {
            m23506b(bitMatrix, i12 / 2, 5);
        } else {
            int i38 = i12 / 2;
            m23506b(bitMatrix, i38, 7);
            int i39 = 0;
            int i40 = 0;
            while (i40 < (i21 / 2) - 1) {
                for (int i41 = i38 & 1; i41 < i12; i41 += 2) {
                    int i42 = i38 - i39;
                    bitMatrix.m23750g(i42, i41);
                    int i43 = i38 + i39;
                    bitMatrix.m23750g(i43, i41);
                    bitMatrix.m23750g(i41, i42);
                    bitMatrix.m23750g(i41, i43);
                }
                i40 += 15;
                i39 += 16;
            }
        }
        AztecCode aztecCode = new AztecCode();
        aztecCode.m23500c(z9);
        aztecCode.m23503f(i12);
        aztecCode.m23501d(iAbs);
        aztecCode.m23499b(iM23740g3);
        aztecCode.m23502e(bitMatrix);
        return aztecCode;
    }

    /* JADX INFO: renamed from: f */
    public static BitArray m23510f(BitArray bitArray, int i9, int i10) {
        int iM23740g = bitArray.m23740g() / i10;
        ReedSolomonEncoder reedSolomonEncoder = new ReedSolomonEncoder(m23512h(i10));
        int i11 = i9 / i10;
        int[] iArrM23505a = m23505a(bitArray, i10, i11);
        reedSolomonEncoder.m23908b(iArrM23505a, i11 - iM23740g);
        BitArray bitArray2 = new BitArray();
        bitArray2.m23736c(0, i9 % i10);
        for (int i12 : iArrM23505a) {
            bitArray2.m23736c(i12, i10);
        }
        return bitArray2;
    }

    /* JADX INFO: renamed from: g */
    public static BitArray m23511g(boolean z9, int i9, int i10) {
        BitArray bitArray = new BitArray();
        if (z9) {
            bitArray.m23736c(i9 - 1, 2);
            bitArray.m23736c(i10 - 1, 6);
            return m23510f(bitArray, 28, 4);
        }
        bitArray.m23736c(i9 - 1, 5);
        bitArray.m23736c(i10 - 1, 11);
        return m23510f(bitArray, 40, 4);
    }

    /* JADX INFO: renamed from: h */
    public static GenericGF m23512h(int i9) {
        if (i9 == 4) {
            return GenericGF.f20222k;
        }
        if (i9 == 6) {
            return GenericGF.f20221j;
        }
        if (i9 == 8) {
            return GenericGF.f20225n;
        }
        if (i9 == 10) {
            return GenericGF.f20220i;
        }
        if (i9 == 12) {
            return GenericGF.f20219h;
        }
        throw new IllegalArgumentException("Unsupported word size " + i9);
    }

    /* JADX INFO: renamed from: i */
    public static BitArray m23513i(BitArray bitArray, int i9) {
        BitArray bitArray2 = new BitArray();
        int iM23740g = bitArray.m23740g();
        int i10 = (1 << i9) - 2;
        int i11 = 0;
        while (i11 < iM23740g) {
            int i12 = 0;
            for (int i13 = 0; i13 < i9; i13++) {
                int i14 = i11 + i13;
                if (i14 >= iM23740g || bitArray.m23739f(i14)) {
                    i12 |= 1 << ((i9 - 1) - i13);
                }
            }
            int i15 = i12 & i10;
            if (i15 == i10) {
                bitArray2.m23736c(i15, i9);
            } else {
                if (i15 == 0) {
                    bitArray2.m23736c(i12 | 1, i9);
                } else {
                    bitArray2.m23736c(i12, i9);
                }
                i11 += i9;
            }
            i11--;
            i11 += i9;
        }
        return bitArray2;
    }

    /* JADX INFO: renamed from: j */
    public static int m23514j(int i9, boolean z9) {
        return ((z9 ? 88 : SyslogConstants.LOG_ALERT) + (i9 * 16)) * i9;
    }
}
