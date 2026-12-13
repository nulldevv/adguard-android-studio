package p454q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import p344g6.TinkFipsUtil;
import p399l6.AesUtil;
import p421n6.Prf;

/* JADX INFO: renamed from: q6.q, reason: use source file name */
/* JADX INFO: compiled from: PrfAesCmac.java */
/* JADX INFO: loaded from: classes3.dex */
public final class PrfAesCmac implements Prf {

    /* JADX INFO: renamed from: d */
    public static final TinkFipsUtil.b f39409d = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final SecretKey f39410a;

    /* JADX INFO: renamed from: b */
    public byte[] f39411b;

    /* JADX INFO: renamed from: c */
    public byte[] f39412c;

    public PrfAesCmac(byte[] bArr) throws GeneralSecurityException {
        Validators.m37575a(bArr.length);
        this.f39410a = new SecretKeySpec(bArr, "AES");
        m37561b();
    }

    /* JADX INFO: renamed from: c */
    public static Cipher m37560c() throws GeneralSecurityException {
        if (f39409d.isCompatible()) {
            return EngineFactory.f39398b.m37547a("AES/ECB/NoPadding");
        }
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // p421n6.Prf
    /* JADX INFO: renamed from: a */
    public byte[] mo35434a(byte[] bArr, int i10) throws GeneralSecurityException {
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherM37560c = m37560c();
        cipherM37560c.init(1, this.f39410a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        byte[] bArrM37543d = iMax * 16 == bArr.length ? Bytes.m37543d(bArr, (iMax - 1) * 16, this.f39411b, 0, 16) : Bytes.m37544e(AesUtil.m34381a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.f39412c);
        byte[] bArrDoFinal = new byte[16];
        for (int i11 = 0; i11 < iMax - 1; i11++) {
            bArrDoFinal = cipherM37560c.doFinal(Bytes.m37543d(bArrDoFinal, 0, bArr, i11 * 16, 16));
        }
        return Arrays.copyOf(cipherM37560c.doFinal(Bytes.m37544e(bArrM37543d, bArrDoFinal)), i10);
    }

    /* JADX INFO: renamed from: b */
    public final void m37561b() throws GeneralSecurityException {
        Cipher cipherM37560c = m37560c();
        cipherM37560c.init(1, this.f39410a);
        byte[] bArrM34382b = AesUtil.m34382b(cipherM37560c.doFinal(new byte[16]));
        this.f39411b = bArrM34382b;
        this.f39412c = AesUtil.m34382b(bArrM34382b);
    }
}
