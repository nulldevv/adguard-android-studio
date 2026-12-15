package lowered.U5;

/** BaseLayer.java (U5.b) */
public abstract class BaseLayer {
    /** Landroid/graphics/Paint; */
    public Object A;
    public float B;
    /** Landroid/graphics/BlurMaskFilter; */
    public Object C;
    /** Landroid/graphics/Path; */
    public Object a;
    /** Landroid/graphics/Matrix; */
    public Object b;
    /** Landroid/graphics/Matrix; */
    public Object c;
    /** Landroid/graphics/Paint; */
    public Object d;
    /** Landroid/graphics/Paint; */
    public Object e;
    /** Landroid/graphics/Paint; */
    public Object f;
    /** Landroid/graphics/Paint; */
    public Object g;
    /** Landroid/graphics/Paint; */
    public Object h;
    /** Landroid/graphics/RectF; */
    public Object i;
    /** Landroid/graphics/RectF; */
    public Object j;
    /** Landroid/graphics/RectF; */
    public Object k;
    /** Landroid/graphics/RectF; */
    public Object l;
    /** Landroid/graphics/RectF; */
    public Object m;
    public String n;
    /** Landroid/graphics/Matrix; */
    public Object o;
    /** Lcom/airbnb/lottie/D; */
    public Object p;
    /** LU5/e; */
    public Object q;
    /** LP5/h; */
    public Object r;
    /** LP5/d; */
    public Object s;
    /** LU5/b; */
    public Object t;
    /** LU5/b; */
    public Object u;
    /** Ljava/util/List; */
    public Object v;
    /** Ljava/util/List; */
    public Object w;
    /** LP5/p; */
    public Object x;
    public boolean y;
    public boolean z;

    /** t(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public abstract void t(Object arg1, Object arg2, int arg3);

    /** <init>(Lcom/airbnb/lottie/D;LU5/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.U5.BaseLayer) self).a = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.U5.BaseLayer) self).b = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.U5.BaseLayer) self).c = o0;
                    o0 = api.N5.LPaint.$allocate();
                    i1 = 1;
                    ((api.N5.LPaint) o0).$init(i1);
                    ((api.U5.BaseLayer) self).d = o0;
                    o0 = api.N5.LPaint.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.DST_IN;
                    ((api.N5.LPaint) o0).$init(i1, o2);
                    ((api.U5.BaseLayer) self).e = o0;
                    o0 = api.N5.LPaint.$allocate();
                    o3 = api.android.graphics.PorterDuff$Mode.DST_OUT;
                    ((api.N5.LPaint) o0).$init(i1, o3);
                    ((api.U5.BaseLayer) self).f = o0;
                    o0 = api.N5.LPaint.$allocate();
                    ((api.N5.LPaint) o0).$init(i1);
                    ((api.U5.BaseLayer) self).g = o0;
                    o4 = api.N5.LPaint.$allocate();
                    o5 = api.android.graphics.PorterDuff$Mode.CLEAR;
                    ((api.N5.LPaint) o4).$init(o5);
                    ((api.U5.BaseLayer) self).h = o4;
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init();
                    ((api.U5.BaseLayer) self).i = o4;
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init();
                    ((api.U5.BaseLayer) self).j = o4;
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init();
                    ((api.U5.BaseLayer) self).k = o4;
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init();
                    ((api.U5.BaseLayer) self).l = o4;
                    o4 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o4).$init();
                    ((api.U5.BaseLayer) self).m = o4;
                    o4 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o4).$init();
                    ((api.U5.BaseLayer) self).o = o4;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.U5.BaseLayer) self).w = o4;
                    ((api.U5.BaseLayer) self).y = i1;
                    i1 = 0;
                    o1 = null;
                    ((api.U5.BaseLayer) self).B = Float.intBitsToFloat(i1);
                    ((api.U5.BaseLayer) self).p = arg1;
                    ((api.U5.BaseLayer) self).q = arg2;
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = ((api.U5.Layer) arg2).i();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    o1 = "#draw";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.U5.BaseLayer) self).n = arg1;
                    arg1 = ((api.U5.Layer) arg2).h();
                    o1 = api.U5.Layer$b.INVERT;
                    if (arg1 != o1) { block = 2; continue; }
                case 1:
                    arg1 = api.android.graphics.PorterDuffXfermode.$allocate();
                    ((api.android.graphics.PorterDuffXfermode) arg1).$init(o3);
                    ((api.android.graphics.Paint) o0).setXfermode(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = api.android.graphics.PorterDuffXfermode.$allocate();
                    ((api.android.graphics.PorterDuffXfermode) arg1).$init(o2);
                    ((api.android.graphics.Paint) o0).setXfermode(arg1);
                case 3:
                    arg1 = ((api.U5.Layer) arg2).w();
                    arg1 = ((api.S5.AnimatableTransform) arg1).b();
                    ((api.U5.BaseLayer) self).x = arg1;
                    ((api.P5.TransformKeyframeAnimation) arg1).b(self);
                    arg1 = ((api.U5.Layer) arg2).g();
                    if (arg1 == null) { block = 11; continue; }
                case 4:
                    arg1 = ((api.U5.Layer) arg2).g();
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 != 0) { block = 11; continue; }
                case 5:
                    arg1 = api.P5.MaskKeyframeAnimation.$allocate();
                    arg2 = ((api.U5.Layer) arg2).g();
                    ((api.P5.MaskKeyframeAnimation) arg1).$init(arg2);
                    ((api.U5.BaseLayer) self).r = arg1;
                    arg1 = ((api.P5.MaskKeyframeAnimation) arg1).a();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 6:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.P5.BaseKeyframeAnimation.class);
                    ((api.P5.BaseKeyframeAnimation) arg2).a(self);
                    block = 6; continue;
                case 8:
                    arg1 = ((api.U5.BaseLayer) self).r;
                    arg1 = ((api.P5.MaskKeyframeAnimation) arg1).c();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 9:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.P5.BaseKeyframeAnimation.class);
                    ((api.U5.BaseLayer) self).i(arg2);
                    ((api.P5.BaseKeyframeAnimation) arg2).a(self);
                    block = 9; continue;
                case 11:
                    ((api.U5.BaseLayer) self).N();
                    return;
            }
        }
    }

    /** f(LU5/b;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.U5.BaseLayer) arg1).E();
        return;
    }

    /** u(LU5/c;LU5/e;Lcom/airbnb/lottie/D;Lcom/airbnb/lottie/h;)LU5/b; */
    public static Object u(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U5.BaseLayer$a.a;
                    o1 = ((api.U5.Layer) arg2).f();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "Unknown layer type ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg2 = ((api.U5.Layer) arg2).f();
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.Y5.Logger.c(arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = api.U5.TextLayer.$allocate();
                    ((api.U5.TextLayer) arg1).$init(arg3, arg2);
                    return arg1;
                case 3:
                    arg1 = api.U5.NullLayer.$allocate();
                    ((api.U5.NullLayer) arg1).$init(arg3, arg2);
                    return arg1;
                case 4:
                    arg1 = api.U5.ImageLayer.$allocate();
                    ((api.U5.ImageLayer) arg1).$init(arg3, arg2);
                    return arg1;
                case 5:
                    arg1 = api.U5.SolidLayer.$allocate();
                    ((api.U5.SolidLayer) arg1).$init(arg3, arg2);
                    return arg1;
                case 6:
                    arg1 = api.U5.CompositionLayer.$allocate();
                    o0 = ((api.U5.Layer) arg2).m();
                    o0 = ((api.com.airbnb.lottie.LottieComposition) arg4).o(o0);
                    ((api.U5.CompositionLayer) arg1).$init(arg3, arg2, o0, arg4);
                    return arg1;
                case 7:
                    arg4 = api.U5.ShapeLayer.$allocate();
                    ((api.U5.ShapeLayer) arg4).$init(arg3, arg2, arg1);
                    return arg4;
            }
        }
    }

    /** A()Z */
    public static int A(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).t;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** B(Landroid/graphics/RectF;Landroid/graphics/Matrix;)V */
    public static void B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).k;
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    i0 = ((api.U5.BaseLayer) self).z();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U5.BaseLayer) self).r;
                    o0 = ((api.P5.MaskKeyframeAnimation) o0).b();
                    i0 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i0) { block = 18; continue; }
                case 4:
                    o4 = ((api.U5.BaseLayer) self).r;
                    o4 = ((api.P5.MaskKeyframeAnimation) o4).b();
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.T5.Mask.class);
                    o5 = ((api.U5.BaseLayer) self).r;
                    o5 = ((api.P5.MaskKeyframeAnimation) o5).a();
                    o5 = ((api.java.util.List) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.P5.BaseKeyframeAnimation.class);
                    o5 = ((api.P5.BaseKeyframeAnimation) o5).h();
                    o5 = bridge.Runtime.cast(o5, api.android.graphics.Path.class);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    o6 = ((api.U5.BaseLayer) self).a;
                    ((api.android.graphics.Path) o6).set(o5);
                    o5 = ((api.U5.BaseLayer) self).a;
                    ((api.android.graphics.Path) o5).transform(arg2);
                    o5 = api.U5.BaseLayer$a.b;
                    o6 = ((api.T5.Mask) o4).a();
                    i6 = ((api.java.lang.Enum) o6).ordinal();
                    i5 = ((int[]) o5)[i6];
                    i6 = 1;
                    if (i5 == i6) { block = 17; continue; }
                case 7:
                    i6 = 2;
                    if (i5 == i6) { block = 17; continue; }
                case 8:
                    i6 = 3;
                    if (i5 == i6) { block = 11; continue; }
                case 9:
                    i6 = 4;
                    if (i5 == i6) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    i4 = ((api.T5.Mask) o4).d();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o4 = ((api.U5.BaseLayer) self).a;
                    o5 = ((api.U5.BaseLayer) self).m;
                    ((api.android.graphics.Path) o4).computeBounds(o5, i2);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    o4 = ((api.U5.BaseLayer) self).k;
                    o5 = ((api.U5.BaseLayer) self).m;
                    ((api.android.graphics.RectF) o4).set(o5);
                    block = 16; continue;
                case 15:
                    o4 = ((api.U5.BaseLayer) self).k;
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).left);
                    o6 = ((api.U5.BaseLayer) self).m;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) o6).left);
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)));
                    o6 = ((api.U5.BaseLayer) self).k;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) o6).top);
                    o7 = ((api.U5.BaseLayer) self).m;
                    i7 = Float.floatToRawIntBits(((api.android.graphics.RectF) o7).top);
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)));
                    o7 = ((api.U5.BaseLayer) self).k;
                    i7 = Float.floatToRawIntBits(((api.android.graphics.RectF) o7).right);
                    o8 = ((api.U5.BaseLayer) self).m;
                    i8 = Float.floatToRawIntBits(((api.android.graphics.RectF) o8).right);
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)));
                    o8 = ((api.U5.BaseLayer) self).k;
                    i8 = Float.floatToRawIntBits(((api.android.graphics.RectF) o8).bottom);
                    o9 = ((api.U5.BaseLayer) self).m;
                    i9 = Float.floatToRawIntBits(((api.android.graphics.RectF) o9).bottom);
                    i8 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                    ((api.android.graphics.RectF) o4).set(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                case 16:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 17:
                    return;
                case 18:
                    arg2 = ((api.U5.BaseLayer) self).k;
                    iA2 = ((api.android.graphics.RectF) arg1).intersect(arg2);
                    if (iA2 != 0) { block = 20; continue; }
                case 19:
                    ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                case 20:
                    return;
            }
        }
    }

    /** C(Landroid/graphics/RectF;Landroid/graphics/Matrix;)V */
    public static void C(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U5.BaseLayer) self).A();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U5.BaseLayer) self).q;
                    o0 = ((api.U5.Layer) o0).h();
                    o1 = api.U5.Layer$b.INVERT;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.U5.BaseLayer) self).l;
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    o0 = ((api.U5.BaseLayer) self).t;
                    o2 = ((api.U5.BaseLayer) self).l;
                    i3 = 1;
                    ((api.U5.BaseLayer) o0).e(o2, arg2, i3);
                    arg2 = ((api.U5.BaseLayer) self).l;
                    iA2 = ((api.android.graphics.RectF) arg1).intersect(arg2);
                    if (iA2 != 0) { block = 6; continue; }
                case 5:
                    ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                case 6:
                    return;
            }
        }
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).p;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).s;
                    i0 = Float.floatToRawIntBits(((api.P5.FloatKeyframeAnimation) o0).p());
                    i1 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.U5.BaseLayer) self).M(i0);
                    return;
            }
        }
    }

    /** F(F)V */
    public static void F(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        o0 = ((api.U5.BaseLayer) self).p;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) o0).G();
        o0 = ((api.com.airbnb.lottie.LottieComposition) o0).n();
        o1 = ((api.U5.BaseLayer) self).q;
        o1 = ((api.U5.Layer) o1).i();
        ((api.com.airbnb.lottie.PerformanceTracker) o0).a(o1, Float.intBitsToFloat(bits1));
        return;
    }

    /** G(LP5/a;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).w;
        ((api.java.util.List) o0).remove(arg1);
        return;
    }

    /** H(LR5/e;ILjava/util/List;LR5/e;)V */
    public static void H(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        return;
    }

    /** I(LU5/b;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        ((api.U5.BaseLayer) self).t = arg1;
        return;
    }

    /** J(Z)V */
    public static void J(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.U5.BaseLayer) self).A;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.N5.LPaint.$allocate();
                    ((api.N5.LPaint) o0).$init();
                    ((api.U5.BaseLayer) self).A = o0;
                case 3:
                    ((api.U5.BaseLayer) self).z = arg1;
                    return;
            }
        }
    }

    /** K(LU5/b;)V */
    public static void K(Object self, Object arg1) throws Throwable {
        ((api.U5.BaseLayer) self).u = arg1;
        return;
    }

    /** L(F)V */
    public static void L(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).x;
                    ((api.P5.TransformKeyframeAnimation) o0).j(Float.intBitsToFloat(bits1));
                    o0 = ((api.U5.BaseLayer) self).r;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = i1;
                case 2:
                    o2 = ((api.U5.BaseLayer) self).r;
                    o2 = ((api.P5.MaskKeyframeAnimation) o2).a();
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.U5.BaseLayer) self).r;
                    o2 = ((api.P5.MaskKeyframeAnimation) o2).a();
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.P5.BaseKeyframeAnimation.class);
                    ((api.P5.BaseKeyframeAnimation) o2).m(Float.intBitsToFloat(bits1));
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.U5.BaseLayer) self).s;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.P5.BaseKeyframeAnimation) o0).m(Float.intBitsToFloat(bits1));
                case 6:
                    o0 = ((api.U5.BaseLayer) self).t;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.U5.BaseLayer) o0).L(Float.intBitsToFloat(bits1));
                case 8:
                    o0 = ((api.U5.BaseLayer) self).w;
                    i0 = ((api.java.util.List) o0).size();
                    if (i1 >= i0) { block = 10; continue; }
                case 9:
                    o0 = ((api.U5.BaseLayer) self).w;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.P5.BaseKeyframeAnimation.class);
                    ((api.P5.BaseKeyframeAnimation) o0).m(Float.intBitsToFloat(bits1));
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** M(Z)V */
    public static void M(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U5.BaseLayer) self).y;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.U5.BaseLayer) self).y = arg1;
                    ((api.U5.BaseLayer) self).D();
                case 2:
                    return;
            }
        }
    }

    /** N()V */
    public static void N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).q;
                    o0 = ((api.U5.Layer) o0).e();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.P5.FloatKeyframeAnimation.$allocate();
                    o2 = ((api.U5.BaseLayer) self).q;
                    o2 = ((api.U5.Layer) o2).e();
                    ((api.P5.FloatKeyframeAnimation) o0).$init(o2);
                    ((api.U5.BaseLayer) self).s = o0;
                    ((api.P5.BaseKeyframeAnimation) o0).l();
                    o0 = ((api.U5.BaseLayer) self).s;
                    o2 = api.U5.a.$allocate();
                    ((api.U5.a) o2).$init(self);
                    ((api.P5.BaseKeyframeAnimation) o0).a(o2);
                    o0 = ((api.U5.BaseLayer) self).s;
                    o0 = ((api.P5.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    i2 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    ((api.U5.BaseLayer) self).M(i1);
                    o0 = ((api.U5.BaseLayer) self).s;
                    ((api.U5.BaseLayer) self).i(o0);
                    block = 6; continue;
                case 5:
                    ((api.U5.BaseLayer) self).M(i1);
                case 6:
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        ((api.U5.BaseLayer) self).D();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** c(LR5/e;ILjava/util/List;LR5/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).t;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.U5.BaseLayer) o0).getName();
                    o0 = ((api.R5.KeyPath) arg4).a(o0);
                    o1 = ((api.U5.BaseLayer) self).t;
                    o1 = ((api.U5.BaseLayer) o1).getName();
                    i1 = ((api.R5.KeyPath) arg1).c(o1, arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.U5.BaseLayer) self).t;
                    o1 = ((api.R5.KeyPath) o0).i(o1);
                    ((api.java.util.List) arg3).add(o1);
                case 3:
                    o1 = ((api.U5.BaseLayer) self).getName();
                    i1 = ((api.R5.KeyPath) arg1).h(o1, arg2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.U5.BaseLayer) self).t;
                    o1 = ((api.U5.BaseLayer) o1).getName();
                    i1 = ((api.R5.KeyPath) arg1).e(o1, arg2);
                    i1 = i1 + arg2;
                    o2 = ((api.U5.BaseLayer) self).t;
                    ((api.U5.BaseLayer) o2).H(arg1, i1, arg3, o0);
                case 5:
                    o0 = ((api.U5.BaseLayer) self).getName();
                    i0 = ((api.R5.KeyPath) arg1).g(o0, arg2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = "__container";
                    o1 = ((api.U5.BaseLayer) self).getName();
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.U5.BaseLayer) self).getName();
                    arg4 = ((api.R5.KeyPath) arg4).a(o0);
                    o0 = ((api.U5.BaseLayer) self).getName();
                    i0 = ((api.R5.KeyPath) arg1).c(o0, arg2);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.R5.KeyPath) arg4).i(self);
                    ((api.java.util.List) arg3).add(o0);
                case 10:
                    o0 = ((api.U5.BaseLayer) self).getName();
                    i0 = ((api.R5.KeyPath) arg1).h(o0, arg2);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.U5.BaseLayer) self).getName();
                    i0 = ((api.R5.KeyPath) arg1).e(o0, arg2);
                    arg2 = arg2 + i0;
                    ((api.U5.BaseLayer) self).H(arg1, arg2, arg3, arg4);
                case 12:
                    return;
            }
        }
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U5.BaseLayer) self).i;
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    ((api.U5.BaseLayer) self).r();
                    arg1 = ((api.U5.BaseLayer) self).o;
                    ((api.android.graphics.Matrix) arg1).set(arg2);
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    arg1 = ((api.U5.BaseLayer) self).v;
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    iA1 = ((api.java.util.List) arg1).size();
                    iA1 = iA1 + -1;
                case 3:
                    if (iA1 < 0) { block = 7; continue; }
                case 4:
                    arg2 = ((api.U5.BaseLayer) self).o;
                    oA3 = ((api.U5.BaseLayer) self).v;
                    oA3 = ((api.java.util.List) oA3).get(iA1);
                    oA3 = bridge.Runtime.cast(oA3, api.U5.BaseLayer.class);
                    oA3 = ((api.U5.BaseLayer) oA3).x;
                    oA3 = ((api.P5.TransformKeyframeAnimation) oA3).f();
                    ((api.android.graphics.Matrix) arg2).preConcat(oA3);
                    iA1 = iA1 + -1;
                    block = 3; continue;
                case 5:
                    arg1 = ((api.U5.BaseLayer) self).u;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg2 = ((api.U5.BaseLayer) self).o;
                    arg1 = ((api.U5.BaseLayer) arg1).x;
                    arg1 = ((api.P5.TransformKeyframeAnimation) arg1).f();
                    ((api.android.graphics.Matrix) arg2).preConcat(arg1);
                case 7:
                    arg1 = ((api.U5.BaseLayer) self).o;
                    arg2 = ((api.U5.BaseLayer) self).x;
                    arg2 = ((api.P5.TransformKeyframeAnimation) arg2).f();
                    ((api.android.graphics.Matrix) arg1).preConcat(arg2);
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LZ5/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).x;
        ((api.P5.TransformKeyframeAnimation) o0).c(arg1, arg2);
        return;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).q;
        o0 = ((api.U5.Layer) o0).i();
        return o0;
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).n;
                    api.com.airbnb.lottie.c.a(o0);
                    i0 = ((api.U5.BaseLayer) self).y;
                    if (i0 == 0) { block = 27; continue; }
                case 1:
                    o0 = ((api.U5.BaseLayer) self).q;
                    i0 = ((api.U5.Layer) o0).x();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 27; continue;
                case 3:
                    ((api.U5.BaseLayer) self).r();
                    o0 = "Layer#parentMatrix";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.U5.BaseLayer) self).b;
                    ((api.android.graphics.Matrix) o1).reset();
                    o1 = ((api.U5.BaseLayer) self).b;
                    ((api.android.graphics.Matrix) o1).set(arg2);
                    o1 = ((api.U5.BaseLayer) self).v;
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + -1;
                case 4:
                    if (i1 < 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.U5.BaseLayer) self).b;
                    o3 = ((api.U5.BaseLayer) self).v;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.U5.BaseLayer.class);
                    o3 = ((api.U5.BaseLayer) o3).x;
                    o3 = ((api.P5.TransformKeyframeAnimation) o3).f();
                    ((api.android.graphics.Matrix) o2).preConcat(o3);
                    i1 = i1 + -1;
                    block = 4; continue;
                case 6:
                    api.com.airbnb.lottie.c.b(o0);
                    o0 = ((api.U5.BaseLayer) self).x;
                    o0 = ((api.P5.TransformKeyframeAnimation) o0).h();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i0 = 100;
                    block = 9; continue;
                case 8:
                    o0 = ((api.U5.BaseLayer) self).x;
                    o0 = ((api.P5.TransformKeyframeAnimation) o0).h();
                    o0 = ((api.P5.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                case 9:
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    i1 = 0x437f0000;
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits((float) i0);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(i0));
                    i0 = 0x42c80000;
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i0));
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(i1));
                    arg3 = (int) Float.intBitsToFloat(arg3);
                    i0 = ((api.U5.BaseLayer) self).A();
                    o1 = "Layer#drawLayer";
                    if (i0 != 0) { block = 12; continue; }
                case 10:
                    i0 = ((api.U5.BaseLayer) self).z();
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    arg2 = ((api.U5.BaseLayer) self).b;
                    o0 = ((api.U5.BaseLayer) self).x;
                    o0 = ((api.P5.TransformKeyframeAnimation) o0).f();
                    ((api.android.graphics.Matrix) arg2).preConcat(o0);
                    api.com.airbnb.lottie.c.a(o1);
                    arg2 = ((api.U5.BaseLayer) self).b;
                    ((api.U5.BaseLayer) self).t(arg1, arg2, arg3);
                    api.com.airbnb.lottie.c.b(o1);
                    arg1 = ((api.U5.BaseLayer) self).n;
                    iA1 = Float.floatToRawIntBits(api.com.airbnb.lottie.c.b(arg1));
                    ((api.U5.BaseLayer) self).F(Float.intBitsToFloat(iA1));
                    return;
                case 12:
                    o0 = "Layer#computeBounds";
                    api.com.airbnb.lottie.c.a(o0);
                    o2 = ((api.U5.BaseLayer) self).i;
                    o3 = ((api.U5.BaseLayer) self).b;
                    i4 = 0;
                    o4 = null;
                    ((api.U5.BaseLayer) self).e(o2, o3, i4);
                    o2 = ((api.U5.BaseLayer) self).i;
                    ((api.U5.BaseLayer) self).C(o2, arg2);
                    o2 = ((api.U5.BaseLayer) self).b;
                    o3 = ((api.U5.BaseLayer) self).x;
                    o3 = ((api.P5.TransformKeyframeAnimation) o3).f();
                    ((api.android.graphics.Matrix) o2).preConcat(o3);
                    o2 = ((api.U5.BaseLayer) self).i;
                    o3 = ((api.U5.BaseLayer) self).b;
                    ((api.U5.BaseLayer) self).B(o2, o3);
                    o2 = ((api.U5.BaseLayer) self).j;
                    i3 = ((api.android.graphics.Canvas) arg1).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = ((api.android.graphics.Canvas) arg1).getHeight();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o2 = ((api.U5.BaseLayer) self).c;
                    ((api.android.graphics.Canvas) arg1).getMatrix(o2);
                    o2 = ((api.U5.BaseLayer) self).c;
                    i2 = ((api.android.graphics.Matrix) o2).isIdentity();
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.U5.BaseLayer) self).c;
                    ((api.android.graphics.Matrix) o2).invert(o2);
                    o2 = ((api.U5.BaseLayer) self).c;
                    o3 = ((api.U5.BaseLayer) self).j;
                    ((api.android.graphics.Matrix) o2).mapRect(o3);
                case 14:
                    o2 = ((api.U5.BaseLayer) self).i;
                    o3 = ((api.U5.BaseLayer) self).j;
                    i2 = ((api.android.graphics.RectF) o2).intersect(o3);
                    if (i2 != 0) { block = 16; continue; }
                case 15:
                    o2 = ((api.U5.BaseLayer) self).i;
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i5));
                case 16:
                    api.com.airbnb.lottie.c.b(o0);
                    o0 = ((api.U5.BaseLayer) self).i;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).width());
                    i2 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 < 0) { block = 23; continue; }
                case 17:
                    o0 = ((api.U5.BaseLayer) self).i;
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).height());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 < 0) { block = 23; continue; }
                case 18:
                    o0 = "Layer#saveLayer";
                    api.com.airbnb.lottie.c.a(o0);
                    o2 = ((api.U5.BaseLayer) self).d;
                    i3 = 255;
                    ((api.android.graphics.Paint) o2).setAlpha(i3);
                    o2 = ((api.U5.BaseLayer) self).i;
                    o3 = ((api.U5.BaseLayer) self).d;
                    api.Y5.Utils.m(arg1, o2, o3);
                    api.com.airbnb.lottie.c.b(o0);
                    ((api.U5.BaseLayer) self).s(arg1);
                    api.com.airbnb.lottie.c.a(o1);
                    o2 = ((api.U5.BaseLayer) self).b;
                    ((api.U5.BaseLayer) self).t(arg1, o2, arg3);
                    api.com.airbnb.lottie.c.b(o1);
                    i1 = ((api.U5.BaseLayer) self).z();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.U5.BaseLayer) self).b;
                    ((api.U5.BaseLayer) self).o(arg1, o1);
                case 20:
                    i1 = ((api.U5.BaseLayer) self).A();
                    o2 = "Layer#restoreLayer";
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = "Layer#drawMatte";
                    api.com.airbnb.lottie.c.a(o1);
                    api.com.airbnb.lottie.c.a(o0);
                    o3 = ((api.U5.BaseLayer) self).i;
                    o4 = ((api.U5.BaseLayer) self).g;
                    i5 = 19;
                    api.Y5.Utils.n(arg1, o3, o4, i5);
                    api.com.airbnb.lottie.c.b(o0);
                    ((api.U5.BaseLayer) self).s(arg1);
                    o0 = ((api.U5.BaseLayer) self).t;
                    ((api.U5.BaseLayer) o0).h(arg1, arg2, arg3);
                    api.com.airbnb.lottie.c.a(o2);
                    ((api.android.graphics.Canvas) arg1).restore();
                    api.com.airbnb.lottie.c.b(o2);
                    api.com.airbnb.lottie.c.b(o1);
                case 22:
                    api.com.airbnb.lottie.c.a(o2);
                    ((api.android.graphics.Canvas) arg1).restore();
                    api.com.airbnb.lottie.c.b(o2);
                case 23:
                    iA2 = ((api.U5.BaseLayer) self).z;
                    if (iA2 == 0) { block = 26; continue; }
                case 24:
                    arg2 = ((api.U5.BaseLayer) self).A;
                    if (arg2 == null) { block = 26; continue; }
                case 25:
                    oA3 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) arg2).setStyle(oA3);
                    arg2 = ((api.U5.BaseLayer) self).A;
                    arg3 = -251901;
                    ((api.android.graphics.Paint) arg2).setColor(arg3);
                    arg2 = ((api.U5.BaseLayer) self).A;
                    arg3 = 0x40800000;
                    ((api.android.graphics.Paint) arg2).setStrokeWidth(Float.intBitsToFloat(arg3));
                    arg2 = ((api.U5.BaseLayer) self).i;
                    oA3 = ((api.U5.BaseLayer) self).A;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(arg2, oA3);
                    arg2 = ((api.U5.BaseLayer) self).A;
                    oA3 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) arg2).setStyle(oA3);
                    arg2 = ((api.U5.BaseLayer) self).A;
                    arg3 = 0x50ebebeb;
                    ((api.android.graphics.Paint) arg2).setColor(arg3);
                    arg2 = ((api.U5.BaseLayer) self).i;
                    oA3 = ((api.U5.BaseLayer) self).A;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(arg2, oA3);
                case 26:
                    arg1 = ((api.U5.BaseLayer) self).n;
                    iA1 = Float.floatToRawIntBits(api.com.airbnb.lottie.c.b(arg1));
                    ((api.U5.BaseLayer) self).F(Float.intBitsToFloat(iA1));
                    return;
                case 27:
                    arg1 = ((api.U5.BaseLayer) self).n;
                    api.com.airbnb.lottie.c.b(arg1);
                    return;
            }
        }
    }

    /** i(LP5/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U5.BaseLayer) self).w;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** j(Landroid/graphics/Canvas;Landroid/graphics/Matrix;LP5/a;LP5/a;)V */
    public static void j(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA3 = 0, iA4 = 0;
        arg3 = ((api.P5.BaseKeyframeAnimation) arg3).h();
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Path.class);
        o0 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) o0).set(arg3);
        arg3 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg3).transform(arg2);
        arg2 = ((api.U5.BaseLayer) self).d;
        arg3 = ((api.P5.BaseKeyframeAnimation) arg4).h();
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
        iA3 = ((api.java.lang.Integer) arg3).intValue();
        iA3 = Float.floatToRawIntBits((float) iA3);
        iA4 = 0x40233333;
        iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) * Float.intBitsToFloat(iA4));
        iA3 = (int) Float.intBitsToFloat(iA3);
        ((api.android.graphics.Paint) arg2).setAlpha(iA3);
        arg2 = ((api.U5.BaseLayer) self).a;
        arg3 = ((api.U5.BaseLayer) self).d;
        ((api.android.graphics.Canvas) arg1).drawPath(arg2, arg3);
        return;
    }

    /** k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;LP5/a;LP5/a;)V */
    public static void k(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0, iA4 = 0;
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).e;
        api.Y5.Utils.m(arg1, o0, o1);
        arg3 = ((api.P5.BaseKeyframeAnimation) arg3).h();
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Path.class);
        o0 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) o0).set(arg3);
        arg3 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg3).transform(arg2);
        arg2 = ((api.U5.BaseLayer) self).d;
        arg3 = ((api.P5.BaseKeyframeAnimation) arg4).h();
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
        iA3 = ((api.java.lang.Integer) arg3).intValue();
        iA3 = Float.floatToRawIntBits((float) iA3);
        iA4 = 0x40233333;
        iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) * Float.intBitsToFloat(iA4));
        iA3 = (int) Float.intBitsToFloat(iA3);
        ((api.android.graphics.Paint) arg2).setAlpha(iA3);
        arg2 = ((api.U5.BaseLayer) self).a;
        arg3 = ((api.U5.BaseLayer) self).d;
        ((api.android.graphics.Canvas) arg1).drawPath(arg2, arg3);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** l(Landroid/graphics/Canvas;Landroid/graphics/Matrix;LP5/a;LP5/a;)V */
    public static void l(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA3 = 0, iA4 = 0;
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).d;
        api.Y5.Utils.m(arg1, o0, o1);
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).d;
        ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
        arg3 = ((api.P5.BaseKeyframeAnimation) arg3).h();
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Path.class);
        o0 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) o0).set(arg3);
        arg3 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg3).transform(arg2);
        arg2 = ((api.U5.BaseLayer) self).d;
        arg3 = ((api.P5.BaseKeyframeAnimation) arg4).h();
        arg3 = bridge.Runtime.cast(arg3, api.java.lang.Integer.class);
        iA3 = ((api.java.lang.Integer) arg3).intValue();
        iA3 = Float.floatToRawIntBits((float) iA3);
        iA4 = 0x40233333;
        iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) * Float.intBitsToFloat(iA4));
        iA3 = (int) Float.intBitsToFloat(iA3);
        ((api.android.graphics.Paint) arg2).setAlpha(iA3);
        arg2 = ((api.U5.BaseLayer) self).a;
        arg3 = ((api.U5.BaseLayer) self).f;
        ((api.android.graphics.Canvas) arg1).drawPath(arg2, arg3);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** m(Landroid/graphics/Canvas;Landroid/graphics/Matrix;LP5/a;LP5/a;)V */
    public static void m(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA4 = 0;
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).e;
        api.Y5.Utils.m(arg1, o0, o1);
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).d;
        ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
        o0 = ((api.U5.BaseLayer) self).f;
        arg4 = ((api.P5.BaseKeyframeAnimation) arg4).h();
        arg4 = bridge.Runtime.cast(arg4, api.java.lang.Integer.class);
        iA4 = ((api.java.lang.Integer) arg4).intValue();
        iA4 = Float.floatToRawIntBits((float) iA4);
        i1 = 0x40233333;
        iA4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA4) * Float.intBitsToFloat(i1));
        iA4 = (int) Float.intBitsToFloat(iA4);
        ((api.android.graphics.Paint) o0).setAlpha(iA4);
        arg3 = ((api.P5.BaseKeyframeAnimation) arg3).h();
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Path.class);
        arg4 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg4).set(arg3);
        arg3 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg3).transform(arg2);
        arg2 = ((api.U5.BaseLayer) self).a;
        arg3 = ((api.U5.BaseLayer) self).f;
        ((api.android.graphics.Canvas) arg1).drawPath(arg2, arg3);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** n(Landroid/graphics/Canvas;Landroid/graphics/Matrix;LP5/a;LP5/a;)V */
    public static void n(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA4 = 0;
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).f;
        api.Y5.Utils.m(arg1, o0, o1);
        o0 = ((api.U5.BaseLayer) self).i;
        o1 = ((api.U5.BaseLayer) self).d;
        ((api.android.graphics.Canvas) arg1).drawRect$2(o0, o1);
        o0 = ((api.U5.BaseLayer) self).f;
        arg4 = ((api.P5.BaseKeyframeAnimation) arg4).h();
        arg4 = bridge.Runtime.cast(arg4, api.java.lang.Integer.class);
        iA4 = ((api.java.lang.Integer) arg4).intValue();
        iA4 = Float.floatToRawIntBits((float) iA4);
        i1 = 0x40233333;
        iA4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA4) * Float.intBitsToFloat(i1));
        iA4 = (int) Float.intBitsToFloat(iA4);
        ((api.android.graphics.Paint) o0).setAlpha(iA4);
        arg3 = ((api.P5.BaseKeyframeAnimation) arg3).h();
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Path.class);
        arg4 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg4).set(arg3);
        arg3 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg3).transform(arg2);
        arg2 = ((api.U5.BaseLayer) self).a;
        arg3 = ((api.U5.BaseLayer) self).f;
        ((api.android.graphics.Canvas) arg1).drawPath(arg2, arg3);
        ((api.android.graphics.Canvas) arg1).restore();
        return;
    }

    /** o(Landroid/graphics/Canvas;Landroid/graphics/Matrix;)V */
    public static void o(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Layer#saveLayer";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.U5.BaseLayer) self).i;
                    o2 = ((api.U5.BaseLayer) self).e;
                    i3 = 19;
                    api.Y5.Utils.n(arg1, o1, o2, i3);
                    api.com.airbnb.lottie.c.b(o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.U5.BaseLayer) self).r;
                    o1 = ((api.P5.MaskKeyframeAnimation) o1).b();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 21; continue; }
                case 2:
                    o1 = ((api.U5.BaseLayer) self).r;
                    o1 = ((api.P5.MaskKeyframeAnimation) o1).b();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.T5.Mask.class);
                    o2 = ((api.U5.BaseLayer) self).r;
                    o2 = ((api.P5.MaskKeyframeAnimation) o2).a();
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.P5.BaseKeyframeAnimation.class);
                    o3 = ((api.U5.BaseLayer) self).r;
                    o3 = ((api.P5.MaskKeyframeAnimation) o3).c();
                    o3 = ((api.java.util.List) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.P5.BaseKeyframeAnimation.class);
                    o4 = api.U5.BaseLayer$a.b;
                    o5 = ((api.T5.Mask) o1).a();
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i4 = ((int[]) o4)[i5];
                    i5 = 255;
                    i6 = 1;
                    if (i4 == i6) { block = 18; continue; }
                case 3:
                    i6 = 2;
                    if (i4 == i6) { block = 13; continue; }
                case 4:
                    i5 = 3;
                    if (i4 == i5) { block = 10; continue; }
                case 5:
                    i5 = 4;
                    if (i4 == i5) { block = 7; continue; }
                case 6:
                    block = 20; continue;
                case 7:
                    i1 = ((api.T5.Mask) o1).d();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.U5.BaseLayer) self).l(arg1, arg2, o2, o3);
                    block = 20; continue;
                case 9:
                    ((api.U5.BaseLayer) self).j(arg1, arg2, o2, o3);
                    block = 20; continue;
                case 10:
                    i1 = ((api.T5.Mask) o1).d();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    ((api.U5.BaseLayer) self).m(arg1, arg2, o2, o3);
                    block = 20; continue;
                case 12:
                    ((api.U5.BaseLayer) self).k(arg1, arg2, o2, o3);
                    block = 20; continue;
                case 13:
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o4 = ((api.U5.BaseLayer) self).d;
                    i6 = -16777216;
                    ((api.android.graphics.Paint) o4).setColor(i6);
                    o4 = ((api.U5.BaseLayer) self).d;
                    ((api.android.graphics.Paint) o4).setAlpha(i5);
                    o4 = ((api.U5.BaseLayer) self).i;
                    o5 = ((api.U5.BaseLayer) self).d;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o4, o5);
                case 15:
                    i1 = ((api.T5.Mask) o1).d();
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    ((api.U5.BaseLayer) self).n(arg1, arg2, o2, o3);
                    block = 20; continue;
                case 17:
                    ((api.U5.BaseLayer) self).p(arg1, arg2, o2);
                    block = 20; continue;
                case 18:
                    i1 = ((api.U5.BaseLayer) self).q();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o1 = ((api.U5.BaseLayer) self).d;
                    ((api.android.graphics.Paint) o1).setAlpha(i5);
                    o1 = ((api.U5.BaseLayer) self).i;
                    o2 = ((api.U5.BaseLayer) self).d;
                    ((api.android.graphics.Canvas) arg1).drawRect$2(o1, o2);
                case 20:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 21:
                    arg2 = "Layer#restoreLayer";
                    api.com.airbnb.lottie.c.a(arg2);
                    ((api.android.graphics.Canvas) arg1).restore();
                    api.com.airbnb.lottie.c.b(arg2);
                    return;
            }
        }
    }

    /** p(Landroid/graphics/Canvas;Landroid/graphics/Matrix;LP5/a;)V */
    public static void p(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        arg3 = ((api.P5.BaseKeyframeAnimation) arg3).h();
        arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Path.class);
        o0 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) o0).set(arg3);
        arg3 = ((api.U5.BaseLayer) self).a;
        ((api.android.graphics.Path) arg3).transform(arg2);
        arg2 = ((api.U5.BaseLayer) self).a;
        arg3 = ((api.U5.BaseLayer) self).f;
        ((api.android.graphics.Canvas) arg1).drawPath(arg2, arg3);
        return;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).r;
                    o0 = ((api.P5.MaskKeyframeAnimation) o0).a();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = i1;
                case 3:
                    o2 = ((api.U5.BaseLayer) self).r;
                    o2 = ((api.P5.MaskKeyframeAnimation) o2).b();
                    i2 = ((api.java.util.List) o2).size();
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((api.U5.BaseLayer) self).r;
                    o2 = ((api.P5.MaskKeyframeAnimation) o2).b();
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.T5.Mask.class);
                    o2 = ((api.T5.Mask) o2).a();
                    o3 = api.T5.Mask$a.MASK_MODE_NONE;
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).v;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U5.BaseLayer) self).u;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.Collections.emptyList();
                    ((api.U5.BaseLayer) self).v = o0;
                    return;
                case 4:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.U5.BaseLayer) self).v = o0;
                    o0 = ((api.U5.BaseLayer) self).u;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.U5.BaseLayer) self).v;
                    ((api.java.util.List) o1).add(o0);
                    o0 = ((api.U5.BaseLayer) o0).u;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** s(Landroid/graphics/Canvas;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = "Layer#clearLayer";
        api.com.airbnb.lottie.c.a(o0);
        o1 = ((api.U5.BaseLayer) self).i;
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).left);
        i3 = 0x3f800000;
        i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).top);
        i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).right);
        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).bottom);
        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
        o9 = ((api.U5.BaseLayer) self).h;
        o4 = arg1;
        ((api.android.graphics.Canvas) o4).drawRect(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9);
        api.com.airbnb.lottie.c.b(o0);
        return;
    }

    /** v()LT5/a; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).q;
        o0 = ((api.U5.Layer) o0).a();
        return o0;
    }

    /** w(F)Landroid/graphics/BlurMaskFilter; */
    public static Object w(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.U5.BaseLayer) self).B);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.U5.BaseLayer) self).C;
                    return oA1;
                case 2:
                    o0 = api.android.graphics.BlurMaskFilter.$allocate();
                    i1 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i1));
                    o2 = api.android.graphics.BlurMaskFilter$Blur.NORMAL;
                    ((api.android.graphics.BlurMaskFilter) o0).$init(Float.intBitsToFloat(i1), o2);
                    ((api.U5.BaseLayer) self).C = o0;
                    ((api.U5.BaseLayer) self).B = Float.intBitsToFloat(bits1);
                    return o0;
            }
        }
    }

    /** x()LW5/j; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).q;
        o0 = ((api.U5.Layer) o0).c();
        return o0;
    }

    /** y()LU5/e; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U5.BaseLayer) self).q;
        return o0;
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U5.BaseLayer) self).r;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.P5.MaskKeyframeAnimation) o0).a();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
