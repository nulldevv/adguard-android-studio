package lowered.r5;

/** r5.b */
public final class b {
    public int e;
    public int i;
    public int j;
    /** [I */
    public int[] k;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.r5.b) self).$init(arg1, arg1);
        return;
    }

    /** <init>(II)V */
    public static void initialize$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 1;
                    if (arg1 < i0) { block = 3; continue; }
                case 1:
                    if (arg2 < i0) { block = 3; continue; }
                case 2:
                    ((api.r5.b) self).e = arg1;
                    ((api.r5.b) self).i = arg2;
                    arg1 = arg1 + 31;
                    arg1 = arg1 / 32;
                    ((api.r5.b) self).j = arg1;
                    arg1 = arg1 * arg2;
                    oA1 = new int[arg1];
                    ((api.r5.b) self).k = oA1;
                    return;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Both dimensions must be greater than 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** <init>(III[I)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.r5.b) self).e = arg1;
        ((api.r5.b) self).i = arg2;
        ((api.r5.b) self).j = arg3;
        ((api.r5.b) self).k = arg4;
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.r5.b) self).i;
                    i2 = ((api.r5.b) self).e;
                    i2 = i2 + 1;
                    i1 = i1 * i2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.r5.b) self).i;
                    if (i2 >= i3) { block = 9; continue; }
                case 2:
                    i3 = i1;
                case 3:
                    i4 = ((api.r5.b) self).e;
                    if (i3 >= i4) { block = 8; continue; }
                case 4:
                    i4 = ((api.r5.b) self).d(i3, i2);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = arg1;
                    block = 7; continue;
                case 6:
                    o4 = arg2;
                case 7:
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r5.b) self).k;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.r5.b) self).k;
                    ((int[]) o3)[i2] = i1;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c()Lr5/b; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.r5.b.$allocate();
        i1 = ((api.r5.b) self).e;
        i2 = ((api.r5.b) self).i;
        i3 = ((api.r5.b) self).j;
        o4 = ((api.r5.b) self).k;
        o4 = ((api.arrays.int$1) o4).$clone();
        o4 = bridge.Runtime.cast(o4, int[].class);
        ((api.r5.b) o0).$init(i1, i2, i3, o4);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r5.b) self).c();
        return o0;
    }

    /** d(II)Z */
    public static int d(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.b) self).j;
                    arg2 = arg2 * i0;
                    i0 = arg1 / 32;
                    arg2 = arg2 + i0;
                    o0 = ((api.r5.b) self).k;
                    arg2 = ((int[]) o0)[arg2];
                    arg1 = arg1 & 31;
                    arg1 = arg2 >>> arg1;
                    arg2 = 1;
                    arg1 = arg1 & arg2;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    return arg2;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.r5.b) self).i;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.r5.b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.r5.b.class);
                    i0 = ((api.r5.b) self).e;
                    i2 = ((api.r5.b) arg1).e;
                    if (i0 != i2) { block = 7; continue; }
                case 3:
                    i0 = ((api.r5.b) self).i;
                    i2 = ((api.r5.b) arg1).i;
                    if (i0 != i2) { block = 7; continue; }
                case 4:
                    i0 = ((api.r5.b) self).j;
                    i2 = ((api.r5.b) arg1).j;
                    if (i0 != i2) { block = 7; continue; }
                case 5:
                    o0 = ((api.r5.b) self).k;
                    arg1 = ((api.r5.b) arg1).k;
                    iA1 = api.java.util.Arrays.$equals$6(o0, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.r5.b) self).e;
        return i0;
    }

    /** g(II)V */
    public static void g(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.r5.b) self).j;
        arg2 = arg2 * i0;
        i0 = arg1 / 32;
        arg2 = arg2 + i0;
        o0 = ((api.r5.b) self).k;
        i1 = ((int[]) o0)[arg2];
        arg1 = arg1 & 31;
        i2 = 1;
        arg1 = i2 << arg1;
        arg1 = arg1 | i1;
        ((int[]) o0)[arg2] = arg1;
        return;
    }

    /** h(IIII)V */
    public static void h(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 14; continue; }
                case 1:
                    if (arg1 < 0) { block = 14; continue; }
                case 2:
                    i0 = 1;
                    if (arg4 < i0) { block = 13; continue; }
                case 3:
                    if (arg3 < i0) { block = 13; continue; }
                case 4:
                    arg3 = arg3 + arg1;
                    arg4 = arg4 + arg2;
                    i1 = ((api.r5.b) self).i;
                    if (arg4 > i1) { block = 12; continue; }
                case 5:
                    i1 = ((api.r5.b) self).e;
                    if (arg3 > i1) { block = 12; continue; }
                case 6:
                    if (arg2 >= arg4) { block = 11; continue; }
                case 7:
                    i1 = ((api.r5.b) self).j;
                    i1 = i1 * arg2;
                    i2 = arg1;
                case 8:
                    if (i2 >= arg3) { block = 10; continue; }
                case 9:
                    o3 = ((api.r5.b) self).k;
                    i4 = i2 / 32;
                    i4 = i4 + i1;
                    i5 = ((int[]) o3)[i4];
                    i6 = i2 & 31;
                    i6 = i0 << i6;
                    i5 = i5 | i6;
                    ((int[]) o3)[i4] = i5;
                    i2 = i2 + 1;
                    block = 8; continue;
                case 10:
                    arg2 = arg2 + 1;
                    block = 6; continue;
                case 11:
                    return;
                case 12:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "The region must fit inside the matrix";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 13:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Height and width must be at least 1";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 14:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Left and top must be nonnegative";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.r5.b) self).e;
        i1 = i0 * 31;
        i1 = i1 + i0;
        i1 = i1 * 31;
        i0 = ((api.r5.b) self).i;
        i1 = i1 + i0;
        i1 = i1 * 31;
        i0 = ((api.r5.b) self).j;
        i1 = i1 + i0;
        i1 = i1 * 31;
        o0 = ((api.r5.b) self).k;
        i0 = api.java.util.Arrays.$hashCode$6(o0);
        i1 = i1 + i0;
        return i1;
    }

    /** i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "\n";
        arg1 = ((api.r5.b) self).a(arg1, arg2, o0);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "X ";
        o1 = "  ";
        o0 = ((api.r5.b) self).i(o0, o1);
        return o0;
    }
}
