package lowered.m5;

/** m5.h */
public final class h {

    /** a([[B)[B */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) arg1)[i2];
                    i5 = java.lang.reflect.Array.getLength(o4);
                    i6 = 0x7fffffff;
                    i6 = i6 - i5;
                    if (i3 > i6) { block = 4; continue; }
                case 3:
                    i4 = java.lang.reflect.Array.getLength(o4);
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    arg1 = api.java.security.GeneralSecurityException.$allocate();
                    o0 = "exceeded size limit";
                    ((api.java.security.GeneralSecurityException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o0 = new byte[i3];
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                    i4 = i3;
                case 6:
                    if (i3 >= i2) { block = 8; continue; }
                case 7:
                    o5 = ((Object[]) arg1)[i3];
                    i6 = java.lang.reflect.Array.getLength(o5);
                    api.java.lang.System.arraycopy(o5, i1, o0, i4, i6);
                    i5 = java.lang.reflect.Array.getLength(o5);
                    i4 = i4 + i5;
                    i3 = i3 + 1;
                    block = 6; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** b([B[B)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.java.security.MessageDigest.isEqual(arg1, arg2);
        return iA0;
    }

    /** c(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)V */
    public static void c(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 < 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.java.nio.Buffer) arg2).remaining();
                    if (i0 < arg4) { block = 8; continue; }
                case 2:
                    i0 = ((api.java.nio.Buffer) arg3).remaining();
                    if (i0 < arg4) { block = 8; continue; }
                case 3:
                    i0 = ((api.java.nio.Buffer) arg1).remaining();
                    if (i0 < arg4) { block = 8; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (i0 >= arg4) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.nio.ByteBuffer) arg2).get();
                    i2 = ((api.java.nio.ByteBuffer) arg3).get();
                    i1 = i1 ^ i2;
                    i1 = (byte) i1;
                    ((api.java.nio.ByteBuffer) arg1).put(i1);
                    i0 = i0 + 1;
                    block = 5; continue;
                case 7:
                    return;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "That combination of buffers, offsets and length to xor result in out-of-bond accesses.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d([BI[BII)[B */
    public static Object d(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 < 0) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - arg5;
                    if (i0 < arg2) { block = 7; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i0 = i0 - arg5;
                    if (i0 < arg4) { block = 7; continue; }
                case 3:
                    o0 = new byte[arg5];
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= arg5) { block = 6; continue; }
                case 5:
                    i2 = i1 + arg2;
                    i2 = ((byte[]) arg1)[i2];
                    i3 = i1 + arg4;
                    i3 = ((byte[]) arg3)[i3];
                    i2 = i2 ^ i3;
                    i2 = (byte) i2;
                    ((byte[]) o0)[i1] = (byte) i2;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    return o0;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "That combination of buffers, offsets and length to xor result in out-of-bond accesses.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e([B[B)[B */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    arg1 = api.m5.h.d(arg1, i1, arg2, i1, i0);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "The lengths of x and y should match.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** f([B[B)[B */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 < i1) { block = 5; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 - i1;
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$5(arg1, i1);
                    i1 = 0;
                    o1 = null;
                case 2:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    i2 = i0 + i1;
                    i3 = ((byte[]) arg1)[i2];
                    i4 = ((byte[]) arg2)[i1];
                    i3 = i3 ^ i4;
                    i3 = (byte) i3;
                    ((byte[]) arg1)[i2] = (byte) i3;
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "xorEnd requires a.length >= b.length";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
