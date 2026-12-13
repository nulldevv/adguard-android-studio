package p295e5;

import io.sentry.android.core.SentryLogcatAdapter;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import p212X4.Aead;

/* JADX INFO: renamed from: e5.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidKeystoreAesGcm.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidKeystoreAesGcm implements Aead {

    /* JADX INFO: renamed from: b */
    public static final String f12904b = "b";

    /* JADX INFO: renamed from: a */
    public final SecretKey f12905a;

    public AndroidKeystoreAesGcm(String str, KeyStore keyStore) throws InvalidKeyException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f12905a = secretKey;
        if (secretKey != null) {
            return;
        }
        throw new InvalidKeyException("Keystore cannot load the key with ID: " + str);
    }

    /* JADX INFO: renamed from: e */
    public static void m14523e() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) {
        try {
            return m14525d(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e9) {
            SentryLogcatAdapter.m16949g(f12904b, "encountered a potentially transient KeyStore error, will wait and retry", e9);
            m14523e();
            return m14525d(bArr, bArr2);
        }
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        try {
            return m14524c(bArr, bArr2);
        } catch (ProviderException e9) {
            e = e9;
            SentryLogcatAdapter.m16949g(f12904b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            m14523e();
            return m14524c(bArr, bArr2);
        } catch (AEADBadTagException e10) {
            throw e10;
        } catch (GeneralSecurityException e11) {
            e = e11;
            SentryLogcatAdapter.m16949g(f12904b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            m14523e();
            return m14524c(bArr, bArr2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m14524c(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f12905a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m14525d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f12905a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }
}
