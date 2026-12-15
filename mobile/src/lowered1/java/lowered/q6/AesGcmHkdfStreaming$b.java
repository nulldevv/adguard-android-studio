package lowered.q6;

/** AesGcmHkdfStreaming.java (q6.d$b) */
public final class AesGcmHkdfStreaming$b {
    /** Ljavax/crypto/spec/SecretKeySpec; */
    public Object a;
    /** Ljavax/crypto/Cipher; */
    public Object b;
    /** [B */
    public byte[] c;
    /** Ljava/nio/ByteBuffer; */
    public Object d;
    public long e;
    /** Lq6/d; */
    public Object f;

    /** <init>(Lq6/d;[B)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        long l0 = 0L;
        ((api.q6.AesGcmHkdfStreaming$b) self).f = arg1;
        ((api.java.lang.Object) self).$init();
        l0 = 0L;
        ((api.q6.AesGcmHkdfStreaming$b) self).e = l0;
        o2 = api.q6.AesGcmHkdfStreaming.i();
        ((api.q6.AesGcmHkdfStreaming$b) self).b = o2;
        ((api.q6.AesGcmHkdfStreaming$b) self).e = l0;
        o0 = api.q6.AesGcmHkdfStreaming.j(arg1);
        o1 = api.q6.AesGcmHkdfStreaming.k();
        ((api.q6.AesGcmHkdfStreaming$b) self).c = o1;
        i2 = ((api.q6.AesGcmHkdfStreaming) arg1).e();
        o2 = api.java.nio.ByteBuffer.allocate(i2);
        ((api.q6.AesGcmHkdfStreaming$b) self).d = o2;
        i3 = ((api.q6.AesGcmHkdfStreaming) arg1).e();
        i3 = (byte) i3;
        ((api.java.nio.ByteBuffer) o2).put(i3);
        ((api.java.nio.ByteBuffer) o2).put$2(o0);
        ((api.java.nio.ByteBuffer) o2).put$2(o1);
        ((api.java.nio.ByteBuffer) o2).flip();
        arg1 = api.q6.AesGcmHkdfStreaming.l(arg1, o0, arg2);
        ((api.q6.AesGcmHkdfStreaming$b) self).a = arg1;
        return;
    }

    /** a(Ljava/nio/ByteBuffer;ZLjava/nio/ByteBuffer;)V */
    public static void a(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.q6.AesGcmHkdfStreaming$b) self).b;
                        o1 = ((api.q6.AesGcmHkdfStreaming$b) self).a;
                        o2 = ((api.q6.AesGcmHkdfStreaming$b) self).c;
                        l3 = ((api.q6.AesGcmHkdfStreaming$b) self).e;
                        oA2 = api.q6.AesGcmHkdfStreaming.m(o2, l3, arg2);
                        i2 = 1;
                        ((api.javax.crypto.Cipher) o0).init(i2, o1, oA2);
                        l0 = ((api.q6.AesGcmHkdfStreaming$b) self).e;
                        l2 = 1L;
                        l0 = l0 + l2;
                        ((api.q6.AesGcmHkdfStreaming$b) self).e = l0;
                        oA2 = ((api.q6.AesGcmHkdfStreaming$b) self).b;
                        ((api.javax.crypto.Cipher) oA2).doFinal(arg1, arg3);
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
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.q6.AesGcmHkdfStreaming$b) self).b;
                        o1 = ((api.q6.AesGcmHkdfStreaming$b) self).a;
                        o2 = ((api.q6.AesGcmHkdfStreaming$b) self).c;
                        l3 = ((api.q6.AesGcmHkdfStreaming$b) self).e;
                        oA3 = api.q6.AesGcmHkdfStreaming.m(o2, l3, arg3);
                        i2 = 1;
                        ((api.javax.crypto.Cipher) o0).init(i2, o1, oA3);
                        l0 = ((api.q6.AesGcmHkdfStreaming$b) self).e;
                        l2 = 1L;
                        l0 = l0 + l2;
                        ((api.q6.AesGcmHkdfStreaming$b) self).e = l0;
                        arg3 = ((api.java.nio.Buffer) arg2).hasRemaining();
                        if (arg3 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        oA3 = ((api.q6.AesGcmHkdfStreaming$b) self).b;
                        ((api.javax.crypto.Cipher) oA3).update(arg1, arg4);
                        arg1 = ((api.q6.AesGcmHkdfStreaming$b) self).b;
                        ((api.javax.crypto.Cipher) arg1).doFinal(arg2, arg4);
                        block = 5; continue;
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
                        arg2 = ((api.q6.AesGcmHkdfStreaming$b) self).b;
                        ((api.javax.crypto.Cipher) arg2).doFinal(arg1, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(self);
                    return;
                case 6:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c()Ljava/nio/ByteBuffer; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q6.AesGcmHkdfStreaming$b) self).d;
        o0 = ((api.java.nio.ByteBuffer) o0).asReadOnlyBuffer();
        return o0;
    }
}
