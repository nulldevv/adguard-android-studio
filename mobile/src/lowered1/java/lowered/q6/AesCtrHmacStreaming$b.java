package lowered.q6;

/** AesCtrHmacStreaming.java (q6.a$b) */
public final class AesCtrHmacStreaming$b {
    /** Ljavax/crypto/spec/SecretKeySpec; */
    public Object a;
    /** Ljavax/crypto/spec/SecretKeySpec; */
    public Object b;
    /** Ljavax/crypto/Cipher; */
    public Object c;
    /** Ljavax/crypto/Mac; */
    public Object d;
    /** [B */
    public byte[] e;
    /** Ljava/nio/ByteBuffer; */
    public Object f;
    public long g;
    /** Lq6/a; */
    public Object h;

    /** <init>(Lq6/a;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L;
        ((api.q6.AesCtrHmacStreaming$b) self).h = arg1;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.q6.AesCtrHmacStreaming$b) self).g = l0;
        o2 = api.q6.AesCtrHmacStreaming.i();
        ((api.q6.AesCtrHmacStreaming$b) self).c = o2;
        o2 = api.q6.AesCtrHmacStreaming.j(arg1);
        ((api.q6.AesCtrHmacStreaming$b) self).d = o2;
        ((api.q6.AesCtrHmacStreaming$b) self).g = l0;
        o0 = api.q6.AesCtrHmacStreaming.k(arg1);
        o1 = api.q6.AesCtrHmacStreaming.l(arg1);
        ((api.q6.AesCtrHmacStreaming$b) self).e = o1;
        i2 = ((api.q6.AesCtrHmacStreaming) arg1).e();
        o2 = api.java.nio.ByteBuffer.allocate(i2);
        ((api.q6.AesCtrHmacStreaming$b) self).f = o2;
        i3 = ((api.q6.AesCtrHmacStreaming) arg1).e();
        i3 = (byte) i3;
        ((api.java.nio.ByteBuffer) o2).put(i3);
        o2 = ((api.q6.AesCtrHmacStreaming$b) self).f;
        ((api.java.nio.ByteBuffer) o2).put$2(o0);
        o2 = ((api.q6.AesCtrHmacStreaming$b) self).f;
        ((api.java.nio.ByteBuffer) o2).put$2(o1);
        o1 = ((api.q6.AesCtrHmacStreaming$b) self).f;
        ((api.java.nio.ByteBuffer) o1).flip();
        arg2 = api.q6.AesCtrHmacStreaming.m(arg1, o0, arg2);
        o0 = api.q6.AesCtrHmacStreaming.n(arg1, arg2);
        ((api.q6.AesCtrHmacStreaming$b) self).a = o0;
        arg1 = api.q6.AesCtrHmacStreaming.o(arg1, arg2);
        ((api.q6.AesCtrHmacStreaming$b) self).b = arg1;
        return;
    }

    /** a(Ljava/nio/ByteBuffer;ZLjava/nio/ByteBuffer;)V */
    public static void a(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.java.nio.Buffer) arg3).position();
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).h;
                        o2 = ((api.q6.AesCtrHmacStreaming$b) self).e;
                        l3 = ((api.q6.AesCtrHmacStreaming$b) self).g;
                        oA2 = api.q6.AesCtrHmacStreaming.p(o1, o2, l3, arg2);
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).c;
                        o2 = ((api.q6.AesCtrHmacStreaming$b) self).a;
                        o3 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                        ((api.javax.crypto.spec.IvParameterSpec) o3).$init(oA2);
                        i4 = 1;
                        ((api.javax.crypto.Cipher) o1).init(i4, o2, o3);
                        l1 = ((api.q6.AesCtrHmacStreaming$b) self).g;
                        l3 = 1L;
                        l1 = l1 + l3;
                        ((api.q6.AesCtrHmacStreaming$b) self).g = l1;
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).c;
                        ((api.javax.crypto.Cipher) o1).doFinal(arg1, arg3);
                        arg1 = ((api.java.nio.ByteBuffer) arg3).duplicate();
                        ((api.java.nio.ByteBuffer) arg1).flip();
                        ((api.java.nio.ByteBuffer) arg1).position(i0);
                        o0 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).b;
                        ((api.javax.crypto.Mac) o0).init(o1);
                        o0 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        ((api.javax.crypto.Mac) o0).update(oA2);
                        oA2 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        ((api.javax.crypto.Mac) oA2).update$2(arg1);
                        arg1 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        arg1 = ((api.javax.crypto.Mac) arg1).doFinal();
                        oA2 = ((api.q6.AesCtrHmacStreaming$b) self).h;
                        arg2 = api.q6.AesCtrHmacStreaming.q(oA2);
                        i0 = 0;
                        o0 = null;
                        ((api.java.nio.ByteBuffer) arg3).put(arg1, i0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;ZLjava/nio/ByteBuffer;)V */
    public static void b(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA3 = null;
        int i0 = 0, i4 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.java.nio.Buffer) arg4).position();
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).h;
                        o2 = ((api.q6.AesCtrHmacStreaming$b) self).e;
                        l3 = ((api.q6.AesCtrHmacStreaming$b) self).g;
                        oA3 = api.q6.AesCtrHmacStreaming.p(o1, o2, l3, arg3);
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).c;
                        o2 = ((api.q6.AesCtrHmacStreaming$b) self).a;
                        o3 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                        ((api.javax.crypto.spec.IvParameterSpec) o3).$init(oA3);
                        i4 = 1;
                        ((api.javax.crypto.Cipher) o1).init(i4, o2, o3);
                        l1 = ((api.q6.AesCtrHmacStreaming$b) self).g;
                        l3 = 1L;
                        l1 = l1 + l3;
                        ((api.q6.AesCtrHmacStreaming$b) self).g = l1;
                        o1 = ((api.q6.AesCtrHmacStreaming$b) self).c;
                        ((api.javax.crypto.Cipher) o1).update(arg1, arg4);
                        arg1 = ((api.q6.AesCtrHmacStreaming$b) self).c;
                        ((api.javax.crypto.Cipher) arg1).doFinal(arg2, arg4);
                        arg1 = ((api.java.nio.ByteBuffer) arg4).duplicate();
                        ((api.java.nio.ByteBuffer) arg1).flip();
                        ((api.java.nio.ByteBuffer) arg1).position(i0);
                        arg2 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        o0 = ((api.q6.AesCtrHmacStreaming$b) self).b;
                        ((api.javax.crypto.Mac) arg2).init(o0);
                        arg2 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        ((api.javax.crypto.Mac) arg2).update(oA3);
                        arg2 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        ((api.javax.crypto.Mac) arg2).update$2(arg1);
                        arg1 = ((api.q6.AesCtrHmacStreaming$b) self).d;
                        arg1 = ((api.javax.crypto.Mac) arg1).doFinal();
                        arg2 = ((api.q6.AesCtrHmacStreaming$b) self).h;
                        iA2 = api.q6.AesCtrHmacStreaming.q(arg2);
                        arg3 = 0;
                        oA3 = null;
                        ((api.java.nio.ByteBuffer) arg4).put(arg1, arg3, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()Ljava/nio/ByteBuffer; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q6.AesCtrHmacStreaming$b) self).f;
        o0 = ((api.java.nio.ByteBuffer) o0).asReadOnlyBuffer();
        return o0;
    }
}
