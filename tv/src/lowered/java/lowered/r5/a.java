package lowered.r5;

/** r5.a */
public final class a {
    /** [I */
    public static int[] j;
    /** [I */
    public int[] e;
    public int i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new int[i0];
        api.r5.a.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.r5.a) self).i = i0;
        o0 = api.r5.a.j;
        ((api.r5.a) self).e = o0;
        return;
    }

    /** <init>([II)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.r5.a) self).e = arg1;
        ((api.r5.a) self).i = arg2;
        return;
    }

    /** i(I)[I */
    public static Object i(int arg1) throws Throwable {
        Object oA0 = null;
        arg1 = arg1 + 31;
        arg1 = arg1 / 32;
        oA0 = new int[arg1];
        return oA0;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.a) self).i;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.r5.a) self).e(i0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.r5.a) self).e;
                    i0 = ((api.r5.a) self).i;
                    i2 = i0 / 32;
                    i3 = ((int[]) oA1)[i2];
                    i0 = i0 & 31;
                    i0 = i1 << i0;
                    i0 = i0 | i3;
                    ((int[]) oA1)[i2] = i0;
                case 2:
                    arg1 = ((api.r5.a) self).i;
                    arg1 = arg1 + i1;
                    ((api.r5.a) self).i = arg1;
                    return;
            }
        }
    }

    /** b(Lr5/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.a) arg1).i;
                    i1 = ((api.r5.a) self).i;
                    i1 = i1 + i0;
                    ((api.r5.a) self).e(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i2 = ((api.r5.a) arg1).f(i1);
                    ((api.r5.a) self).a(i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(II)V */
    public static void c(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 8; continue; }
                case 1:
                    i0 = 32;
                    if (arg2 > i0) { block = 8; continue; }
                case 2:
                    i0 = ((api.r5.a) self).i;
                    i1 = i0 + arg2;
                    ((api.r5.a) self).e(i1);
                    i1 = 1;
                    arg2 = arg2 - i1;
                case 3:
                    if (arg2 < 0) { block = 7; continue; }
                case 4:
                    i2 = i1 << arg2;
                    i2 = i2 & arg1;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.r5.a) self).e;
                    i3 = i0 / 32;
                    i4 = ((int[]) o2)[i3];
                    i5 = i0 & 31;
                    i5 = i1 << i5;
                    i4 = i4 | i5;
                    ((int[]) o2)[i3] = i4;
                case 6:
                    i0 = i0 + 1;
                    arg2 = arg2 + -1;
                    block = 3; continue;
                case 7:
                    ((api.r5.a) self).i = i0;
                    return;
                case 8:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Num bits must be between 0 and 32";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.r5.a) self).d();
        return o0;
    }

    /** d()Lr5/a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.r5.a.$allocate();
        o1 = ((api.r5.a) self).e;
        o1 = ((api.arrays.int$1) o1).$clone();
        o1 = bridge.Runtime.cast(o1, int[].class);
        i2 = ((api.r5.a) self).i;
        ((api.r5.a) o0).$init(o1, i2);
        return o0;
    }

    /** e(I)V */
    public static void e(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r5.a) self).e;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 * 32;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = 0x3f400000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg1));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
                    arg1 = (int) Double.longBitsToDouble(l0);
                    oA1 = api.r5.a.i(arg1);
                    o0 = ((api.r5.a) self).e;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    api.java.lang.System.arraycopy(o0, i2, oA1, i2, i1);
                    ((api.r5.a) self).e = oA1;
                case 2:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.r5.a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.r5.a.class);
                    i0 = ((api.r5.a) self).i;
                    i2 = ((api.r5.a) arg1).i;
                    if (i0 != i2) { block = 5; continue; }
                case 3:
                    o0 = ((api.r5.a) self).e;
                    arg1 = ((api.r5.a) arg1).e;
                    iA1 = api.java.util.Arrays.$equals$6(o0, arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                case 5:
                    return i1;
            }
        }
    }

    /** f(I)Z */
    public static int f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.r5.a) self).e;
                    i1 = arg1 / 32;
                    i0 = ((int[]) o0)[i1];
                    arg1 = arg1 & 31;
                    i1 = 1;
                    arg1 = i1 << arg1;
                    arg1 = arg1 & i0;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.r5.a) self).i;
        return i0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.r5.a) self).i;
        i0 = i0 + 7;
        i0 = i0 / 8;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.r5.a) self).i;
        i0 = i0 * 31;
        o1 = ((api.r5.a) self).e;
        i1 = api.java.util.Arrays.$hashCode$6(o1);
        i0 = i0 + i1;
        return i0;
    }

    /** j(I[BII)V */
    public static void j(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    if (i1 >= arg4) { block = 8; continue; }
                case 2:
                    i2 = i0;
                    i3 = i2;
                case 3:
                    i4 = 8;
                    if (i2 >= i4) { block = 7; continue; }
                case 4:
                    i4 = ((api.r5.a) self).f(arg1);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i4 = 7 - i2;
                    i5 = 1;
                    i4 = i5 << i4;
                    i3 = i3 | i4;
                case 6:
                    arg1 = arg1 + 1;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    i2 = arg3 + i1;
                    i3 = (byte) i3;
                    ((byte[]) arg2)[i2] = (byte) i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** k(Lr5/a;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.r5.a) self).i;
                    i1 = ((api.r5.a) arg1).i;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.r5.a) self).e;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 4; continue; }
                case 3:
                    i2 = ((int[]) o1)[i0];
                    o3 = ((api.r5.a) arg1).e;
                    i3 = ((int[]) o3)[i0];
                    i2 = i2 ^ i3;
                    ((int[]) o1)[i0] = i2;
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Sizes don\'t match";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.r5.a) self).i;
                    i2 = i1 / 8;
                    i1 = i1 + i2;
                    i1 = i1 + 1;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.r5.a) self).i;
                    if (i1 >= i2) { block = 8; continue; }
                case 2:
                    i2 = i1 & 7;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i2 = 32;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                case 4:
                    i2 = ((api.r5.a) self).f(i1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i2 = 88;
                    block = 7; continue;
                case 6:
                    i2 = 46;
                case 7:
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
