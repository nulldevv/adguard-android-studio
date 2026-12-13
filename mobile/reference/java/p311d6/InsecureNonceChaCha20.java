package p311d6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: d6.c, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20.java */
/* JADX INFO: loaded from: classes3.dex */
public class InsecureNonceChaCha20 extends InsecureNonceChaCha20Base {
    public InsecureNonceChaCha20(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // p311d6.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: b */
    public int[] mo26402b(int[] iArr, int i10) {
        if (iArr.length != mo26405e() / 4) {
            throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        ChaCha20Util.m26394c(iArr2, this.f26762a);
        iArr2[12] = i10;
        System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
        return iArr2;
    }

    @Override // p311d6.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ byte[] mo26403c(byte[] bArr, ByteBuffer byteBuffer) {
        return super.mo26403c(bArr, byteBuffer);
    }

    @Override // p311d6.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo26404d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        super.mo26404d(byteBuffer, bArr, bArr2);
    }

    @Override // p311d6.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: e */
    public int mo26405e() {
        return 12;
    }
}
