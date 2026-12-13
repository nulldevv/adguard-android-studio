package p375m5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p212X4.Aead;
import p230Z4.InsecureNonceXChaCha20Poly1305;

/* JADX INFO: renamed from: m5.A, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305.java */
/* JADX INFO: loaded from: classes2.dex */
public final class XChaCha20Poly1305 implements Aead {

    /* JADX INFO: renamed from: a */
    public final InsecureNonceXChaCha20Poly1305 f18421a;

    public XChaCha20Poly1305(byte[] bArr) {
        this.f18421a = new InsecureNonceXChaCha20Poly1305(bArr);
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
        byte[] bArrM21562c = Random4.m21562c(24);
        byteBufferAllocate.put(bArrM21562c);
        this.f18421a.mo8467b(byteBufferAllocate, bArrM21562c, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return this.f18421a.mo8466a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }
}
