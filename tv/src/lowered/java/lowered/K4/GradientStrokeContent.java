package lowered.K4;

/** GradientStrokeContent.java (K4.i) */
public final class GradientStrokeContent {
    /** LL4/a; */
    public Object A;
    /** LL4/q; */
    public Object B;
    public String r;
    public boolean s;
    /** Landroidx/collection/LongSparseArray; */
    public Object t;
    /** Landroidx/collection/LongSparseArray; */
    public Object u;
    /** Landroid/graphics/RectF; */
    public Object v;
    /** LP4/g; */
    public Object w;
    public int x;
    /** LL4/a; */
    public Object y;
    /** LL4/a; */
    public Object z;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i6 = 0, iA1 = 0;
        o0 = ((api.P4.GradientStroke) arg3).b();
        o4 = ((api.P4.ShapeStroke$b) o0).toPaintCap();
        o0 = ((api.P4.GradientStroke) arg3).g();
        o5 = ((api.P4.ShapeStroke$c) o0).toPaintJoin();
        i6 = Float.floatToRawIntBits(((api.P4.GradientStroke) arg3).i());
        o7 = ((api.P4.GradientStroke) arg3).k();
        o8 = ((api.P4.GradientStroke) arg3).m();
        o9 = ((api.P4.GradientStroke) arg3).h();
        o10 = ((api.P4.GradientStroke) arg3).c();
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.K4.BaseStrokeContent) o1).$init(o2, o3, o4, o5, Float.intBitsToFloat(i6), o7, o8, o9, o10);
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        ((api.androidx.collection.LongSparseArray) o0).$init();
        ((api.K4.GradientStrokeContent) self).t = o0;
        o0 = api.androidx.collection.LongSparseArray.$allocate();
        ((api.androidx.collection.LongSparseArray) o0).$init();
        ((api.K4.GradientStrokeContent) self).u = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.K4.GradientStrokeContent) self).v = o0;
        o0 = ((api.P4.GradientStroke) arg3).j();
        ((api.K4.GradientStrokeContent) self).r = o0;
        o0 = ((api.P4.GradientStroke) arg3).f();
        ((api.K4.GradientStrokeContent) self).w = o0;
        i0 = ((api.P4.GradientStroke) arg3).n();
        ((api.K4.GradientStrokeContent) self).s = i0;
        arg1 = ((api.com.airbnb.lottie.LottieDrawable) arg1).G();
        iA1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) arg1).d());
        i0 = 0x42000000;
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
        iA1 = (int) Float.intBitsToFloat(iA1);
        ((api.K4.GradientStrokeContent) self).x = iA1;
        arg1 = ((api.P4.GradientStroke) arg3).e();
        arg1 = ((api.O4.AnimatableGradientColorValue) arg1).m();
        ((api.K4.GradientStrokeContent) self).y = arg1;
        ((api.L4.BaseKeyframeAnimation) arg1).a(self);
        ((api.Q4.BaseLayer) arg2).i(arg1);
        arg1 = ((api.P4.GradientStroke) arg3).l();
        arg1 = ((api.O4.AnimatablePointValue) arg1).m();
        ((api.K4.GradientStrokeContent) self).z = arg1;
        ((api.L4.BaseKeyframeAnimation) arg1).a(self);
        ((api.Q4.BaseLayer) arg2).i(arg1);
        arg1 = ((api.P4.GradientStroke) arg3).d();
        arg1 = ((api.O4.AnimatablePointValue) arg1).m();
        ((api.K4.GradientStrokeContent) self).A = arg1;
        ((api.L4.BaseKeyframeAnimation) arg1).a(self);
        ((api.Q4.BaseLayer) arg2).i(arg1);
        return;
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.K4.BaseStrokeContent) self).$parent$g(arg1, arg2);
                    o0 = api.com.airbnb.lottie.LottieProperty.L;
                    if (arg1 != o0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.K4.GradientStrokeContent) self).B;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.K4.BaseStrokeContent) self).f;
                    ((api.Q4.BaseLayer) o0).G(arg1);
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.K4.GradientStrokeContent) self).B = arg1;
                    block = 6; continue;
                case 5:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.K4.GradientStrokeContent) self).B = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.BaseStrokeContent) self).f;
                    arg2 = ((api.K4.GradientStrokeContent) self).B;
                    ((api.Q4.BaseLayer) arg1).i(arg2);
                case 6:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.GradientStrokeContent) self).r;
        return o0;
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K4.GradientStrokeContent) self).s;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.K4.GradientStrokeContent) self).v;
                    i1 = 0;
                    o1 = null;
                    ((api.K4.BaseStrokeContent) self).e(o0, arg2, i1);
                    o0 = ((api.K4.GradientStrokeContent) self).w;
                    o1 = api.P4.GradientType.LINEAR;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.K4.GradientStrokeContent) self).l();
                    block = 5; continue;
                case 4:
                    o0 = ((api.K4.GradientStrokeContent) self).m();
                case 5:
                    ((api.android.graphics.Shader) o0).setLocalMatrix(arg2);
                    o1 = ((api.K4.BaseStrokeContent) self).i;
                    ((api.android.graphics.Paint) o1).setShader(o0);
                    ((api.K4.BaseStrokeContent) self).$parent$h(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** j([I)[I */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.GradientStrokeContent) self).B;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.L4.ValueCallbackKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer[].class);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 4; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i3 >= i1) { block = 7; continue; }
                case 3:
                    o1 = ((Object[]) o0)[i3];
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((int[]) arg1)[i3] = i1;
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    arg1 = new int[iA1];
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i3 >= i1) { block = 7; continue; }
                case 6:
                    o1 = ((Object[]) o0)[i3];
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    ((int[]) arg1)[i3] = i1;
                    i3 = i3 + 1;
                    block = 5; continue;
                case 7:
                    return arg1;
            }
        }
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.GradientStrokeContent) self).z;
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) o0).f());
                    i1 = ((api.K4.GradientStrokeContent) self).x;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    o1 = ((api.K4.GradientStrokeContent) self).A;
                    i1 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) o1).f());
                    i2 = ((api.K4.GradientStrokeContent) self).x;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    o2 = ((api.K4.GradientStrokeContent) self).y;
                    i2 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) o2).f());
                    i3 = ((api.K4.GradientStrokeContent) self).x;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i3 = 527;
                    i3 = i3 * i0;
                    block = 3; continue;
                case 2:
                    i3 = 17;
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i3 = i3 * 31;
                    i3 = i3 * i1;
                case 5:
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    i3 = i3 * 31;
                    i3 = i3 * i2;
                case 7:
                    return i3;
            }
        }
    }

    /** l()Landroid/graphics/LinearGradient; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K4.GradientStrokeContent) self).k();
                    o1 = ((api.K4.GradientStrokeContent) self).t;
                    l2 = (long) i0;
                    o0 = ((api.androidx.collection.LongSparseArray) o1).get(l2);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.LinearGradient.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.K4.GradientStrokeContent) self).z;
                    o0 = ((api.L4.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    o1 = ((api.K4.GradientStrokeContent) self).A;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o4 = ((api.K4.GradientStrokeContent) self).y;
                    o4 = ((api.L4.BaseKeyframeAnimation) o4).h();
                    o4 = bridge.Runtime.cast(o4, api.P4.GradientColor.class);
                    o5 = ((api.P4.GradientColor) o4).a();
                    o11 = ((api.K4.GradientStrokeContent) self).j(o5);
                    o12 = ((api.P4.GradientColor) o4).b();
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    o0 = api.android.graphics.LinearGradient.$allocate();
                    o13 = api.android.graphics.Shader$TileMode.CLAMP;
                    o6 = o0;
                    ((api.android.graphics.LinearGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), o11, o12, o13);
                    o1 = ((api.K4.GradientStrokeContent) self).t;
                    ((api.androidx.collection.LongSparseArray) o1).put(l2, o0);
                    return o0;
            }
        }
    }

    /** m()Landroid/graphics/RadialGradient; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K4.GradientStrokeContent) self).k();
                    o1 = ((api.K4.GradientStrokeContent) self).u;
                    l2 = (long) i0;
                    o0 = ((api.androidx.collection.LongSparseArray) o1).get(l2);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.RadialGradient.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.K4.GradientStrokeContent) self).z;
                    o0 = ((api.L4.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    o1 = ((api.K4.GradientStrokeContent) self).A;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o4 = ((api.K4.GradientStrokeContent) self).y;
                    o4 = ((api.L4.BaseKeyframeAnimation) o4).h();
                    o4 = bridge.Runtime.cast(o4, api.P4.GradientColor.class);
                    o5 = ((api.P4.GradientColor) o4).a();
                    o10 = ((api.K4.GradientStrokeContent) self).j(o5);
                    o11 = ((api.P4.GradientColor) o4).b();
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i7));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i8));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l4), Double.longBitsToDouble(l0)));
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    o0 = api.android.graphics.RadialGradient.$allocate();
                    o12 = api.android.graphics.Shader$TileMode.CLAMP;
                    o6 = o0;
                    ((api.android.graphics.RadialGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10, o11, o12);
                    o1 = ((api.K4.GradientStrokeContent) self).u;
                    ((api.androidx.collection.LongSparseArray) o1).put(l2, o0);
                    return o0;
            }
        }
    }
}
