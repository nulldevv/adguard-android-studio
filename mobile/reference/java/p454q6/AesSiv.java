package p454q6;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p282b6.DeterministicAead;
import p344g6.TinkFipsUtil;
import p399l6.AesUtil;

/* JADX INFO: renamed from: q6.f, reason: use source file name */
/* JADX INFO: compiled from: AesSiv.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesSiv implements DeterministicAead {

    /* JADX INFO: renamed from: c */
    public static final TinkFipsUtil.b f39371c = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: d */
    public static final Collection<Integer> f39372d = Arrays.asList(64);

    /* JADX INFO: renamed from: e */
    public static final byte[] f39373e = new byte[16];

    /* JADX INFO: renamed from: f */
    public static final byte[] f39374f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: a */
    public final PrfAesCmac f39375a;

    /* JADX INFO: renamed from: b */
    public final byte[] f39376b;

    public AesSiv(byte[] bArr) throws GeneralSecurityException {
        if (!f39371c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f39372d.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f39376b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f39375a = new PrfAesCmac(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // p282b6.DeterministicAead
    /* JADX INFO: renamed from: a */
    public byte[] mo15564a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipherM37547a = EngineFactory.f39398b.m37547a("AES/CTR/NoPadding");
        byte[] bArrM37530c = m37530c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrM37530c.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherM37547a.init(1, new SecretKeySpec(this.f39376b, "AES"), new IvParameterSpec(bArr3));
        return Bytes.m37540a(bArrM37530c, cipherM37547a.doFinal(bArr));
    }

    @Override // p282b6.DeterministicAead
    /* JADX INFO: renamed from: b */
    public byte[] mo15565b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipherM37547a = EngineFactory.f39398b.m37547a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherM37547a.init(2, new SecretKeySpec(this.f39376b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipherM37547a.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && SubtleUtil.m37573b()) {
            bArrDoFinal = new byte[0];
        }
        if (Bytes.m37541b(bArrCopyOfRange, m37530c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m37530c(byte[]... bArr) throws GeneralSecurityException {
        if (bArr.length == 0) {
            return this.f39375a.mo35434a(f39374f, 16);
        }
        byte[] bArrMo35434a = this.f39375a.mo35434a(f39373e, 16);
        for (int i10 = 0; i10 < bArr.length - 1; i10++) {
            byte[] bArr2 = bArr[i10];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrMo35434a = Bytes.m37544e(AesUtil.m34382b(bArrMo35434a), this.f39375a.mo35434a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.f39375a.mo35434a(bArr3.length >= 16 ? Bytes.m37545f(bArr3, bArrMo35434a) : Bytes.m37544e(AesUtil.m34381a(bArr3), AesUtil.m34382b(bArrMo35434a)), 16);
    }
}
