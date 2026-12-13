package p230Z4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: Z4.e, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes2.dex */
public final class InsecureNonceChaCha20Poly1305 extends InsecureNonceChaCha20Poly1305Base {
    public InsecureNonceChaCha20Poly1305(byte[] bArr) {
        super(bArr);
    }

    @Override // p230Z4.InsecureNonceChaCha20Poly1305Base
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ byte[] mo8466a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        return super.mo8466a(byteBuffer, bArr, bArr2);
    }

    @Override // p230Z4.InsecureNonceChaCha20Poly1305Base
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo8467b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        super.mo8467b(byteBuffer, bArr, bArr2, bArr3);
    }

    @Override // p230Z4.InsecureNonceChaCha20Poly1305Base
    /* JADX INFO: renamed from: e */
    public InsecureNonceChaCha20Base mo8468e(byte[] bArr, int i9) {
        return new InsecureNonceChaCha20(bArr, i9);
    }
}
