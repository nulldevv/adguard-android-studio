package lowered.K4;

/** FillContent.java (K4.g) */
public final class FillContent {
    /** Landroid/graphics/Path; */
    public Object a;
    /** Landroid/graphics/Paint; */
    public Object b;
    /** LQ4/b; */
    public Object c;
    public String d;
    public boolean e;
    /** Ljava/util/List; */
    public Object f;
    /** LL4/a; */
    public Object g;
    /** LL4/a; */
    public Object h;
    /** LL4/a; */
    public Object i;
    /** Lcom/airbnb/lottie/D; */
    public Object j;
    /** LL4/a; */
    public Object k;
    public float l;
    /** LL4/c; */
    public Object m;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/o;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.K4.FillContent) self).a = o0;
                    o1 = api.J4.LPaint.$allocate();
                    i2 = 1;
                    ((api.J4.LPaint) o1).$init(i2);
                    ((api.K4.FillContent) self).b = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.K4.FillContent) self).f = o1;
                    ((api.K4.FillContent) self).c = arg2;
                    o1 = ((api.P4.ShapeFill) arg3).d();
                    ((api.K4.FillContent) self).d = o1;
                    i1 = ((api.P4.ShapeFill) arg3).f();
                    ((api.K4.FillContent) self).e = i1;
                    ((api.K4.FillContent) self).j = arg1;
                    arg1 = ((api.Q4.BaseLayer) arg2).v();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.Q4.BaseLayer) arg2).v();
                    arg1 = ((api.P4.BlurEffect) arg1).a();
                    arg1 = ((api.O4.AnimatableFloatValue) arg1).m();
                    ((api.K4.FillContent) self).k = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.FillContent) self).k;
                    ((api.Q4.BaseLayer) arg2).i(arg1);
                case 2:
                    arg1 = ((api.Q4.BaseLayer) arg2).x();
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.L4.DropShadowKeyframeAnimation.$allocate();
                    o1 = ((api.Q4.BaseLayer) arg2).x();
                    ((api.L4.DropShadowKeyframeAnimation) arg1).$init(self, arg2, o1);
                    ((api.K4.FillContent) self).m = arg1;
                case 4:
                    arg1 = ((api.P4.ShapeFill) arg3).b();
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    arg1 = ((api.P4.ShapeFill) arg3).e();
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.P4.ShapeFill) arg3).c();
                    ((api.android.graphics.Path) o0).setFillType(arg1);
                    arg1 = ((api.P4.ShapeFill) arg3).b();
                    arg1 = ((api.O4.AnimatableColorValue) arg1).m();
                    ((api.K4.FillContent) self).g = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    ((api.Q4.BaseLayer) arg2).i(arg1);
                    arg1 = ((api.P4.ShapeFill) arg3).e();
                    arg1 = ((api.O4.AnimatableIntegerValue) arg1).m();
                    ((api.K4.FillContent) self).h = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    ((api.Q4.BaseLayer) arg2).i(arg1);
                    return;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.K4.FillContent) self).g = arg1;
                    ((api.K4.FillContent) self).h = arg1;
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.FillContent) self).j;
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
                    o0 = bridge.Runtime.cast(o0, api.K4.Content.class);
                    i1 = (o0 instanceof api.K4.PathContent ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.K4.FillContent) self).f;
                    o0 = bridge.Runtime.cast(o0, api.K4.PathContent.class);
                    ((api.java.util.List) o1).add(o0);
                case 4:
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 5:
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
        Object o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.K4.FillContent) self).a;
                    ((api.android.graphics.Path) oA3).reset();
                    arg3 = 0;
                    oA3 = null;
                    i0 = arg3;
                case 1:
                    o1 = ((api.K4.FillContent) self).f;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.K4.FillContent) self).a;
                    o2 = ((api.K4.FillContent) self).f;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.K4.PathContent.class);
                    o2 = ((api.K4.PathContent) o2).getPath();
                    ((api.android.graphics.Path) o1).addPath(o2, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = ((api.K4.FillContent) self).a;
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

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.LottieProperty.a;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.K4.FillContent) self).g;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 29; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.d;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.K4.FillContent) self).h;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 29; continue;
                case 4:
                    o0 = api.com.airbnb.lottie.LottieProperty.K;
                    if (arg1 != o0) { block = 10; continue; }
                case 5:
                    arg1 = ((api.K4.FillContent) self).i;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.K4.FillContent) self).c;
                    ((api.Q4.BaseLayer) o0).G(arg1);
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.K4.FillContent) self).i = arg1;
                    block = 29; continue;
                case 9:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.K4.FillContent) self).i = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.FillContent) self).c;
                    arg2 = ((api.K4.FillContent) self).i;
                    ((api.Q4.BaseLayer) arg1).i(arg2);
                    block = 29; continue;
                case 10:
                    o0 = api.com.airbnb.lottie.LottieProperty.j;
                    if (arg1 != o0) { block = 14; continue; }
                case 11:
                    arg1 = ((api.K4.FillContent) self).k;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 29; continue;
                case 13:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.K4.FillContent) self).k = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.FillContent) self).c;
                    arg2 = ((api.K4.FillContent) self).k;
                    ((api.Q4.BaseLayer) arg1).i(arg2);
                    block = 29; continue;
                case 14:
                    o0 = api.com.airbnb.lottie.LottieProperty.e;
                    if (arg1 != o0) { block = 17; continue; }
                case 15:
                    o0 = ((api.K4.FillContent) self).m;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    ((api.L4.DropShadowKeyframeAnimation) o0).c(arg2);
                    block = 29; continue;
                case 17:
                    o0 = api.com.airbnb.lottie.LottieProperty.G;
                    if (arg1 != o0) { block = 20; continue; }
                case 18:
                    o0 = ((api.K4.FillContent) self).m;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.L4.DropShadowKeyframeAnimation) o0).f(arg2);
                    block = 29; continue;
                case 20:
                    o0 = api.com.airbnb.lottie.LottieProperty.H;
                    if (arg1 != o0) { block = 23; continue; }
                case 21:
                    o0 = ((api.K4.FillContent) self).m;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    ((api.L4.DropShadowKeyframeAnimation) o0).d(arg2);
                    block = 29; continue;
                case 23:
                    o0 = api.com.airbnb.lottie.LottieProperty.I;
                    if (arg1 != o0) { block = 26; continue; }
                case 24:
                    o0 = ((api.K4.FillContent) self).m;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    ((api.L4.DropShadowKeyframeAnimation) o0).e(arg2);
                    block = 29; continue;
                case 26:
                    o0 = api.com.airbnb.lottie.LottieProperty.J;
                    if (arg1 != o0) { block = 29; continue; }
                case 27:
                    arg1 = ((api.K4.FillContent) self).m;
                    if (arg1 == null) { block = 29; continue; }
                case 28:
                    ((api.L4.DropShadowKeyframeAnimation) arg1).g(arg2);
                case 29:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.FillContent) self).d;
        return o0;
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.K4.FillContent) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "FillContent#draw";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.K4.FillContent) self).g;
                    o1 = bridge.Runtime.cast(o1, api.L4.ColorKeyframeAnimation.class);
                    i1 = ((api.L4.ColorKeyframeAnimation) o1).p();
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    i2 = 0x437f0000;
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i2));
                    o3 = ((api.K4.FillContent) self).h;
                    o3 = ((api.L4.BaseKeyframeAnimation) o3).h();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = Float.floatToRawIntBits((float) i3);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(i3));
                    i3 = 0x42c80000;
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(i3));
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(i2));
                    arg3 = (int) Float.intBitsToFloat(arg3);
                    o2 = ((api.K4.FillContent) self).b;
                    i3 = 255;
                    i4 = 0;
                    o4 = null;
                    arg3 = api.U4.MiscUtils.c(arg3, i4, i3);
                    arg3 = arg3 << 24;
                    i3 = 0xffffff;
                    i1 = i1 & i3;
                    arg3 = arg3 | i1;
                    ((api.android.graphics.Paint) o2).setColor(arg3);
                    oA3 = ((api.K4.FillContent) self).i;
                    if (oA3 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.K4.FillContent) self).b;
                    oA3 = ((api.L4.BaseKeyframeAnimation) oA3).h();
                    oA3 = bridge.Runtime.cast(oA3, api.android.graphics.ColorFilter.class);
                    ((api.android.graphics.Paint) o1).setColorFilter(oA3);
                case 4:
                    oA3 = ((api.K4.FillContent) self).k;
                    if (oA3 == null) { block = 10; continue; }
                case 5:
                    oA3 = ((api.L4.BaseKeyframeAnimation) oA3).h();
                    oA3 = bridge.Runtime.cast(oA3, api.java.lang.Float.class);
                    arg3 = Float.floatToRawIntBits(((api.java.lang.Float) oA3).floatValue());
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.K4.FillContent) self).b;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Paint) o1).setMaskFilter(o2);
                    block = 9; continue;
                case 7:
                    i1 = Float.floatToRawIntBits(((api.K4.FillContent) self).l);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.K4.FillContent) self).c;
                    o1 = ((api.Q4.BaseLayer) o1).w(Float.intBitsToFloat(arg3));
                    o2 = ((api.K4.FillContent) self).b;
                    ((api.android.graphics.Paint) o2).setMaskFilter(o1);
                case 9:
                    ((api.K4.FillContent) self).l = Float.intBitsToFloat(arg3);
                case 10:
                    oA3 = ((api.K4.FillContent) self).m;
                    if (oA3 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.K4.FillContent) self).b;
                    ((api.L4.DropShadowKeyframeAnimation) oA3).b(o1);
                case 12:
                    oA3 = ((api.K4.FillContent) self).a;
                    ((api.android.graphics.Path) oA3).reset();
                case 13:
                    oA3 = ((api.K4.FillContent) self).f;
                    arg3 = ((api.java.util.List) oA3).size();
                    if (i4 >= arg3) { block = 15; continue; }
                case 14:
                    oA3 = ((api.K4.FillContent) self).a;
                    o1 = ((api.K4.FillContent) self).f;
                    o1 = ((api.java.util.List) o1).get(i4);
                    o1 = bridge.Runtime.cast(o1, api.K4.PathContent.class);
                    o1 = ((api.K4.PathContent) o1).getPath();
                    ((api.android.graphics.Path) oA3).addPath(o1, arg2);
                    i4 = i4 + 1;
                    block = 13; continue;
                case 15:
                    arg2 = ((api.K4.FillContent) self).a;
                    oA3 = ((api.K4.FillContent) self).b;
                    ((api.android.graphics.Canvas) arg1).drawPath(arg2, oA3);
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }
}
