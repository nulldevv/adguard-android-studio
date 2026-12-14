package lowered.Z4;

/** Z4.a */
public final class a {
    /** [I */
    public static int[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 16;
        o0 = new byte[i0];
        ((byte[]) o0)[0] = (byte) 101;
        ((byte[]) o0)[1] = (byte) 120;
        ((byte[]) o0)[2] = (byte) 112;
        ((byte[]) o0)[3] = (byte) 97;
        ((byte[]) o0)[4] = (byte) 110;
        ((byte[]) o0)[5] = (byte) 100;
        ((byte[]) o0)[6] = (byte) 32;
        ((byte[]) o0)[7] = (byte) 51;
        ((byte[]) o0)[8] = (byte) 50;
        ((byte[]) o0)[9] = (byte) 45;
        ((byte[]) o0)[10] = (byte) 98;
        ((byte[]) o0)[11] = (byte) 121;
        ((byte[]) o0)[12] = (byte) 116;
        ((byte[]) o0)[13] = (byte) 101;
        ((byte[]) o0)[14] = (byte) 32;
        ((byte[]) o0)[15] = (byte) 107;
        o0 = api.Z4.a.e(o0);
        api.Z4.a.a = o0;
        return;
    }

    /** a([IIIII)V */
    public static void a(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((int[]) arg1)[arg2];
        i1 = ((int[]) arg1)[arg3];
        i0 = i0 + i1;
        ((int[]) arg1)[arg2] = i0;
        i1 = ((int[]) arg1)[arg5];
        i0 = i0 ^ i1;
        i1 = 16;
        i0 = api.Z4.a.b(i0, i1);
        ((int[]) arg1)[arg5] = i0;
        i1 = ((int[]) arg1)[arg4];
        i1 = i1 + i0;
        ((int[]) arg1)[arg4] = i1;
        i0 = ((int[]) arg1)[arg3];
        i0 = i0 ^ i1;
        i1 = 12;
        i0 = api.Z4.a.b(i0, i1);
        ((int[]) arg1)[arg3] = i0;
        i1 = ((int[]) arg1)[arg2];
        i1 = i1 + i0;
        ((int[]) arg1)[arg2] = i1;
        arg2 = ((int[]) arg1)[arg5];
        arg2 = arg2 ^ i1;
        i0 = 8;
        arg2 = api.Z4.a.b(arg2, i0);
        ((int[]) arg1)[arg5] = arg2;
        arg5 = ((int[]) arg1)[arg4];
        arg5 = arg5 + arg2;
        ((int[]) arg1)[arg4] = arg5;
        arg2 = ((int[]) arg1)[arg3];
        arg2 = arg2 ^ arg5;
        arg4 = 7;
        arg2 = api.Z4.a.b(arg2, arg4);
        ((int[]) arg1)[arg3] = arg2;
        return;
    }

    /** b(II)I */
    public static int b(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = arg1 << arg2;
        arg2 = -arg2;
        arg1 = arg1 >>> arg2;
        arg1 = arg1 | i0;
        return arg1;
    }

    /** c([I[I)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = api.Z4.a.a;
        i1 = java.lang.reflect.Array.getLength(o0);
        i2 = 0;
        o2 = null;
        api.java.lang.System.arraycopy(o0, i2, arg1, i2, i1);
        i0 = java.lang.reflect.Array.getLength(o0);
        i1 = 8;
        api.java.lang.System.arraycopy(arg2, i2, arg1, i0, i1);
        return;
    }

    /** d([I)V */
    public static void d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = 10;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    i4 = 4;
                    i5 = 8;
                    i6 = 12;
                    api.Z4.a.a(o0, i1, i4, i5, i6);
                    i7 = 1;
                    i8 = 5;
                    i9 = 9;
                    i10 = 13;
                    api.Z4.a.a(o0, i7, i8, i9, i10);
                    i11 = 2;
                    i12 = 6;
                    i13 = 14;
                    api.Z4.a.a(o0, i11, i12, i3, i13);
                    i14 = 3;
                    i15 = 7;
                    i4 = 11;
                    i9 = 15;
                    api.Z4.a.a(o0, i14, i15, i4, i9);
                    api.Z4.a.a(o0, i1, i8, i3, i9);
                    api.Z4.a.a(o0, i7, i12, i4, i6);
                    api.Z4.a.a(o0, i11, i15, i5, i10);
                    i3 = 4;
                    i4 = 9;
                    api.Z4.a.a(o0, i14, i3, i4, i13);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** e([B)[I */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = api.java.nio.ByteBuffer.wrap(arg1);
        o0 = api.java.nio.ByteOrder.LITTLE_ENDIAN;
        arg1 = ((api.java.nio.ByteBuffer) arg1).order(o0);
        arg1 = ((api.java.nio.ByteBuffer) arg1).asIntBuffer();
        i0 = ((api.java.nio.Buffer) arg1).remaining();
        o0 = new int[i0];
        ((api.java.nio.IntBuffer) arg1).get(o0);
        return o0;
    }
}
