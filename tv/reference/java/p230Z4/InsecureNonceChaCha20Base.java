package p230Z4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import p375m5.Bytes;

/* JADX INFO: renamed from: Z4.d, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceChaCha20Base.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class InsecureNonceChaCha20Base {

    /* JADX INFO: renamed from: a */
    public int[] f6849a;

    /* JADX INFO: renamed from: b */
    public final int f6850b;

    public InsecureNonceChaCha20Base(byte[] bArr, int i9) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f6849a = ChaCha20Util.m8454e(bArr);
        this.f6850b = i9;
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer m8464a(byte[] bArr, int i9) {
        int[] iArrMo8460b = mo8460b(ChaCha20Util.m8454e(bArr), i9);
        int[] iArr = (int[]) iArrMo8460b.clone();
        ChaCha20Util.m8453d(iArr);
        for (int i10 = 0; i10 < iArrMo8460b.length; i10++) {
            iArrMo8460b[i10] = iArrMo8460b[i10] + iArr[i10];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrMo8460b, 0, 16);
        return byteBufferOrder;
    }

    /* JADX INFO: renamed from: b */
    public abstract int[] mo8460b(int[] iArr, int i9);

    /* JADX INFO: renamed from: c */
    public byte[] mo8461c(byte[] bArr, ByteBuffer byteBuffer) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        m8465f(bArr, byteBufferAllocate, byteBuffer);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: d */
    public void mo8462d(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        m8465f(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
    }

    /* JADX INFO: renamed from: e */
    public abstract int mo8463e();

    /* JADX INFO: renamed from: f */
    public final void m8465f(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != mo8463e()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + mo8463e());
        }
        int iRemaining = byteBuffer2.remaining();
        int i9 = iRemaining / 64;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer byteBufferM8464a = m8464a(bArr, this.f6850b + i11);
            if (i11 == i9) {
                Bytes.m21537c(byteBuffer, byteBuffer2, byteBufferM8464a, iRemaining % 64);
            } else {
                Bytes.m21537c(byteBuffer, byteBuffer2, byteBufferM8464a, 64);
            }
        }
    }
}
