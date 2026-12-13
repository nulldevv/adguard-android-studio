package p366i6;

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
import p282b6.Aead;

/* JADX INFO: renamed from: i6.b, reason: use source file name */
/* JADX INFO: compiled from: AndroidKeystoreAesGcm.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidKeystoreAesGcm implements Aead {

    /* JADX INFO: renamed from: b */
    public static final String f33735b = "b";

    /* JADX INFO: renamed from: a */
    public final SecretKey f33736a;

    public AndroidKeystoreAesGcm(String str, KeyStore keyStore) throws InvalidKeyException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f33736a = secretKey;
        if (secretKey != null) {
            return;
        }
        throw new InvalidKeyException("Keystore cannot load the key with ID: " + str);
    }

    /* JADX INFO: renamed from: e */
    public static void m29829e() {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) {
        try {
            return m29831d(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e10) {
            SentryLogcatAdapter.m31128g(f33735b, "encountered a potentially transient KeyStore error, will wait and retry", e10);
            m29829e();
            return m29831d(bArr, bArr2);
        }
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        try {
            return m29830c(bArr, bArr2);
        } catch (ProviderException e10) {
            e = e10;
            SentryLogcatAdapter.m31128g(f33735b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            m29829e();
            return m29830c(bArr, bArr2);
        } catch (AEADBadTagException e11) {
            throw e11;
        } catch (GeneralSecurityException e12) {
            e = e12;
            SentryLogcatAdapter.m31128g(f33735b, "encountered a potentially transient KeyStore error, will wait and retry", e);
            m29829e();
            return m29830c(bArr, bArr2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m29830c(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f33736a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m29831d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f33736a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }
}
