package lowered.K4;

/** RectangleContent.java (K4.o) */
public final class RectangleContent {
    /** Landroid/graphics/Path; */
    public Object a;
    /** Landroid/graphics/RectF; */
    public Object b;
    public String c;
    public boolean d;
    /** Lcom/airbnb/lottie/D; */
    public Object e;
    /** LL4/a; */
    public Object f;
    /** LL4/a; */
    public Object g;
    /** LL4/a; */
    public Object h;
    /** LK4/b; */
    public Object i;
    /** LL4/a; */
    public Object j;
    public boolean k;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.K4.RectangleContent) self).a = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.K4.RectangleContent) self).b = o0;
        o0 = api.K4.CompoundTrimPathContent.$allocate();
        ((api.K4.CompoundTrimPathContent) o0).$init();
        ((api.K4.RectangleContent) self).i = o0;
        i0 = 0;
        o0 = null;
        ((api.K4.RectangleContent) self).j = o0;
        o0 = ((api.P4.RectangleShape) arg3).c();
        ((api.K4.RectangleContent) self).c = o0;
        i0 = ((api.P4.RectangleShape) arg3).f();
        ((api.K4.RectangleContent) self).d = i0;
        ((api.K4.RectangleContent) self).e = arg1;
        arg1 = ((api.P4.RectangleShape) arg3).d();
        arg1 = ((api.O4.AnimatableValue) arg1).m();
        ((api.K4.RectangleContent) self).f = arg1;
        o0 = ((api.P4.RectangleShape) arg3).e();
        o0 = ((api.O4.AnimatableValue) o0).m();
        ((api.K4.RectangleContent) self).g = o0;
        arg3 = ((api.P4.RectangleShape) arg3).b();
        arg3 = ((api.O4.AnimatableFloatValue) arg3).m();
        ((api.K4.RectangleContent) self).h = arg3;
        ((api.Q4.BaseLayer) arg2).i(arg1);
        ((api.Q4.BaseLayer) arg2).i(o0);
        ((api.Q4.BaseLayer) arg2).i(arg3);
        ((api.L4.BaseKeyframeAnimation) arg1).a(self);
        ((api.L4.BaseKeyframeAnimation) o0).a(self);
        ((api.L4.BaseKeyframeAnimation) arg3).a(self);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.K4.RectangleContent) self).k = i0;
        o0 = ((api.K4.RectangleContent) self).e;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        ((api.K4.RectangleContent) self).f();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    if (iA2 >= i0) { block = 8; continue; }
                case 2:
                    o0 = ((api.java.util.List) arg1).get(iA2);
                    o0 = bridge.Runtime.cast(o0, api.K4.Content.class);
                    i1 = (o0 instanceof api.K4.TrimPathContent ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.K4.TrimPathContent.class);
                    o2 = ((api.K4.TrimPathContent) o1).j();
                    o3 = api.P4.ShapeTrimPath$a.SIMULTANEOUSLY;
                    if (o2 != o3) { block = 5; continue; }
                case 4:
                    o0 = ((api.K4.RectangleContent) self).i;
                    ((api.K4.CompoundTrimPathContent) o0).a(o1);
                    ((api.K4.TrimPathContent) o1).c(self);
                    block = 7; continue;
                case 5:
                    i1 = (o0 instanceof api.K4.RoundedCornersContent ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.K4.RoundedCornersContent.class);
                    o0 = ((api.K4.RoundedCornersContent) o0).g();
                    ((api.K4.RectangleContent) self).j = o0;
                case 7:
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** c(LN4/e;ILjava/util/List;LN4/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.U4.MiscUtils.k(arg1, arg2, arg3, arg4, self);
        return;
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.airbnb.lottie.LottieProperty.l;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.K4.RectangleContent) self).g;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 6; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.n;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.K4.RectangleContent) self).f;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 6; continue;
                case 4:
                    o0 = api.com.airbnb.lottie.LottieProperty.m;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.K4.RectangleContent) self).h;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                case 6:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.RectangleContent) self).c;
        return o0;
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.K4.RectangleContent) o0).k;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.K4.RectangleContent) o0).a;
                    return o1;
                case 2:
                    o1 = ((api.K4.RectangleContent) o0).a;
                    ((api.android.graphics.Path) o1).reset();
                    i1 = ((api.K4.RectangleContent) o0).d;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    ((api.K4.RectangleContent) o0).k = i2;
                    o1 = ((api.K4.RectangleContent) o0).a;
                    return o1;
                case 4:
                    o1 = ((api.K4.RectangleContent) o0).g;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).x);
                    i4 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.PointF) o1).y);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i4));
                    o5 = ((api.K4.RectangleContent) o0).h;
                    i6 = 0;
                    o6 = null;
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    i5 = i6;
                    block = 7; continue;
                case 6:
                    o5 = bridge.Runtime.cast(o5, api.L4.FloatKeyframeAnimation.class);
                    i5 = Float.floatToRawIntBits(((api.L4.FloatKeyframeAnimation) o5).p());
                case 7:
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i7 != 0) { block = 10; continue; }
                case 8:
                    o7 = ((api.K4.RectangleContent) o0).j;
                    if (o7 == null) { block = 10; continue; }
                case 9:
                    o5 = ((api.L4.BaseKeyframeAnimation) o7).h();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Float.class);
                    i5 = Float.floatToRawIntBits(((api.java.lang.Float) o5).floatValue());
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1)));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7)));
                case 10:
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1)));
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                    if (i8 <= 0) { block = 12; continue; }
                case 11:
                    i5 = i7;
                case 12:
                    o7 = ((api.K4.RectangleContent) o0).f;
                    o7 = ((api.L4.BaseKeyframeAnimation) o7).h();
                    o7 = bridge.Runtime.cast(o7, api.android.graphics.PointF.class);
                    o8 = ((api.K4.RectangleContent) o0).a;
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i3));
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i1));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i5));
                    ((api.android.graphics.Path) o8).moveTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    o8 = ((api.K4.RectangleContent) o0).a;
                    i9 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i3));
                    i10 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i1));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i5));
                    ((api.android.graphics.Path) o8).lineTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i9 = 0;
                    o9 = null;
                    i10 = 0x42b40000;
                    if (i8 <= 0) { block = 14; continue; }
                case 13:
                    o11 = ((api.K4.RectangleContent) o0).b;
                    i12 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i3));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i14));
                    i15 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i1));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i16) - Float.intBitsToFloat(i14));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i3));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) o11).set(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), Float.intBitsToFloat(i12), Float.intBitsToFloat(i15));
                    o11 = ((api.K4.RectangleContent) o0).a;
                    o12 = ((api.K4.RectangleContent) o0).b;
                    ((api.android.graphics.Path) o11).arcTo(o12, Float.intBitsToFloat(i6), Float.intBitsToFloat(i10), i9);
                case 14:
                    o6 = ((api.K4.RectangleContent) o0).a;
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i5));
                    i12 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o6).lineTo(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12));
                    if (i8 <= 0) { block = 16; continue; }
                case 15:
                    o6 = ((api.K4.RectangleContent) o0).b;
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    i13 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i1));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) - Float.intBitsToFloat(i15));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i15));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i1));
                    ((api.android.graphics.RectF) o6).set(Float.intBitsToFloat(i12), Float.intBitsToFloat(i14), Float.intBitsToFloat(i11), Float.intBitsToFloat(i13));
                    o6 = ((api.K4.RectangleContent) o0).a;
                    o11 = ((api.K4.RectangleContent) o0).b;
                    ((api.android.graphics.Path) o6).arcTo(o11, Float.intBitsToFloat(i10), Float.intBitsToFloat(i10), i9);
                case 16:
                    o6 = ((api.K4.RectangleContent) o0).a;
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    i12 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i1));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i5));
                    ((api.android.graphics.Path) o6).lineTo(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12));
                    if (i8 <= 0) { block = 18; continue; }
                case 17:
                    o6 = ((api.K4.RectangleContent) o0).b;
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    i13 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i1));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i15));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i1));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i15));
                    ((api.android.graphics.RectF) o6).set(Float.intBitsToFloat(i12), Float.intBitsToFloat(i14), Float.intBitsToFloat(i11), Float.intBitsToFloat(i13));
                    o6 = ((api.K4.RectangleContent) o0).a;
                    o11 = ((api.K4.RectangleContent) o0).b;
                    i12 = 0x43340000;
                    ((api.android.graphics.Path) o6).arcTo(o11, Float.intBitsToFloat(i12), Float.intBitsToFloat(i10), i9);
                case 18:
                    o6 = ((api.K4.RectangleContent) o0).a;
                    i11 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i3));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i5));
                    i12 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o6).lineTo(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12));
                    if (i8 <= 0) { block = 20; continue; }
                case 19:
                    o6 = ((api.K4.RectangleContent) o0).b;
                    i8 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).x);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(((api.android.graphics.PointF) o7).y);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i1));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    ((api.android.graphics.RectF) o6).set(Float.intBitsToFloat(i11), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i4));
                    o1 = ((api.K4.RectangleContent) o0).a;
                    o3 = ((api.K4.RectangleContent) o0).b;
                    i4 = 0x43870000;
                    ((api.android.graphics.Path) o1).arcTo(o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i10), i9);
                case 20:
                    o1 = ((api.K4.RectangleContent) o0).a;
                    ((api.android.graphics.Path) o1).close();
                    o1 = ((api.K4.RectangleContent) o0).i;
                    o3 = ((api.K4.RectangleContent) o0).a;
                    ((api.K4.CompoundTrimPathContent) o1).b(o3);
                    ((api.K4.RectangleContent) o0).k = i2;
                    o1 = ((api.K4.RectangleContent) o0).a;
                    return o1;
            }
        }
    }
}
