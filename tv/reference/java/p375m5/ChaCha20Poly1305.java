package p375m5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p212X4.Aead;
import p230Z4.InsecureNonceChaCha20Poly1305;

/* JADX INFO: renamed from: m5.i, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChaCha20Poly1305 implements Aead {

    /* JADX INFO: renamed from: a */
    public final InsecureNonceChaCha20Poly1305 f18498a;

    public ChaCha20Poly1305(byte[] bArr) {
        this.f18498a = new InsecureNonceChaCha20Poly1305(bArr);
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
        byte[] bArrM21562c = Random4.m21562c(12);
        byteBufferAllocate.put(bArrM21562c);
        this.f18498a.mo8467b(byteBufferAllocate, bArrM21562c, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return this.f18498a.mo8466a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }
}
