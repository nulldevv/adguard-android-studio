package lowered.q6;

/** AesCtrHmacStreaming.java (q6.a$a) */
public final class AesCtrHmacStreaming$a {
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
    /** Lq6/a; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lq6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.q6.AesCtrHmacStreaming$a) self).f = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/nio/ByteBuffer;[B)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.java.nio.Buffer) arg1).remaining();
                        o1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i1 = ((api.q6.AesCtrHmacStreaming) o1).e();
                        if (i0 != i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.java.nio.ByteBuffer) arg1).get();
                        o1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i1 = ((api.q6.AesCtrHmacStreaming) o1).e();
                        if (i0 != i1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = 7;
                        o0 = new byte[i0];
                        ((api.q6.AesCtrHmacStreaming$a) self).e = o0;
                        o0 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i0 = api.q6.AesCtrHmacStreaming.r(o0);
                        o0 = new byte[i0];
                        ((api.java.nio.ByteBuffer) arg1).get(o0);
                        o1 = ((api.q6.AesCtrHmacStreaming$a) self).e;
                        ((api.java.nio.ByteBuffer) arg1).get(o1);
                        arg1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        arg1 = api.q6.AesCtrHmacStreaming.m(arg1, o0, arg2);
                        arg2 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        arg2 = api.q6.AesCtrHmacStreaming.n(arg2, arg1);
                        ((api.q6.AesCtrHmacStreaming$a) self).a = arg2;
                        arg2 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        arg1 = api.q6.AesCtrHmacStreaming.o(arg2, arg1);
                        ((api.q6.AesCtrHmacStreaming$a) self).b = arg1;
                        arg1 = api.q6.AesCtrHmacStreaming.i();
                        ((api.q6.AesCtrHmacStreaming$a) self).c = arg1;
                        arg1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        arg1 = api.q6.AesCtrHmacStreaming.j(arg1);
                        ((api.q6.AesCtrHmacStreaming$a) self).d = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    return;
                case 5:
                    arg1 = caughtError;
                    block = 8; continue;
                case 6:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        arg2 = "Invalid ciphertext";
                        ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.security.InvalidAlgorithmParameterException.$allocate();
                        arg2 = "Invalid header length";
                        ((api.java.security.InvalidAlgorithmParameterException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/nio/ByteBuffer;IZLjava/nio/ByteBuffer;)V */
    public static void b(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.java.nio.Buffer) arg1).position();
                        o1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        o2 = ((api.q6.AesCtrHmacStreaming$a) self).e;
                        l3 = (long) arg2;
                        oA2 = api.q6.AesCtrHmacStreaming.p(o1, o2, l3, arg3);
                        arg3 = ((api.java.nio.Buffer) arg1).remaining();
                        o1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i1 = api.q6.AesCtrHmacStreaming.q(o1);
                        if (arg3 < i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i1 = api.q6.AesCtrHmacStreaming.q(o1);
                        arg3 = arg3 - i1;
                        i0 = i0 + arg3;
                        oA3 = ((api.java.nio.ByteBuffer) arg1).duplicate();
                        ((api.java.nio.ByteBuffer) oA3).limit(i0);
                        o1 = ((api.java.nio.ByteBuffer) arg1).duplicate();
                        ((api.java.nio.ByteBuffer) o1).position(i0);
                        o2 = ((api.q6.AesCtrHmacStreaming$a) self).d;
                        o3 = ((api.q6.AesCtrHmacStreaming$a) self).b;
                        ((api.javax.crypto.Mac) o2).init(o3);
                        o2 = ((api.q6.AesCtrHmacStreaming$a) self).d;
                        ((api.javax.crypto.Mac) o2).update(oA2);
                        o2 = ((api.q6.AesCtrHmacStreaming$a) self).d;
                        ((api.javax.crypto.Mac) o2).update$2(oA3);
                        oA3 = ((api.q6.AesCtrHmacStreaming$a) self).d;
                        oA3 = ((api.javax.crypto.Mac) oA3).doFinal();
                        o2 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i2 = api.q6.AesCtrHmacStreaming.q(o2);
                        oA3 = api.java.util.Arrays.copyOf$4(oA3, i2);
                        o2 = ((api.q6.AesCtrHmacStreaming$a) self).f;
                        i2 = api.q6.AesCtrHmacStreaming.q(o2);
                        o2 = new byte[i2];
                        ((api.java.nio.ByteBuffer) o1).get(o2);
                        arg3 = api.q6.Bytes.b(o2, oA3);
                        if (arg3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.java.nio.ByteBuffer) arg1).limit(i0);
                        oA3 = ((api.q6.AesCtrHmacStreaming$a) self).c;
                        o0 = ((api.q6.AesCtrHmacStreaming$a) self).a;
                        o1 = api.javax.crypto.spec.IvParameterSpec.$allocate();
                        ((api.javax.crypto.spec.IvParameterSpec) o1).$init(oA2);
                        arg2 = 1;
                        ((api.javax.crypto.Cipher) oA3).init(arg2, o0, o1);
                        oA2 = ((api.q6.AesCtrHmacStreaming$a) self).c;
                        ((api.javax.crypto.Cipher) oA2).doFinal(arg1, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(self);
                    return;
                case 5:
                    arg1 = caughtError;
                    block = 8; continue;
                case 6:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        oA2 = "Tag mismatch";
                        ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = api.java.security.GeneralSecurityException.$allocate();
                        oA2 = "Ciphertext too short";
                        ((api.java.security.GeneralSecurityException) arg1).$init(oA2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }
}
