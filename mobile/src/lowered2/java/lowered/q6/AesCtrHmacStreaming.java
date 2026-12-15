package lowered.q6;

/** AesCtrHmacStreaming.java (q6.a) */
public final class AesCtrHmacStreaming {
    /** Lg6/b$b; */
    public static Object i;
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public String g;
    /** [B */
    public byte[] h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_NOT_FIPS;
        api.q6.AesCtrHmacStreaming.i = o0;
        return;
    }

    /** <init>([BLjava/lang/String;ILjava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.q6.NonceBasedStreamingAead) self).$init();
                    o0 = api.q6.AesCtrHmacStreaming.i;
                    i0 = ((api.g6.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = arg3;
                    o3 = arg4;
                    i4 = arg5;
                    i5 = arg6;
                    i6 = arg7;
                    api.q6.AesCtrHmacStreaming.C(i1, i2, o3, i4, i5, i6);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, i0);
                    ((api.q6.AesCtrHmacStreaming) self).h = arg1;
                    ((api.q6.AesCtrHmacStreaming) self).g = arg2;
                    ((api.q6.AesCtrHmacStreaming) self).a = arg3;
                    ((api.q6.AesCtrHmacStreaming) self).b = arg4;
                    ((api.q6.AesCtrHmacStreaming) self).c = arg5;
                    ((api.q6.AesCtrHmacStreaming) self).d = arg6;
                    ((api.q6.AesCtrHmacStreaming) self).f = arg7;
                    arg6 = arg6 - arg5;
                    ((api.q6.AesCtrHmacStreaming) self).e = arg6;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "Can not use AES-CTR-HMAC streaming in FIPS-mode.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** C(IILjava/lang/String;III)V */
    public static void C(int arg1, int arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA0 = null, oA1 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 16;
                    if (arg1 < i0) { block = 15; continue; }
                case 1:
                    if (arg1 < arg2) { block = 15; continue; }
                case 2:
                    api.q6.Validators.a(arg2);
                    arg1 = 10;
                    if (arg4 < arg1) { block = 14; continue; }
                case 3:
                    oA0 = "HmacSha1";
                    arg1 = ((api.java.lang.String) arg3).$equals(oA0);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = 20;
                    if (arg4 > arg1) { block = 10; continue; }
                case 5:
                    oA0 = "HmacSha256";
                    arg1 = ((api.java.lang.String) arg3).$equals(oA0);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = 32;
                    if (arg4 > arg1) { block = 10; continue; }
                case 7:
                    oA0 = "HmacSha512";
                    arg1 = ((api.java.lang.String) arg3).$equals(oA0);
                    if (arg1 == 0) { block = 11; continue; }
                case 8:
                    arg1 = 64;
                    if (arg4 > arg1) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    oA0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA1 = "tag size too big";
                    ((api.java.security.InvalidAlgorithmParameterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 11:
                    arg5 = arg5 - arg6;
                    arg5 = arg5 - arg4;
                    arg5 = arg5 - arg2;
                    arg5 = arg5 + -8;
                    if (arg5 <= 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    oA0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA1 = "ciphertextSegmentSize too small";
                    ((api.java.security.InvalidAlgorithmParameterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 14:
                    oA0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    arg3 = "tag size too small ";
                    ((api.java.lang.StringBuilder) oA1).append(arg3);
                    ((api.java.lang.StringBuilder) oA1).append(arg4);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    ((api.java.security.InvalidAlgorithmParameterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
                case 15:
                    oA0 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    oA3 = "ikm too short, must be >= ";
                    ((api.java.lang.StringBuilder) arg3).append(oA3);
                    arg2 = api.java.lang.Math.max(i0, arg2);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.security.InvalidAlgorithmParameterException) oA0).$init(oA1);
                    throw (Throwable) oA0;
            }
        }
    }

    /** i()Ljavax/crypto/Cipher; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.q6.AesCtrHmacStreaming.s();
        return o0;
    }

    /** j(Lq6/a;)Ljavax/crypto/Mac; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).w();
        return arg1;
    }

    /** k(Lq6/a;)[B */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).B();
        return arg1;
    }

    /** l(Lq6/a;)[B */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).A();
        return arg1;
    }

    /** m(Lq6/a;[B[B)[B */
    public static Object m(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).u(arg2, arg3);
        return arg1;
    }

    /** n(Lq6/a;[B)Ljavax/crypto/spec/SecretKeySpec; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).v(arg2);
        return arg1;
    }

    /** o(Lq6/a;[B)Ljavax/crypto/spec/SecretKeySpec; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).t(arg2);
        return arg1;
    }

    /** p(Lq6/a;[BJZ)[B */
    public static Object p(Object arg1, Object arg2, long arg3, int arg4) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) arg1).z(arg2, arg3, arg4);
        return arg1;
    }

    /** q(Lq6/a;)I */
    public static int q(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.q6.AesCtrHmacStreaming) arg1).c;
        return iA0;
    }

    /** r(Lq6/a;)I */
    public static int r(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.q6.AesCtrHmacStreaming) arg1).a;
        return iA0;
    }

    /** s()Ljavax/crypto/Cipher; */
    public static Object s() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q6.EngineFactory.b;
        o1 = "AES/CTR/NoPadding";
        o0 = ((api.q6.EngineFactory) o0).a(o1);
        o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
        return o0;
    }

    /** A()[B */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 7;
        o0 = api.q6.Random.c(i0);
        return o0;
    }

    /** B()[B */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.q6.AesCtrHmacStreaming) self).a;
        o0 = api.q6.Random.c(i0);
        return o0;
    }

    /** a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q6.NonceBasedStreamingAead) self).$parent$a(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/io/InputStream;[B)Ljava/io/InputStream; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.q6.NonceBasedStreamingAead) self).$parent$b(arg1, arg2);
        return arg1;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.q6.AesCtrHmacStreaming) self).e();
        i1 = ((api.q6.AesCtrHmacStreaming) self).f;
        i0 = i0 + i1;
        return i0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.q6.AesCtrHmacStreaming) self).d;
        return i0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.q6.AesCtrHmacStreaming) self).a;
        i0 = i0 + 8;
        return i0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.q6.AesCtrHmacStreaming) self).e;
        return i0;
    }

    /** g()Lq6/u; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q6.AesCtrHmacStreaming) self).x();
        return o0;
    }

    /** h([B)Lq6/v; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.q6.AesCtrHmacStreaming) self).y(arg1);
        return arg1;
    }

    /** t([B)Ljavax/crypto/spec/SecretKeySpec; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.javax.crypto.spec.SecretKeySpec.$allocate();
        i1 = ((api.q6.AesCtrHmacStreaming) self).a;
        i2 = 32;
        o3 = ((api.q6.AesCtrHmacStreaming) self).b;
        ((api.javax.crypto.spec.SecretKeySpec) o0).$init(arg1, i1, i2, o3);
        return o0;
    }

    /** u([B[B)[B */
    public static Object u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.q6.AesCtrHmacStreaming) self).a;
        i0 = i0 + 32;
        o1 = ((api.q6.AesCtrHmacStreaming) self).g;
        o2 = ((api.q6.AesCtrHmacStreaming) self).h;
        arg1 = api.q6.Hkdf.a(o1, o2, arg1, arg2, i0);
        return arg1;
    }

    /** v([B)Ljavax/crypto/spec/SecretKeySpec; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i3 = 0;
        o0 = api.javax.crypto.spec.SecretKeySpec.$allocate();
        i1 = ((api.q6.AesCtrHmacStreaming) self).a;
        o2 = "AES";
        i3 = 0;
        o3 = null;
        ((api.javax.crypto.spec.SecretKeySpec) o0).$init(arg1, i3, i1, o2);
        return o0;
    }

    /** w()Ljavax/crypto/Mac; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q6.EngineFactory.c;
        o1 = ((api.q6.AesCtrHmacStreaming) self).b;
        o0 = ((api.q6.EngineFactory) o0).a(o1);
        o0 = bridge.Runtime.cast(o0, api.javax.crypto.Mac.class);
        return o0;
    }

    /** x()Lq6/a$a; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.q6.AesCtrHmacStreaming$a.$allocate();
        ((api.q6.AesCtrHmacStreaming$a) o0).$init(self);
        return o0;
    }

    /** y([B)Lq6/a$b; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.q6.AesCtrHmacStreaming$b.$allocate();
        ((api.q6.AesCtrHmacStreaming$b) o0).$init(self, arg1);
        return o0;
    }

    /** z([BJZ)[B */
    public static Object z(Object self, Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = 16;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        o1 = api.java.nio.ByteOrder.BIG_ENDIAN;
        ((api.java.nio.ByteBuffer) o0).order(o1);
        ((api.java.nio.ByteBuffer) o0).put$2(arg1);
        api.q6.SubtleUtil.c(o0, arg2);
        iA1 = (byte) arg3;
        ((api.java.nio.ByteBuffer) o0).put(iA1);
        iA1 = 0;
        arg1 = null;
        ((api.java.nio.ByteBuffer) o0).putInt(iA1);
        arg1 = ((api.java.nio.ByteBuffer) o0).array();
        return arg1;
    }
}
