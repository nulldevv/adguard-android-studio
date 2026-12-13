package p311d6;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import p454q6.Bytes;

/* JADX INFO: renamed from: d6.d, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20Base.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class InsecureNonceChaCha20Base {

    /* JADX INFO: renamed from: a */
    public int[] f26762a;

    /* JADX INFO: renamed from: b */
    public final int f26763b;

    public InsecureNonceChaCha20Base(byte[] bArr, int i10) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f26762a = ChaCha20Util.m26396e(bArr);
        this.f26763b = i10;
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer m26406a(byte[] bArr, int i10) {
        int[] iArrMo26402b = mo26402b(ChaCha20Util.m26396e(bArr), i10);
        int[] iArr = (int[]) iArrMo26402b.clone();
        ChaCha20Util.m26395d(iArr);
        for (int i11 = 0; i11 < iArrMo26402b.length; i11++) {
            iArrMo26402b[i11] = iArrMo26402b[i11] + iArr[i11];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo26402b, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: b */
    public abstract int[] mo26402b(int[] iArr, int i10);

    /* JADX INFO: renamed from: c */
    public byte[] mo26403c(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m26407f(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: d */
    public void mo26404d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        m26407f(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo26405e();

    /* JADX INFO: renamed from: f */
    public final void m26407f(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != mo26405e()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + mo26405e());
        }
        int iRemaining = byteBuffer2.remaining();
        int i10 = iRemaining / 64;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            ByteBuffer byteBufferM26406a = m26406a(bArr, this.f26763b + i12);
            if (i12 == i10) {
                Bytes.m37542c(byteBuffer, byteBuffer2, byteBufferM26406a, iRemaining % 64);
            } else {
                Bytes.m37542c(byteBuffer, byteBuffer2, byteBufferM26406a, 64);
            }
        }
    }
}
