package lowered.q6;

/** AesGcmHkdfStreaming.java (q6.d$a) */
public final class AesGcmHkdfStreaming$a {
    /** Ljavax/crypto/spec/SecretKeySpec; */
    public Object a;
    /** Ljavax/crypto/Cipher; */
    public Object b;
    /** [B */
    public byte[] c;
    /** Lq6/d; */
    public Object d;

    /** <init>(Lq6/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.q6.AesGcmHkdfStreaming$a) self).d = arg1;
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
                        o1 = ((api.q6.AesGcmHkdfStreaming$a) self).d;
                        i1 = ((api.q6.AesGcmHkdfStreaming) o1).e();
                        if (i0 != i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.java.nio.ByteBuffer) arg1).get();
                        o1 = ((api.q6.AesGcmHkdfStreaming$a) self).d;
                        i1 = ((api.q6.AesGcmHkdfStreaming) o1).e();
                        if (i0 != i1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i0 = 7;
                        o0 = new byte[i0];
                        ((api.q6.AesGcmHkdfStreaming$a) self).c = o0;
                        o0 = ((api.q6.AesGcmHkdfStreaming$a) self).d;
                        i0 = api.q6.AesGcmHkdfStreaming.n(o0);
                        o0 = new byte[i0];
                        ((api.java.nio.ByteBuffer) arg1).get(o0);
                        o1 = ((api.q6.AesGcmHkdfStreaming$a) self).c;
                        ((api.java.nio.ByteBuffer) arg1).get(o1);
                        arg1 = ((api.q6.AesGcmHkdfStreaming$a) self).d;
                        arg1 = api.q6.AesGcmHkdfStreaming.l(arg1, o0, arg2);
                        ((api.q6.AesGcmHkdfStreaming$a) self).a = arg1;
                        arg1 = api.q6.AesGcmHkdfStreaming.i();
                        ((api.q6.AesGcmHkdfStreaming$a) self).b = arg1;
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
        Object o0 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.q6.AesGcmHkdfStreaming$a) self).c;
                        l1 = (long) arg2;
                        oA2 = api.q6.AesGcmHkdfStreaming.m(o0, l1, arg3);
                        oA3 = ((api.q6.AesGcmHkdfStreaming$a) self).b;
                        o0 = ((api.q6.AesGcmHkdfStreaming$a) self).a;
                        i1 = 2;
                        ((api.javax.crypto.Cipher) oA3).init(i1, o0, oA2);
                        oA2 = ((api.q6.AesGcmHkdfStreaming$a) self).b;
                        ((api.javax.crypto.Cipher) oA2).doFinal(arg1, arg4);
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
}
