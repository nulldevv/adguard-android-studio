package lowered.K4;

/** RepeaterContent.java (K4.p) */
public final class RepeaterContent {
    /** Landroid/graphics/Matrix; */
    public Object a;
    /** Landroid/graphics/Path; */
    public Object b;
    /** Lcom/airbnb/lottie/D; */
    public Object c;
    /** LQ4/b; */
    public Object d;
    public String e;
    public boolean f;
    /** LL4/a; */
    public Object g;
    /** LL4/a; */
    public Object h;
    /** LL4/p; */
    public Object i;
    /** LK4/d; */
    public Object j;

    /** <init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.K4.RepeaterContent) self).a = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.K4.RepeaterContent) self).b = o0;
        ((api.K4.RepeaterContent) self).c = arg1;
        ((api.K4.RepeaterContent) self).d = arg2;
        arg1 = ((api.P4.Repeater) arg3).c();
        ((api.K4.RepeaterContent) self).e = arg1;
        iA1 = ((api.P4.Repeater) arg3).f();
        ((api.K4.RepeaterContent) self).f = iA1;
        arg1 = ((api.P4.Repeater) arg3).b();
        arg1 = ((api.O4.AnimatableFloatValue) arg1).m();
        ((api.K4.RepeaterContent) self).g = arg1;
        ((api.Q4.BaseLayer) arg2).i(arg1);
        ((api.L4.BaseKeyframeAnimation) arg1).a(self);
        arg1 = ((api.P4.Repeater) arg3).d();
        arg1 = ((api.O4.AnimatableFloatValue) arg1).m();
        ((api.K4.RepeaterContent) self).h = arg1;
        ((api.Q4.BaseLayer) arg2).i(arg1);
        ((api.L4.BaseKeyframeAnimation) arg1).a(self);
        arg1 = ((api.P4.Repeater) arg3).e();
        arg1 = ((api.O4.AnimatableTransform) arg1).b();
        ((api.K4.RepeaterContent) self).i = arg1;
        ((api.L4.TransformKeyframeAnimation) arg1).a(arg2);
        ((api.L4.TransformKeyframeAnimation) arg1).b(self);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.RepeaterContent) self).c;
        ((api.com.airbnb.lottie.LottieDrawable) o0).invalidateSelf();
        return;
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.RepeaterContent) self).j;
        ((api.K4.ContentGroup) o0).b(arg1, arg2);
        return;
    }

    /** c(LN4/e;ILjava/util/List;LN4/e;)V */
    public static void c(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.U4.MiscUtils.k(arg1, arg2, arg3, arg4, self);
        return;
    }

    /** e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.RepeaterContent) self).j;
        ((api.K4.ContentGroup) o0).e(arg1, arg2, arg3);
        return;
    }

    /** f(Ljava/util/ListIterator;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.RepeaterContent) self).j;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.java.util.ListIterator) arg1).previous();
                    if (o0 == self) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                case 6:
                    i0 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.java.util.ListIterator) arg1).previous();
                    o0 = bridge.Runtime.cast(o0, api.K4.Content.class);
                    ((api.java.util.List) o6).add(o0);
                    ((api.java.util.ListIterator) arg1).remove();
                    block = 6; continue;
                case 8:
                    api.java.util.Collections.reverse(o6);
                    arg1 = api.K4.ContentGroup.$allocate();
                    o2 = ((api.K4.RepeaterContent) self).c;
                    o3 = ((api.K4.RepeaterContent) self).d;
                    i5 = ((api.K4.RepeaterContent) self).f;
                    i7 = 0;
                    o7 = null;
                    o4 = "Repeater";
                    o1 = arg1;
                    ((api.K4.ContentGroup) o1).$init(o2, o3, o4, i5, o6, o7);
                    ((api.K4.RepeaterContent) self).j = arg1;
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;LV4/c;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.RepeaterContent) self).i;
                    i0 = ((api.L4.TransformKeyframeAnimation) o0).c(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.airbnb.lottie.LottieProperty.u;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.K4.RepeaterContent) self).g;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                    block = 6; continue;
                case 4:
                    o0 = api.com.airbnb.lottie.LottieProperty.v;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.K4.RepeaterContent) self).h;
                    ((api.L4.BaseKeyframeAnimation) arg1).n(arg2);
                case 6:
                    return;
            }
        }
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K4.RepeaterContent) self).e;
        return o0;
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.RepeaterContent) self).j;
                    o0 = ((api.K4.ContentGroup) o0).getPath();
                    o1 = ((api.K4.RepeaterContent) self).b;
                    ((api.android.graphics.Path) o1).reset();
                    o1 = ((api.K4.RepeaterContent) self).g;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.K4.RepeaterContent) self).h;
                    o2 = ((api.L4.BaseKeyframeAnimation) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = i1 + -1;
                case 1:
                    if (i1 < 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.K4.RepeaterContent) self).a;
                    o4 = ((api.K4.RepeaterContent) self).i;
                    i5 = Float.floatToRawIntBits((float) i1);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    o4 = ((api.L4.TransformKeyframeAnimation) o4).g(Float.intBitsToFloat(i5));
                    ((api.android.graphics.Matrix) o3).set(o4);
                    o3 = ((api.K4.RepeaterContent) self).b;
                    o4 = ((api.K4.RepeaterContent) self).a;
                    ((api.android.graphics.Path) o3).addPath(o0, o4);
                    i1 = i1 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.K4.RepeaterContent) self).b;
                    return o0;
            }
        }
    }

    /** h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;I)V */
    public static void h(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.RepeaterContent) self).g;
                    o0 = ((api.L4.BaseKeyframeAnimation) o0).h();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Float.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) o0).floatValue());
                    o1 = ((api.K4.RepeaterContent) self).h;
                    o1 = ((api.L4.BaseKeyframeAnimation) o1).h();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o1).floatValue());
                    o2 = ((api.K4.RepeaterContent) self).i;
                    o2 = ((api.L4.TransformKeyframeAnimation) o2).i();
                    o2 = ((api.L4.BaseKeyframeAnimation) o2).h();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    i3 = 0x42c80000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    o4 = ((api.K4.RepeaterContent) self).i;
                    o4 = ((api.L4.TransformKeyframeAnimation) o4).e();
                    o4 = ((api.L4.BaseKeyframeAnimation) o4).h();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Float.class);
                    i4 = Float.floatToRawIntBits(((api.java.lang.Float) o4).floatValue());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    i3 = (int) Float.intBitsToFloat(i0);
                    i3 = i3 + -1;
                case 1:
                    if (i3 < 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.K4.RepeaterContent) self).a;
                    ((api.android.graphics.Matrix) o5).set(arg2);
                    o5 = ((api.K4.RepeaterContent) self).a;
                    o6 = ((api.K4.RepeaterContent) self).i;
                    i7 = Float.floatToRawIntBits((float) i3);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i1));
                    o6 = ((api.L4.TransformKeyframeAnimation) o6).g(Float.intBitsToFloat(i8));
                    ((api.android.graphics.Matrix) o5).preConcat(o6);
                    i5 = Float.floatToRawIntBits((float) arg3);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i0));
                    i6 = Float.floatToRawIntBits(api.U4.MiscUtils.i(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4), Float.intBitsToFloat(i7)));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    o6 = ((api.K4.RepeaterContent) self).j;
                    o7 = ((api.K4.RepeaterContent) self).a;
                    i5 = (int) Float.intBitsToFloat(i5);
                    ((api.K4.ContentGroup) o6).h(arg1, o7, i5);
                    i3 = i3 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
