package p375m5;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p212X4.DeterministicAead;
import p264c5.TinkFipsUtil;
import p325h5.AesUtil;

/* JADX INFO: renamed from: m5.f, reason: use source file name */
/* JADX INFO: compiled from: AesSiv.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesSiv implements DeterministicAead {

    /* JADX INFO: renamed from: c */
    public static final TinkFipsUtil.b f18475c = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: d */
    public static final Collection<Integer> f18476d = Arrays.asList(64);

    /* JADX INFO: renamed from: e */
    public static final byte[] f18477e = new byte[16];

    /* JADX INFO: renamed from: f */
    public static final byte[] f18478f = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    /* JADX INFO: renamed from: a */
    public final PrfAesCmac f18479a;

    /* JADX INFO: renamed from: b */
    public final byte[] f18480b;

    public AesSiv(byte[] bArr) throws GeneralSecurityException {
        if (!f18475c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-SIV in FIPS-mode.");
        }
        if (f18476d.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.f18480b = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.f18479a = new PrfAesCmac(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // p212X4.DeterministicAead
    /* JADX INFO: renamed from: a */
    public byte[] mo7556a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipherM21542a = EngineFactory.f18502b.m21542a("AES/CTR/NoPadding");
        byte[] bArrM21525c = m21525c(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrM21525c.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherM21542a.init(1, new SecretKeySpec(this.f18480b, "AES"), new IvParameterSpec(bArr3));
        return Bytes.m21535a(bArrM21525c, cipherM21542a.doFinal(bArr));
    }

    @Override // p212X4.DeterministicAead
    /* JADX INFO: renamed from: b */
    public byte[] mo7557b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipherM21542a = EngineFactory.f18502b.m21542a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & 127);
        bArr3[12] = (byte) (bArr3[12] & 127);
        cipherM21542a.init(2, new SecretKeySpec(this.f18480b, "AES"), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipherM21542a.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && SubtleUtil.m21568b()) {
            bArrDoFinal = new byte[0];
        }
        if (Bytes.m21536b(bArrCopyOfRange, m21525c(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m21525c(byte[]... bArr) throws GeneralSecurityException {
        if (bArr.length == 0) {
            return this.f18479a.mo18846a(f18478f, 16);
        }
        byte[] bArrMo18846a = this.f18479a.mo18846a(f18477e, 16);
        for (int i9 = 0; i9 < bArr.length - 1; i9++) {
            byte[] bArr2 = bArr[i9];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrMo18846a = Bytes.m21539e(AesUtil.m15364b(bArrMo18846a), this.f18479a.mo18846a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.f18479a.mo18846a(bArr3.length >= 16 ? Bytes.m21540f(bArr3, bArrMo18846a) : Bytes.m21539e(AesUtil.m15363a(bArr3), AesUtil.m15364b(bArrMo18846a)), 16);
    }
}
