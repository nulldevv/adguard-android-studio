package p375m5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import p264c5.TinkFipsUtil;
import p325h5.AesUtil;
import p345j5.Prf;

/* JADX INFO: renamed from: m5.q, reason: use source file name */
/* JADX INFO: compiled from: PrfAesCmac.java */
/* JADX INFO: loaded from: classes2.dex */
public final class PrfAesCmac implements Prf {

    /* JADX INFO: renamed from: d */
    public static final TinkFipsUtil.b f18513d = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final SecretKey f18514a;

    /* JADX INFO: renamed from: b */
    public byte[] f18515b;

    /* JADX INFO: renamed from: c */
    public byte[] f18516c;

    public PrfAesCmac(byte[] bArr) throws GeneralSecurityException {
        Validators.m21570a(bArr.length);
        this.f18514a = new SecretKeySpec(bArr, "AES");
        m21556b();
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m21555c() throws GeneralSecurityException {
        if (f18513d.isCompatible()) {
            return EngineFactory.f18502b.m21542a("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // p345j5.Prf
    /* JADX INFO: renamed from: a */
    public byte[] mo18846a(byte[] bArr, int i9) throws GeneralSecurityException {
        if (i9 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherM21555c = m21555c();
        cipherM21555c.init(1, this.f18514a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        byte[] bArrM21538d = iMax * 16 == bArr.length ? Bytes.m21538d(bArr, (iMax - 1) * 16, this.f18515b, 0, 16) : Bytes.m21539e(AesUtil.m15363a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.f18516c);
        byte[] bArrDoFinal = new byte[16];
        for (int i10 = 0; i10 < iMax - 1; i10++) {
            bArrDoFinal = cipherM21555c.doFinal(Bytes.m21538d(bArrDoFinal, 0, bArr, i10 * 16, 16));
        }
        return Arrays.copyOf(cipherM21555c.doFinal(Bytes.m21539e(bArrM21538d, bArrDoFinal)), i9);
    }

    /* JADX INFO: renamed from: b */
    public final void m21556b() throws GeneralSecurityException {
        Cipher cipherM21555c = m21555c();
        cipherM21555c.init(1, this.f18514a);
        byte[] bArrM15364b = AesUtil.m15364b(cipherM21555c.doFinal(new byte[16]));
        this.f18515b = bArrM15364b;
        this.f18516c = AesUtil.m15364b(bArrM15364b);
    }
}
