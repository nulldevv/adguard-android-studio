package p311d6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: d6.h, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceXChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes3.dex */
public final class InsecureNonceXChaCha20Poly1305 extends InsecureNonceChaCha20Poly1305Base {
    public InsecureNonceXChaCha20Poly1305(byte[] bArr) {
        super(bArr);
    }

    @Override // p311d6.InsecureNonceChaCha20Poly1305Base
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ byte[] mo26408a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        return super.mo26408a(byteBuffer, bArr, bArr2);
    }

    @Override // p311d6.InsecureNonceChaCha20Poly1305Base
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo26409b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        super.mo26409b(byteBuffer, bArr, bArr2, bArr3);
    }

    @Override // p311d6.InsecureNonceChaCha20Poly1305Base
    /* JADX INFO: renamed from: e */
    public InsecureNonceChaCha20Base mo26410e(byte[] bArr, int i10) {
        return new InsecureNonceXChaCha20(bArr, i10);
    }
}
