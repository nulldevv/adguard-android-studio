package p311d6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: renamed from: d6.g, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceXChaCha20.java */
/* JADX INFO: loaded from: classes3.dex */
public class InsecureNonceXChaCha20 extends InsecureNonceChaCha20Base {
    public InsecureNonceXChaCha20(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    /* JADX INFO: renamed from: g */
    public static int[] m26413g(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        ChaCha20Util.m26394c(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        ChaCha20Util.m26395d(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return Arrays.copyOf(iArr3, 8);
    }

    @Override // p311d6.InsecureNonceChaCha20Base
    /* JADX INFO: renamed from: b */
    public int[] mo26402b(int[] iArr, int i10) {
        if (iArr.length != mo26405e() / 4) {
            throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        ChaCha20Util.m26394c(iArr2, m26413g(this.f26762a, iArr));
        iArr2[12] = i10;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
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
        return 24;
    }
}
