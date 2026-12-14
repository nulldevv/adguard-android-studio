package lowered.U4;

/** U4.e */
public final class e {
    public float j;
    public boolean k;
    public long l;
    public float m;
    public int n;
    public float o;
    public float p;
    /** Lcom/airbnb/lottie/h; */
    public Object q;
    public boolean r;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        ((api.U4.a) self).$init();
        i0 = 0x3f800000;
        ((api.U4.e) self).j = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.U4.e) self).k = i0;
        l1 = 0L;
        ((api.U4.e) self).l = l1;
        i1 = 0;
        o1 = null;
        ((api.U4.e) self).m = Float.intBitsToFloat(i1);
        ((api.U4.e) self).n = i0;
        i1 = -822083584;
        ((api.U4.e) self).o = Float.intBitsToFloat(i1);
        i1 = 0x4f000000;
        ((api.U4.e) self).p = Float.intBitsToFloat(i1);
        ((api.U4.e) self).r = i0;
        return;
    }

    /** A(F)V */
    public static void A(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.U4.e) self).j = Float.intBitsToFloat(bits1);
        return;
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).o);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 5; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).p);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).o);
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(((api.U4.e) self).p);
                    o2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    o3 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i3));
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2, (api.java.lang.Object) o3};
                    o2 = "Frame must be [%f,%f]. It is %f";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        int i0 = 0;
        ((api.U4.a) self).$parent$a();
        i0 = ((api.U4.e) self).n();
        ((api.U4.a) self).b(i0);
        return;
    }

    /** cancel()V */
    public static void cancel(Object self) throws Throwable {
        ((api.U4.e) self).a();
        ((api.U4.e) self).r();
        return;
    }

    /** doFrame(J)V */
    public static void doFrame(Object self, long arg1) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.U4.e) self).q();
                    o0 = ((api.U4.e) self).q;
                    if (o0 == null) { block = 23; continue; }
                case 1:
                    i0 = ((api.U4.e) self).isRunning();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 23; continue;
                case 3:
                    o0 = "LottieValueAnimator#doFrame";
                    api.com.airbnb.lottie.c.a(o0);
                    l1 = ((api.U4.e) self).l;
                    l3 = 0L;
                    i5 = Long.compare(l1, l3);
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    l3 = arg1 - l1;
                case 6:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).j());
                    i2 = Float.floatToRawIntBits((float) l3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i3 = ((api.U4.e) self).n();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                case 8:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((api.U4.e) self).m = Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    i3 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    i1 = api.U4.g.d(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i1 = i1 ^ 1;
                    i2 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i3 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    i4 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    i2 = Float.floatToRawIntBits(api.U4.g.b(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)));
                    ((api.U4.e) self).m = Float.intBitsToFloat(i2);
                    ((api.U4.e) self).l = arg1;
                    ((api.U4.a) self).e();
                    if (i1 == 0) { block = 22; continue; }
                case 9:
                    i1 = ((api.android.animation.ValueAnimator) self).getRepeatCount();
                    i2 = -1;
                    if (i1 == i2) { block = 15; continue; }
                case 10:
                    i1 = ((api.U4.e) self).n;
                    i2 = ((api.android.animation.ValueAnimator) self).getRepeatCount();
                    if (i1 < i2) { block = 15; continue; }
                case 11:
                    iA1 = Float.floatToRawIntBits(((api.U4.e) self).j);
                    iA2 = 0;
                    oA2 = null;
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    if (iA1 >= 0) { block = 13; continue; }
                case 12:
                    iA1 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    block = 14; continue;
                case 13:
                    iA1 = Float.floatToRawIntBits(((api.U4.e) self).k());
                case 14:
                    ((api.U4.e) self).m = Float.intBitsToFloat(iA1);
                    ((api.U4.e) self).r();
                    iA1 = ((api.U4.e) self).n();
                    ((api.U4.a) self).b(iA1);
                    block = 22; continue;
                case 15:
                    ((api.U4.a) self).c();
                    i1 = ((api.U4.e) self).n;
                    i1 = i1 + 1;
                    ((api.U4.e) self).n = i1;
                    i1 = ((api.android.animation.ValueAnimator) self).getRepeatMode();
                    i2 = 2;
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    i1 = ((api.U4.e) self).k;
                    i1 = i1 ^ 1;
                    ((api.U4.e) self).k = i1;
                    ((api.U4.e) self).u();
                    block = 21; continue;
                case 17:
                    i1 = ((api.U4.e) self).n();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    block = 20; continue;
                case 19:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).l());
                case 20:
                    ((api.U4.e) self).m = Float.intBitsToFloat(i1);
                case 21:
                    ((api.U4.e) self).l = arg1;
                case 22:
                    ((api.U4.e) self).B();
                    api.com.airbnb.lottie.c.b(o0);
                case 23:
                    return;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.U4.e) self).q = o0;
        i0 = -822083584;
        ((api.U4.e) self).o = Float.intBitsToFloat(i0);
        i0 = 0x4f000000;
        ((api.U4.e) self).p = Float.intBitsToFloat(i0);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        int i0 = 0;
        ((api.U4.e) self).r();
        i0 = ((api.U4.e) self).n();
        ((api.U4.a) self).b(i0);
        return;
    }

    /** getAnimatedFraction()F */
    public static float getAnimatedFraction(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = ((api.U4.e) self).n();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    i2 = Float.floatToRawIntBits(((api.U4.e) self).l());
                case 4:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
                case 5:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    i2 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    block = 4; continue;
            }
        }
    }

    /** getAnimatedValue()Ljava/lang/Object; */
    public static Object getAnimatedValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.U4.e) self).h());
        o0 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
        return o0;
    }

    /** getDuration()J */
    public static long getDuration(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    l0 = 0L;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).d());
                    l0 = (long) Float.intBitsToFloat(i0);
                case 3:
                    return l0;
            }
        }
    }

    /** h()F */
    public static float h(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).p());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    o0 = ((api.U4.e) self).q;
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).f());
                    o2 = ((api.U4.e) self).q;
                    i2 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o2).p());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** i()F */
    public static float i(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.U4.e) self).m);
        return Float.intBitsToFloat(i0);
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U4.e) self).r;
        return i0;
    }

    /** j()F */
    public static float j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0x7f7fffff;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = 0x4e6e6b28;
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).i());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).j);
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** k()F */
    public static float k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).p);
                    i2 = 0x4f000000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).f());
                case 4:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** l()F */
    public static float l(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).o);
                    i2 = -822083584;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).p());
                case 4:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** m()F */
    public static float m(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.U4.e) self).j);
        return Float.intBitsToFloat(i0);
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).m());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 2; continue; }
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

    /** o()V */
    public static void o(Object self) throws Throwable {
        ((api.U4.e) self).r();
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.U4.e) self).r = i0;
                    i0 = ((api.U4.e) self).n();
                    ((api.U4.a) self).d(i0);
                    i0 = ((api.U4.e) self).n();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).l());
                case 3:
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.U4.e) self).w(Float.intBitsToFloat(i0));
                    l0 = 0L;
                    ((api.U4.e) self).l = l0;
                    i0 = 0;
                    o0 = null;
                    ((api.U4.e) self).n = i0;
                    ((api.U4.e) self).q();
                    return;
            }
        }
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U4.e) self).isRunning();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.U4.e) self).s(i0);
                    o0 = api.android.view.Choreographer.getInstance();
                    ((api.android.view.Choreographer) o0).postFrameCallback(self);
                case 2:
                    return;
            }
        }
    }

    /** r()V */
    public static void r(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.U4.e) self).s(i0);
        return;
    }

    /** s(Z)V */
    public static void s(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.view.Choreographer.getInstance();
                    ((api.android.view.Choreographer) o0).removeFrameCallback(self);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.U4.e) self).r = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setRepeatMode(I)V */
    public static void setRepeatMode(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.animation.ValueAnimator) self).$parent$setRepeatMode(arg1);
                    i0 = 2;
                    if (arg1 == i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.U4.e) self).k;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.U4.e) self).k = arg1;
                    ((api.U4.e) self).u();
                case 3:
                    return;
            }
        }
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.U4.e) self).r = i0;
                    ((api.U4.e) self).q();
                    l0 = 0L;
                    ((api.U4.e) self).l = l0;
                    i0 = ((api.U4.e) self).n();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).i());
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    ((api.U4.e) self).m = Float.intBitsToFloat(i0);
                    block = 6; continue;
                case 3:
                    i0 = ((api.U4.e) self).n();
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).i());
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    ((api.U4.e) self).m = Float.intBitsToFloat(i0);
                case 6:
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.U4.e) self).m());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        ((api.U4.e) self).A(Float.intBitsToFloat(i0));
        return;
    }

    /** v(Lcom/airbnb/lottie/h;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.U4.e) self).q = arg1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).o);
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) arg1).p());
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).p);
                    iA1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) arg1).f());
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1)));
                    ((api.U4.e) self).y(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    block = 6; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) arg1).p());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) arg1).f());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.U4.e) self).y(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                case 6:
                    iA1 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i0 = 0;
                    o0 = null;
                    ((api.U4.e) self).m = Float.intBitsToFloat(i0);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.U4.e) self).w(Float.intBitsToFloat(iA1));
                    ((api.U4.a) self).e();
                    return;
            }
        }
    }

    /** w(F)V */
    public static void w(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).l());
                    i1 = Float.floatToRawIntBits(((api.U4.e) self).k());
                    bits1 = Float.floatToRawIntBits(api.U4.g.b(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    ((api.U4.e) self).m = Float.intBitsToFloat(bits1);
                    l0 = 0L;
                    ((api.U4.e) self).l = l0;
                    ((api.U4.a) self).e();
                    return;
            }
        }
    }

    /** x(F)V */
    public static void x(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.U4.e) self).o);
        ((api.U4.e) self).y(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
        return;
    }

    /** y(FF)V */
    public static void y(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (i0 > 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.U4.e) self).q;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = -8388609;
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).p());
                case 4:
                    o1 = ((api.U4.e) self).q;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    i1 = 0x7f7fffff;
                    block = 7; continue;
                case 6:
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o1).f());
                case 7:
                    bits1 = Float.floatToRawIntBits(api.U4.g.b(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    bits2 = Float.floatToRawIntBits(api.U4.g.b(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).o);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).p);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.U4.e) self).o = Float.intBitsToFloat(bits1);
                    ((api.U4.e) self).p = Float.intBitsToFloat(bits2);
                    i0 = Float.floatToRawIntBits(((api.U4.e) self).m);
                    bits1 = Float.floatToRawIntBits(api.U4.g.b(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.U4.e) self).w(Float.intBitsToFloat(bits1));
                case 10:
                    return;
                case 11:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits1));
                    oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) oA2};
                    oA2 = "minFrame (%s) must be <= maxFrame (%s)";
                    oA1 = api.java.lang.String.format(oA2, oA1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** z(I)V */
    public static void z(Object self, int arg1) throws Throwable {
        int i0 = 0;
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = Float.floatToRawIntBits(((api.U4.e) self).p);
        i0 = (int) Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.U4.e) self).y(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
        return;
    }
}
