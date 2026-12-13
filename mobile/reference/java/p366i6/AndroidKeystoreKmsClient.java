package p366i6;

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
import p282b6.Aead;
import p282b6.KmsClient;
import p454q6.Random2;
import p454q6.Validators;

/* JADX INFO: renamed from: i6.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidKeystoreKmsClient implements KmsClient {

    /* JADX INFO: renamed from: c */
    public static final Object f33737c = new Object();

    /* JADX INFO: renamed from: d */
    public static final String f33738d = "c";

    /* JADX INFO: renamed from: a */
    public final String f33739a;

    /* JADX INFO: renamed from: b */
    @GuardedBy("this")
    public KeyStore f33740b;

    /* JADX INFO: renamed from: i6.c$a */
    /* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f33741a = null;

        /* JADX INFO: renamed from: b */
        public KeyStore f33742b;

        @RequiresApi(23)
        public a() {
            this.f33742b = null;
            if (!AndroidKeystoreKmsClient.m29835g()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f33742b = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    @RequiresApi(23)
    public AndroidKeystoreKmsClient() {
        this(new a());
    }

    @RequiresApi(23)
    /* JADX INFO: renamed from: d */
    public static boolean m29833d(String str) {
        AndroidKeystoreKmsClient androidKeystoreKmsClient = new AndroidKeystoreKmsClient();
        synchronized (f33737c) {
            try {
                if (androidKeystoreKmsClient.m29838f(str)) {
                    return false;
                }
                m29834e(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @RequiresApi(23)
    /* JADX INFO: renamed from: e */
    public static void m29834e(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String strM37576b = Validators.m37576b("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strM37576b, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    @ChecksSdkIntAtLeast(api = 23)
    /* JADX INFO: renamed from: g */
    public static boolean m29835g() {
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static void m29836h() {
        try {
            Thread.sleep((int) (Math.random() * 40.0d));
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static Aead m29837i(Aead aead) throws KeyStoreException {
        byte[] bArrM37567c = Random2.m37567c(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrM37567c, aead.mo15558b(aead.mo15557a(bArrM37567c, bArr), bArr))) {
            return aead;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    @Override // p282b6.KmsClient
    @RequiresApi(23)
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo15625a(String str) {
        String str2 = this.f33739a;
        if (str2 == null || !str2.equals(str)) {
            return this.f33739a == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // p282b6.KmsClient
    /* JADX INFO: renamed from: b */
    public synchronized Aead mo15626b(String str) {
        try {
            String str2 = this.f33739a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f33739a, str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return m29837i(new AndroidKeystoreAesGcm(Validators.m37576b("android-keystore://", str), this.f33740b));
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m29838f(String str) {
        String strM37576b;
        strM37576b = Validators.m37576b("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            SentryLogcatAdapter.m31127f(f33738d, "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                m29836h();
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f33740b = keyStore;
                keyStore.load(null);
                return this.f33740b.containsAlias(strM37576b);
            } catch (IOException e10) {
                throw new GeneralSecurityException(e10);
            }
        }
        return this.f33740b.containsAlias(strM37576b);
    }

    public AndroidKeystoreKmsClient(a aVar) {
        this.f33739a = aVar.f33741a;
        this.f33740b = aVar.f33742b;
    }
}
