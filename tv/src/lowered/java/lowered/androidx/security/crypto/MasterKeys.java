package lowered.androidx.security.crypto;

/** MasterKeys.java (androidx.security.crypto.MasterKeys) */
public final class MasterKeys {
    /** Landroid/security/keystore/KeyGenParameterSpec; */
    public static Object AES256_GCM_SPEC;
    public static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    public static final int KEY_SIZE = 256;
    public static final String MASTER_KEY_ALIAS = "_androidx_security_master_key_";
    /** Ljava/lang/Object; */
    public static Object sLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "_androidx_security_master_key_";
        o0 = api.androidx.security.crypto.MasterKeys.createAES256GCMKeyGenParameterSpec(o0);
        api.androidx.security.crypto.MasterKeys.AES256_GCM_SPEC = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.security.crypto.MasterKeys.sLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createAES256GCMKeyGenParameterSpec(Ljava/lang/String;)Landroid/security/keystore/KeyGenParameterSpec; */
    public static Object createAES256GCMKeyGenParameterSpec(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = api.android.security.keystore.KeyGenParameterSpec$Builder.$allocate();
        i1 = 3;
        ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).$init(arg1, i1);
        arg1 = "GCM";
        arg1 = new api.java.lang.String[] {(api.java.lang.String) arg1};
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) o0).setBlockModes(arg1);
        o0 = "NoPadding";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) arg1).setEncryptionPaddings(o0);
        i0 = 256;
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) arg1).setKeySize(i0);
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) arg1).build();
        return arg1;
    }

    /** generateKey(Landroid/security/keystore/KeyGenParameterSpec;)V */
    public static void generateKey(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "AES";
                        o1 = "AndroidKeyStore";
                        o0 = api.javax.crypto.KeyGenerator.getInstance(o0, o1);
                        ((api.javax.crypto.KeyGenerator) o0).init(arg1);
                        ((api.javax.crypto.KeyGenerator) o0).generateKey();
                    } catch (caught.api.java.security.ProviderException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = ((api.java.lang.Throwable) arg1).getMessage();
                    ((api.java.security.GeneralSecurityException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getOrCreate(Landroid/security/keystore/KeyGenParameterSpec;)Ljava/lang/String; */
    public static Object getOrCreate(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.security.crypto.MasterKeys.validate(arg1);
                    o0 = api.androidx.security.crypto.MasterKeys.sLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getKeystoreAlias();
                        i1 = api.androidx.security.crypto.MasterKeys.keyExists(o1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.androidx.security.crypto.MasterKeys.generateKey(arg1);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    arg1 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getKeystoreAlias();
                    return arg1;
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** keyExists(Ljava/lang/String;)Z */
    public static int keyExists(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        o0 = "AndroidKeyStore";
        o0 = api.java.security.KeyStore.getInstance(o0);
        i1 = 0;
        o1 = null;
        ((api.java.security.KeyStore) o0).load(o1);
        iA0 = ((api.java.security.KeyStore) o0).containsAlias(arg1);
        return iA0;
    }

    /** validate(Landroid/security/keystore/KeyGenParameterSpec;)V */
    public static void validate(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getKeySize();
                    i1 = 256;
                    if (i0 != i1) { block = 12; continue; }
                case 1:
                    o0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getBlockModes();
                    o1 = "GCM";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i0 = api.java.util.Arrays.$equals$2(o0, o1);
                    if (i0 == 0) { block = 11; continue; }
                case 2:
                    i0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getPurposes();
                    i1 = 3;
                    if (i0 != i1) { block = 10; continue; }
                case 3:
                    o0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getEncryptionPaddings();
                    o1 = "NoPadding";
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    i0 = api.java.util.Arrays.$equals$2(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    i0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).isUserAuthenticationRequired();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    iA0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getUserAuthenticationValidityDurationSeconds();
                    i0 = 1;
                    if (iA0 < i0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    return;
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid padding mode, want NoPadding got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getEncryptionPaddings();
                    arg1 = api.java.util.Arrays.$toString$2(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 10:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getPurposes();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 11:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid block mode, want GCM got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getBlockModes();
                    arg1 = api.java.util.Arrays.$toString$2(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid key size, want 256 bits got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA0 = ((api.android.security.keystore.KeyGenParameterSpec) arg1).getKeySize();
                    ((api.java.lang.StringBuilder) o1).append(iA0);
                    arg1 = " bits";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
