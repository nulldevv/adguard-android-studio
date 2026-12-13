package p240a5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p212X4.Aead;
import p375m5.EngineFactory;
import p375m5.Random4;
import p375m5.SubtleUtil;
import p375m5.Validators;

/* JADX INFO: renamed from: a5.a, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSiv.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmSiv implements Aead {

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<Cipher> f6963b = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f6964a;

    /* JADX INFO: renamed from: a5.a$a */
    /* JADX INFO: compiled from: AesGcmSiv.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f18502b.m21542a("AES/GCM-SIV/NoPadding");
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    public AesGcmSiv(byte[] bArr) throws InvalidAlgorithmParameterException {
        Validators.m21570a(bArr.length);
        this.f6964a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m8710c(byte[] bArr) {
        return m8711d(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static AlgorithmParameterSpec m8711d(byte[] bArr, int i9, int i10) throws GeneralSecurityException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, i9, i10);
        } catch (ClassNotFoundException unused) {
            if (SubtleUtil.m21568b()) {
                return new IvParameterSpec(bArr, i9, i10);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM21562c = Random4.m21562c(12);
        System.arraycopy(bArrM21562c, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecM8710c = m8710c(bArrM21562c);
        ThreadLocal<Cipher> threadLocal = f6963b;
        threadLocal.get().init(1, this.f6964a, algorithmParameterSpecM8710c);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM8711d = m8711d(bArr, 0, 12);
        ThreadLocal<Cipher> threadLocal = f6963b;
        threadLocal.get().init(2, this.f6964a, algorithmParameterSpecM8711d);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        return threadLocal.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
