package p230Z4;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p375m5.Bytes;

/* JADX INFO: renamed from: Z4.i, reason: use source file name */
/* JADX INFO: compiled from: Poly1305.java */
/* JADX INFO: loaded from: classes2.dex */
public class Poly1305 {
    /* JADX INFO: renamed from: a */
    public static byte[] m8472a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        int i9 = 0;
        long jM8474c = m8474c(bArr, 0, 0) & 67108863;
        int i10 = 3;
        long jM8474c2 = m8474c(bArr, 3, 2) & 67108611;
        long jM8474c3 = m8474c(bArr, 6, 4) & 67092735;
        long jM8474c4 = m8474c(bArr, 9, 6) & 66076671;
        long jM8474c5 = m8474c(bArr, 12, 8) & 1048575;
        long j9 = jM8474c2 * 5;
        long j10 = jM8474c3 * 5;
        long j11 = jM8474c4 * 5;
        long j12 = jM8474c5 * 5;
        byte[] bArr3 = new byte[17];
        long j13 = 0;
        int i11 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        while (i11 < bArr2.length) {
            m8473b(bArr3, bArr2, i11);
            long jM8474c6 = j17 + m8474c(bArr3, i9, i9);
            long jM8474c7 = j13 + m8474c(bArr3, i10, 2);
            long jM8474c8 = j14 + m8474c(bArr3, 6, 4);
            long jM8474c9 = j15 + m8474c(bArr3, 9, 6);
            long jM8474c10 = j16 + (m8474c(bArr3, 12, 8) | ((long) (bArr3[16] << 24)));
            long j18 = (jM8474c6 * jM8474c) + (jM8474c7 * j12) + (jM8474c8 * j11) + (jM8474c9 * j10) + (jM8474c10 * j9);
            long j19 = (jM8474c6 * jM8474c2) + (jM8474c7 * jM8474c) + (jM8474c8 * j12) + (jM8474c9 * j11) + (jM8474c10 * j10);
            long j20 = (jM8474c6 * jM8474c3) + (jM8474c7 * jM8474c2) + (jM8474c8 * jM8474c) + (jM8474c9 * j12) + (jM8474c10 * j11);
            long j21 = (jM8474c6 * jM8474c4) + (jM8474c7 * jM8474c3) + (jM8474c8 * jM8474c2) + (jM8474c9 * jM8474c) + (jM8474c10 * j12);
            long j22 = j19 + (j18 >> 26);
            long j23 = j20 + (j22 >> 26);
            long j24 = j21 + (j23 >> 26);
            long j25 = (jM8474c6 * jM8474c5) + (jM8474c7 * jM8474c4) + (jM8474c8 * jM8474c3) + (jM8474c9 * jM8474c2) + (jM8474c10 * jM8474c) + (j24 >> 26);
            long j26 = (j18 & 67108863) + ((j25 >> 26) * 5);
            j13 = (j22 & 67108863) + (j26 >> 26);
            i11 += 16;
            j14 = j23 & 67108863;
            j15 = j24 & 67108863;
            j16 = j25 & 67108863;
            i10 = 3;
            j17 = j26 & 67108863;
            i9 = 0;
        }
        long j27 = j14 + (j13 >> 26);
        long j28 = j27 & 67108863;
        long j29 = j15 + (j27 >> 26);
        long j30 = j29 & 67108863;
        long j31 = j16 + (j29 >> 26);
        long j32 = j31 & 67108863;
        long j33 = j17 + ((j31 >> 26) * 5);
        long j34 = j33 & 67108863;
        long j35 = (j13 & 67108863) + (j33 >> 26);
        long j36 = j34 + 5;
        long j37 = j36 & 67108863;
        long j38 = (j36 >> 26) + j35;
        long j39 = j28 + (j38 >> 26);
        long j40 = j30 + (j39 >> 26);
        long j41 = (j32 + (j40 >> 26)) - 67108864;
        long j42 = j41 >> 63;
        long j43 = j34 & j42;
        long j44 = j35 & j42;
        long j45 = j28 & j42;
        long j46 = j30 & j42;
        long j47 = j32 & j42;
        long j48 = ~j42;
        long j49 = (j38 & 67108863 & j48) | j44;
        long j50 = (j39 & 67108863 & j48) | j45;
        long j51 = (j40 & 67108863 & j48) | j46;
        long j52 = (j41 & j48) | j47;
        long j53 = (j43 | (j37 & j48) | (j49 << 26)) & 4294967295L;
        long j54 = ((j49 >> 6) | (j50 << 20)) & 4294967295L;
        long j55 = ((j50 >> 12) | (j51 << 14)) & 4294967295L;
        long j56 = ((j51 >> 18) | (j52 << 8)) & 4294967295L;
        long jM8475d = j53 + m8475d(bArr, 16);
        long j57 = jM8475d & 4294967295L;
        long jM8475d2 = j54 + m8475d(bArr, 20) + (jM8475d >> 32);
        long j58 = jM8475d2 & 4294967295L;
        long jM8475d3 = j55 + m8475d(bArr, 24) + (jM8475d2 >> 32);
        long j59 = jM8475d3 & 4294967295L;
        long jM8475d4 = (j56 + m8475d(bArr, 28) + (jM8475d3 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        m8476e(bArr4, j57, 0);
        m8476e(bArr4, j58, 4);
        m8476e(bArr4, j59, 8);
        m8476e(bArr4, jM8475d4, 12);
        return bArr4;
    }

    /* JADX INFO: renamed from: b */
    public static void m8473b(byte[] bArr, byte[] bArr2, int i9) {
        int iMin = Math.min(16, bArr2.length - i9);
        System.arraycopy(bArr2, i9, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m8474c(byte[] bArr, int i9, int i10) {
        return (m8475d(bArr, i9) >> i10) & 67108863;
    }

    /* JADX INFO: renamed from: d */
    public static long m8475d(byte[] bArr, int i9) {
        return ((long) (((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16))) & 4294967295L;
    }

    /* JADX INFO: renamed from: e */
    public static void m8476e(byte[] bArr, long j9, int i9) {
        int i10 = 0;
        while (i10 < 4) {
            bArr[i9 + i10] = (byte) (255 & j9);
            i10++;
            j9 >>= 8;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m8477f(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!Bytes.m21536b(m8472a(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
