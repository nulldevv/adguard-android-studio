package lowered.q6;

/** XChaCha20Poly1305.java (q6.A) */
public final class XChaCha20Poly1305 {
    /** Ld6/h; */
    public Object a;

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.d6.InsecureNonceXChaCha20Poly1305.$allocate();
        ((api.d6.InsecureNonceXChaCha20Poly1305) o0).$init(arg1);
        ((api.q6.XChaCha20Poly1305) self).a = o0;
        return;
    }

    /** a([B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg1);
        i0 = i0 + 40;
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        i1 = 24;
        o1 = api.q6.Random.c(i1);
        ((api.java.nio.ByteBuffer) o0).put$2(o1);
        o2 = ((api.q6.XChaCha20Poly1305) self).a;
        ((api.d6.InsecureNonceXChaCha20Poly1305) o2).b(o0, o1, arg1, arg2);
        arg1 = ((api.java.nio.ByteBuffer) o0).array();
        return arg1;
    }

    /** b([B[B)[B */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 40;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i0 = 24;
                    o1 = api.java.util.Arrays.copyOf$4(arg1, i0);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 - i0;
                    arg1 = api.java.nio.ByteBuffer.wrap(arg1, i0, i2);
                    o0 = ((api.q6.XChaCha20Poly1305) self).a;
                    arg1 = ((api.d6.InsecureNonceXChaCha20Poly1305) o0).a(arg1, o1, arg2);
                    return arg1;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
