package lowered.androidx.security.crypto;

/** androidx.security.crypto.MasterKey */
public final class MasterKey {
    public static final int DEFAULT_AES_GCM_MASTER_KEY_SIZE = 256;
    public static final int DEFAULT_AUTHENTICATION_VALIDITY_DURATION_SECONDS = 300;
    public static final String DEFAULT_MASTER_KEY_ALIAS = "_androidx_security_master_key_";
    public static final String KEYSTORE_PATH_URI = "android-keystore://";
    public String mKeyAlias;
    /** Landroid/security/keystore/KeyGenParameterSpec; */
    public Object mKeyGenParameterSpec;

    /** <init>(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.security.crypto.MasterKey) self).mKeyAlias = arg1;
        arg2 = bridge.Runtime.cast(arg2, api.android.security.keystore.KeyGenParameterSpec.class);
        ((api.androidx.security.crypto.MasterKey) self).mKeyGenParameterSpec = arg2;
        return;
    }

    /** getDefaultAuthenticationValidityDurationSeconds()I */
    public static int getDefaultAuthenticationValidityDurationSeconds() throws Throwable {
        int i0 = 0;
        i0 = 300;
        return i0;
    }

    /** getKeyAlias()Ljava/lang/String; */
    public static Object getKeyAlias(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.security.crypto.MasterKey) self).mKeyAlias;
        return o0;
    }

    /** getUserAuthenticationValidityDurationSeconds()I */
    public static int getUserAuthenticationValidityDurationSeconds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.MasterKey) self).mKeyGenParameterSpec;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = api.androidx.security.crypto.MasterKey$Api23Impl.getUserAuthenticationValidityDurationSeconds(o0);
                case 3:
                    return i0;
            }
        }
    }

    /** isKeyStoreBacked()Z */
    public static int isKeyStoreBacked(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "AndroidKeyStore";
                        o0 = api.java.security.KeyStore.getInstance(o0);
                        i1 = 0;
                        o1 = null;
                        ((api.java.security.KeyStore) o0).load(o1);
                        o1 = ((api.androidx.security.crypto.MasterKey) self).mKeyAlias;
                        i0 = ((api.java.security.KeyStore) o0).containsAlias(o1);
                    } catch (caught.api.java.security.KeyStoreException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.security.cert.CertificateException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.security.NoSuchAlgorithmException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return i0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isStrongBoxBacked()Z */
    public static int isStrongBoxBacked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.MasterKey) self).mKeyGenParameterSpec;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = api.androidx.security.crypto.MasterKey$Api28Impl.isStrongBoxBacked(o0);
                    return i0;
            }
        }
    }

    /** isUserAuthenticationRequired()Z */
    public static int isUserAuthenticationRequired(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.security.crypto.MasterKey) self).mKeyGenParameterSpec;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.security.crypto.MasterKey$Api23Impl.isUserAuthenticationRequired(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "MasterKey{keyAlias=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.security.crypto.MasterKey) self).mKeyAlias;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", isKeyStoreBacked=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.security.crypto.MasterKey) self).isKeyStoreBacked();
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = "}";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
