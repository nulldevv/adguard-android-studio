package p230Z4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;
import p264c5.TinkFipsUtil;

/* JADX INFO: renamed from: Z4.f, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20Poly1305Base.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class InsecureNonceChaCha20Poly1305Base {

    /* JADX INFO: renamed from: c */
    public static final TinkFipsUtil.b f6851c = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final InsecureNonceChaCha20Base f6852a;

    /* JADX INFO: renamed from: b */
    public final InsecureNonceChaCha20Base f6853b;

    public InsecureNonceChaCha20Poly1305Base(byte[] bArr) throws GeneralSecurityException {
        if (!f6851c.isCompatible()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f6852a = mo8468e(bArr, 1);
        this.f6853b = mo8468e(bArr, 0);
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m8469d(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i9 = iRemaining % 16;
        int i10 = (i9 == 0 ? iRemaining : (iRemaining + 16) - i9) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i10 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i10);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo8466a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            Poly1305.m8477f(m8470c(bArr), m8469d(bArr2, byteBuffer), bArr3);
            byteBuffer.position(iPosition);
            return this.f6852a.mo8461c(bArr, byteBuffer);
        } catch (GeneralSecurityException e9) {
            throw new AEADBadTagException(e9.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo8467b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        this.f6852a.mo8462d(byteBuffer, bArr, bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArrM8472a = Poly1305.m8472a(m8470c(bArr), m8469d(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrM8472a);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m8470c(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.f6853b.m8464a(bArr, 0).get(bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public abstract InsecureNonceChaCha20Base mo8468e(byte[] bArr, int i9);
}
