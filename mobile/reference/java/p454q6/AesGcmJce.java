package p454q6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p282b6.Aead;
import p311d6.InsecureNonceAesGcmJce;
import p344g6.TinkFipsUtil;

/* JADX INFO: renamed from: q6.e, reason: use source file name */
/* JADX INFO: compiled from: AesGcmJce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmJce implements Aead {

    /* JADX INFO: renamed from: b */
    public static final TinkFipsUtil.b f39369b = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a */
    public final InsecureNonceAesGcmJce f39370a;

    public AesGcmJce(byte[] bArr) throws GeneralSecurityException {
        if (!f39369b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f39370a = new InsecureNonceAesGcmJce(bArr, true);
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) {
        return this.f39370a.m26400b(Random2.m37567c(12), bArr, bArr2);
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) {
        return this.f39370a.m26399a(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
