package lowered.Z4;

/** InsecureNonceAesGcmJce.java (Z4.b) */
public final class InsecureNonceAesGcmJce {
    /** Lc5/b$b; */
    public static Object c;
    /** Ljava/lang/ThreadLocal; */
    public static Object d;
    /** Ljavax/crypto/SecretKey; */
    public Object a;
    public boolean b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.c5.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        api.Z4.InsecureNonceAesGcmJce.c = o0;
        o0 = api.Z4.InsecureNonceAesGcmJce$a.$allocate();
        ((api.Z4.InsecureNonceAesGcmJce$a) o0).$init();
        api.Z4.InsecureNonceAesGcmJce.d = o0;
        return;
    }

    /** <init>([BZ)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.Z4.InsecureNonceAesGcmJce.c;
                    i0 = ((api.c5.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    api.m5.Validators.a(i0);
                    o0 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    o1 = "AES";
                    ((api.javax.crypto.spec.SecretKeySpec) o0).$init(arg1, o1);
                    ((api.Z4.InsecureNonceAesGcmJce) self).a = o0;
                    ((api.Z4.InsecureNonceAesGcmJce) self).b = arg2;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA2 = "Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([B)Ljava/security/spec/AlgorithmParameterSpec; */
    public static Object c(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i1 = 0;
        o1 = null;
        arg1 = api.Z4.InsecureNonceAesGcmJce.d(arg1, i1, i0);
        return arg1;
    }

    /** d([BII)Ljava/security/spec/AlgorithmParameterSpec; */
    public static Object d(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.m5.SubtleUtil.b();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.m5.SubtleUtil.a();
                    i1 = 19;
                    if (i0 > i1) { block = 3; continue; }
                case 2:
                    o0 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) o0).$init(arg1, arg2, arg3);
                    return o0;
                case 3:
                    o0 = api.javax.crypto.spec.GCMParameterSpec.$allocate();
                    i1 = 128;
                    ((api.javax.crypto.spec.GCMParameterSpec) o0).$init(i1, arg1, arg2, arg3);
                    return o0;
            }
        }
    }

    /** a([B[B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 12;
                    if (i0 != i1) { block = 19; continue; }
                case 1:
                    i0 = ((api.Z4.InsecureNonceAesGcmJce) self).b;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i2 = 28;
                    block = 4; continue;
                case 3:
                    i2 = 16;
                case 4:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    if (i3 < i2) { block = 18; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    o0 = api.java.nio.ByteBuffer.wrap(arg1);
                    o3 = api.java.nio.ByteBuffer.wrap(arg2, i2, i1);
                    i0 = ((api.java.nio.ByteBuffer) o0).$equals(o3);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "iv does not match prepended iv";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.Z4.InsecureNonceAesGcmJce.c(arg1);
                    o0 = api.Z4.InsecureNonceAesGcmJce.d;
                    o3 = ((api.java.lang.ThreadLocal) o0).get();
                    o3 = bridge.Runtime.cast(o3, api.javax.crypto.Cipher.class);
                    i4 = 2;
                    o5 = ((api.Z4.InsecureNonceAesGcmJce) self).a;
                    ((api.javax.crypto.Cipher) o3).init(i4, o5, arg1);
                    if (arg3 == null) { block = 12; continue; }
                case 10:
                    iA1 = java.lang.reflect.Array.getLength(arg3);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.java.lang.ThreadLocal) o0).get();
                    arg1 = bridge.Runtime.cast(arg1, api.javax.crypto.Cipher.class);
                    ((api.javax.crypto.Cipher) arg1).updateAAD(arg3);
                case 12:
                    iA1 = ((api.Z4.InsecureNonceAesGcmJce) self).b;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    i2 = i1;
                case 14:
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    iA1 = iA1 - i1;
                    block = 17; continue;
                case 16:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                case 17:
                    arg3 = ((api.java.lang.ThreadLocal) o0).get();
                    arg3 = bridge.Runtime.cast(arg3, api.javax.crypto.Cipher.class);
                    arg1 = ((api.javax.crypto.Cipher) arg3).doFinal(arg2, i2, iA1);
                    return arg1;
                case 18:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 19:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "iv is wrong size";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B[B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 12;
                    if (i0 != i1) { block = 17; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0x7fffffe3;
                    if (i0 > i2) { block = 16; continue; }
                case 2:
                    i0 = ((api.Z4.InsecureNonceAesGcmJce) self).b;
                    i2 = 16;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i3 = i3 + 28;
                    block = 5; continue;
                case 4:
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i3 = i3 + i2;
                case 5:
                    o3 = new byte[i3];
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    api.java.lang.System.arraycopy(arg1, i4, o3, i4, i1);
                case 7:
                    arg1 = api.Z4.InsecureNonceAesGcmJce.c(arg1);
                    o0 = api.Z4.InsecureNonceAesGcmJce.d;
                    o5 = ((api.java.lang.ThreadLocal) o0).get();
                    o5 = bridge.Runtime.cast(o5, api.javax.crypto.Cipher.class);
                    i6 = 1;
                    o7 = ((api.Z4.InsecureNonceAesGcmJce) self).a;
                    ((api.javax.crypto.Cipher) o5).init(i6, o7, arg1);
                    if (arg3 == null) { block = 10; continue; }
                case 8:
                    iA1 = java.lang.reflect.Array.getLength(arg3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.java.lang.ThreadLocal) o0).get();
                    arg1 = bridge.Runtime.cast(arg1, api.javax.crypto.Cipher.class);
                    ((api.javax.crypto.Cipher) arg1).updateAAD(arg3);
                case 10:
                    iA1 = ((api.Z4.InsecureNonceAesGcmJce) self).b;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    i9 = i1;
                    block = 13; continue;
                case 12:
                    i9 = i4;
                case 13:
                    arg1 = ((api.java.lang.ThreadLocal) o0).get();
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.javax.crypto.Cipher.class);
                    i6 = 0;
                    o6 = null;
                    i7 = java.lang.reflect.Array.getLength(arg2);
                    o5 = arg2;
                    o8 = o3;
                    iA1 = ((api.javax.crypto.Cipher) o4).doFinal(o5, i6, i7, o8, i9);
                    iA3 = java.lang.reflect.Array.getLength(arg2);
                    iA3 = iA3 + i2;
                    if (iA1 != iA3) { block = 15; continue; }
                case 14:
                    return o3;
                case 15:
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    iA1 = iA1 - iA2;
                    arg2 = api.java.security.GeneralSecurityException.$allocate();
                    arg3 = api.java.lang.Integer.valueOf(i2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg1};
                    arg3 = "encryption failed; GCM tag must be %s bytes, but got only %s bytes";
                    arg1 = api.java.lang.String.format(arg3, arg1);
                    ((api.java.security.GeneralSecurityException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 16:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "plaintext too long";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 17:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "iv is wrong size";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
