package lowered.e5;

/** AndroidKeystoreAesGcm.java (e5.b) */
public final class AndroidKeystoreAesGcm {
    public static final String b = "b";
    /** Ljavax/crypto/SecretKey; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/security/KeyStore;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.java.security.KeyStore) arg2).getKey(arg1, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.javax.crypto.SecretKey.class);
                    ((api.e5.AndroidKeystoreAesGcm) self).a = arg2;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.java.security.InvalidKeyException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Keystore cannot load the key with ID: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.security.InvalidKeyException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** e()V */
    public static void e() throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.random());
                    l2 = 4636737291354636288L;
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

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.e5.AndroidKeystoreAesGcm) self).d(arg1, arg2);
                    } catch (caught.api.java.security.ProviderException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    o0 = caughtError;
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                case 4:
                    o1 = api.e5.AndroidKeystoreAesGcm.b;
                    o2 = "encountered a potentially transient KeyStore error, will wait and retry";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o2, o0);
                    api.e5.AndroidKeystoreAesGcm.e();
                    arg1 = ((api.e5.AndroidKeystoreAesGcm) self).d(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 28;
                    if (i0 < i1) { block = 7; continue; }
                case 1:
                    try {
                        arg1 = ((api.e5.AndroidKeystoreAesGcm) self).c(arg1, arg2);
                    } catch (caught.api.javax.crypto.AEADBadTagException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.security.ProviderException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                case 5:
                    o1 = api.e5.AndroidKeystoreAesGcm.b;
                    o2 = "encountered a potentially transient KeyStore error, will wait and retry";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o2, o0);
                    api.e5.AndroidKeystoreAesGcm.e();
                    arg1 = ((api.e5.AndroidKeystoreAesGcm) self).c(arg1, arg2);
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([B[B)[B */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = api.javax.crypto.spec.GCMParameterSpec.$allocate();
        i1 = 128;
        i2 = 0;
        o2 = null;
        i3 = 12;
        ((api.javax.crypto.spec.GCMParameterSpec) o0).$init(i1, arg1, i2, i3);
        o1 = "AES/GCM/NoPadding";
        o1 = api.javax.crypto.Cipher.getInstance(o1);
        i2 = 2;
        o4 = ((api.e5.AndroidKeystoreAesGcm) self).a;
        ((api.javax.crypto.Cipher) o1).init(i2, o4, o0);
        ((api.javax.crypto.Cipher) o1).updateAAD(arg2);
        iA2 = java.lang.reflect.Array.getLength(arg1);
        iA2 = iA2 - i3;
        arg1 = ((api.javax.crypto.Cipher) o1).doFinal(arg1, i3, iA2);
        return arg1;
    }

    /** d([B[B)[B */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0x7fffffe3;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + 28;
                    o0 = new byte[i0];
                    o1 = "AES/GCM/NoPadding";
                    o7 = api.javax.crypto.Cipher.getInstance(o1);
                    i1 = 1;
                    o2 = ((api.e5.AndroidKeystoreAesGcm) self).a;
                    ((api.javax.crypto.Cipher) o7).init(i1, o2);
                    ((api.javax.crypto.Cipher) o7).updateAAD(arg2);
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i6 = 12;
                    i3 = 0;
                    o3 = null;
                    o1 = o7;
                    o2 = arg1;
                    o5 = o0;
                    ((api.javax.crypto.Cipher) o1).doFinal(o2, i3, i4, o5, i6);
                    arg1 = ((api.javax.crypto.Cipher) o7).getIV();
                    iA2 = 12;
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(arg1, i1, o0, i1, iA2);
                    return o0;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "plaintext too long";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
