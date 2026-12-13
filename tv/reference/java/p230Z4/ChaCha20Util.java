package p230Z4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;

/* JADX INFO: renamed from: Z4.a, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Util.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChaCha20Util {

    /* JADX INFO: renamed from: a */
    public static final int[] f6844a = m8454e(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    /* JADX INFO: renamed from: a */
    public static void m8450a(int[] iArr, int i9, int i10, int i11, int i12) {
        int i13 = iArr[i9] + iArr[i10];
        iArr[i9] = i13;
        int iM8451b = m8451b(i13 ^ iArr[i12], 16);
        iArr[i12] = iM8451b;
        int i14 = iArr[i11] + iM8451b;
        iArr[i11] = i14;
        int iM8451b2 = m8451b(iArr[i10] ^ i14, 12);
        iArr[i10] = iM8451b2;
        int i15 = iArr[i9] + iM8451b2;
        iArr[i9] = i15;
        int iM8451b3 = m8451b(iArr[i12] ^ i15, 8);
        iArr[i12] = iM8451b3;
        int i16 = iArr[i11] + iM8451b3;
        iArr[i11] = i16;
        iArr[i10] = m8451b(iArr[i10] ^ i16, 7);
    }

    /* JADX INFO: renamed from: b */
    public static int m8451b(int i9, int i10) {
        return (i9 >>> (-i10)) | (i9 << i10);
    }

    /* JADX INFO: renamed from: c */
    public static void m8452c(int[] iArr, int[] iArr2) {
        int[] iArr3 = f6844a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    /* JADX INFO: renamed from: d */
    public static void m8453d(int[] iArr) {
        for (int i9 = 0; i9 < 10; i9++) {
            m8450a(iArr, 0, 4, 8, 12);
            m8450a(iArr, 1, 5, 9, 13);
            m8450a(iArr, 2, 6, 10, 14);
            m8450a(iArr, 3, 7, 11, 15);
            m8450a(iArr, 0, 5, 10, 15);
            m8450a(iArr, 1, 6, 11, 12);
            m8450a(iArr, 2, 7, 8, 13);
            m8450a(iArr, 3, 4, 9, 14);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int[] m8454e(byte[] bArr) {
        IntBuffer intBufferAsIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[intBufferAsIntBuffer.remaining()];
        intBufferAsIntBuffer.get(iArr);
        return iArr;
    }
}
