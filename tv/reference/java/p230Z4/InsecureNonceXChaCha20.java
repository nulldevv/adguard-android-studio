package p230Z4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: renamed from: Z4.g, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceXChaCha20.java */
/* JADX INFO: loaded from: classes2.dex */
public class InsecureNonceXChaCha20 extends InsecureNonceChaCha20Base {
    public InsecureNonceXChaCha20(byte[] bArr, int i9) {
        super(bArr, i9);
    }

    /* JADX INFO: renamed from: g */
    public static int[] m8471g(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        ChaCha20Util.m8452c(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        ChaCha20Util.m8453d(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    @Override // p230Z4.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: b */
    public int[] mo8460b(int[] iArr, int i9) {
        if (iArr.length != mo8463e() / 4) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        ChaCha20Util.m8452c(iArr2, m8471g(this.f6849a, iArr));
        iArr2[12] = i9;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // p230Z4.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ byte[] mo8461c(byte[] bArr, ByteBuffer byteBuffer) {
        return super.mo8461c(bArr, byteBuffer);
    }

    @Override // p230Z4.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo8462d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        super.mo8462d(byteBuffer, bArr, bArr2);
    }

    @Override // p230Z4.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: e */
    public int mo8463e() {
        return 24;
    }
}
