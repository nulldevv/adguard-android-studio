package lowered.K4;

/** StrokeContent.java (K4.t) */
public final class StrokeContent {
    /** LQ4/b; */
    public Object r;
    public String s;
    public boolean t;
    /** LL4/a; */
    public Object u;
    /** LL4/a; */
    public Object v;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i6 = 0, iA1 = 0;
        o0 = ((api.P4.ShapeStroke) arg3).b();
        o4 = ((api.P4.ShapeStroke$b) o0).toPaintCap();
        o0 = ((api.P4.ShapeStroke) arg3).e();
        o5 = ((api.P4.ShapeStroke$c) o0).toPaintJoin();
        i6 = Float.floatToRawIntBits(((api.P4.ShapeStroke) arg3).g());
        o7 = ((api.P4.ShapeStroke) arg3).i();
        o8 = ((api.P4.ShapeStroke) arg3).j();
        o9 = ((api.P4.ShapeStroke) arg3).f();
        o10 = ((api.P4.ShapeStroke) arg3).d();
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.K4.BaseStrokeContent) o1).$init(o2, o3, o4, o5, Float.intBitsToFloat(i6), o7, o8, o9, o10);
        ((api.K4.StrokeContent) self).r = arg2;
        arg1 = ((api.P4.ShapeStroke) arg3).h();
        ((api.K4.StrokeContent) self).s = arg1;
        iA1 = ((api.P4.ShapeStroke) arg3).k();
        ((api.K4.StrokeContent) self).t = iA1;
        arg1 = ((api.P4.ShapeStroke) arg3).c();
        arg1 = ((api.O4.AnimatableColorValue) arg1).m();
        ((api.K4.StrokeContent) self).u = arg1;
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
                    o0 = api.com.airbnb.lottie.LottieProperty.b;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.K4.StrokeContent) self).u;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 8; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.K;
                    if (arg1 != o0) { block = 8; continue; }
                case 3:
                    arg1 = ((api.K4.StrokeContent) self).v;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.K4.StrokeContent) self).r;
                    ((api.Q4.BaseLayer) o0).G(arg1);
                case 5:
                    if (arg2 != null) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.K4.StrokeContent) self).v = arg1;
                    block = 8; continue;
                case 7:
                    arg1 = api.L4.ValueCallbackKeyframeAnimation.$allocate();
                    ((api.L4.ValueCallbackKeyframeAnimation) arg1).$init(arg2);
                    ((api.K4.StrokeContent) self).v = arg1;
                    ((api.L4.BaseKeyframeAnimation) arg1).a(self);
                    arg1 = ((api.K4.StrokeContent) self).r;
                    arg2 = ((api.K4.StrokeContent) self).u;
                    ((api.Q4.BaseLayer) arg1).i(arg2);
                case 8:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.StrokeContent) self).s;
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
                    i0 = ((api.K4.StrokeContent) self).t;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.K4.BaseStrokeContent) self).i;
                    o1 = ((api.K4.StrokeContent) self).u;
                    o1 = bridge.Runtime.cast(o1, api.L4.ColorKeyframeAnimation.class);
                    i1 = ((api.L4.ColorKeyframeAnimation) o1).p();
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = ((api.K4.StrokeContent) self).v;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.K4.BaseStrokeContent) self).i;
                    o0 = ((api.L4.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.ColorFilter.class);
                    ((api.android.graphics.Paint) o1).setColorFilter(o0);
                case 4:
                    ((api.K4.BaseStrokeContent) self).$parent$h(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
