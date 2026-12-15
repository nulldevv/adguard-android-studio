package lowered.d6;

/** InsecureNonceChaCha20Poly1305Base.java (d6.f) */
public abstract class InsecureNonceChaCha20Poly1305Base {
    /** Lg6/b$b; */
    public static Object c;
    /** Ld6/d; */
    public Object a;
    /** Ld6/d; */
    public Object b;

    /** e([BI)Ld6/d; */
    public abstract Object e(byte[] arg1, int arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.g6.TinkFipsUtil$b.ALGORITHM_NOT_FIPS;
        api.d6.InsecureNonceChaCha20Poly1305Base.c = o0;
        return;
    }

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.d6.InsecureNonceChaCha20Poly1305Base.c;
                    i0 = ((api.g6.TinkFipsUtil$b) o0).isCompatible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    o0 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).e(arg1, i0);
                    ((api.d6.InsecureNonceChaCha20Poly1305Base) self).a = o0;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).e(arg1, i0);
                    ((api.d6.InsecureNonceChaCha20Poly1305Base) self).b = arg1;
                    return;
                case 2:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "Can not use ChaCha20Poly1305 in FIPS-mode.";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d([BLjava/nio/ByteBuffer;)[B */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        long lA0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 % 16;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + 16;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 % 16;
                    i0 = i0 - i1;
                case 3:
                    i1 = ((api.java.nio.Buffer) arg2).remaining();
                    i2 = i1 % 16;
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    i3 = i1;
                    block = 6; continue;
                case 5:
                    i3 = i1 + 16;
                    i3 = i3 - i2;
                case 6:
                    i3 = i3 + i0;
                    i2 = i3 + 16;
                    o2 = api.java.nio.ByteBuffer.allocate(i2);
                    o4 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
                    o2 = ((api.java.nio.ByteBuffer) o2).order(o4);
                    ((api.java.nio.ByteBuffer) o2).put$2(arg1);
                    ((api.java.nio.ByteBuffer) o2).position(i0);
                    ((api.java.nio.ByteBuffer) o2).put(arg2);
                    ((api.java.nio.ByteBuffer) o2).position(i3);
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    lA0 = (long) iA0;
                    ((api.java.nio.ByteBuffer) o2).putLong(lA0);
                    lA0 = (long) i1;
                    ((api.java.nio.ByteBuffer) o2).putLong(lA0);
                    arg1 = ((api.java.nio.ByteBuffer) o2).array();
                    return arg1;
            }
        }
    }

    /** a(Ljava/nio/ByteBuffer;[B[B)[B */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.Buffer) arg1).remaining();
                    i1 = 16;
                    if (i0 < i1) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.nio.Buffer) arg1).position();
                    o2 = new byte[i1];
                    i3 = ((api.java.nio.Buffer) arg1).limit();
                    i3 = i3 - i1;
                    ((api.java.nio.ByteBuffer) arg1).position(i3);
                    ((api.java.nio.ByteBuffer) arg1).get(o2);
                    ((api.java.nio.ByteBuffer) arg1).position(i0);
                    i3 = ((api.java.nio.Buffer) arg1).limit();
                    i3 = i3 - i1;
                    ((api.java.nio.ByteBuffer) arg1).limit(i3);
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new byte[iA3];
                case 3:
                    try {
                        o1 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).c(arg2);
                        arg3 = api.d6.InsecureNonceChaCha20Poly1305Base.d(arg3, arg1);
                        api.d6.Poly1305.f(o1, arg3, o2);
                    } catch (caught.api.java.security.GeneralSecurityException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    ((api.java.nio.ByteBuffer) arg1).position(i0);
                    arg3 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).a;
                    arg1 = ((api.d6.InsecureNonceChaCha20Base) arg3).c(arg2, arg1);
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    arg2 = api.javax.crypto.AEADBadTagException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.javax.crypto.AEADBadTagException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 6:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = "ciphertext too short";
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/nio/ByteBuffer;[B[B[B)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.Buffer) arg1).remaining();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    i1 = i1 + 16;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.nio.Buffer) arg1).position();
                    o1 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).a;
                    ((api.d6.InsecureNonceChaCha20Base) o1).d(arg1, arg2, arg3);
                    ((api.java.nio.ByteBuffer) arg1).position(i0);
                    iA3 = ((api.java.nio.Buffer) arg1).limit();
                    iA3 = iA3 + -16;
                    ((api.java.nio.ByteBuffer) arg1).limit(iA3);
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    iA3 = 0;
                    arg3 = null;
                    arg4 = new byte[iA3];
                case 3:
                    arg2 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).c(arg2);
                    arg3 = api.d6.InsecureNonceChaCha20Poly1305Base.d(arg4, arg1);
                    arg2 = api.d6.Poly1305.a(arg2, arg3);
                    iA3 = ((api.java.nio.Buffer) arg1).limit();
                    iA3 = iA3 + 16;
                    ((api.java.nio.ByteBuffer) arg1).limit(iA3);
                    ((api.java.nio.ByteBuffer) arg1).put$2(arg2);
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Given ByteBuffer output is too small";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([B)[B */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.d6.InsecureNonceChaCha20Poly1305Base) self).b;
        i1 = 0;
        o1 = null;
        arg1 = ((api.d6.InsecureNonceChaCha20Base) o0).a(arg1, i1);
        i0 = 32;
        o0 = new byte[i0];
        ((api.java.nio.ByteBuffer) arg1).get(o0);
        return o0;
    }
}
