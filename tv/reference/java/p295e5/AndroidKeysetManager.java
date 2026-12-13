package p295e5;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.Nullable;
import io.sentry.android.core.SentryLogcatAdapter;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import javax.annotation.concurrent.GuardedBy;
import p212X4.Aead;
import p212X4.BinaryKeysetReader;
import p212X4.CleartextKeysetHandle;
import p212X4.KeyTemplate;
import p212X4.KeysetHandle;
import p212X4.KeysetManager;
import p212X4.KeysetWriter;
import p375m5.Hex;

/* JADX INFO: renamed from: e5.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidKeysetManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidKeysetManager {

    /* JADX INFO: renamed from: d */
    public static final Object f12891d = new Object();

    /* JADX INFO: renamed from: e */
    public static final String f12892e = "a";

    /* JADX INFO: renamed from: a */
    public final KeysetWriter f12893a;

    /* JADX INFO: renamed from: b */
    public final Aead f12894b;

    /* JADX INFO: renamed from: c */
    @GuardedBy("this")
    public KeysetManager f12895c;

    /* JADX INFO: renamed from: e5.a$b */
    /* JADX INFO: compiled from: AndroidKeysetManager.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Context f12896a = null;

        /* JADX INFO: renamed from: b */
        public String f12897b = null;

        /* JADX INFO: renamed from: c */
        public String f12898c = null;

        /* JADX INFO: renamed from: d */
        public String f12899d = null;

        /* JADX INFO: renamed from: e */
        public Aead f12900e = null;

        /* JADX INFO: renamed from: f */
        public boolean f12901f = true;

        /* JADX INFO: renamed from: g */
        public KeyTemplate f12902g = null;

        /* JADX INFO: renamed from: h */
        @GuardedBy("this")
        public KeysetManager f12903h;

        @Nullable
        /* JADX INFO: renamed from: h */
        public static byte[] m14514h(Context context, String str, String str2) throws CharConversionException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return Hex.m21552a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }

        /* JADX INFO: renamed from: f */
        public synchronized AndroidKeysetManager m14515f() {
            AndroidKeysetManager androidKeysetManager;
            try {
                if (this.f12897b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                synchronized (AndroidKeysetManager.f12891d) {
                    try {
                        byte[] bArrM14514h = m14514h(this.f12896a, this.f12897b, this.f12898c);
                        if (bArrM14514h == null) {
                            if (this.f12899d != null) {
                                this.f12900e = m14519k();
                            }
                            this.f12903h = m14516g();
                        } else if (this.f12899d == null || !AndroidKeysetManager.m14507e()) {
                            this.f12903h = m14517i(bArrM14514h);
                        } else {
                            this.f12903h = m14518j(bArrM14514h);
                        }
                        androidKeysetManager = new AndroidKeysetManager(this);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return androidKeysetManager;
        }

        /* JADX INFO: renamed from: g */
        public final KeysetManager m14516g() throws GeneralSecurityException {
            if (this.f12902g == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            KeysetManager keysetManagerM7607a = KeysetManager.m7605i().m7607a(this.f12902g);
            KeysetManager keysetManagerM7614h = keysetManagerM7607a.m7614h(keysetManagerM7607a.m7610d().m7598i().m19396a0(0).m19409a0());
            SharedPrefKeysetWriter sharedPrefKeysetWriter = new SharedPrefKeysetWriter(this.f12896a, this.f12897b, this.f12898c);
            if (this.f12900e != null) {
                keysetManagerM7614h.m7610d().m7602r(sharedPrefKeysetWriter, this.f12900e);
            } else {
                CleartextKeysetHandle.m7554b(keysetManagerM7614h.m7610d(), sharedPrefKeysetWriter);
            }
            return keysetManagerM7614h;
        }

        /* JADX INFO: renamed from: i */
        public final KeysetManager m14517i(byte[] bArr) {
            return KeysetManager.m7606j(CleartextKeysetHandle.m7553a(BinaryKeysetReader.m7551b(bArr)));
        }

        /* JADX INFO: renamed from: j */
        public final KeysetManager m14518j(byte[] bArr) {
            try {
                this.f12900e = new AndroidKeystoreKmsClient().mo7618b(this.f12899d);
                try {
                    return KeysetManager.m7606j(KeysetHandle.m7593n(BinaryKeysetReader.m7551b(bArr), this.f12900e));
                } catch (IOException | GeneralSecurityException e9) {
                    try {
                        return m14517i(bArr);
                    } catch (IOException unused) {
                        throw e9;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e10) {
                try {
                    KeysetManager keysetManagerM14517i = m14517i(bArr);
                    SentryLogcatAdapter.m16949g(AndroidKeysetManager.f12892e, "cannot use Android Keystore, it'll be disabled", e10);
                    return keysetManagerM14517i;
                } catch (IOException unused2) {
                    throw e10;
                }
            }
        }

        @Nullable
        /* JADX INFO: renamed from: k */
        public final Aead m14519k() throws KeyStoreException {
            if (!AndroidKeysetManager.m14507e()) {
                SentryLogcatAdapter.m16948f(AndroidKeysetManager.f12892e, "Android Keystore requires at least Android M");
                return null;
            }
            AndroidKeystoreKmsClient androidKeystoreKmsClient = new AndroidKeystoreKmsClient();
            try {
                boolean zM14527d = AndroidKeystoreKmsClient.m14527d(this.f12899d);
                try {
                    return androidKeystoreKmsClient.mo7618b(this.f12899d);
                } catch (GeneralSecurityException | ProviderException e9) {
                    if (!zM14527d) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f12899d), e9);
                    }
                    SentryLogcatAdapter.m16949g(AndroidKeysetManager.f12892e, "cannot use Android Keystore, it'll be disabled", e9);
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException e10) {
                SentryLogcatAdapter.m16949g(AndroidKeysetManager.f12892e, "cannot use Android Keystore, it'll be disabled", e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: l */
        public b m14520l(KeyTemplate keyTemplate) {
            this.f12902g = keyTemplate;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m14521m(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f12901f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f12899d = str;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m14522n(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f12896a = context;
            this.f12897b = str;
            this.f12898c = str2;
            return this;
        }
    }

    @ChecksSdkIntAtLeast(api = 23)
    /* JADX INFO: renamed from: e */
    public static boolean m14507e() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public synchronized KeysetHandle m14508d() {
        return this.f12895c.m7610d();
    }

    public AndroidKeysetManager(b bVar) {
        this.f12893a = new SharedPrefKeysetWriter(bVar.f12896a, bVar.f12897b, bVar.f12898c);
        this.f12894b = bVar.f12900e;
        this.f12895c = bVar.f12903h;
    }
}
