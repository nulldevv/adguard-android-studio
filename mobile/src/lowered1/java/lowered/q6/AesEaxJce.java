package lowered.q6;

/** AesEaxJce.java (q6.c) */
public final class AesEaxJce {
    /** Lg6/b$b; */
    public static Object e;
    /** Ljava/lang/ThreadLocal; */
    public static Object f;
    /** Ljava/lang/ThreadLocal; */
    public static Object g;
    /** [B */
    public byte[] a;
    /** [B */
    public byte[] b;
    /** Ljavax/crypto/spec/SecretKeySpec; */
    public Object c;
    public int d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_NOT_FIPS;
        api.q6.AesEaxJce.e = o0;
        o0 = api.q6.AesEaxJce$a.$allocate();
        ((api.q6.AesEaxJce$a) o0).$init();
        api.q6.AesEaxJce.f = o0;
        o0 = api.q6.AesEaxJce$b.$allocate();
        ((api.q6.AesEaxJce$b) o0).$init();
        api.q6.AesEaxJce.g = o0;
        return;
    }

    /** <init>([BI)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.q6.AesEaxJce.e;
                    i0 = ((api.g6.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = 12;
                    i1 = 16;
                    if (arg2 == i0) { block = 5; continue; }
                case 2:
                    if (arg2 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "IV size should be either 12 or 16 bytes";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.q6.AesEaxJce) self).d = arg2;
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    api.q6.Validators.a(arg2);
                    oA2 = api.javax.crypto.spec.SecretKeySpec.$allocate();
                    o0 = "AES";
                    ((api.javax.crypto.spec.SecretKeySpec) oA2).$init(arg1, o0);
                    ((api.q6.AesEaxJce) self).c = oA2;
                    arg1 = api.q6.AesEaxJce.f;
                    arg1 = ((api.java.lang.ThreadLocal) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.javax.crypto.Cipher.class);
                    i0 = 1;
                    ((api.javax.crypto.Cipher) arg1).init(i0, oA2);
                    oA2 = new byte[i1];
                    arg1 = ((api.javax.crypto.Cipher) arg1).doFinal(oA2);
                    arg1 = api.q6.AesEaxJce.c(arg1);
                    ((api.q6.AesEaxJce) self).a = arg1;
                    arg1 = api.q6.AesEaxJce.c(arg1);
                    ((api.q6.AesEaxJce) self).b = arg1;
                    return;
                case 6:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    oA2 = "Can not use AES-EAX in FIPS-mode.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([B)[B */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    o0 = new byte[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 15;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    i3 = i3 << 1;
                    i4 = i2 + 1;
                    i5 = ((byte[]) arg1)[i4];
                    i5 = i5 & 255;
                    i5 = i5 >>> 7;
                    i3 = i3 ^ i5;
                    i3 = i3 & 255;
                    i3 = (byte) i3;
                    ((byte[]) o0)[i2] = (byte) i3;
                    i2 = i4;
                    block = 1; continue;
                case 3:
                    i2 = ((byte[]) arg1)[i3];
                    i2 = i2 << 1;
                    iA0 = ((byte[]) arg1)[i1];
                    iA0 = iA0 >> 7;
                    iA0 = iA0 & 135;
                    iA0 = iA0 ^ i2;
                    iA0 = (byte) iA0;
                    ((byte[]) o0)[i3] = (byte) iA0;
                    return o0;
            }
        }
    }

    /** f([B[B)[B */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    i4 = ((byte[]) arg2)[i2];
                    i3 = i3 ^ i4;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i10 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    i0 = java.lang.reflect.Array.getLength(o7);
                    i1 = ((api.q6.AesEaxJce) o6).d;
                    i2 = 0x7fffffef;
                    i2 = i2 - i1;
                    if (i0 > i2) { block = 8; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o7);
                    i0 = i0 + i1;
                    i8 = 16;
                    i0 = i0 + i8;
                    o9 = new byte[i0];
                    o3 = api.q6.Random.c(i1);
                    i0 = ((api.q6.AesEaxJce) o6).d;
                    i10 = 0;
                    o10 = null;
                    api.java.lang.System.arraycopy(o3, i10, o9, i10, i0);
                    o0 = api.q6.AesEaxJce.f;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o11 = o0;
                    o11 = bridge.Runtime.cast(o11, api.javax.crypto.Cipher.class);
                    o0 = ((api.q6.AesEaxJce) o6).c;
                    i12 = 1;
                    ((api.javax.crypto.Cipher) o11).init(i12, o0);
                    i5 = java.lang.reflect.Array.getLength(o3);
                    i2 = 0;
                    o2 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    o1 = o11;
                    o13 = ((api.q6.AesEaxJce) o0).d(o1, i2, o3, i4, i5);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    o0 = new byte[i10];
                    o3 = o0;
                    block = 4; continue;
                case 3:
                    o3 = arg2;
                case 4:
                    i4 = 0;
                    o4 = null;
                    i5 = java.lang.reflect.Array.getLength(o3);
                    i2 = 1;
                    o0 = self;
                    o1 = o11;
                    o14 = ((api.q6.AesEaxJce) o0).d(o1, i2, o3, i4, i5);
                    o0 = api.q6.AesEaxJce.g;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
                    o1 = ((api.q6.AesEaxJce) o6).c;
                    o2 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) o2).$init(o13);
                    ((api.javax.crypto.Cipher) o0).init(i12, o1, o2);
                    i3 = java.lang.reflect.Array.getLength(o7);
                    i5 = ((api.q6.AesEaxJce) o6).d;
                    i2 = 0;
                    o2 = null;
                    o1 = arg1;
                    o4 = o9;
                    ((api.javax.crypto.Cipher) o0).doFinal(o1, i2, i3, o4, i5);
                    i4 = ((api.q6.AesEaxJce) o6).d;
                    i5 = java.lang.reflect.Array.getLength(o7);
                    i2 = 2;
                    o0 = self;
                    o1 = o11;
                    o3 = o9;
                    o0 = ((api.q6.AesEaxJce) o0).d(o1, i2, o3, i4, i5);
                    i1 = java.lang.reflect.Array.getLength(o7);
                    i2 = ((api.q6.AesEaxJce) o6).d;
                    i1 = i1 + i2;
                case 5:
                    if (i10 >= i8) { block = 7; continue; }
                case 6:
                    i2 = i1 + i10;
                    i3 = ((byte[]) o14)[i10];
                    i4 = ((byte[]) o13)[i10];
                    i3 = i3 ^ i4;
                    i4 = ((byte[]) o0)[i10];
                    i3 = i3 ^ i4;
                    i3 = (byte) i3;
                    ((byte[]) o9)[i2] = (byte) i3;
                    i10 = i10 + 1;
                    block = 5; continue;
                case 7:
                    return o9;
                case 8:
                    o0 = api.java.security.GeneralSecurityException.$allocate();
                    o1 = "plaintext too long";
                    ((api.java.security.GeneralSecurityException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.q6.AesEaxJce) self).d;
                    i0 = i0 - i1;
                    i1 = 16;
                    i0 = i0 - i1;
                    if (i0 < 0) { block = 9; continue; }
                case 1:
                    o2 = api.q6.AesEaxJce.f;
                    o2 = ((api.java.lang.ThreadLocal) o2).get();
                    o9 = o2;
                    o9 = bridge.Runtime.cast(o9, api.javax.crypto.Cipher.class);
                    o2 = ((api.q6.AesEaxJce) self).c;
                    i10 = 1;
                    ((api.javax.crypto.Cipher) o9).init(i10, o2);
                    i7 = 0;
                    o7 = null;
                    i8 = ((api.q6.AesEaxJce) self).d;
                    i5 = 0;
                    o5 = null;
                    o3 = self;
                    o4 = o9;
                    o6 = arg1;
                    o11 = ((api.q6.AesEaxJce) o3).d(o4, i5, o6, i7, i8);
                    i12 = 0;
                    o12 = null;
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = new byte[i12];
                case 3:
                    o6 = arg2;
                    i7 = 0;
                    o7 = null;
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i5 = 1;
                    o3 = self;
                    o4 = o9;
                    arg2 = ((api.q6.AesEaxJce) o3).d(o4, i5, o6, i7, i8);
                    i4 = 2;
                    i6 = ((api.q6.AesEaxJce) self).d;
                    o2 = self;
                    o3 = o9;
                    o5 = arg1;
                    i7 = i0;
                    o2 = ((api.q6.AesEaxJce) o2).d(o3, i4, o5, i6, i7);
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i3 - i1;
                    i4 = i12;
                case 4:
                    if (i12 >= i1) { block = 6; continue; }
                case 5:
                    i5 = i3 + i12;
                    i5 = ((byte[]) arg1)[i5];
                    i6 = ((byte[]) arg2)[i12];
                    i5 = i5 ^ i6;
                    i6 = ((byte[]) o11)[i12];
                    i5 = i5 ^ i6;
                    i6 = ((byte[]) o2)[i12];
                    i5 = i5 ^ i6;
                    i4 = i4 | i5;
                    i4 = (byte) i4;
                    i12 = i12 + 1;
                    block = 4; continue;
                case 6:
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    arg2 = api.q6.AesEaxJce.g;
                    arg2 = ((api.java.lang.ThreadLocal) arg2).get();
                    arg2 = bridge.Runtime.cast(arg2, api.javax.crypto.Cipher.class);
                    o1 = ((api.q6.AesEaxJce) self).c;
                    o2 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                    ((api.javax.crypto.spec.IvParameterSpec) o2).$init(o11);
                    ((api.javax.crypto.Cipher) arg2).init(i10, o1, o2);
                    i1 = ((api.q6.AesEaxJce) self).d;
                    arg1 = ((api.javax.crypto.Cipher) arg2).doFinal(arg1, i1, i0);
                    return arg1;
                case 8:
                    arg1 = api.javax.crypto.AEADBadTagException.$allocate();
                    arg2 = "tag mismatch";
                    ((api.javax.crypto.AEADBadTagException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Ljavax/crypto/Cipher;I[BII)[B */
    public static Object d(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    o1 = new byte[i0];
                    i2 = 15;
                    arg2 = (byte) arg2;
                    ((byte[]) o1)[i2] = (byte) arg2;
                    if (arg5 != 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.q6.AesEaxJce) self).a;
                    oA2 = api.q6.AesEaxJce.f(o1, oA2);
                    arg1 = ((api.javax.crypto.Cipher) arg1).doFinal(oA2);
                    return arg1;
                case 2:
                    oA2 = ((api.javax.crypto.Cipher) arg1).doFinal(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    i3 = arg5 - i2;
                    if (i3 <= i0) { block = 8; continue; }
                case 4:
                    i3 = i1;
                case 5:
                    if (i3 >= i0) { block = 7; continue; }
                case 6:
                    i4 = ((byte[]) oA2)[i3];
                    i5 = arg4 + i2;
                    i5 = i5 + i3;
                    i5 = ((byte[]) arg3)[i5];
                    i4 = i4 ^ i5;
                    i4 = (byte) i4;
                    ((byte[]) oA2)[i3] = (byte) i4;
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    oA2 = ((api.javax.crypto.Cipher) arg1).doFinal(oA2);
                    i2 = i2 + 16;
                    block = 3; continue;
                case 8:
                    i2 = i2 + arg4;
                    arg4 = arg4 + arg5;
                    arg3 = api.java.util.Arrays.copyOfRange(arg3, i2, arg4);
                    arg3 = ((api.q6.AesEaxJce) self).e(arg3);
                    oA2 = api.q6.AesEaxJce.f(oA2, arg3);
                    arg1 = ((api.javax.crypto.Cipher) arg1).doFinal(oA2);
                    return arg1;
            }
        }
    }

    /** e([B)[B */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.q6.AesEaxJce) self).a;
                    arg1 = api.q6.AesEaxJce.f(arg1, o0);
                    return arg1;
                case 2:
                    o0 = ((api.q6.AesEaxJce) self).b;
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    i2 = ((byte[]) o0)[i1];
                    i3 = ((byte[]) arg1)[i1];
                    i2 = i2 ^ i3;
                    i2 = (byte) i2;
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    iA1 = ((byte[]) o0)[iA1];
                    iA1 = iA1 ^ 128;
                    iA1 = (byte) iA1;
                    ((byte[]) o0)[i1] = (byte) iA1;
                    return o0;
            }
        }
    }
}
