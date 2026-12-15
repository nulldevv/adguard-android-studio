package lowered.U4;

/** Utils.java (U4.h) */
public final class Utils {
    /** Ljava/lang/ThreadLocal; */
    public static Object a;
    /** Ljava/lang/ThreadLocal; */
    public static Object b;
    /** Ljava/lang/ThreadLocal; */
    public static Object c;
    /** Ljava/lang/ThreadLocal; */
    public static Object d;
    public static float e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = api.U4.Utils$a.$allocate();
        ((api.U4.Utils$a) o0).$init();
        api.U4.Utils.a = o0;
        o0 = api.U4.Utils$b.$allocate();
        ((api.U4.Utils$b) o0).$init();
        api.U4.Utils.b = o0;
        o0 = api.U4.Utils$c.$allocate();
        ((api.U4.Utils$c) o0).$init();
        api.U4.Utils.c = o0;
        o0 = api.U4.Utils$d.$allocate();
        ((api.U4.Utils$d) o0).$init();
        api.U4.Utils.d = o0;
        l0 = 4611686018427387904L;
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l0)));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l0));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
        api.U4.Utils.e = Float.intBitsToFloat(i0);
        return;
    }

    /** a(Landroid/graphics/Path;FFF)V */
    public static void a(Object arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l5 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "applyTrimPathIfNeeded";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = api.U4.Utils.a;
                    o1 = ((api.java.lang.ThreadLocal) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PathMeasure.class);
                    o2 = api.U4.Utils.b;
                    o2 = ((api.java.lang.ThreadLocal) o2).get();
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.Path.class);
                    o3 = api.U4.Utils.c;
                    o3 = ((api.java.lang.ThreadLocal) o3).get();
                    o3 = bridge.Runtime.cast(o3, api.android.graphics.Path.class);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.PathMeasure) o1).setPath(arg1, i4);
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o1).getLength());
                    i5 = 0x3f800000;
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i5));
                    i7 = 0;
                    o7 = null;
                    if (i6 != 0) { block = 3; continue; }
                case 1:
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i7));
                    if (i6 != 0) { block = 3; continue; }
                case 2:
                    api.com.airbnb.lottie.c.b(o0);
                    return;
                case 3:
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i6 < 0) { block = 22; continue; }
                case 4:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i6)));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l8 = 4576918229304087675L;
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l8));
                    if (i5 >= 0) { block = 6; continue; }
                case 5:
                    block = 22; continue;
                case 6:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i4));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(bits3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits3));
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (bits2 < 0) { block = 9; continue; }
                case 7:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (bits2 < 0) { block = 9; continue; }
                case 8:
                    bits2 = api.U4.MiscUtils.f(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits((float) bits2);
                    bits1 = api.U4.MiscUtils.f(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                case 9:
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                    if (bits2 >= 0) { block = 11; continue; }
                case 10:
                    bits2 = api.U4.MiscUtils.f(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits((float) bits2);
                case 11:
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i7));
                    if (bits2 >= 0) { block = 13; continue; }
                case 12:
                    bits1 = api.U4.MiscUtils.f(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                case 13:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(bits1));
                    if (bits2 != 0) { block = 15; continue; }
                case 14:
                    ((api.android.graphics.Path) arg1).reset();
                    api.com.airbnb.lottie.c.b(o0);
                    return;
                case 15:
                    if (bits2 < 0) { block = 17; continue; }
                case 16:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                case 17:
                    ((api.android.graphics.Path) o2).reset();
                    bits2 = 1;
                    ((api.android.graphics.PathMeasure) o1).getSegment(Float.intBitsToFloat(i5), Float.intBitsToFloat(bits1), o2, bits2);
                    bits3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (bits3 <= 0) { block = 19; continue; }
                case 18:
                    ((api.android.graphics.Path) o3).reset();
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) % Float.intBitsToFloat(i4));
                    ((api.android.graphics.PathMeasure) o1).getSegment(Float.intBitsToFloat(i7), Float.intBitsToFloat(bits1), o3, bits2);
                    ((api.android.graphics.Path) o2).addPath(o3);
                    block = 21; continue;
                case 19:
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                    if (bits1 >= 0) { block = 21; continue; }
                case 20:
                    ((api.android.graphics.Path) o3).reset();
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4));
                    ((api.android.graphics.PathMeasure) o1).getSegment(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4), o3, bits2);
                    ((api.android.graphics.Path) o2).addPath(o3);
                case 21:
                    ((api.android.graphics.Path) arg1).set(o2);
                    api.com.airbnb.lottie.c.b(o0);
                    return;
                case 22:
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }

    /** b(Landroid/graphics/Path;LK4/u;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.K4.TrimPathContent) arg2).k();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.K4.TrimPathContent) arg2).i();
                    o0 = bridge.Runtime.cast(o0, api.L4.FloatKeyframeAnimation.class);
                    i0 = Float.floatToRawIntBits(((api.L4.FloatKeyframeAnimation) o0).p());
                    o1 = ((api.K4.TrimPathContent) arg2).f();
                    o1 = bridge.Runtime.cast(o1, api.L4.FloatKeyframeAnimation.class);
                    i1 = Float.floatToRawIntBits(((api.L4.FloatKeyframeAnimation) o1).p());
                    arg2 = ((api.K4.TrimPathContent) arg2).g();
                    arg2 = bridge.Runtime.cast(arg2, api.L4.FloatKeyframeAnimation.class);
                    iA1 = Float.floatToRawIntBits(((api.L4.FloatKeyframeAnimation) arg2).p());
                    i2 = 0x42c80000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = 0x43b40000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    api.U4.Utils.a(arg1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                case 4:
                    return;
            }
        }
    }

    /** c(Ljava/io/Closeable;)V */
    public static void c(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    try {
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    throw (Throwable) arg1;
                case 4:
                    return;
            }
        }
    }

    /** d(Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;Landroid/graphics/PointF;)Landroid/graphics/Path; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o7).$init();
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                    ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (arg3 == null) { block = 5; continue; }
                case 1:
                    if (arg4 == null) { block = 5; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg3).length());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg4).length());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg3).x);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    iA0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg3).y);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) + Float.intBitsToFloat(iA2));
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    iA0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg4).x);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(iA0));
                    i6 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                    iA0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg4).y);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(iA0));
                    o0 = o7;
                    ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    block = 6; continue;
                case 5:
                    iA0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).x);
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg2).y);
                    ((api.android.graphics.Path) o7).lineTo(Float.intBitsToFloat(iA0), Float.intBitsToFloat(iA1));
                case 6:
                    return o7;
            }
        }
    }

    /** e()F */
    public static float e() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.android.content.res.Resources.getSystem();
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i0 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o0).density);
        return Float.intBitsToFloat(i0);
    }

    /** f(Landroid/content/Context;)F */
    public static float f(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        arg1 = ((api.android.content.Context) arg1).getContentResolver();
        o0 = "animator_duration_scale";
        i1 = 0x3f800000;
        iA0 = Float.floatToRawIntBits(api.android.provider.Settings$Global.getFloat(arg1, o0, Float.intBitsToFloat(i1)));
        return Float.intBitsToFloat(iA0);
    }

    /** g(Landroid/graphics/Matrix;)F */
    public static float g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        long l0 = 0L, l2 = 0L;
        o0 = api.U4.Utils.d;
        o0 = ((api.java.lang.ThreadLocal) o0).get();
        o0 = bridge.Runtime.cast(o0, float[].class);
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        i3 = 1;
        ((float[]) o0)[i3] = Float.intBitsToFloat(i2);
        i2 = Float.floatToRawIntBits(api.U4.Utils.e);
        i4 = 2;
        ((float[]) o0)[i4] = Float.intBitsToFloat(i2);
        i5 = 3;
        ((float[]) o0)[i5] = Float.intBitsToFloat(i2);
        ((api.android.graphics.Matrix) arg1).mapPoints(o0);
        iA0 = Float.floatToRawIntBits(((float[]) o0)[i4]);
        i1 = Float.floatToRawIntBits(((float[]) o0)[i1]);
        iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) - Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((float[]) o0)[i5]);
        i0 = Float.floatToRawIntBits(((float[]) o0)[i3]);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA0));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0)));
        iA0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(iA0);
    }

    /** h(Landroid/graphics/Matrix;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U4.Utils.d;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, float[].class);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
                    i3 = 1;
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i2);
                    i2 = 0x471212bb;
                    i4 = 2;
                    ((float[]) o0)[i4] = Float.intBitsToFloat(i2);
                    i2 = 0x471a973c;
                    i5 = 3;
                    ((float[]) o0)[i5] = Float.intBitsToFloat(i2);
                    ((api.android.graphics.Matrix) arg1).mapPoints(o0);
                    iA0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i2));
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = Float.floatToRawIntBits(((float[]) o0)[i3]);
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i5]);
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i0));
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                case 3:
                    return i1;
            }
        }
    }

    /** i(FFFF)I */
    public static int i(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 527;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits0));
                    bits0 = (int) Float.intBitsToFloat(i1);
                    block = 3; continue;
                case 2:
                    bits0 = 17;
                case 3:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    bits0 = bits0 * 31;
                    bits0 = Float.floatToRawIntBits((float) bits0);
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits1));
                    bits0 = (int) Float.intBitsToFloat(bits0);
                case 5:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits1 == 0) { block = 7; continue; }
                case 6:
                    bits0 = bits0 * 31;
                    bits0 = Float.floatToRawIntBits((float) bits0);
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits2));
                    bits0 = (int) Float.intBitsToFloat(bits0);
                case 7:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (bits1 == 0) { block = 9; continue; }
                case 8:
                    bits0 = bits0 * 31;
                    bits0 = Float.floatToRawIntBits((float) bits0);
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits3));
                    bits0 = (int) Float.intBitsToFloat(bits0);
                case 9:
                    return bits0;
            }
        }
    }

    /** j(IIIIII)Z */
    public static int j(int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 >= arg4) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 1;
                    if (arg1 <= arg4) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    if (arg2 >= arg5) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    if (arg2 <= arg5) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    if (arg3 < arg6) { block = 10; continue; }
                case 9:
                    i0 = i1;
                case 10:
                    return i0;
            }
        }
    }

    /** k(Ljava/lang/Throwable;)Z */
    public static int k(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.net.SocketException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    i0 = (arg1 instanceof api.java.nio.channels.ClosedChannelException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 2:
                    i0 = (arg1 instanceof api.java.io.InterruptedIOException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 3:
                    i0 = (arg1 instanceof api.java.net.ProtocolException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 4:
                    i0 = (arg1 instanceof api.javax.net.ssl.SSLException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 5:
                    i0 = (arg1 instanceof api.java.net.UnknownHostException ? 1 : 0);
                    if (i0 != 0) { block = 9; continue; }
                case 6:
                    iA0 = (arg1 instanceof api.java.net.UnknownServiceException ? 1 : 0);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    block = 10; continue;
                case 9:
                    iA0 = 1;
                case 10:
                    return iA0;
            }
        }
    }

    /** l(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap; */
    public static Object l(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    if (i0 != arg2) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    if (i0 != arg3) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    i0 = 1;
                    oA1 = api.android.graphics.Bitmap.createScaledBitmap(arg1, arg2, arg3, i0);
                    ((api.android.graphics.Bitmap) arg1).recycle();
                    return oA1;
            }
        }
    }

    /** m(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;)V */
    public static void m(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = 31;
        api.U4.Utils.n(arg1, arg2, arg3, i0);
        return;
    }

    /** n(Landroid/graphics/Canvas;Landroid/graphics/RectF;Landroid/graphics/Paint;I)V */
    public static void n(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA3 = null;
        oA3 = "Utils#saveLayer";
        api.com.airbnb.lottie.c.a(oA3);
        ((api.android.graphics.Canvas) arg1).saveLayer(arg2, arg3);
        api.com.airbnb.lottie.c.b(oA3);
        return;
    }
}
