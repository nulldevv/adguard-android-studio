package lowered.e6;

/** AesGcmSiv.java (e6.a) */
public final class AesGcmSiv {
    /** Ljava/lang/ThreadLocal; */
    public static Object b;
    /** Ljavax/crypto/SecretKey; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.e6.AesGcmSiv$a.$allocate();
        ((api.e6.AesGcmSiv$a) o0).$init();
        api.e6.AesGcmSiv.b = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = java.lang.reflect.Array.getLength(arg1);
        api.q6.Validators.a(i0);
        o0 = api.javax.crypto.spec.SecretKeySpec.$allocate();
        o1 = "AES";
        ((api.javax.crypto.spec.SecretKeySpec) o0).$init(arg1, o1);
        ((api.e6.AesGcmSiv) self).a = o0;
        return;
    }

    /** c([B)Ljava/security/spec/AlgorithmParameterSpec; */
    public static Object c(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.e6.AesGcmSiv.d(arg1, i1, i0);
        return arg1;
    }

    /** d([BII)Ljava/security/spec/AlgorithmParameterSpec; */
    public static Object d(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "javax.crypto.spec.GCMParameterSpec";
                        api.java.lang.Class.forName(o0);
                        o0 = api.javax.crypto.spec.GCMParameterSpec.$allocate();
                        i1 = 128;
                        ((api.javax.crypto.spec.GCMParameterSpec) o0).$init(i1, arg1, arg2, arg3);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = api.q6.SubtleUtil.b();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) o0).$init(arg1, arg2, arg3);
                    return o0;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA1 = "cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0x7fffffe3;
                    if (i0 > i1) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + 28;
                    o0 = new byte[i0];
                    i1 = 12;
                    o2 = api.q6.Random.c(i1);
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(o2, i3, o0, i3, i1);
                    o1 = api.e6.AesGcmSiv.c(o2);
                    o2 = api.e6.AesGcmSiv.b;
                    o3 = ((api.java.lang.ThreadLocal) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.javax.crypto.Cipher.class);
                    i4 = 1;
                    o5 = ((api.e6.AesGcmSiv) self).a;
                    ((api.javax.crypto.Cipher) o3).init(i4, o5, o1);
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.ThreadLocal) o2).get();
                    o1 = bridge.Runtime.cast(o1, api.javax.crypto.Cipher.class);
                    ((api.javax.crypto.Cipher) o1).updateAAD(arg2);
                case 4:
                    arg2 = ((api.java.lang.ThreadLocal) o2).get();
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.javax.crypto.Cipher.class);
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i6 = 12;
                    i3 = 0;
                    o3 = null;
                    o2 = arg1;
                    o5 = o0;
                    iA2 = ((api.javax.crypto.Cipher) o1).doFinal(o2, i3, i4, o5, i6);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 16;
                    i1 = i1 + i2;
                    if (iA2 != i1) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    iA2 = iA2 - iA1;
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = api.java.lang.Integer.valueOf(i2);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg2};
                    o0 = "encryption failed; GCM tag must be %s bytes, but got only %s bytes";
                    arg2 = api.java.lang.String.format(o0, arg2);
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "plaintext too long";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 28;
                    if (i0 < i1) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = 12;
                    o0 = api.e6.AesGcmSiv.d(arg1, i0, i1);
                    o2 = api.e6.AesGcmSiv.b;
                    o3 = ((api.java.lang.ThreadLocal) o2).get();
                    o3 = bridge.Runtime.cast(o3, api.javax.crypto.Cipher.class);
                    i4 = 2;
                    o5 = ((api.e6.AesGcmSiv) self).a;
                    ((api.javax.crypto.Cipher) o3).init(i4, o5, o0);
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.ThreadLocal) o2).get();
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
                    ((api.javax.crypto.Cipher) o0).updateAAD(arg2);
                case 4:
                    arg2 = ((api.java.lang.ThreadLocal) o2).get();
                    arg2 = bridge.Runtime.cast(arg2, api.javax.crypto.Cipher.class);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - i1;
                    arg1 = ((api.javax.crypto.Cipher) arg2).doFinal(arg1, i1, i0);
                    return arg1;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
