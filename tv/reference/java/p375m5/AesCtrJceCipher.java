package p375m5;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p264c5.TinkFipsUtil;

/* JADX INFO: renamed from: m5.b, reason: use source file name */
/* JADX INFO: compiled from: AesCtrJceCipher.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCtrJceCipher implements IndCpaCipher {

    /* JADX INFO: renamed from: d */
    public static final TinkFipsUtil.b f18445d = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<Cipher> f18446e = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKeySpec f18447a;

    /* JADX INFO: renamed from: b */
    public final int f18448b;

    /* JADX INFO: renamed from: c */
    public final int f18449c;

    /* JADX INFO: renamed from: m5.b$a */
    /* JADX INFO: compiled from: AesCtrJceCipher.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f18502b.m21542a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    public AesCtrJceCipher(byte[] bArr, int i9) throws GeneralSecurityException {
        if (!f18445d.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
        }
        Validators.m21570a(bArr.length);
        this.f18447a = new SecretKeySpec(bArr, "AES");
        int blockSize = f18446e.get().getBlockSize();
        this.f18449c = blockSize;
        if (i9 < 12 || i9 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f18448b = i9;
    }

    @Override // p375m5.IndCpaCipher
    /* JADX INFO: renamed from: a */
    public byte[] mo21502a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.f18448b;
        if (length > Integer.MAX_VALUE - i9) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (Integer.MAX_VALUE - this.f18448b));
        }
        byte[] bArr2 = new byte[bArr.length + i9];
        byte[] bArrM21562c = Random4.m21562c(i9);
        System.arraycopy(bArrM21562c, 0, bArr2, 0, this.f18448b);
        m21504c(bArr, 0, bArr.length, bArr2, this.f18448b, bArrM21562c, true);
        return bArr2;
    }

    @Override // p375m5.IndCpaCipher
    /* JADX INFO: renamed from: b */
    public byte[] mo21503b(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.f18448b;
        if (length < i9) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, 0, bArr2, 0, i9);
        int length2 = bArr.length;
        int i10 = this.f18448b;
        byte[] bArr3 = new byte[length2 - i10];
        m21504c(bArr, i10, bArr.length - i10, bArr3, 0, bArr2, false);
        return bArr3;
    }

    /* JADX INFO: renamed from: c */
    public final void m21504c(byte[] bArr, int i9, int i10, byte[] bArr2, int i11, byte[] bArr3, boolean z9) throws GeneralSecurityException {
        Cipher cipher = f18446e.get();
        byte[] bArr4 = new byte[this.f18449c];
        System.arraycopy(bArr3, 0, bArr4, 0, this.f18448b);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z9) {
            cipher.init(1, this.f18447a, ivParameterSpec);
        } else {
            cipher.init(2, this.f18447a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i9, i10, bArr2, i11) != i10) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }
}
