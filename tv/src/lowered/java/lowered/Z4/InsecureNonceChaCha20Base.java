package lowered.Z4;

/** InsecureNonceChaCha20Base.java (Z4.d) */
public abstract class InsecureNonceChaCha20Base {
    /** [I */
    public int[] a;
    public int b;

    /** b([II)[I */
    public abstract int[] b(int[] arg1, int arg2);

    /** e()I */
    public abstract int e();

    /** <init>([BI)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 32;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = api.Z4.ChaCha20Util.e(arg1);
                    ((api.Z4.InsecureNonceChaCha20Base) self).a = arg1;
                    ((api.Z4.InsecureNonceChaCha20Base) self).b = arg2;
                    return;
                case 2:
                    arg1 = api.java.security.InvalidKeyException.$allocate();
                    oA2 = "The key length in bytes must be 32.";
                    ((api.java.security.InvalidKeyException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a([BI)Ljava/nio/ByteBuffer; */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.Z4.ChaCha20Util.e(arg1);
                    arg1 = ((api.Z4.InsecureNonceChaCha20Base) self).b(arg1, arg2);
                    oA2 = ((api.arrays.int$1) arg1).$clone();
                    oA2 = bridge.Runtime.cast(oA2, int[].class);
                    api.Z4.ChaCha20Util.d(oA2);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    i2 = ((int[]) arg1)[i1];
                    i3 = ((int[]) oA2)[i1];
                    i2 = i2 + i3;
                    ((int[]) arg1)[i1] = i2;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = 64;
                    oA2 = api.java.nio.ByteBuffer.allocate(arg2);
                    o1 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
                    oA2 = ((api.java.nio.ByteBuffer) oA2).order(o1);
                    o1 = ((api.java.nio.ByteBuffer) oA2).asIntBuffer();
                    i2 = 16;
                    ((api.java.nio.IntBuffer) o1).put(arg1, i0, i2);
                    return oA2;
            }
        }
    }

    /** c([BLjava/nio/ByteBuffer;)[B */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.java.nio.Buffer) arg2).remaining();
        o0 = api.java.nio.ByteBuffer.allocate(i0);
        ((api.Z4.InsecureNonceChaCha20Base) self).f(arg1, o0, arg2);
        arg1 = ((api.java.nio.ByteBuffer) o0).array();
        return arg1;
    }

    /** d(Ljava/nio/ByteBuffer;[B[B)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.nio.Buffer) arg1).remaining();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg3 = api.java.nio.ByteBuffer.wrap(arg3);
                    ((api.Z4.InsecureNonceChaCha20Base) self).f(arg2, arg1, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Given ByteBuffer output is too small";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f([BLjava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.Z4.InsecureNonceChaCha20Base) self).e();
                    if (i0 != i1) { block = 8; continue; }
                case 1:
                    i0 = ((api.java.nio.Buffer) arg3).remaining();
                    i1 = i0 / 64;
                    i2 = i1 + 1;
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 7; continue; }
                case 3:
                    i4 = ((api.Z4.InsecureNonceChaCha20Base) self).b;
                    i4 = i4 + i3;
                    o4 = ((api.Z4.InsecureNonceChaCha20Base) self).a(arg1, i4);
                    i5 = 64;
                    if (i3 != i1) { block = 5; continue; }
                case 4:
                    i5 = i0 % 64;
                    api.m5.Bytes.c(arg2, arg3, o4, i5);
                    block = 6; continue;
                case 5:
                    api.m5.Bytes.c(arg2, arg3, o4, i5);
                case 6:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 7:
                    return;
                case 8:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "The nonce length (in bytes) must be ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    iA3 = ((api.Z4.InsecureNonceChaCha20Base) self).e();
                    ((api.java.lang.StringBuilder) arg2).append(iA3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.security.GeneralSecurityException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
