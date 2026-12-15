package lowered.m5;

/** AesGcmHkdfStreaming.java (m5.d) */
public final class AesGcmHkdfStreaming {
    public int a;
    public int b;
    public int c;
    public int d;
    public String e;
    /** [B */
    public byte[] f;

    /** <init>([BLjava/lang/String;III)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m5.NonceBasedStreamingAead) self).$init();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 16;
                    if (i0 < i1) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 < arg3) { block = 5; continue; }
                case 2:
                    api.m5.Validators.a(arg3);
                    i0 = ((api.m5.AesGcmHkdfStreaming) self).e();
                    i0 = i0 + arg5;
                    i0 = i0 + i1;
                    if (arg4 <= i0) { block = 4; continue; }
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$5(arg1, i0);
                    ((api.m5.AesGcmHkdfStreaming) self).f = arg1;
                    ((api.m5.AesGcmHkdfStreaming) self).e = arg2;
                    ((api.m5.AesGcmHkdfStreaming) self).a = arg3;
                    ((api.m5.AesGcmHkdfStreaming) self).b = arg4;
                    ((api.m5.AesGcmHkdfStreaming) self).d = arg5;
                    arg4 = arg4 - i1;
                    ((api.m5.AesGcmHkdfStreaming) self).c = arg4;
                    return;
                case 4:
                    arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    arg2 = "ciphertextSegmentSize too small";
                    ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA4 = "ikm too short, must be >= ";
                    ((api.java.lang.StringBuilder) arg2).append(oA4);
                    arg3 = api.java.lang.Math.max(i1, arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i()Ljavax/crypto/Cipher; */
    public static Object i() throws Throwable {
        Object o0 = null;
        o0 = api.m5.AesGcmHkdfStreaming.o();
        return o0;
    }

    /** j(Lm5/d;)[B */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.m5.AesGcmHkdfStreaming) arg1).u();
        return arg1;
    }

    /** k()[B */
    public static Object k() throws Throwable {
        Object o0 = null;
        o0 = api.m5.AesGcmHkdfStreaming.t();
        return o0;
    }

    /** l(Lm5/d;[B[B)Ljavax/crypto/spec/SecretKeySpec; */
    public static Object l(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.m5.AesGcmHkdfStreaming) arg1).p(arg2, arg3);
        return arg1;
    }

    /** m([BJZ)Ljavax/crypto/spec/GCMParameterSpec; */
    public static Object m(Object arg1, long arg2, int arg3) throws Throwable {
        arg1 = api.m5.AesGcmHkdfStreaming.s(arg1, arg2, arg3);
        return arg1;
    }

    /** n(Lm5/d;)I */
    public static int n(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.m5.AesGcmHkdfStreaming) arg1).a;
        return iA0;
    }

    /** o()Ljavax/crypto/Cipher; */
    public static Object o() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.m5.EngineFactory.b;
        o1 = "AES/GCM/NoPadding";
        o0 = ((api.m5.EngineFactory) o0).a(o1);
        o0 = bridge.Runtime.cast(o0, api.javax.crypto.Cipher.class);
        return o0;
    }

    /** s([BJZ)Ljavax/crypto/spec/GCMParameterSpec; */
    public static Object s(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        i0 = 12;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        o1 = api.java.nio.ByteOrder.BIG_ENDIAN;
        ((api.java.nio.ByteBuffer) o0).order(o1);
        ((api.java.nio.ByteBuffer) o0).put(arg1);
        api.m5.SubtleUtil.c(o0, arg2);
        iA0 = (byte) arg3;
        ((api.java.nio.ByteBuffer) o0).put(iA0);
        arg1 = api.javax.crypto.spec.GCMParameterSpec.$allocate();
        iA1 = 128;
        oA2 = ((api.java.nio.ByteBuffer) o0).array();
        ((api.javax.crypto.spec.GCMParameterSpec) arg1).$init(iA1, oA2);
        return arg1;
    }

    /** t()[B */
    public static Object t() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 7;
        o0 = api.m5.Random.c(i0);
        return o0;
    }

    /** u()[B */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.m5.AesGcmHkdfStreaming) self).a;
        o0 = api.m5.Random.c(i0);
        return o0;
    }

    /** a(Ljava/io/OutputStream;[B)Ljava/io/OutputStream; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.m5.NonceBasedStreamingAead) self).$parent$a(arg1, arg2);
        return arg1;
    }

    /** b(Ljava/io/InputStream;[B)Ljava/io/InputStream; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.m5.NonceBasedStreamingAead) self).$parent$b(arg1, arg2);
        return arg1;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.m5.AesGcmHkdfStreaming) self).e();
        i1 = ((api.m5.AesGcmHkdfStreaming) self).d;
        i0 = i0 + i1;
        return i0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m5.AesGcmHkdfStreaming) self).b;
        return i0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m5.AesGcmHkdfStreaming) self).a;
        i0 = i0 + 8;
        return i0;
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.m5.AesGcmHkdfStreaming) self).c;
        return i0;
    }

    /** g()Lm5/u; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m5.AesGcmHkdfStreaming) self).q();
        return o0;
    }

    /** h([B)Lm5/v; */
    public static Object h(Object self, Object arg1) throws Throwable {
        arg1 = ((api.m5.AesGcmHkdfStreaming) self).r(arg1);
        return arg1;
    }

    /** p([B[B)Ljavax/crypto/spec/SecretKeySpec; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.m5.AesGcmHkdfStreaming) self).e;
        o1 = ((api.m5.AesGcmHkdfStreaming) self).f;
        i2 = ((api.m5.AesGcmHkdfStreaming) self).a;
        arg1 = api.m5.Hkdf.a(o0, o1, arg1, arg2, i2);
        arg2 = api.javax.crypto.spec.SecretKeySpec.$allocate();
        o0 = "AES";
        ((api.javax.crypto.spec.SecretKeySpec) arg2).$init(arg1, o0);
        return arg2;
    }

    /** q()Lm5/d$a; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.m5.AesGcmHkdfStreaming$a.$allocate();
        ((api.m5.AesGcmHkdfStreaming$a) o0).$init(self);
        return o0;
    }

    /** r([B)Lm5/d$b; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m5.AesGcmHkdfStreaming$b.$allocate();
        ((api.m5.AesGcmHkdfStreaming$b) o0).$init(self, arg1);
        return o0;
    }
}
