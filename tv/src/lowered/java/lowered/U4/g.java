package lowered.U4;

/** U4.g */
public final class g {
    /** Landroid/graphics/PointF; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.PointF.$allocate();
        ((api.android.graphics.PointF) o0).$init();
        api.U4.g.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/PointF; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        o0 = api.android.graphics.PointF.$allocate();
        i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
        i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        iA0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
        iA1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) + Float.intBitsToFloat(iA1));
        ((api.android.graphics.PointF) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA0));
        return o0;
    }

    /** b(FFF)F */
    public static float b(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits0)));
        bits0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits0)));
        return Float.intBitsToFloat(bits0);
    }

    /** c(III)I */
    public static int c(int arg1, int arg2, int arg3) throws Throwable {
        arg1 = api.java.lang.Math.min(arg3, arg1);
        arg1 = api.java.lang.Math.max(arg2, arg1);
        return arg1;
    }

    /** d(FFF)Z */
    public static int d(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (bits1 < 0) { block = 3; continue; }
                case 1:
                    bits0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2));
                    if (bits0 > 0) { block = 3; continue; }
                case 2:
                    bits0 = 1;
                    block = 4; continue;
                case 3:
                    bits0 = 0;
                    oA0 = null;
                case 4:
                    return bits0;
            }
        }
    }

    /** e(II)I */
    public static int e(int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 / arg2;
                    i1 = arg1 ^ arg2;
                    if (i1 < 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    arg1 = arg1 % arg2;
                    if (i1 != 0) { block = 6; continue; }
                case 4:
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    i0 = i0 + -1;
                case 6:
                    return i0;
            }
        }
    }

    /** f(FF)I */
    public static int f(float arg1, float arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        bits0 = (int) Float.intBitsToFloat(bits0);
        bits1 = (int) Float.intBitsToFloat(bits1);
        bits0 = api.U4.g.g(bits0, bits1);
        return bits0;
    }

    /** g(II)I */
    public static int g(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = api.U4.g.e(arg1, arg2);
        arg2 = arg2 * i0;
        arg1 = arg1 - arg2;
        return arg1;
    }

    /** h(LP4/n;Landroid/graphics/Path;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.Path) arg2).reset();
                    o0 = ((api.P4.n) arg1).b();
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    ((api.android.graphics.Path) arg2).moveTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o1 = api.U4.g.a;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    ((api.android.graphics.PointF) o1).set(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.P4.n) arg1).a();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 7; continue; }
                case 2:
                    o1 = ((api.P4.n) arg1).a();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.N4.a.class);
                    o2 = ((api.N4.a) o1).a();
                    o3 = ((api.N4.a) o1).b();
                    o1 = ((api.N4.a) o1).c();
                    o4 = api.U4.g.a;
                    i5 = ((api.android.graphics.PointF) o2).$equals(o4);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    i5 = ((api.android.graphics.PointF) o3).$equals(o1);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    ((api.android.graphics.Path) arg2).lineTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    block = 6; continue;
                case 5:
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).x);
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).y);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).x);
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).y);
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    o5 = arg2;
                    ((api.android.graphics.Path) o5).cubicTo(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                case 6:
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    ((api.android.graphics.PointF) o4).set(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    iA0 = ((api.P4.n) arg1).d();
                    if (iA0 == 0) { block = 9; continue; }
                case 8:
                    ((api.android.graphics.Path) arg2).close();
                case 9:
                    return;
            }
        }
    }

    /** i(FFF)F */
    public static float i(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits0));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits1));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits2));
        return Float.intBitsToFloat(bits0);
    }

    /** j(IIF)I */
    public static int j(int arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0;
        i0 = Float.floatToRawIntBits((float) arg1);
        arg2 = arg2 - arg1;
        arg1 = Float.floatToRawIntBits((float) arg2);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(arg1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
        arg1 = (int) Float.intBitsToFloat(i0);
        return arg1;
    }

    /** k(LN4/e;ILjava/util/List;LN4/e;LK4/k;)V */
    public static void k(Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.c) arg5).getName();
                    iA0 = ((api.N4.e) arg1).c(o0, arg2);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.K4.c) arg5).getName();
                    arg1 = ((api.N4.e) arg4).a(arg1);
                    arg1 = ((api.N4.e) arg1).i(arg5);
                    ((api.java.util.List) arg3).add(arg1);
                case 2:
                    return;
            }
        }
    }
}
