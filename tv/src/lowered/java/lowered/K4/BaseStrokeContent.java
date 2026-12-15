package lowered.K4;

/** BaseStrokeContent.java (K4.a) */
public final class BaseStrokeContent {
    /** Landroid/graphics/PathMeasure; */
    public Object a;
    /** Landroid/graphics/Path; */
    public Object b;
    /** Landroid/graphics/Path; */
    public Object c;
    /** Landroid/graphics/RectF; */
    public Object d;
    /** Lcom/airbnb/lottie/D; */
    public Object e;
    /** LQ4/b; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    /** [F */
    public float[] h;
    /** Landroid/graphics/Paint; */
    public Object i;
    /** LL4/a; */
    public Object j;
    /** LL4/a; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** LL4/a; */
    public Object m;
    /** LL4/a; */
    public Object n;
    /** LL4/a; */
    public Object o;
    public float p;
    /** LL4/c; */
    public Object q;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLO4/d;LO4/b;Ljava/util/List;LO4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, oA5 = null;
        int i1 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.PathMeasure.$allocate();
                    ((api.android.graphics.PathMeasure) o0).$init();
                    ((api.K4.BaseStrokeContent) self).a = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.K4.BaseStrokeContent) self).b = o0;
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.K4.BaseStrokeContent) self).c = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.K4.BaseStrokeContent) self).d = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.K4.BaseStrokeContent) self).g = o0;
                    o0 = api.J4.LPaint.$allocate();
                    i1 = 1;
                    ((api.J4.LPaint) o0).$init(i1);
                    ((api.K4.BaseStrokeContent) self).i = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.K4.BaseStrokeContent) self).p = Float.intBitsToFloat(i1);
                    ((api.K4.BaseStrokeContent) self).e = arg1;
                    ((api.K4.BaseStrokeContent) self).f = arg2;
                    arg1 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) o0).setStyle(arg1);
                    ((api.android.graphics.Paint) o0).setStrokeCap(arg3);
                    ((api.android.graphics.Paint) o0).setStrokeJoin(arg4);
                    ((api.android.graphics.Paint) o0).setStrokeMiter(Float.intBitsToFloat(bits5));
                    arg1 = ((api.O4.AnimatableIntegerValue) arg6).m();
                    ((api.K4.BaseStrokeContent) self).k = arg1;
                    arg1 = ((api.O4.AnimatableFloatValue) arg7).m();
                    ((api.K4.BaseStrokeContent) self).j = arg1;
                    if (arg9 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.K4.BaseStrokeContent) self).m = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.O4.AnimatableFloatValue) arg9).m();
                    ((api.K4.BaseStrokeContent) self).m = arg1;
                case 3:
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA3 = ((api.java.util.List) arg8).size();
                    ((api.java.util.ArrayList) arg1).$init(iA3);
                    ((api.K4.BaseStrokeContent) self).l = arg1;
                    iA1 = ((api.java.util.List) arg8).size();
                    arg1 = new float[iA1];
                    ((api.K4.BaseStrokeContent) self).h = arg1;
                    iA1 = 0;
                    arg1 = null;
                    iA3 = iA1;
                case 4:
                    iA4 = ((api.java.util.List) arg8).size();
                    if (iA3 >= iA4) { block = 6; continue; }
                case 5:
                    arg4 = ((api.K4.BaseStrokeContent) self).l;
                    oA5 = ((api.java.util.List) arg8).get(iA3);
                    oA5 = bridge.Runtime.cast(oA5, api.O4.AnimatableFloatValue.class);
                    oA5 = ((api.O4.AnimatableFloatValue) oA5).m();
                    ((api.java.util.List) arg4).add(oA5);
                    iA3 = iA3 + 1;
                    block = 4; continue;
                case 6:
                    arg3 = ((api.K4.BaseStrokeContent) self).k;
                    ((api.Q4.BaseLayer) arg2).i(arg3);
                    arg3 = ((api.K4.BaseStrokeContent) self).j;
                    ((api.Q4.BaseLayer) arg2).i(arg3);
                    iA3 = iA1;
                case 7:
                    arg4 = ((api.K4.BaseStrokeContent) self).l;
                    iA4 = ((api.java.util.List) arg4).size();
                    if (iA3 >= iA4) { block = 9; continue; }
                case 8:
                    arg4 = ((api.K4.BaseStrokeContent) self).l;
                    arg4 = ((api.java.util.List) arg4).get(iA3);
                    arg4 = bridge.Runtime.cast(arg4, api.L4.BaseKeyframeAnimation.class);
                    ((api.Q4.BaseLayer) arg2).i(arg4);
                    iA3 = iA3 + 1;
                    block = 7; continue;
                case 9:
                    arg3 = ((api.K4.BaseStrokeContent) self).m;
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    ((api.Q4.BaseLayer) arg2).i(arg3);
                case 11:
                    arg3 = ((api.K4.BaseStrokeContent) self).k;
                    ((api.L4.BaseKeyframeAnimation) arg3).a(self);
                    arg3 = ((api.K4.BaseStrokeContent) self).j;
                    ((api.L4.BaseKeyframeAnimation) arg3).a(self);
                case 12:
                    iA3 = ((api.java.util.List) arg8).size();
                    if (iA1 >= iA3) { block = 14; continue; }
                case 13:
                    arg3 = ((api.K4.BaseStrokeContent) self).l;
                    arg3 = ((api.java.util.List) arg3).get(iA1);
                    arg3 = bridge.Runtime.cast(arg3, api.L4.BaseKeyframeAnimation.class);
                    ((api.L4.BaseKeyframeAnimation) arg3).a(self);
                    iA1 = iA1 + 1;
                    block = 12; continue;
                case 14:
                    arg1 = ((api.K4.BaseStrokeContent) self).m;
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                case 16:
                    arg1 = ((api.Q4.BaseLayer) arg2).v();
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    arg1 = ((api.Q4.BaseLayer) arg2).v();
                    arg1 = ((api.P4.BlurEffect) arg1).a();
                    arg1 = ((api.O4.AnimatableFloatValue) arg1).m();
                    ((api.K4.BaseStrokeContent) self).o = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.BaseStrokeContent) self).o;
                    ((api.Q4.BaseLayer) arg2).i(arg1);
                case 18:
                    arg1 = ((api.Q4.BaseLayer) arg2).x();
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    arg1 = api.L4.DropShadowKeyframeAnimation.$allocate();
                    arg3 = ((api.Q4.BaseLayer) arg2).x();
                    ((api.L4.DropShadowKeyframeAnimation) arg1).$init(self, arg2, arg3);
                    ((api.K4.BaseStrokeContent) self).q = arg1;
                case 20:
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.BaseStrokeContent) self).e;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.K4.Content.class);
                    i4 = (o3 instanceof api.K4.TrimPathContent ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.K4.TrimPathContent.class);
                    o4 = ((api.K4.TrimPathContent) o3).j();
                    o5 = api.P4.ShapeTrimPath$a.INDIVIDUALLY;
                    if (o4 != o5) { block = 5; continue; }
                case 4:
                    o2 = o3;
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    ((api.K4.TrimPathContent) o2).c(self);
                case 8:
                    iA1 = ((api.java.util.List) arg2).size();
                    iA1 = iA1 + -1;
                    o0 = o1;
                case 9:
                    if (iA1 < 0) { block = 20; continue; }
                case 10:
                    o3 = ((api.java.util.List) arg2).get(iA1);
                    o3 = bridge.Runtime.cast(o3, api.K4.Content.class);
                    i4 = (o3 instanceof api.K4.TrimPathContent ? 1 : 0);
                    if (i4 == 0) { block = 15; continue; }
                case 11:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.K4.TrimPathContent.class);
                    o5 = ((api.K4.TrimPathContent) o4).j();
                    o6 = api.P4.ShapeTrimPath$a.INDIVIDUALLY;
                    if (o5 != o6) { block = 15; continue; }
                case 12:
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o3 = ((api.K4.BaseStrokeContent) self).g;
                    ((api.java.util.List) o3).add(o0);
                case 14:
                    o0 = api.K4.BaseStrokeContent$b.$allocate();
                    ((api.K4.BaseStrokeContent$b) o0).$init(o4, o1);
                    ((api.K4.TrimPathContent) o4).c(self);
                    block = 19; continue;
                case 15:
                    i4 = (o3 instanceof api.K4.PathContent ? 1 : 0);
                    if (i4 == 0) { block = 19; continue; }
                case 16:
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    o0 = api.K4.BaseStrokeContent$b.$allocate();
                    ((api.K4.BaseStrokeContent$b) o0).$init(o2, o1);
                case 18:
                    o4 = api.K4.BaseStrokeContent$b.a(o0);
                    o3 = bridge.Runtime.cast(o3, api.K4.PathContent.class);
                    ((api.java.util.List) o4).add(o3);
                case 19:
                    iA1 = iA1 + -1;
                    block = 9; continue;
                case 20:
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    arg1 = ((api.K4.BaseStrokeContent) self).g;
                    ((api.java.util.List) arg1).add(o0);
                case 22:
                    return;
            }
        }
    }

    /** c(LN4/e;ILjava/util/List;LN4/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.U4.MiscUtils.k(arg1, arg2, arg3, arg4, self);
        return;
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "StrokeContent#getBounds";
                    api.com.airbnb.lottie.c.a(oA3);
                    o0 = ((api.K4.BaseStrokeContent) self).b;
                    ((api.android.graphics.Path) o0).reset();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.K4.BaseStrokeContent) self).g;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o2 = ((api.K4.BaseStrokeContent) self).g;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.K4.BaseStrokeContent$b.class);
                    i3 = i0;
                case 3:
                    o4 = api.K4.BaseStrokeContent$b.a(o2);
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 5; continue; }
                case 4:
                    o4 = ((api.K4.BaseStrokeContent) self).b;
                    o5 = api.K4.BaseStrokeContent$b.a(o2);
                    o5 = ((api.java.util.List) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.K4.PathContent.class);
                    o5 = ((api.K4.PathContent) o5).getPath();
                    ((api.android.graphics.Path) o4).addPath(o5, arg2);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    arg2 = ((api.K4.BaseStrokeContent) self).b;
                    o1 = ((api.K4.BaseStrokeContent) self).d;
                    ((api.android.graphics.Path) arg2).computeBounds(o1, i0);
                    arg2 = ((api.K4.BaseStrokeContent) self).j;
                    arg2 = bridge.Runtime.cast(arg2, api.L4.FloatKeyframeAnimation.class);
                    iA2 = Float.floatToRawIntBits(((api.L4.FloatKeyframeAnimation) arg2).p());
                    o0 = ((api.K4.BaseStrokeContent) self).d;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
                    i2 = 0x40000000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(iA2));
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(iA2));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA2));
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA2));
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    arg2 = ((api.K4.BaseStrokeContent) self).d;
                    ((api.android.graphics.RectF) arg1).set(arg2);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
                    i0 = 0x3f800000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).top);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).right);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).bottom);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    api.com.airbnb.lottie.c.b(oA3);
                    return;
            }
        }
    }

    /** f(Landroid/graphics/Matrix;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "StrokeContent#applyDashPattern";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.K4.BaseStrokeContent) self).l;
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    api.com.airbnb.lottie.c.b(o0);
                    return;
                case 2:
                    iA1 = Float.floatToRawIntBits(api.U4.Utils.g(arg1));
                    i1 = 0;
                    o1 = null;
                case 3:
                    o2 = ((api.K4.BaseStrokeContent) self).l;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 10; continue; }
                case 4:
                    o2 = ((api.K4.BaseStrokeContent) self).h;
                    o3 = ((api.K4.BaseStrokeContent) self).l;
                    o3 = ((api.java.util.List) o3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.L4.BaseKeyframeAnimation.class);
                    o3 = ((api.L4.BaseKeyframeAnimation) o3).h();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    ((float[]) o2)[i1] = Float.intBitsToFloat(i3);
                    i2 = i1 % 2;
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.K4.BaseStrokeContent) self).h;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i4 = 0x3f800000;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 >= 0) { block = 9; continue; }
                case 6:
                    ((float[]) o2)[i1] = Float.intBitsToFloat(i4);
                    block = 9; continue;
                case 7:
                    o2 = ((api.K4.BaseStrokeContent) self).h;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i4 = 0x3dcccccd;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 >= 0) { block = 9; continue; }
                case 8:
                    ((float[]) o2)[i1] = Float.intBitsToFloat(i4);
                case 9:
                    o2 = ((api.K4.BaseStrokeContent) self).h;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(iA1));
                    ((float[]) o2)[i1] = Float.intBitsToFloat(i3);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 10:
                    o1 = ((api.K4.BaseStrokeContent) self).m;
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    block = 13; continue;
                case 12:
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                case 13:
                    o1 = ((api.K4.BaseStrokeContent) self).i;
                    o2 = api.android.graphics.DashPathEffect.$allocate();
                    o3 = ((api.K4.BaseStrokeContent) self).h;
                    ((api.android.graphics.DashPathEffect) o2).$init(o3, Float.intBitsToFloat(iA1));
                    ((api.android.graphics.Paint) o1).setPathEffect(o2);
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.LottieProperty.d;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.K4.BaseStrokeContent) self).k;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 29; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.s;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.K4.BaseStrokeContent) self).j;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 29; continue;
                case 4:
                    o0 = api.com.airbnb.lottie.LottieProperty.K;
                    if (arg1 != o0) { block = 10; continue; }
                case 5:
                    arg1 = ((api.K4.BaseStrokeContent) self).n;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.K4.BaseStrokeContent) self).f;
                    ((api.Q4.BaseLayer) o0).G(arg1);
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.K4.BaseStrokeContent) self).n = arg1;
                    block = 29; continue;
                case 9:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.K4.BaseStrokeContent) self).n = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.BaseStrokeContent) self).f;
                    arg2 = ((api.K4.BaseStrokeContent) self).n;
                    ((api.Q4.BaseLayer) arg1).i(arg2);
                    block = 29; continue;
                case 10:
                    o0 = api.com.airbnb.lottie.LottieProperty.j;
                    if (arg1 != o0) { block = 14; continue; }
                case 11:
                    arg1 = ((api.K4.BaseStrokeContent) self).o;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 29; continue;
                case 13:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.K4.BaseStrokeContent) self).o = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.BaseStrokeContent) self).f;
                    arg2 = ((api.K4.BaseStrokeContent) self).o;
                    ((api.Q4.BaseLayer) arg1).i(arg2);
                    block = 29; continue;
                case 14:
                    o0 = api.com.airbnb.lottie.LottieProperty.e;
                    if (arg1 != o0) { block = 17; continue; }
                case 15:
                    o0 = ((api.K4.BaseStrokeContent) self).q;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.L4.DropShadowKeyframeAnimation) o0).c(arg2);
                    block = 29; continue;
                case 17:
                    o0 = api.com.airbnb.lottie.LottieProperty.G;
                    if (arg1 != o0) { block = 20; continue; }
                case 18:
                    o0 = ((api.K4.BaseStrokeContent) self).q;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.L4.DropShadowKeyframeAnimation) o0).f(arg2);
                    block = 29; continue;
                case 20:
                    o0 = api.com.airbnb.lottie.LottieProperty.H;
                    if (arg1 != o0) { block = 23; continue; }
                case 21:
                    o0 = ((api.K4.BaseStrokeContent) self).q;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    ((api.L4.DropShadowKeyframeAnimation) o0).d(arg2);
                    block = 29; continue;
                case 23:
                    o0 = api.com.airbnb.lottie.LottieProperty.I;
                    if (arg1 != o0) { block = 26; continue; }
                case 24:
                    o0 = ((api.K4.BaseStrokeContent) self).q;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    ((api.L4.DropShadowKeyframeAnimation) o0).e(arg2);
                    block = 29; continue;
                case 26:
                    o0 = api.com.airbnb.lottie.LottieProperty.J;
                    if (arg1 != o0) { block = 29; continue; }
                case 27:
                    arg1 = ((api.K4.BaseStrokeContent) self).q;
                    if (arg1 == null) { block = 29; continue; }
                case 28:
                    ((api.L4.DropShadowKeyframeAnimation) arg1).g(arg2);
                case 29:
                    return;
            }
        }
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "StrokeContent#draw";
                    api.com.airbnb.lottie.c.a(o0);
                    i1 = api.U4.Utils.h(arg2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    api.com.airbnb.lottie.c.b(o0);
                    return;
                case 2:
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    i1 = 0x437f0000;
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i1));
                    o2 = ((api.K4.BaseStrokeContent) self).k;
                    o2 = bridge.Runtime.cast(o2, api.L4.IntegerKeyframeAnimation.class);
                    i2 = ((api.L4.IntegerKeyframeAnimation) o2).p();
                    i2 = Float.floatToRawIntBits((float) i2);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(i2));
                    i2 = 0x42c80000;
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i2));
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(i1));
                    arg3 = (int) Float.intBitsToFloat(arg3);
                    o1 = ((api.K4.BaseStrokeContent) self).i;
                    i2 = 255;
                    i3 = 0;
                    o3 = null;
                    arg3 = api.U4.MiscUtils.c(arg3, i3, i2);
                    ((api.android.graphics.Paint) o1).setAlpha(arg3);
                    oA3 = ((api.K4.BaseStrokeContent) self).i;
                    o1 = ((api.K4.BaseStrokeContent) self).j;
                    o1 = bridge.Runtime.cast(o1, api.L4.FloatKeyframeAnimation.class);
                    i1 = Float.floatToRawIntBits(((api.L4.FloatKeyframeAnimation) o1).p());
                    i2 = Float.floatToRawIntBits(api.U4.Utils.g(arg2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    ((api.android.graphics.Paint) oA3).setStrokeWidth(Float.intBitsToFloat(i1));
                    oA3 = ((api.K4.BaseStrokeContent) self).i;
                    arg3 = Float.floatToRawIntBits(((api.android.graphics.Paint) oA3).getStrokeWidth());
                    i1 = 0;
                    o1 = null;
                    arg3 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i1));
                    if (arg3 > 0) { block = 4; continue; }
                case 3:
                    api.com.airbnb.lottie.c.b(o0);
                    return;
                case 4:
                    ((api.K4.BaseStrokeContent) self).f(arg2);
                    oA3 = ((api.K4.BaseStrokeContent) self).n;
                    if (oA3 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.K4.BaseStrokeContent) self).i;
                    oA3 = ((api.L4.BaseKeyframeAnimation) oA3).h();
                    oA3 = bridge.Runtime.cast(oA3, api.android.graphics.ColorFilter.class);
                    ((api.android.graphics.Paint) o2).setColorFilter(oA3);
                case 6:
                    oA3 = ((api.K4.BaseStrokeContent) self).o;
                    if (oA3 == null) { block = 12; continue; }
                case 7:
                    oA3 = ((api.L4.BaseKeyframeAnimation) oA3).h();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Float.class);
                    arg3 = Float.floatToRawIntBits(((api.java.lang.Float) oA3).floatValue());
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.K4.BaseStrokeContent) self).i;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Paint) o1).setMaskFilter(o2);
                    block = 11; continue;
                case 9:
                    i1 = Float.floatToRawIntBits(((api.K4.BaseStrokeContent) self).p);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.K4.BaseStrokeContent) self).f;
                    o1 = ((api.Q4.BaseLayer) o1).w(Float.intBitsToFloat(arg3));
                    o2 = ((api.K4.BaseStrokeContent) self).i;
                    ((api.android.graphics.Paint) o2).setMaskFilter(o1);
                case 11:
                    ((api.K4.BaseStrokeContent) self).p = Float.intBitsToFloat(arg3);
                case 12:
                    oA3 = ((api.K4.BaseStrokeContent) self).q;
                    if (oA3 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.K4.BaseStrokeContent) self).i;
                    ((api.L4.DropShadowKeyframeAnimation) oA3).b(o1);
                case 14:
                    oA3 = ((api.K4.BaseStrokeContent) self).g;
                    arg3 = ((api.java.util.List) oA3).size();
                    if (i3 >= arg3) { block = 22; continue; }
                case 15:
                    oA3 = ((api.K4.BaseStrokeContent) self).g;
                    oA3 = ((api.java.util.List) oA3).get(i3);
                    oA3 = bridge.Runtime.cast(oA3, api.K4.BaseStrokeContent$b.class);
                    o1 = api.K4.BaseStrokeContent$b.b(oA3);
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    ((api.K4.BaseStrokeContent) self).i(arg1, oA3, arg2);
                    block = 21; continue;
                case 17:
                    o1 = "StrokeContent#buildPath";
                    api.com.airbnb.lottie.c.a(o1);
                    o2 = ((api.K4.BaseStrokeContent) self).b;
                    ((api.android.graphics.Path) o2).reset();
                    o2 = api.K4.BaseStrokeContent$b.a(oA3);
                    i2 = ((api.java.util.List) o2).size();
                    i2 = i2 + -1;
                case 18:
                    if (i2 < 0) { block = 20; continue; }
                case 19:
                    o4 = ((api.K4.BaseStrokeContent) self).b;
                    o5 = api.K4.BaseStrokeContent$b.a(oA3);
                    o5 = ((api.java.util.List) o5).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.K4.PathContent.class);
                    o5 = ((api.K4.PathContent) o5).getPath();
                    ((api.android.graphics.Path) o4).addPath(o5, arg2);
                    i2 = i2 + -1;
                    block = 18; continue;
                case 20:
                    api.com.airbnb.lottie.c.b(o1);
                    oA3 = "StrokeContent#drawPath";
                    api.com.airbnb.lottie.c.a(oA3);
                    o1 = ((api.K4.BaseStrokeContent) self).b;
                    o2 = ((api.K4.BaseStrokeContent) self).i;
                    ((api.android.graphics.Canvas) arg1).drawPath(o1, o2);
                    api.com.airbnb.lottie.c.b(oA3);
                case 21:
                    i3 = i3 + 1;
                    block = 14; continue;
                case 22:
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }

    /** i(Landroid/graphics/Canvas;LK4/a$b;Landroid/graphics/Matrix;)V */
    public static void i(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg3;
                    o3 = "StrokeContent#applyTrimPath";
                    api.com.airbnb.lottie.c.a(o3);
                    o4 = api.K4.BaseStrokeContent$b.b(arg2);
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    api.com.airbnb.lottie.c.b(o3);
                    return;
                case 2:
                    o4 = ((api.K4.BaseStrokeContent) o0).b;
                    ((api.android.graphics.Path) o4).reset();
                    o4 = api.K4.BaseStrokeContent$b.a(arg2);
                    i4 = ((api.java.util.List) o4).size();
                    i4 = i4 + -1;
                case 3:
                    if (i4 < 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.K4.BaseStrokeContent) o0).b;
                    o6 = api.K4.BaseStrokeContent$b.a(arg2);
                    o6 = ((api.java.util.List) o6).get(i4);
                    o6 = bridge.Runtime.cast(o6, api.K4.PathContent.class);
                    o6 = ((api.K4.PathContent) o6).getPath();
                    ((api.android.graphics.Path) o5).addPath(o6, o2);
                    i4 = i4 + -1;
                    block = 3; continue;
                case 5:
                    o4 = api.K4.BaseStrokeContent$b.b(arg2);
                    o4 = ((api.K4.TrimPathContent) o4).i();
                    o4 = ((api.L4.BaseKeyframeAnimation) o4).h();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Float.class);
                    i4 = Float.floatToRawIntBits(((api.java.lang.Float) o4).floatValue());
                    i5 = 0x42c80000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    o6 = api.K4.BaseStrokeContent$b.b(arg2);
                    o6 = ((api.K4.TrimPathContent) o6).f();
                    o6 = ((api.L4.BaseKeyframeAnimation) o6).h();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Float.class);
                    i6 = Float.floatToRawIntBits(((api.java.lang.Float) o6).floatValue());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i5));
                    o5 = api.K4.BaseStrokeContent$b.b(arg2);
                    o5 = ((api.K4.TrimPathContent) o5).g();
                    o5 = ((api.L4.BaseKeyframeAnimation) o5).h();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Float.class);
                    i5 = Float.floatToRawIntBits(((api.java.lang.Float) o5).floatValue());
                    i7 = 0x43b40000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i7));
                    i7 = 0x3c23d70a;
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i7));
                    if (i7 >= 0) { block = 8; continue; }
                case 6:
                    i7 = 0x3f7d70a4;
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i7 <= 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.K4.BaseStrokeContent) o0).b;
                    o4 = ((api.K4.BaseStrokeContent) o0).i;
                    ((api.android.graphics.Canvas) o1).drawPath(o2, o4);
                    api.com.airbnb.lottie.c.b(o3);
                    return;
                case 8:
                    o7 = ((api.K4.BaseStrokeContent) o0).a;
                    o8 = ((api.K4.BaseStrokeContent) o0).b;
                    i9 = 0;
                    o9 = null;
                    ((api.android.graphics.PathMeasure) o7).setPath(o8, i9);
                    o7 = ((api.K4.BaseStrokeContent) o0).a;
                    i7 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o7).getLength());
                case 9:
                    o8 = ((api.K4.BaseStrokeContent) o0).a;
                    i8 = ((api.android.graphics.PathMeasure) o8).nextContour();
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    o8 = ((api.K4.BaseStrokeContent) o0).a;
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o8).getLength());
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i8));
                    block = 9; continue;
                case 11:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i7));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i7));
                    i8 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5)));
                    o6 = api.K4.BaseStrokeContent$b.a(arg2);
                    i6 = ((api.java.util.List) o6).size();
                    i6 = i6 + -1;
                    i10 = 0;
                    o10 = null;
                    i11 = i10;
                case 12:
                    if (i6 < 0) { block = 34; continue; }
                case 13:
                    o12 = ((api.K4.BaseStrokeContent) o0).c;
                    o13 = api.K4.BaseStrokeContent$b.a(arg2);
                    o13 = ((api.java.util.List) o13).get(i6);
                    o13 = bridge.Runtime.cast(o13, api.K4.PathContent.class);
                    o13 = ((api.K4.PathContent) o13).getPath();
                    ((api.android.graphics.Path) o12).set(o13);
                    o12 = ((api.K4.BaseStrokeContent) o0).c;
                    ((api.android.graphics.Path) o12).transform(o2);
                    o12 = ((api.K4.BaseStrokeContent) o0).a;
                    o13 = ((api.K4.BaseStrokeContent) o0).c;
                    ((api.android.graphics.PathMeasure) o12).setPath(o13, i9);
                    o12 = ((api.K4.BaseStrokeContent) o0).a;
                    i12 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o12).getLength());
                    i13 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                    if (i13 <= 0) { block = 20; continue; }
                case 14:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i7));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14));
                    if (i14 >= 0) { block = 20; continue; }
                case 15:
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i11), Float.intBitsToFloat(i13));
                    if (i14 >= 0) { block = 20; continue; }
                case 16:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i7));
                    if (i14 <= 0) { block = 18; continue; }
                case 17:
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i7));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) / Float.intBitsToFloat(i12));
                    block = 19; continue;
                case 18:
                    i14 = i10;
                case 19:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) / Float.intBitsToFloat(i12));
                    i13 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i13), Float.intBitsToFloat(i8)));
                    o15 = ((api.K4.BaseStrokeContent) o0).c;
                    api.U4.Utils.a(o15, Float.intBitsToFloat(i14), Float.intBitsToFloat(i13), Float.intBitsToFloat(i10));
                    o13 = ((api.K4.BaseStrokeContent) o0).c;
                    o14 = ((api.K4.BaseStrokeContent) o0).i;
                    ((api.android.graphics.Canvas) o1).drawPath(o13, o14);
                    block = 33; continue;
                case 20:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i13), Float.intBitsToFloat(i4));
                    if (i14 < 0) { block = 33; continue; }
                case 21:
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i5));
                    if (i14 <= 0) { block = 23; continue; }
                case 22:
                    block = 33; continue;
                case 23:
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i13), Float.intBitsToFloat(i5));
                    if (i14 > 0) { block = 26; continue; }
                case 24:
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i11));
                    if (i14 >= 0) { block = 26; continue; }
                case 25:
                    o13 = ((api.K4.BaseStrokeContent) o0).c;
                    o14 = ((api.K4.BaseStrokeContent) o0).i;
                    ((api.android.graphics.Canvas) o1).drawPath(o13, o14);
                    block = 33; continue;
                case 26:
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i11));
                    if (i14 >= 0) { block = 28; continue; }
                case 27:
                    i14 = i10;
                    block = 29; continue;
                case 28:
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i11));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) / Float.intBitsToFloat(i12));
                case 29:
                    i13 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i13));
                    if (i13 <= 0) { block = 31; continue; }
                case 30:
                    i13 = i8;
                    block = 32; continue;
                case 31:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) / Float.intBitsToFloat(i12));
                case 32:
                    o15 = ((api.K4.BaseStrokeContent) o0).c;
                    api.U4.Utils.a(o15, Float.intBitsToFloat(i14), Float.intBitsToFloat(i13), Float.intBitsToFloat(i10));
                    o13 = ((api.K4.BaseStrokeContent) o0).c;
                    o14 = ((api.K4.BaseStrokeContent) o0).i;
                    ((api.android.graphics.Canvas) o1).drawPath(o13, o14);
                case 33:
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i6 = i6 + -1;
                    block = 12; continue;
                case 34:
                    api.com.airbnb.lottie.c.b(o3);
                    return;
            }
        }
    }
}
