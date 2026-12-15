package lowered.O5;

/** GradientFillContent.java (O5.h) */
public final class GradientFillContent {
    public String a;
    public boolean b;
    /** LU5/b; */
    public Object c;
    /** Landroidx/collection/LongSparseArray; */
    public Object d;
    /** Landroidx/collection/LongSparseArray; */
    public Object e;
    /** Landroid/graphics/Path; */
    public Object f;
    /** Landroid/graphics/Paint; */
    public Object g;
    /** Landroid/graphics/RectF; */
    public Object h;
    /** Ljava/util/List; */
    public Object i;
    /** LT5/g; */
    public Object j;
    /** LP5/a; */
    public Object k;
    /** LP5/a; */
    public Object l;
    /** LP5/a; */
    public Object m;
    /** LP5/a; */
    public Object n;
    /** LP5/a; */
    public Object o;
    /** LP5/q; */
    public Object p;
    /** Lcom/airbnb/lottie/D; */
    public Object q;
    public int r;
    /** LP5/a; */
    public Object s;
    public float t;
    /** LP5/c; */
    public Object u;

    /** <init>(Lcom/airbnb/lottie/D;LU5/b;LT5/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.androidx.collection.LongSparseArray.$allocate();
                    ((api.androidx.collection.LongSparseArray) o0).$init();
                    ((api.O5.GradientFillContent) self).d = o0;
                    o0 = api.androidx.collection.LongSparseArray.$allocate();
                    ((api.androidx.collection.LongSparseArray) o0).$init();
                    ((api.O5.GradientFillContent) self).e = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.O5.GradientFillContent) self).f = o0;
                    o1 = api.N5.LPaint.$allocate();
                    i2 = 1;
                    ((api.N5.LPaint) o1).$init(i2);
                    ((api.O5.GradientFillContent) self).g = o1;
                    o1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o1).$init();
                    ((api.O5.GradientFillContent) self).h = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.O5.GradientFillContent) self).i = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.O5.GradientFillContent) self).t = Float.intBitsToFloat(i1);
                    ((api.O5.GradientFillContent) self).c = arg2;
                    o1 = ((api.T5.GradientFill) arg3).f();
                    ((api.O5.GradientFillContent) self).a = o1;
                    i1 = ((api.T5.GradientFill) arg3).i();
                    ((api.O5.GradientFillContent) self).b = i1;
                    ((api.O5.GradientFillContent) self).q = arg1;
                    o1 = ((api.T5.GradientFill) arg3).e();
                    ((api.O5.GradientFillContent) self).j = o1;
                    o1 = ((api.T5.GradientFill) arg3).c();
                    ((api.android.graphics.Path) o0).setFillType(o1);
                    arg1 = ((api.com.airbnb.lottie.LottieDrawable) arg1).G();
                    iA1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) arg1).d());
                    i0 = 0x42000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.O5.GradientFillContent) self).r = iA1;
                    arg1 = ((api.T5.GradientFill) arg3).d();
                    arg1 = ((api.S5.AnimatableGradientColorValue) arg1).m();
                    ((api.O5.GradientFillContent) self).k = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    ((api.U5.BaseLayer) arg2).i(arg1);
                    arg1 = ((api.T5.GradientFill) arg3).g();
                    arg1 = ((api.S5.AnimatableIntegerValue) arg1).m();
                    ((api.O5.GradientFillContent) self).l = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    ((api.U5.BaseLayer) arg2).i(arg1);
                    arg1 = ((api.T5.GradientFill) arg3).h();
                    arg1 = ((api.S5.AnimatablePointValue) arg1).m();
                    ((api.O5.GradientFillContent) self).m = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    ((api.U5.BaseLayer) arg2).i(arg1);
                    arg1 = ((api.T5.GradientFill) arg3).b();
                    arg1 = ((api.S5.AnimatablePointValue) arg1).m();
                    ((api.O5.GradientFillContent) self).n = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    ((api.U5.BaseLayer) arg2).i(arg1);
                    arg1 = ((api.U5.BaseLayer) arg2).v();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.U5.BaseLayer) arg2).v();
                    arg1 = ((api.T5.BlurEffect) arg1).a();
                    arg1 = ((api.S5.AnimatableFloatValue) arg1).m();
                    ((api.O5.GradientFillContent) self).s = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.O5.GradientFillContent) self).s;
                    ((api.U5.BaseLayer) arg2).i(arg1);
                case 2:
                    arg1 = ((api.U5.BaseLayer) arg2).x();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.P5.DropShadowKeyframeAnimation.$allocate();
                    arg3 = ((api.U5.BaseLayer) arg2).x();
                    ((api.P5.DropShadowKeyframeAnimation) arg1).$init(self, arg2, arg3);
                    ((api.O5.GradientFillContent) self).u = arg1;
                case 4:
                    return;
            }
        }
    }

    /** f([I)[I */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O5.GradientFillContent) self).p;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.P5.ValueCallbackKeyframeAnimation) o0).h();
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

    /** i()I */
    public static int i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.O5.GradientFillContent) self).m;
                    i0 = Float.floatToRawIntBits(((api.P5.BaseKeyframeAnimation) o0).f());
                    i1 = ((api.O5.GradientFillContent) self).r;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    o1 = ((api.O5.GradientFillContent) self).n;
                    i1 = Float.floatToRawIntBits(((api.P5.BaseKeyframeAnimation) o1).f());
                    i2 = ((api.O5.GradientFillContent) self).r;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    o2 = ((api.O5.GradientFillContent) self).k;
                    i2 = Float.floatToRawIntBits(((api.P5.BaseKeyframeAnimation) o2).f());
                    i3 = ((api.O5.GradientFillContent) self).r;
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

    /** j()Landroid/graphics/LinearGradient; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.O5.GradientFillContent) self).i();
                    o1 = ((api.O5.GradientFillContent) self).d;
                    l2 = (long) i0;
                    o0 = ((api.androidx.collection.LongSparseArray) o1).get(l2);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.LinearGradient.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.O5.GradientFillContent) self).m;
                    o0 = ((api.P5.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    o1 = ((api.O5.GradientFillContent) self).n;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o4 = ((api.O5.GradientFillContent) self).k;
                    o4 = ((api.P5.BaseKeyframeAnimation) o4).h();
                    o4 = bridge.Runtime.cast(o4, api.T5.GradientColor.class);
                    o5 = ((api.T5.GradientColor) o4).a();
                    o11 = ((api.O5.GradientFillContent) self).f(o5);
                    o12 = ((api.T5.GradientColor) o4).b();
                    o4 = api.android.graphics.LinearGradient.$allocate();
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    o13 = api.android.graphics.Shader$TileMode.CLAMP;
                    o6 = o4;
                    ((api.android.graphics.LinearGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), o11, o12, o13);
                    o0 = ((api.O5.GradientFillContent) self).d;
                    ((api.androidx.collection.LongSparseArray) o0).put(l2, o4);
                    return o4;
            }
        }
    }

    /** k()Landroid/graphics/RadialGradient; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.O5.GradientFillContent) self).i();
                    o1 = ((api.O5.GradientFillContent) self).e;
                    l2 = (long) i0;
                    o0 = ((api.androidx.collection.LongSparseArray) o1).get(l2);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.RadialGradient.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.O5.GradientFillContent) self).m;
                    o0 = ((api.P5.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    o1 = ((api.O5.GradientFillContent) self).n;
                    o1 = ((api.P5.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o4 = ((api.O5.GradientFillContent) self).k;
                    o4 = ((api.P5.BaseKeyframeAnimation) o4).h();
                    o4 = bridge.Runtime.cast(o4, api.T5.GradientColor.class);
                    o5 = ((api.T5.GradientColor) o4).a();
                    o10 = ((api.O5.GradientFillContent) self).f(o5);
                    o11 = ((api.T5.GradientColor) o4).b();
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).x);
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i7));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i8));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l4), Double.longBitsToDouble(l0)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    i0 = 0x3a83126f;
                case 4:
                    i9 = i0;
                    o0 = api.android.graphics.RadialGradient.$allocate();
                    o12 = api.android.graphics.Shader$TileMode.CLAMP;
                    o6 = o0;
                    ((api.android.graphics.RadialGradient) o6).$init(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10, o11, o12);
                    o1 = ((api.O5.GradientFillContent) self).e;
                    ((api.androidx.collection.LongSparseArray) o1).put(l2, o0);
                    return o0;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O5.GradientFillContent) self).q;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    i0 = ((api.java.util.List) arg2).size();
                    if (iA1 >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.List) arg2).get(iA1);
                    o0 = bridge.Runtime.cast(o0, api.O5.Content.class);
                    i1 = (o0 instanceof api.O5.PathContent ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.O5.GradientFillContent) self).i;
                    o0 = bridge.Runtime.cast(o0, api.O5.PathContent.class);
                    ((api.java.util.List) o1).add(o0);
                case 4:
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** c(LR5/e;ILjava/util/List;LR5/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.Y5.MiscUtils.k(arg1, arg2, arg3, arg4, self);
        return;
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.O5.GradientFillContent) self).f;
                    ((api.android.graphics.Path) oA3).reset();
                    arg3 = 0;
                    oA3 = null;
                    i0 = arg3;
                case 1:
                    o1 = ((api.O5.GradientFillContent) self).i;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.O5.GradientFillContent) self).f;
                    o2 = ((api.O5.GradientFillContent) self).i;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.O5.PathContent.class);
                    o2 = ((api.O5.PathContent) o2).getPath();
                    ((api.android.graphics.Path) o1).addPath(o2, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = ((api.O5.GradientFillContent) self).f;
                    ((api.android.graphics.Path) arg2).computeBounds(arg1, arg3);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
                    arg3 = 0x3f800000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(arg3));
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).top);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(arg3));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).right);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(arg3));
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).bottom);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(arg3));
                    ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LZ5/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.LottieProperty.d;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.O5.GradientFillContent) self).l;
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 33; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.K;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 8; continue; }
                case 3:
                    arg1 = ((api.O5.GradientFillContent) self).o;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.O5.GradientFillContent) self).c;
                    ((api.U5.BaseLayer) o0).G(arg1);
                case 5:
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    ((api.O5.GradientFillContent) self).o = o1;
                    block = 33; continue;
                case 7:
                    arg1 = api.P5.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.P5.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.O5.GradientFillContent) self).o = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.O5.GradientFillContent) self).c;
                    arg2 = ((api.O5.GradientFillContent) self).o;
                    ((api.U5.BaseLayer) arg1).i(arg2);
                    block = 33; continue;
                case 8:
                    o0 = api.com.airbnb.lottie.LottieProperty.L;
                    if (arg1 != o0) { block = 14; continue; }
                case 9:
                    arg1 = ((api.O5.GradientFillContent) self).p;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.O5.GradientFillContent) self).c;
                    ((api.U5.BaseLayer) o0).G(arg1);
                case 11:
                    if (arg2 != null) { block = 13; continue; }
                case 12:
                    ((api.O5.GradientFillContent) self).p = o1;
                    block = 33; continue;
                case 13:
                    arg1 = ((api.O5.GradientFillContent) self).d;
                    ((api.androidx.collection.LongSparseArray) arg1).clear();
                    arg1 = ((api.O5.GradientFillContent) self).e;
                    ((api.androidx.collection.LongSparseArray) arg1).clear();
                    arg1 = api.P5.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.P5.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.O5.GradientFillContent) self).p = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.O5.GradientFillContent) self).c;
                    arg2 = ((api.O5.GradientFillContent) self).p;
                    ((api.U5.BaseLayer) arg1).i(arg2);
                    block = 33; continue;
                case 14:
                    o0 = api.com.airbnb.lottie.LottieProperty.j;
                    if (arg1 != o0) { block = 18; continue; }
                case 15:
                    arg1 = ((api.O5.GradientFillContent) self).s;
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    ((api.P5.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 33; continue;
                case 17:
                    arg1 = api.P5.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.P5.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.O5.GradientFillContent) self).s = arg1;
                    ((api.P5.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.O5.GradientFillContent) self).c;
                    arg2 = ((api.O5.GradientFillContent) self).s;
                    ((api.U5.BaseLayer) arg1).i(arg2);
                    block = 33; continue;
                case 18:
                    o0 = api.com.airbnb.lottie.LottieProperty.e;
                    if (arg1 != o0) { block = 21; continue; }
                case 19:
                    o0 = ((api.O5.GradientFillContent) self).u;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    ((api.P5.DropShadowKeyframeAnimation) o0).c(arg2);
                    block = 33; continue;
                case 21:
                    o0 = api.com.airbnb.lottie.LottieProperty.G;
                    if (arg1 != o0) { block = 24; continue; }
                case 22:
                    o0 = ((api.O5.GradientFillContent) self).u;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    ((api.P5.DropShadowKeyframeAnimation) o0).f(arg2);
                    block = 33; continue;
                case 24:
                    o0 = api.com.airbnb.lottie.LottieProperty.H;
                    if (arg1 != o0) { block = 27; continue; }
                case 25:
                    o0 = ((api.O5.GradientFillContent) self).u;
                    if (o0 == null) { block = 27; continue; }
                case 26:
                    ((api.P5.DropShadowKeyframeAnimation) o0).d(arg2);
                    block = 33; continue;
                case 27:
                    o0 = api.com.airbnb.lottie.LottieProperty.I;
                    if (arg1 != o0) { block = 30; continue; }
                case 28:
                    o0 = ((api.O5.GradientFillContent) self).u;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    ((api.P5.DropShadowKeyframeAnimation) o0).e(arg2);
                    block = 33; continue;
                case 30:
                    o0 = api.com.airbnb.lottie.LottieProperty.J;
                    if (arg1 != o0) { block = 33; continue; }
                case 31:
                    arg1 = ((api.O5.GradientFillContent) self).u;
                    if (arg1 == null) { block = 33; continue; }
                case 32:
                    ((api.P5.DropShadowKeyframeAnimation) arg1).g(arg2);
                case 33:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O5.GradientFillContent) self).a;
        return o0;
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.O5.GradientFillContent) self).b;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "GradientFillContent#draw";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.O5.GradientFillContent) self).f;
                    ((api.android.graphics.Path) o1).reset();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    o3 = ((api.O5.GradientFillContent) self).i;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((api.O5.GradientFillContent) self).f;
                    o4 = ((api.O5.GradientFillContent) self).i;
                    o4 = ((api.java.util.List) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.O5.PathContent.class);
                    o4 = ((api.O5.PathContent) o4).getPath();
                    ((api.android.graphics.Path) o3).addPath(o4, arg2);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    o2 = ((api.O5.GradientFillContent) self).f;
                    o3 = ((api.O5.GradientFillContent) self).h;
                    ((api.android.graphics.Path) o2).computeBounds(o3, i1);
                    o2 = ((api.O5.GradientFillContent) self).j;
                    o3 = api.T5.GradientType.LINEAR;
                    if (o2 != o3) { block = 7; continue; }
                case 6:
                    o2 = ((api.O5.GradientFillContent) self).j();
                    block = 8; continue;
                case 7:
                    o2 = ((api.O5.GradientFillContent) self).k();
                case 8:
                    ((api.android.graphics.Shader) o2).setLocalMatrix(arg2);
                    arg2 = ((api.O5.GradientFillContent) self).g;
                    ((api.android.graphics.Paint) arg2).setShader(o2);
                    arg2 = ((api.O5.GradientFillContent) self).o;
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.O5.GradientFillContent) self).g;
                    arg2 = ((api.P5.BaseKeyframeAnimation) arg2).h();
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.ColorFilter.class);
                    ((api.android.graphics.Paint) o2).setColorFilter(arg2);
                case 10:
                    arg2 = ((api.O5.GradientFillContent) self).s;
                    if (arg2 == null) { block = 16; continue; }
                case 11:
                    arg2 = ((api.P5.BaseKeyframeAnimation) arg2).h();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.O5.GradientFillContent) self).g;
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.Paint) o2).setMaskFilter(o3);
                    block = 15; continue;
                case 13:
                    i2 = Float.floatToRawIntBits(((api.O5.GradientFillContent) self).t);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = api.android.graphics.BlurMaskFilter.$allocate();
                    o3 = api.android.graphics.BlurMaskFilter$Blur.NORMAL;
                    ((api.android.graphics.BlurMaskFilter) o2).$init(Float.intBitsToFloat(iA2), o3);
                    o3 = ((api.O5.GradientFillContent) self).g;
                    ((api.android.graphics.Paint) o3).setMaskFilter(o2);
                case 15:
                    ((api.O5.GradientFillContent) self).t = Float.intBitsToFloat(iA2);
                case 16:
                    arg2 = ((api.O5.GradientFillContent) self).u;
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    o2 = ((api.O5.GradientFillContent) self).g;
                    ((api.P5.DropShadowKeyframeAnimation) arg2).b(o2);
                case 18:
                    iA2 = Float.floatToRawIntBits((float) arg3);
                    arg3 = 0x437f0000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(arg3));
                    o2 = ((api.O5.GradientFillContent) self).l;
                    o2 = ((api.P5.BaseKeyframeAnimation) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i2));
                    i2 = 0x42c80000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i2));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(arg3));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    oA3 = ((api.O5.GradientFillContent) self).g;
                    i2 = 255;
                    iA2 = api.Y5.MiscUtils.c(iA2, i1, i2);
                    ((api.android.graphics.Paint) oA3).setAlpha(iA2);
                    arg2 = ((api.O5.GradientFillContent) self).f;
                    oA3 = ((api.O5.GradientFillContent) self).g;
                    ((api.android.graphics.Canvas) arg1).drawPath(arg2, oA3);
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }
}
