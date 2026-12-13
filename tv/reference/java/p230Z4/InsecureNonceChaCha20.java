package p230Z4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: Z4.c, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20.java */
/* JADX INFO: loaded from: classes2.dex */
public class InsecureNonceChaCha20 extends InsecureNonceChaCha20Base {
    public InsecureNonceChaCha20(byte[] bArr, int i9) {
        super(bArr, i9);
    }

    @Override // p230Z4.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: b */
    public int[] mo8460b(int[] iArr, int i9) {
        if (iArr.length != mo8463e() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        ChaCha20Util.m8452c(iArr2, this.f6849a);
        iArr2[12] = i9;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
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
        return 12;
    }
}
