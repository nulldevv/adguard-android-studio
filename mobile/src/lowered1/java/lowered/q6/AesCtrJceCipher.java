package lowered.q6;

/** AesCtrJceCipher.java (q6.b) */
public final class AesCtrJceCipher {
    /** Lg6/b$b; */
    public static Object d;
    /** Ljava/lang/ThreadLocal; */
    public static Object e;
    /** Ljavax/crypto/spec/SecretKeySpec; */
    public Object a;
    public int b;
    public int c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_REQUIRES_BORINGCRYPTO;
        api.q6.AesCtrJceCipher.d = o0;
        o0 = api.q6.AesCtrJceCipher$a.$allocate();
        ((api.q6.AesCtrJceCipher$a) o0).$init();
        api.q6.AesCtrJceCipher.e = o0;
        return;
    }

    /** <init>([BI)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.q6.AesCtrJceCipher.d;
                    i0 = ((api.g6.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    api.q6.Validators.a(i0);
                    o0 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    o1 = "AES";
                    ((api.javax.crypto.spec.SecretKeySpec) o0).$init(arg1, o1);
                    ((api.q6.AesCtrJceCipher) self).a = o0;
                    arg1 = api.q6.AesCtrJceCipher.e;
                    arg1 = ((api.java.lang.ThreadLocal) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.javax.crypto.Cipher.class);
                    iA1 = ((api.javax.crypto.Cipher) arg1).getBlockSize();
                    ((api.q6.AesCtrJceCipher) self).c = iA1;
                    i0 = 12;
                    if (arg2 < i0) { block = 4; continue; }
                case 2:
                    if (arg2 > iA1) { block = 4; continue; }
                case 3:
                    ((api.q6.AesCtrJceCipher) self).b = arg2;
                    return;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA2 = "invalid IV size";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA2 = "Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a([B)[B */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.q6.AesCtrJceCipher) self).b;
                    i2 = 0x7fffffff;
                    i3 = i2 - i1;
                    if (i0 > i3) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + i1;
                    o0 = new byte[i0];
                    o8 = api.q6.Random.c(i1);
                    i1 = ((api.q6.AesCtrJceCipher) self).b;
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o8, i2, o0, i2, i1);
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    i7 = ((api.q6.AesCtrJceCipher) self).b;
                    i9 = 1;
                    i4 = 0;
                    o4 = null;
                    o2 = self;
                    o3 = arg1;
                    o6 = o0;
                    ((api.q6.AesCtrJceCipher) o2).c(o3, i4, i5, o6, i7, o8, i9);
                    return o0;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "plaintext length can not exceed ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.q6.AesCtrJceCipher) self).b;
                    i2 = i2 - i1;
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B)[B */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.q6.AesCtrJceCipher) self).b;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o8 = new byte[i1];
                    i0 = 0;
                    o0 = null;
                    api.java.lang.System.arraycopy(arg1, i0, o8, i0, i1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i4 = ((api.q6.AesCtrJceCipher) self).b;
                    i0 = i0 - i4;
                    o0 = new byte[i0];
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i5 = i1 - i4;
                    i7 = 0;
                    o7 = null;
                    i9 = 0;
                    o9 = null;
                    o2 = self;
                    o3 = arg1;
                    o6 = o0;
                    ((api.q6.AesCtrJceCipher) o2).c(o3, i4, i5, o6, i7, o8, i9);
                    return o0;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([BII[BI[BZ)V */
    public static void c(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.q6.AesCtrJceCipher.e;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.javax.crypto.Cipher.class);
                    i0 = ((api.q6.AesCtrJceCipher) self).c;
                    o0 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.q6.AesCtrJceCipher) self).b;
                    api.java.lang.System.arraycopy(arg6, i2, o0, i2, i3);
                    arg6 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) arg6).$init(o0);
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg7 = 1;
                    o0 = ((api.q6.AesCtrJceCipher) self).a;
                    ((api.javax.crypto.Cipher) o1).init(arg7, o0, arg6);
                    block = 3; continue;
                case 2:
                    arg7 = 2;
                    o0 = ((api.q6.AesCtrJceCipher) self).a;
                    ((api.javax.crypto.Cipher) o1).init(arg7, o0, arg6);
                case 3:
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    o5 = arg4;
                    i6 = arg5;
                    iA1 = ((api.javax.crypto.Cipher) o1).doFinal(o2, i3, i4, o5, i6);
                    if (iA1 != arg3) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA2 = "stored output\'s length does not match input\'s length";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
