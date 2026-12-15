package lowered.L4;

/** BaseKeyframeAnimation.java (L4.a) */
public abstract class BaseKeyframeAnimation {
    /** Ljava/util/List; */
    public Object a;
    public boolean b;
    /** LL4/a$d; */
    public Object c;
    public float d;
    /** LV4/c; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object f;
    public float g;
    public float h;

    /** i(LV4/a;F)Ljava/lang/Object; */
    public abstract Object i(Object arg1, float arg2);

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 1;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.L4.BaseKeyframeAnimation) self).a = o0;
        i0 = 0;
        o0 = null;
        ((api.L4.BaseKeyframeAnimation) self).b = i0;
        i0 = 0;
        o0 = null;
        ((api.L4.BaseKeyframeAnimation) self).d = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.L4.BaseKeyframeAnimation) self).f = o0;
        i0 = -1082130432;
        ((api.L4.BaseKeyframeAnimation) self).g = Float.intBitsToFloat(i0);
        ((api.L4.BaseKeyframeAnimation) self).h = Float.intBitsToFloat(i0);
        arg1 = api.L4.BaseKeyframeAnimation.o(arg1);
        ((api.L4.BaseKeyframeAnimation) self).c = arg1;
        return;
    }

    /** o(Ljava/util/List;)LL4/a$d; */
    public static Object o(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.L4.BaseKeyframeAnimation$c.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.L4.BaseKeyframeAnimation$c) arg1).$init(o0);
                    return arg1;
                case 2:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.L4.BaseKeyframeAnimation$f.$allocate();
                    ((api.L4.BaseKeyframeAnimation$f) o0).$init(arg1);
                    return o0;
                case 4:
                    o0 = api.L4.BaseKeyframeAnimation$e.$allocate();
                    ((api.L4.BaseKeyframeAnimation$e) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** a(LL4/a$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.L4.BaseKeyframeAnimation) self).a;
        ((api.java.util.List) o0).add(arg1);
        return;
    }

    /** b()LV4/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "BaseKeyframeAnimation#getCurrentKeyframe";
        api.com.airbnb.lottie.c.a(o0);
        o1 = ((api.L4.BaseKeyframeAnimation) self).c;
        o1 = ((api.L4.BaseKeyframeAnimation$d) o1).b();
        api.com.airbnb.lottie.c.b(o0);
        return o1;
    }

    /** c()F */
    public static float c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).h);
                    i1 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).c;
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation$d) o0).d());
                    ((api.L4.BaseKeyframeAnimation) self).h = Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).h);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** d()F */
    public static float d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).b();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.V4.Keyframe) o0).h();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.V4.Keyframe) o0).d;
                    i1 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).e());
                    i0 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o0).getInterpolation(Float.intBitsToFloat(i1)));
                    return Float.intBitsToFloat(i0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** e()F */
    public static float e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L4.BaseKeyframeAnimation) self).b;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i1);
                case 2:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).b();
                    i2 = ((api.V4.Keyframe) o0).h();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    i1 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).d);
                    i2 = Float.floatToRawIntBits(((api.V4.Keyframe) o0).e());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.V4.Keyframe) o0).b());
                    i0 = Float.floatToRawIntBits(((api.V4.Keyframe) o0).e());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** f()F */
    public static float f(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).d);
        return Float.intBitsToFloat(i0);
    }

    /** g()F */
    public static float g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).g);
                    i1 = -1082130432;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).c;
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation$d) o0).e());
                    ((api.L4.BaseKeyframeAnimation) self).g = Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).g);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** h()Ljava/lang/Object; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).e());
                    o1 = ((api.L4.BaseKeyframeAnimation) self).e;
                    if (o1 != null) { block = 3; continue; }
                case 1:
                    o1 = ((api.L4.BaseKeyframeAnimation) self).c;
                    i1 = ((api.L4.BaseKeyframeAnimation$d) o1).a(Float.intBitsToFloat(i0));
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).f;
                    return o0;
                case 3:
                    o1 = ((api.L4.BaseKeyframeAnimation) self).b();
                    o2 = ((api.V4.Keyframe) o1).e;
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.V4.Keyframe) o1).f;
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i2 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o2).getInterpolation(Float.intBitsToFloat(i0)));
                    o3 = ((api.V4.Keyframe) o1).f;
                    i3 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o3).getInterpolation(Float.intBitsToFloat(i0)));
                    o0 = ((api.L4.BaseKeyframeAnimation) self).j(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    block = 7; continue;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).d());
                    o0 = ((api.L4.BaseKeyframeAnimation) self).i(o1, Float.intBitsToFloat(i0));
                case 7:
                    ((api.L4.BaseKeyframeAnimation) self).f = o0;
                    return o0;
            }
        }
    }

    /** j(LV4/a;FFF)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object oA2 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        oA2 = "This animation does not support split dimensions!";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.L4.BaseKeyframeAnimation) self).a;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.L4.BaseKeyframeAnimation) self).a;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.L4.BaseKeyframeAnimation$b.class);
                    ((api.L4.BaseKeyframeAnimation$b) o1).a();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.L4.BaseKeyframeAnimation) self).b = i0;
        return;
    }

    /** m(F)V */
    public static void m(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).c;
                    i0 = ((api.L4.BaseKeyframeAnimation$d) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).g());
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).g());
                    block = 6; continue;
                case 4:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).c());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    bits1 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).c());
                case 6:
                    i0 = Float.floatToRawIntBits(((api.L4.BaseKeyframeAnimation) self).d);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    ((api.L4.BaseKeyframeAnimation) self).d = Float.intBitsToFloat(bits1);
                    o0 = ((api.L4.BaseKeyframeAnimation) self).c;
                    bits1 = ((api.L4.BaseKeyframeAnimation$d) o0).c(Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 10; continue; }
                case 9:
                    ((api.L4.BaseKeyframeAnimation) self).k();
                case 10:
                    return;
            }
        }
    }

    /** n(LV4/c;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L4.BaseKeyframeAnimation) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.V4.LottieValueCallback) o0).c(o1);
                case 2:
                    ((api.L4.BaseKeyframeAnimation) self).e = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.V4.LottieValueCallback) arg1).c(self);
                case 4:
                    return;
            }
        }
    }
}
