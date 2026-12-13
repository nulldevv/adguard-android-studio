package p311d6;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import javax.crypto.AEADBadTagException;
import p344g6.TinkFipsUtil;

/* JADX INFO: renamed from: d6.f, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20Poly1305Base.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class InsecureNonceChaCha20Poly1305Base {

    /* JADX INFO: renamed from: c */
    public static final TinkFipsUtil.b f26764c = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final InsecureNonceChaCha20Base f26765a;

    /* JADX INFO: renamed from: b */
    public final InsecureNonceChaCha20Base f26766b;

    public InsecureNonceChaCha20Poly1305Base(byte[] bArr) throws GeneralSecurityException {
        if (!f26764c.isCompatible()) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        this.f26765a = mo26410e(bArr, 1);
        this.f26766b = mo26410e(bArr, 0);
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m26411d(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i10 = iRemaining % 16;
        int i11 = (i10 == 0 ? iRemaining : (iRemaining + 16) - i10) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i11);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo26408a(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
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
            Poly1305.m26419f(m26412c(bArr), m26411d(bArr2, byteBuffer), bArr3);
            byteBuffer.position(iPosition);
            return this.f26765a.mo26403c(bArr, byteBuffer);
        } catch (GeneralSecurityException e10) {
            throw new AEADBadTagException(e10.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo26409b(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBuffer.position();
        this.f26765a.mo26404d(byteBuffer, bArr, bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        byte[] bArrM26414a = Poly1305.m26414a(m26412c(bArr), m26411d(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrM26414a);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m26412c(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        this.f26766b.m26406a(bArr, 0).get(bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: e */
    public abstract InsecureNonceChaCha20Base mo26410e(byte[] bArr, int i10);
}
