package lowered.com.adguard.mobile.multikit.common.ui.view;

/** com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch */
public final class AnimatedSwitch {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b; */
    public static Object r;
    /** LC3/n; */
    public static Object s;
    /** Lcom/airbnb/lottie/LottieAnimationView; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c; */
    public Object j;
    public boolean k;
    /** Landroid/animation/ValueAnimator; */
    public Object l;
    public long m;
    public boolean n;
    /** Ll5/e; */
    public Object o;
    /** Ljava/util/Map; */
    public Object p;
    /** Ll5/f; */
    public Object q;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$b) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.r = o0;
        o0 = api.C3.q.a;
        o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.s = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = "context";
                    o1 = arg1;
                    api.kotlin.jvm.internal.p.g(o1, o0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(arg1, arg2, arg3);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).j = o0;
                    l2 = 300L;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).m = l2;
                    o0 = api.l5.e$a.e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).o = o0;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).p = o0;
                    o0 = api.l5.f$c.a;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).q = o0;
                    o0 = api.android.view.LayoutInflater.from(arg1);
                    i2 = api.i3.g.H;
                    ((api.android.view.LayoutInflater) o0).inflate(i2, o9);
                    i0 = api.i3.f.v;
                    o0 = ((api.android.view.View) o9).findViewById(i0);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.f(o0, o2);
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.com.airbnb.lottie.LottieAnimationView.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).e = o10;
                    o0 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o0).$init();
                    o7 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o7).$init();
                    o8 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o8).$init();
                    o6 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o6).$init();
                    o5 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o5).$init();
                    o4 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o4).$init();
                    o3 = api.kotlin.jvm.internal.E.$allocate();
                    ((api.kotlin.jvm.internal.E) o3).$init();
                    o2 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o2).$init();
                    o15 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o15).$init();
                    o14 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o14).$init();
                    o13 = api.kotlin.jvm.internal.G.$allocate();
                    ((api.kotlin.jvm.internal.G) o13).$init();
                    o12 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o12).$init();
                    o11 = api.i3.j.a;
                    o1 = "AnimatedSwitch";
                    api.kotlin.jvm.internal.p.f(o11, o1);
                    o24 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$a.$allocate();
                    o25 = o11;
                    o11 = o24;
                    o1 = o12;
                    o12 = o0;
                    oA3 = o13;
                    o13 = o7;
                    o26 = o14;
                    o14 = o8;
                    o27 = o15;
                    o15 = o6;
                    o16 = o5;
                    o17 = o4;
                    o18 = o3;
                    o19 = o2;
                    o20 = o27;
                    o21 = o26;
                    o22 = oA3;
                    o23 = o1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$a) o11).$init(o12, o13, o14, o15, o16, o17, o18, o19, o20, o21, o22, o23);
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o13 = o1;
                    o1 = arg1;
                    o14 = o2;
                    o2 = arg2;
                    o15 = o3;
                    o3 = o25;
                    o9 = o4;
                    i4 = i11;
                    o11 = o5;
                    i5 = i12;
                    o12 = o6;
                    o6 = o24;
                    api.y3.j.d(o1, o2, o3, i4, i5, o6);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    i0 = ((api.kotlin.jvm.internal.E) o0).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.l5.a.Default;
                    o3 = api.k5.g.$allocate();
                    i4 = ((api.kotlin.jvm.internal.E) o7).e;
                    ((api.k5.g) o3).$init(i0, i4);
                    ((api.java.util.Map) o1).put(o2, o3);
                case 2:
                    i0 = ((api.kotlin.jvm.internal.E) o8).e;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.l5.a.Pause;
                    o3 = api.k5.g.$allocate();
                    i4 = ((api.kotlin.jvm.internal.E) o12).e;
                    ((api.k5.g) o3).$init(i0, i4);
                    ((api.java.util.Map) o1).put(o2, o3);
                case 4:
                    o2 = api.k5.h.$allocate();
                    i0 = ((api.kotlin.jvm.internal.E) o11).e;
                    i3 = ((api.kotlin.jvm.internal.E) o9).e;
                    i4 = ((api.kotlin.jvm.internal.E) o15).e;
                    ((api.k5.h) o2).$init(i0, i3, i4);
                    o0 = api.l5.g.On;
                    o3 = ((api.kotlin.jvm.internal.G) o14).e;
                    o0 = api.e7.t.a(o0, o3);
                    o3 = api.l5.g.Off;
                    o4 = o27;
                    o4 = ((api.kotlin.jvm.internal.G) o4).e;
                    o3 = api.e7.t.a(o3, o4);
                    o4 = api.l5.g.Paused;
                    o5 = o26;
                    o5 = ((api.kotlin.jvm.internal.G) o5).e;
                    o4 = api.e7.t.a(o4, o5);
                    o0 = new api.e7.n[] {(api.e7.n) o0, (api.e7.n) o3, (api.e7.n) o4};
                    o3 = api.f7.L.k(o0);
                    o0 = oA3;
                    o0 = ((api.kotlin.jvm.internal.G) o0).e;
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Long.class);
                    i0 = ((api.kotlin.jvm.internal.D) o13).e;
                    o5 = api.java.lang.Boolean.valueOf(i0);
                    i7 = 32;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.x(o0, o1, o2, o3, o4, o5, o6, i7, o8);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).isChecked();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).s());
                    block = 7; continue;
                case 6:
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).r());
                case 7:
                    ((api.com.airbnb.lottie.LottieAnimationView) o10).setProgress(Float.intBitsToFloat(i0));
                    o0 = api.k5.b.$allocate();
                    o1 = self;
                    ((api.k5.b) o0).$init(o1);
                    ((api.android.view.View) o1).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.v(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.o(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.d(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).toggle();
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;F)F */
    public static float e(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).l(Float.intBitsToFloat(bits1)));
        return Float.intBitsToFloat(iA0);
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;FFLt7/a;)Landroid/animation/ValueAnimator; */
    public static Object f(Object arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).n(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg4);
        return arg1;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V */
    public static void g(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).p();
        return;
    }

    /** getAnimationStrategy$common_release$annotations()V */
    public static void getAnimationStrategy$common_release$annotations() throws Throwable {
        return;
    }

    /** h(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).l = arg2;
        return;
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "animator";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).e;
        arg2 = ((api.android.animation.ValueAnimator) arg2).getAnimatedValue();
        o0 = "null cannot be cast to non-null type kotlin.Float";
        api.kotlin.jvm.internal.p.e(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
        ((api.com.airbnb.lottie.LottieAnimationView) arg1).setProgress(Float.intBitsToFloat(iA1));
        return;
    }

    /** v(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V */
    public static void v(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "$state";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "$listener";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).y(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).setOnSwitchCheckedChangeListener(arg3);
        return;
    }

    /** x(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;ILjava/lang/Object;)V */
    public static void x(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = arg5;
                case 3:
                    i0 = arg8 & 16;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o7 = o1;
                    block = 6; continue;
                case 5:
                    o7 = arg6;
                case 6:
                    i0 = arg8 & 32;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o8 = o1;
                    block = 9; continue;
                case 8:
                    o8 = arg7;
                case 9:
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o2).w(o3, o4, o5, o6, o7, o8);
                    return;
            }
        }
    }

    /** getAnimationStrategy$common_release()Ll5/e; */
    public static Object getAnimationStrategy$common_release(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
        return o0;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).p;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    o1 = ((api.l5.f) o1).b();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.h.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).p;
                    o1 = api.l5.a.Default;
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.h.class);
                case 2:
                    if (o0 == null) { block = 14; continue; }
                case 3:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) o1).getComposition();
                    i1 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) o1).getComposition();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i1 = 1;
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    i2 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView) o2).getProgress());
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    ((api.com.airbnb.lottie.LottieAnimationView) o3).setComposition(o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    i1 = ((api.l5.f) o1).isChecked();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).s());
                    block = 13; continue;
                case 12:
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).r());
                case 13:
                    ((api.com.airbnb.lottie.LottieAnimationView) o0).setProgress(Float.intBitsToFloat(i2));
                case 14:
                    return;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
        i0 = ((api.l5.f) o0).isChecked();
        return i0;
    }

    /** j(F)V */
    public static void j(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k = i0;
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    ((api.com.airbnb.lottie.LottieAnimationView) o0).setProgress(Float.intBitsToFloat(bits1));
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
                    return;
            }
        }
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                case 1:
                    try {
                        o1 = ((api.android.view.View) self).getContext();
                        o1 = ((api.android.content.Context) o1).getContentResolver();
                        o2 = "animator_duration_scale";
                        i3 = 0x3f800000;
                        i1 = Float.floatToRawIntBits(api.android.provider.Settings$Global.getFloat(o1, o2, Float.intBitsToFloat(i3)));
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = i0;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    i0 = i0 ^ i1;
                case 6:
                    return i0;
            }
        }
    }

    /** l(F)F */
    public static float l(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) o0).getComposition();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.h) o0).f());
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i2 > 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    i0 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1), Float.intBitsToFloat(i0)));
                case 6:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** m(I)Ljava/lang/String; */
    public static Object m(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        i0 = api.android.graphics.Color.red(arg1);
        l0 = Double.doubleToRawLongBits((double) i0);
        l2 = 4643176031446892544L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        i4 = api.android.graphics.Color.green(arg1);
        l4 = Double.doubleToRawLongBits((double) i4);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
        arg1 = api.android.graphics.Color.blue(arg1);
        l6 = Double.doubleToRawLongBits((double) arg1);
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l2));
        oA1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) oA1).$init();
        o2 = "[";
        ((api.java.lang.StringBuilder) oA1).append(o2);
        ((api.java.lang.StringBuilder) oA1).append(Double.longBitsToDouble(l0));
        o0 = ",";
        ((api.java.lang.StringBuilder) oA1).append(o0);
        ((api.java.lang.StringBuilder) oA1).append(Double.longBitsToDouble(l4));
        ((api.java.lang.StringBuilder) oA1).append(o0);
        ((api.java.lang.StringBuilder) oA1).append(Double.longBitsToDouble(l6));
        o0 = ",1]";
        ((api.java.lang.StringBuilder) oA1).append(o0);
        oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
        return oA1;
    }

    /** n(FFLt7/a;)Landroid/animation/ValueAnimator; */
    public static Object n(Object self, float arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new float[i0];
                    i1 = 0;
                    o1 = null;
                    ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
                    bits1 = 1;
                    ((float[]) o0)[bits1] = Float.intBitsToFloat(bits2);
                    oA1 = api.android.animation.ValueAnimator.ofFloat(o0);
                    bits2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n;
                    if (bits2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    l0 = ((api.com.airbnb.lottie.LottieAnimationView) oA2).getDuration();
                    block = 3; continue;
                case 2:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m;
                case 3:
                    ((api.android.animation.ValueAnimator) oA1).setDuration(l0);
                    oA2 = api.k5.a.$allocate();
                    ((api.k5.a) oA2).$init(self);
                    ((api.android.animation.ValueAnimator) oA1).addUpdateListener(oA2);
                    oA2 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d) oA2).$init(arg3);
                    ((api.android.animation.Animator) oA1).addListener(oA2);
                    ((api.android.animation.ValueAnimator) oA1).start();
                    oA2 = "apply(...)";
                    api.kotlin.jvm.internal.p.f(oA1, oA2);
                    return oA1;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = "android.widget.Switch";
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
                    i0 = 1;
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setCheckable(i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).isChecked();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setChecked(i0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).j;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    o1 = ((api.l5.f) o1).a();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).c(o1);
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setText(o0);
                case 2:
                    return;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k = i0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = o0;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
        return;
    }

    /** q(Lk5/g;Lk5/h;)Lcom/airbnb/lottie/h; */
    public static Object q(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "-";
                    i1 = ((api.k5.h) arg2).b();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.k5.h) arg2).a();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    i4 = ((api.k5.g) arg1).b();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i2 = i3;
                case 6:
                    if (i1 == 0) { block = 13; continue; }
                case 7:
                    if (i2 == 0) { block = 13; continue; }
                case 8:
                    try {
                        i1 = ((api.k5.h) arg2).b();
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m(i1);
                        i2 = ((api.k5.h) arg2).a();
                        o9 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m(i2);
                        i2 = ((api.k5.h) arg2).c();
                        if (i2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        iA2 = ((api.k5.h) arg2).c();
                        arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m(iA2);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        arg2 = "";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.android.view.View) self).getContext();
                        o3 = "getContext(...)";
                        api.kotlin.jvm.internal.p.f(o2, o3);
                        i3 = ((api.k5.g) arg1).b();
                        o2 = api.y3.k.e(o2, i3);
                        o3 = "enabled_color_placeholder";
                        i6 = 4;
                        i7 = 0;
                        o7 = null;
                        i5 = 0;
                        o5 = null;
                        o4 = o1;
                        o3 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                        o4 = "disabled_color_placeholder";
                        i7 = 4;
                        i8 = 0;
                        o8 = null;
                        i6 = 0;
                        o6 = null;
                        o5 = o9;
                        o2 = api.N8.o.E(o3, o4, o5, i6, i7, o8);
                        o3 = "pause_color_placeholder";
                        i6 = 4;
                        i7 = 0;
                        o7 = null;
                        i5 = 0;
                        o5 = null;
                        o4 = arg2;
                        o2 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                        i3 = ((api.k5.g) arg1).b();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "kit-switch-";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(i3);
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(o9);
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o4).$toString();
                        arg2 = api.com.airbnb.lottie.p.s(o2, arg2);
                        arg2 = ((api.com.airbnb.lottie.J) arg2).b();
                        arg2 = bridge.Runtime.cast(arg2, api.com.airbnb.lottie.h.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return arg2;
                case 13:
                    iA2 = ((api.k5.g) arg1).a();
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.android.view.View) self).getContext();
                    iA1 = ((api.k5.g) arg1).a();
                    arg1 = api.com.airbnb.lottie.p.v(arg2, iA1);
                    arg1 = ((api.com.airbnb.lottie.J) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.h.class);
                    return arg1;
                case 15:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** r()F */
    public static float r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
                    i0 = Float.floatToRawIntBits(((api.l5.e) o0).d());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** s()F */
    public static float s(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
                    i0 = Float.floatToRawIntBits(((api.l5.e) o0).a());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.l5.f$d.a;
                    block = 3; continue;
                case 2:
                    oA1 = api.l5.f$b.a;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).y(oA1);
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i;
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).setOnSwitchCheckedChangeListener(o1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.l5.f$e.a;
                    block = 3; continue;
                case 2:
                    oA1 = api.l5.f$c.a;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).y(oA1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).setOnSwitchCheckedChangeListener(o0);
                    return;
            }
        }
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i = arg1;
        return;
    }

    /** setOnSwitchClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnSwitchClickListener(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setSwitchCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setSwitchCustomEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).j;
        o1 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o1).getString(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).b(oA1);
        return;
    }

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).j;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).b(arg1);
        return;
    }

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.s;
        o0 = "the setThumbTintListColorByAttribute function in the AnimatedSwitch is not supported";
        ((api.C3.n) oA1).debug(o0);
        return;
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.s;
        o0 = "the setTrackTintListColorByAttribute function in the AnimatedSwitch is not supported";
        ((api.C3.n) oA1).debug(o0);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView) o0).getProgress());
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o1).pause();
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.ValueAnimator) o1).cancel();
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = o1;
                    i1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k = i1;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    o1 = ((api.l5.f) o1).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q = o1;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.l5.f) o1).isChecked();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.kotlin.jvm.functions.Function1) o2).invoke(o3);
                case 6:
                    i1 = ((api.l5.f) o1).isChecked();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).s());
                    block = 9; continue;
                case 8:
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).r());
                case 9:
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$e) o2).$init(self);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = o0;
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).t();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    o0 = ((api.l5.f) o0).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).y(o0);
                case 3:
                    return;
            }
        }
    }

    /** u(Ll5/f;Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).setOnSwitchCheckedChangeListener(o0);
        o0 = api.k5.c.$allocate();
        ((api.k5.c) o0).$init(self, arg1, arg2);
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** w(Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;)V */
    public static void w(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        long lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "compositionMap";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "colors";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "talkbacks";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).a(arg3);
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    lA3 = ((api.java.lang.Number) arg4).longValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m = lA3;
                case 2:
                    if (arg5 == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.java.lang.Boolean) arg5).booleanValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n = iA3;
                case 4:
                    if (arg6 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o = arg6;
                case 6:
                    arg3 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).p;
                    ((api.java.util.Map) arg3).clear();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 7:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 9; continue; }
                case 8:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
                    arg4 = ((api.java.util.Map$Entry) arg3).getKey();
                    arg4 = bridge.Runtime.cast(arg4, api.l5.a.class);
                    arg3 = ((api.java.util.Map$Entry) arg3).getValue();
                    arg3 = bridge.Runtime.cast(arg3, api.k5.g.class);
                    arg5 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).p;
                    arg3 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q(arg3, arg2);
                    ((api.java.util.Map) arg5).put(arg4, arg3);
                    block = 7; continue;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
                    return;
            }
        }
    }

    /** y(Ll5/f;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    i0 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k;
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    i0 = ((api.l5.f) o0).isChecked();
                    i1 = ((api.l5.f) arg1).isChecked();
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).t();
                    return;
                case 5:
                    i0 = ((api.l5.f) arg1).e();
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.l5.f) arg1).b();
                    o1 = api.l5.a.Default;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q = arg1;
                    return;
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q;
                    o0 = ((api.l5.f) o0).b();
                    o1 = ((api.l5.f) arg1).b();
                    o0 = ((api.l5.a) o0).swapTiming(o1);
                    o1 = api.l5.d.None;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 == o1) { block = 10; continue; }
                case 9:
                    i1 = i3;
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    i4 = ((api.l5.f) arg1).isChecked();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).s());
                    block = 14; continue;
                case 13:
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).r());
                case 14:
                    i5 = ((api.l5.f) arg1).e();
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    i5 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k();
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    i2 = i3;
                case 17:
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).e;
                    i5 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView) o5).getProgress());
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q = arg1;
                    o6 = api.l5.d.Now;
                    if (o0 != o6) { block = 19; continue; }
                case 18:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
                case 19:
                    i0 = ((api.l5.f) arg1).d();
                    if (i0 != 0) { block = 22; continue; }
                case 20:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    i6 = ((api.l5.f) arg1).isChecked();
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o6);
                case 22:
                    if (i2 == 0) { block = 32; continue; }
                case 23:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    block = 32; continue;
                case 25:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k = i3;
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n;
                    if (i0 != 0) { block = 31; continue; }
                case 26:
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    iA1 = ((api.l5.f) arg1).isChecked();
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
                    iA1 = Float.floatToRawIntBits(((api.l5.e) arg1).d());
                    iA1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(iA1)));
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
                    i0 = Float.floatToRawIntBits(((api.l5.e) o0).c());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$g) o1).$init(self);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0), o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = arg1;
                    block = 33; continue;
                case 30:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
                    iA1 = Float.floatToRawIntBits(((api.l5.e) arg1).a());
                    iA1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(iA1)));
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).o;
                    i0 = Float.floatToRawIntBits(((api.l5.e) o0).b());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h) o1).$init(self);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0), o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = arg1;
                    block = 33; continue;
                case 31:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$f) arg1).$init(self);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4), arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l = arg1;
                    block = 33; continue;
                case 32:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).j(Float.intBitsToFloat(i4));
                case 33:
                    return;
            }
        }
    }
}
