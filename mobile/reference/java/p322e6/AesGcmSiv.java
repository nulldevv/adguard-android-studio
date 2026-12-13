package p322e6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p282b6.Aead;
import p454q6.EngineFactory;
import p454q6.Random2;
import p454q6.SubtleUtil;
import p454q6.Validators;

/* JADX INFO: renamed from: e6.a, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSiv.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmSiv implements Aead {

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<Cipher> f31224b = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f31225a;

    /* JADX INFO: renamed from: e6.a$a */
    /* JADX INFO: compiled from: AesGcmSiv.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f39398b.m37547a("AES/GCM-SIV/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public AesGcmSiv(byte[] bArr) throws InvalidAlgorithmParameterException {
        Validators.m37575a(bArr.length);
        this.f31225a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m27626c(byte[] bArr) {
        return m27627d(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static AlgorithmParameterSpec m27627d(byte[] bArr, int i10, int i11) throws GeneralSecurityException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, i10, i11);
        } catch (ClassNotFoundException unused) {
            if (SubtleUtil.m37573b()) {
                return new IvParameterSpec(bArr, i10, i11);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrM37567c = Random2.m37567c(12);
        System.arraycopy(bArrM37567c, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecM27626c = m27626c(bArrM37567c);
        ThreadLocal<Cipher> threadLocal = f31224b;
        threadLocal.get().init(1, this.f31225a, algorithmParameterSpecM27626c);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM27627d = m27627d(bArr, 0, 12);
        ThreadLocal<Cipher> threadLocal = f31224b;
        threadLocal.get().init(2, this.f31225a, algorithmParameterSpecM27627d);
        if (bArr2 != null && bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        return threadLocal.get().doFinal(bArr, 12, bArr.length - 12);
    }
}
