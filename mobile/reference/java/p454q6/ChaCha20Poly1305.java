package p454q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p282b6.Aead;
import p311d6.InsecureNonceChaCha20Poly1305;

/* JADX INFO: renamed from: q6.i, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ChaCha20Poly1305 implements Aead {

    /* JADX INFO: renamed from: a */
    public final InsecureNonceChaCha20Poly1305 f39394a;

    public ChaCha20Poly1305(byte[] bArr) {
        this.f39394a = new InsecureNonceChaCha20Poly1305(bArr);
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
        byte[] bArrM37567c = Random2.m37567c(12);
        byteBufferAllocate.put(bArrM37567c);
        this.f39394a.mo26409b(byteBufferAllocate, bArrM37567c, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return this.f39394a.mo26408a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }
}
