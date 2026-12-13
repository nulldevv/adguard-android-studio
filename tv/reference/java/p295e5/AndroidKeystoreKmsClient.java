package p295e5;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.RequiresApi;
import io.sentry.android.core.SentryLogcatAdapter;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Arrays;
import java.util.Locale;
import javax.annotation.concurrent.GuardedBy;
import javax.crypto.KeyGenerator;
import p212X4.Aead;
import p212X4.KmsClient;
import p375m5.Random4;
import p375m5.Validators;

/* JADX INFO: renamed from: e5.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidKeystoreKmsClient implements KmsClient {

    /* JADX INFO: renamed from: c */
    public static final Object f12906c = new Object();

    /* JADX INFO: renamed from: d */
    public static final String f12907d = "c";

    /* JADX INFO: renamed from: a */
    public final String f12908a;

    /* JADX INFO: renamed from: b */
    @GuardedBy("this")
    public KeyStore f12909b;

    /* JADX INFO: renamed from: e5.c$a */
    /* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f12910a = null;

        /* JADX INFO: renamed from: b */
        public KeyStore f12911b;

        @RequiresApi(23)
        public a() {
            this.f12911b = null;
            if (!AndroidKeystoreKmsClient.m14529g()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f12911b = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    @RequiresApi(23)
    public AndroidKeystoreKmsClient() {
        this(new a());
    }

    @RequiresApi(23)
    /* JADX INFO: renamed from: d */
    public static boolean m14527d(String str) {
        AndroidKeystoreKmsClient androidKeystoreKmsClient = new AndroidKeystoreKmsClient();
        synchronized (f12906c) {
            try {
                if (androidKeystoreKmsClient.m14532f(str)) {
                    return false;
                }
                m14528e(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @RequiresApi(23)
    /* JADX INFO: renamed from: e */
    public static void m14528e(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String strM21571b = Validators.m21571b("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strM21571b, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    @ChecksSdkIntAtLeast(api = 23)
    /* JADX INFO: renamed from: g */
    public static boolean m14529g() {
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static void m14530h() {
        try {
            Thread.sleep((int) (Math.random() * 40.0d));
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static Aead m14531i(Aead aead) throws KeyStoreException {
        byte[] bArrM21562c = Random4.m21562c(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrM21562c, aead.mo7550b(aead.mo7549a(bArrM21562c, bArr), bArr))) {
            return aead;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // p212X4.KmsClient
    @RequiresApi(23)
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo7617a(String str) {
        String str2 = this.f12908a;
        if (str2 == null || !str2.equals(str)) {
            return this.f12908a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // p212X4.KmsClient
    /* JADX INFO: renamed from: b */
    public synchronized Aead mo7618b(String str) {
        try {
            String str2 = this.f12908a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f12908a, str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return m14531i(new AndroidKeystoreAesGcm(Validators.m21571b("android-keystore://", str), this.f12909b));
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m14532f(String str) {
        String strM21571b;
        strM21571b = Validators.m21571b("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            SentryLogcatAdapter.m16948f(f12907d, "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                m14530h();
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f12909b = keyStore;
                keyStore.load(null);
                return this.f12909b.containsAlias(strM21571b);
            } catch (IOException e9) {
                throw new GeneralSecurityException(e9);
            }
        }
        return this.f12909b.containsAlias(strM21571b);
    }

    public AndroidKeystoreKmsClient(a aVar) {
        this.f12908a = aVar.f12910a;
        this.f12909b = aVar.f12911b;
    }
}
