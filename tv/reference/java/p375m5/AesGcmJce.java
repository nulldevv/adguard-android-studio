package p375m5;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p212X4.Aead;
import p230Z4.InsecureNonceAesGcmJce;
import p264c5.TinkFipsUtil;

/* JADX INFO: renamed from: m5.e, reason: use source file name */
/* JADX INFO: compiled from: AesGcmJce.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmJce implements Aead {

    /* JADX INFO: renamed from: b */
    public static final TinkFipsUtil.b f18473b = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: a */
    public final InsecureNonceAesGcmJce f18474a;

    public AesGcmJce(byte[] bArr) throws GeneralSecurityException {
        if (!f18473b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f18474a = new InsecureNonceAesGcmJce(bArr, true);
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) {
        return this.f18474a.m8458b(Random4.m21562c(12), bArr, bArr2);
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) {
        return this.f18474a.m8457a(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
