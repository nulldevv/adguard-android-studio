package p366i6;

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
import p282b6.Aead;
import p282b6.BinaryKeysetReader;
import p282b6.CleartextKeysetHandle;
import p282b6.KeyTemplate;
import p282b6.KeysetHandle;
import p282b6.KeysetManager;
import p282b6.KeysetWriter;
import p454q6.Hex;

/* JADX INFO: renamed from: i6.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidKeysetManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidKeysetManager {

    /* JADX INFO: renamed from: d */
    public static final Object f33722d = new Object();

    /* JADX INFO: renamed from: e */
    public static final String f33723e = "a";

    /* JADX INFO: renamed from: a */
    public final KeysetWriter f33724a;

    /* JADX INFO: renamed from: b */
    public final Aead f33725b;

    /* JADX INFO: renamed from: c */
    @GuardedBy("this")
    public KeysetManager f33726c;

    /* JADX INFO: renamed from: i6.a$b */
    /* JADX INFO: compiled from: AndroidKeysetManager.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Context f33727a = null;

        /* JADX INFO: renamed from: b */
        public String f33728b = null;

        /* JADX INFO: renamed from: c */
        public String f33729c = null;

        /* JADX INFO: renamed from: d */
        public String f33730d = null;

        /* JADX INFO: renamed from: e */
        public Aead f33731e = null;

        /* JADX INFO: renamed from: f */
        public boolean f33732f = true;

        /* JADX INFO: renamed from: g */
        public KeyTemplate f33733g = null;

        /* JADX INFO: renamed from: h */
        @GuardedBy("this")
        public KeysetManager f33734h;

        @Nullable
        /* JADX INFO: renamed from: h */
        public static byte[] m29820h(Context context, String str, String str2) throws CharConversionException {
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            try {
                String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
                if (string == null) {
                    return null;
                }
                return Hex.m37557a(string);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }

        /* JADX INFO: renamed from: f */
        public synchronized AndroidKeysetManager m29821f() {
            AndroidKeysetManager androidKeysetManager;
            try {
                if (this.f33728b == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                synchronized (AndroidKeysetManager.f33722d) {
                    try {
                        byte[] bArrM29820h = m29820h(this.f33727a, this.f33728b, this.f33729c);
                        if (bArrM29820h == null) {
                            if (this.f33730d != null) {
                                this.f33731e = m29825k();
                            }
                            this.f33734h = m29822g();
                        } else if (this.f33730d == null || !AndroidKeysetManager.m29813e()) {
                            this.f33734h = m29823i(bArrM29820h);
                        } else {
                            this.f33734h = m29824j(bArrM29820h);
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
        public final KeysetManager m29822g() throws GeneralSecurityException {
            if (this.f33733g == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            KeysetManager keysetManagerM15615a = KeysetManager.m15613i().m15615a(this.f33733g);
            KeysetManager keysetManagerM15622h = keysetManagerM15615a.m15622h(keysetManagerM15615a.m15618d().m15606i().m36430a0(0).m36443a0());
            SharedPrefKeysetWriter sharedPrefKeysetWriter = new SharedPrefKeysetWriter(this.f33727a, this.f33728b, this.f33729c);
            if (this.f33731e != null) {
                keysetManagerM15622h.m15618d().m15610r(sharedPrefKeysetWriter, this.f33731e);
            } else {
                CleartextKeysetHandle.m15562b(keysetManagerM15622h.m15618d(), sharedPrefKeysetWriter);
            }
            return keysetManagerM15622h;
        }

        /* JADX INFO: renamed from: i */
        public final KeysetManager m29823i(byte[] bArr) {
            return KeysetManager.m15614j(CleartextKeysetHandle.m15561a(BinaryKeysetReader.m15559b(bArr)));
        }

        /* JADX INFO: renamed from: j */
        public final KeysetManager m29824j(byte[] bArr) {
            try {
                this.f33731e = new AndroidKeystoreKmsClient().mo15626b(this.f33730d);
                try {
                    return KeysetManager.m15614j(KeysetHandle.m15601n(BinaryKeysetReader.m15559b(bArr), this.f33731e));
                } catch (IOException | GeneralSecurityException e10) {
                    try {
                        return m29823i(bArr);
                    } catch (IOException unused) {
                        throw e10;
                    }
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                try {
                    KeysetManager keysetManagerM29823i = m29823i(bArr);
                    SentryLogcatAdapter.m31128g(AndroidKeysetManager.f33723e, "cannot use Android Keystore, it'll be disabled", e11);
                    return keysetManagerM29823i;
                } catch (IOException unused2) {
                    throw e11;
                }
            }
        }

        @Nullable
        /* JADX INFO: renamed from: k */
        public final Aead m29825k() throws KeyStoreException {
            if (!AndroidKeysetManager.m29813e()) {
                SentryLogcatAdapter.m31127f(AndroidKeysetManager.f33723e, "Android Keystore requires at least Android M");
                return null;
            }
            AndroidKeystoreKmsClient androidKeystoreKmsClient = new AndroidKeystoreKmsClient();
            try {
                boolean zM29833d = AndroidKeystoreKmsClient.m29833d(this.f33730d);
                try {
                    return androidKeystoreKmsClient.mo15626b(this.f33730d);
                } catch (GeneralSecurityException | ProviderException e10) {
                    if (!zM29833d) {
                        throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f33730d), e10);
                    }
                    SentryLogcatAdapter.m31128g(AndroidKeysetManager.f33723e, "cannot use Android Keystore, it'll be disabled", e10);
                    return null;
                }
            } catch (GeneralSecurityException | ProviderException e11) {
                SentryLogcatAdapter.m31128g(AndroidKeysetManager.f33723e, "cannot use Android Keystore, it'll be disabled", e11);
                return null;
            }
        }

        /* JADX INFO: renamed from: l */
        public b m29826l(KeyTemplate keyTemplate) {
            this.f33733g = keyTemplate;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m29827m(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f33732f) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f33730d = str;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m29828n(Context context, String str, String str2) {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f33727a = context;
            this.f33728b = str;
            this.f33729c = str2;
            return this;
        }
    }

    @ChecksSdkIntAtLeast(api = 23)
    /* JADX INFO: renamed from: e */
    public static boolean m29813e() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public synchronized KeysetHandle m29814d() {
        return this.f33726c.m15618d();
    }

    public AndroidKeysetManager(b bVar) {
        this.f33724a = new SharedPrefKeysetWriter(bVar.f33727a, bVar.f33728b, bVar.f33729c);
        this.f33725b = bVar.f33731e;
        this.f33726c = bVar.f33734h;
    }
}
