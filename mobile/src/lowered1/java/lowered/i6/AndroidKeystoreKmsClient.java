package lowered.i6;

/** AndroidKeystoreKmsClient.java (i6.c) */
public final class AndroidKeystoreKmsClient {
    /** Ljava/lang/Object; */
    public static Object c;
    public static final String d = "c";
    public String a;
    /** Ljava/security/KeyStore; */
    public Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.i6.AndroidKeystoreKmsClient.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.i6.AndroidKeystoreKmsClient$a.$allocate();
        ((api.i6.AndroidKeystoreKmsClient$a) o0).$init();
        ((api.i6.AndroidKeystoreKmsClient) self).$init(o0);
        return;
    }

    /** <init>(Li6/c$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = ((api.i6.AndroidKeystoreKmsClient$a) arg1).a;
        ((api.i6.AndroidKeystoreKmsClient) self).a = o0;
        arg1 = ((api.i6.AndroidKeystoreKmsClient$a) arg1).b;
        ((api.i6.AndroidKeystoreKmsClient) self).b = arg1;
        return;
    }

    /** c()Z */
    public static int c() throws Throwable {
        int i0 = 0;
        i0 = api.i6.AndroidKeystoreKmsClient.g();
        return i0;
    }

    /** d(Ljava/lang/String;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.i6.AndroidKeystoreKmsClient.$allocate();
                    ((api.i6.AndroidKeystoreKmsClient) o0).$init();
                    o1 = api.i6.AndroidKeystoreKmsClient.c;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        i0 = ((api.i6.AndroidKeystoreKmsClient) o0).f(arg1);
                        if (i0 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        api.i6.AndroidKeystoreKmsClient.e(arg1);
                        bridge.Runtime.unlock(o1);
                        iA0 = 1;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o1);
                        iA0 = 0;
                        arg1 = null;
                        return iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Ljava/lang/String;)V */
    public static void e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA0 = 0;
        o0 = "android-keystore://";
        arg1 = api.q6.Validators.b(o0, arg1);
        o0 = "AES";
        o1 = "AndroidKeyStore";
        o0 = api.javax.crypto.KeyGenerator.getInstance(o0, o1);
        o1 = api.android.security.keystore.KeyGenParameterSpec$Builder.$allocate();
        i2 = 3;
        ((api.android.security.keystore.KeyGenParameterSpec$Builder) o1).$init(arg1, i2);
        iA0 = 256;
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) o1).setKeySize(iA0);
        o1 = "GCM";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) arg1).setBlockModes(o1);
        o1 = "NoPadding";
        o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) arg1).setEncryptionPaddings(o1);
        arg1 = ((api.android.security.keystore.KeyGenParameterSpec$Builder) arg1).build();
        ((api.javax.crypto.KeyGenerator) o0).init(arg1);
        ((api.javax.crypto.KeyGenerator) o0).generateKey();
        return;
    }

    /** g()Z */
    public static int g() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** h()V */
    public static void h() throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.random());
                    l2 = 4630826316843712512L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    i0 = (int) Double.longBitsToDouble(l0);
                    l0 = (long) i0;
                case 1:
                    try {
                        api.java.lang.Thread.sleep(l0);
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** i(Lb6/a;)Lb6/a; */
    public static Object i(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 10;
                    o0 = api.q6.Random.c(i0);
                    i1 = 0;
                    o1 = null;
                    o1 = new byte[i1];
                    o2 = ((api.b6.Aead) arg1).a(o0, o1);
                    o1 = ((api.b6.Aead) arg1).b(o2, o1);
                    i0 = api.java.util.Arrays.$equals$4(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.security.KeyStoreException.$allocate();
                    o0 = "cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result";
                    ((api.java.security.KeyStoreException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.i6.AndroidKeystoreKmsClient) self).a;
                        i1 = 1;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.java.lang.String) o0).$equals(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 5:
                    arg1 = caughtError;
                    block = 12; continue;
                case 6:
                    try {
                        o0 = ((api.i6.AndroidKeystoreKmsClient) self).a;
                        if (o0 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o0 = api.java.util.Locale.US;
                        arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                        o0 = "android-keystore://";
                        iA1 = ((api.java.lang.String) arg1).startsWith(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Lb6/a; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.i6.AndroidKeystoreKmsClient) self).a;
                        if (o0 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.java.lang.String) o0).$equals(arg1);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = api.java.security.GeneralSecurityException.$allocate();
                        o1 = "this client is bound to %s, cannot load keys bound to %s";
                        o2 = ((api.i6.AndroidKeystoreKmsClient) self).a;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) arg1};
                        arg1 = api.java.lang.String.format(o1, arg1);
                        ((api.java.security.GeneralSecurityException) o0).$init(arg1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = api.i6.AndroidKeystoreAesGcm.$allocate();
                        o1 = "android-keystore://";
                        arg1 = api.q6.Validators.b(o1, arg1);
                        o1 = ((api.i6.AndroidKeystoreKmsClient) self).b;
                        ((api.i6.AndroidKeystoreAesGcm) o0).$init(arg1, o1);
                        arg1 = api.i6.AndroidKeystoreKmsClient.i(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return arg1;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = "android-keystore://";
                        arg1 = api.q6.Validators.b(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.i6.AndroidKeystoreKmsClient) self).b;
                        iA1 = ((api.java.security.KeyStore) o0).containsAlias(arg1);
                    } catch (caught.api.java.lang.NullPointerException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 4:
                    arg1 = caughtError;
                    block = 11; continue;
                case 5:
                    try {
                        o0 = api.i6.AndroidKeystoreKmsClient.d;
                        o1 = "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.";
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        api.i6.AndroidKeystoreKmsClient.h();
                        o0 = "AndroidKeyStore";
                        o0 = api.java.security.KeyStore.getInstance(o0);
                        ((api.i6.AndroidKeystoreKmsClient) self).b = o0;
                        i1 = 0;
                        o1 = null;
                        ((api.java.security.KeyStore) o0).load(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.i6.AndroidKeystoreKmsClient) self).b;
                        iA1 = ((api.java.security.KeyStore) o0).containsAlias(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 9:
                    arg1 = caughtError;
                case 10:
                    try {
                        o0 = api.java.security.GeneralSecurityException.$allocate();
                        ((api.java.security.GeneralSecurityException) o0).$init$2(arg1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
