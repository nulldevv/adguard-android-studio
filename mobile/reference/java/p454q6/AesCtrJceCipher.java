package p454q6;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p344g6.TinkFipsUtil;

/* JADX INFO: renamed from: q6.b, reason: use source file name */
/* JADX INFO: compiled from: AesCtrJceCipher.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCtrJceCipher implements IndCpaCipher {

    /* JADX INFO: renamed from: d */
    public static final TinkFipsUtil.b f39341d = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<Cipher> f39342e = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f39343a;

    /* JADX INFO: renamed from: b */
    public final int f39344b;

    /* JADX INFO: renamed from: c */
    public final int f39345c;

    /* JADX INFO: renamed from: q6.b$a */
    /* JADX INFO: compiled from: AesCtrJceCipher.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f39398b.m37547a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public AesCtrJceCipher(byte[] bArr, int i10) throws GeneralSecurityException {
        if (!f39341d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        Validators.m37575a(bArr.length);
        this.f39343a = new SecretKeySpec(bArr, "AES");
        int blockSize = f39342e.get().getBlockSize();
        this.f39345c = blockSize;
        if (i10 < 12 || i10 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f39344b = i10;
    }

    @Override // p454q6.IndCpaCipher
    /* JADX INFO: renamed from: a */
    public byte[] mo37507a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f39344b;
        if (length > Integer.MAX_VALUE - i10) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f39344b));
        }
        byte[] bArr2 = new byte[bArr.length + i10];
        byte[] bArrM37567c = Random2.m37567c(i10);
        System.arraycopy(bArrM37567c, 0, bArr2, 0, this.f39344b);
        m37509c(bArr, 0, bArr.length, bArr2, this.f39344b, bArrM37567c, true);
        return bArr2;
    }

    @Override // p454q6.IndCpaCipher
    /* JADX INFO: renamed from: b */
    public byte[] mo37508b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f39344b;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int length2 = bArr.length;
        int i11 = this.f39344b;
        byte[] bArr3 = new byte[length2 - i11];
        m37509c(bArr, i11, bArr.length - i11, bArr3, 0, bArr2, false);
        return bArr3;
    }

    /* JADX INFO: renamed from: c */
    public final void m37509c(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, boolean z9) throws GeneralSecurityException {
        Cipher cipher = f39342e.get();
        byte[] bArr4 = new byte[this.f39345c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f39344b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z9) {
            cipher.init(1, this.f39343a, ivParameterSpec);
        } else {
            cipher.init(2, this.f39343a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i10, i11, bArr2, i12) != i11) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
