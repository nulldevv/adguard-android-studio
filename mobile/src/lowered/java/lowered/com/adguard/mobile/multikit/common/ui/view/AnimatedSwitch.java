package lowered.com.adguard.mobile.multikit.common.ui.view;

/** AnimatedSwitch.kt (com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) */
public final class AnimatedSwitch {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b; */
    public static Object r;
    /** LC3/n; */
    public static Object s;
    /** Lcom/airbnb/lottie/LottieAnimationView; */
    public Object mainSwitch;
    /** Lkotlin/jvm/functions/Function1; */
    public Object listener;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c; */
    public Object talkback;
    public boolean animationInProgress;
    /** Landroid/animation/ValueAnimator; */
    public Object currentAnimator;
    public long phaseDurationMs;
    public boolean simpleAnimation;
    /** Ll5/e; */
    public Object animationStrategy;
    /** Ljava/util/Map; */
    public Object compositions;
    /** Ll5/f; */
    public Object currentState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$b) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.r = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.s = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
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
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o0 = "context";
                    o1 = context;
                    api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(context, attrs, defStyleAttr);
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).talkback = o0;
                    l2 = 300L;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).phaseDurationMs = l2;
                    o0 = api.l5.SwitchAnimationStrategy$a.e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).animationStrategy = o0;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).compositions = o0;
                    o0 = api.l5.SwitchState$c.a;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).currentState = o0;
                    o0 = api.android.view.LayoutInflater.from(context);
                    i2 = api.i3.g.H;
                    ((api.android.view.LayoutInflater) o0).inflate(i2, o9);
                    i0 = api.i3.f.v;
                    o0 = ((api.android.view.View) o9).findViewById(i0);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.com.airbnb.lottie.LottieAnimationView.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) o9).mainSwitch = o10;
                    o0 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o0).$init();
                    o7 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o7).$init();
                    o8 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o8).$init();
                    o6 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o6).$init();
                    o5 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o5).$init();
                    o4 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o4).$init();
                    o3 = api.kotlin.jvm.internal.Ref$E.$allocate();
                    ((api.kotlin.jvm.internal.Ref$E) o3).$init();
                    o2 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o2).$init();
                    o15 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o15).$init();
                    o14 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o14).$init();
                    o13 = api.kotlin.jvm.internal.Ref$G.$allocate();
                    ((api.kotlin.jvm.internal.Ref$G) o13).$init();
                    o12 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o12).$init();
                    o11 = api.i3.j.a;
                    o1 = "AnimatedSwitch";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o1);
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
                    o1 = context;
                    o14 = o2;
                    o2 = attrs;
                    o15 = o3;
                    o3 = o25;
                    o9 = o4;
                    i4 = i11;
                    o11 = o5;
                    i5 = i12;
                    o12 = o6;
                    o6 = o24;
                    api.y3.ResourceExtensions.d(o1, o2, o3, i4, i5, o6);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    i0 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.l5.CompositionSlot.Default;
                    o3 = api.k5.LottieCompositionSpec.$allocate();
                    i4 = ((api.kotlin.jvm.internal.Ref$E) o7).e;
                    ((api.k5.LottieCompositionSpec) o3).$init(i0, i4);
                    ((api.java.util.Map) o1).put(o2, o3);
                case 2:
                    i0 = ((api.kotlin.jvm.internal.Ref$E) o8).e;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.l5.CompositionSlot.Pause;
                    o3 = api.k5.LottieCompositionSpec.$allocate();
                    i4 = ((api.kotlin.jvm.internal.Ref$E) o12).e;
                    ((api.k5.LottieCompositionSpec) o3).$init(i0, i4);
                    ((api.java.util.Map) o1).put(o2, o3);
                case 4:
                    o2 = api.k5.SwitchColorScheme.$allocate();
                    i0 = ((api.kotlin.jvm.internal.Ref$E) o11).e;
                    i3 = ((api.kotlin.jvm.internal.Ref$E) o9).e;
                    i4 = ((api.kotlin.jvm.internal.Ref$E) o15).e;
                    ((api.k5.SwitchColorScheme) o2).$init(i0, i3, i4);
                    o0 = api.l5.TalkbackSlot.On;
                    o3 = ((api.kotlin.jvm.internal.Ref$G) o14).e;
                    o0 = api.e7.Tuples$t.a(o0, o3);
                    o3 = api.l5.TalkbackSlot.Off;
                    o4 = o27;
                    o4 = ((api.kotlin.jvm.internal.Ref$G) o4).e;
                    o3 = api.e7.Tuples$t.a(o3, o4);
                    o4 = api.l5.TalkbackSlot.Paused;
                    o5 = o26;
                    o5 = ((api.kotlin.jvm.internal.Ref$G) o5).e;
                    o4 = api.e7.Tuples$t.a(o4, o5);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o0, (api.e7.Tuples$n) o3, (api.e7.Tuples$n) o4};
                    o3 = api.f7.L.k(o0);
                    o0 = oA3;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Long.class);
                    i0 = ((api.kotlin.jvm.internal.Ref$D) o13).e;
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
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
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
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).currentAnimator = arg2;
        return;
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "animator";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) arg1).mainSwitch;
        arg2 = ((api.android.animation.ValueAnimator) arg2).getAnimatedValue();
        o0 = "null cannot be cast to non-null type kotlin.Float";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
        ((api.com.airbnb.lottie.LottieAnimationView) arg1).setProgress(Float.intBitsToFloat(iA1));
        return;
    }

    /** v(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V */
    public static void v(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$state";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$listener";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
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
    public static Object getAnimationStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).compositions;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    o1 = ((api.l5.SwitchState) o1).b();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieComposition.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).compositions;
                    o1 = api.l5.CompositionSlot.Default;
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.com.airbnb.lottie.LottieComposition.class);
                case 2:
                    if (o0 == null) { block = 14; continue; }
                case 3:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) o1).getComposition();
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    o1 = ((api.com.airbnb.lottie.LottieAnimationView) o1).getComposition();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i1 = 1;
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    i2 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView) o2).getProgress());
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    ((api.com.airbnb.lottie.LottieAnimationView) o3).setComposition(o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    i1 = ((api.l5.SwitchState) o1).isChecked();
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
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
        i0 = ((api.l5.SwitchState) o0).isChecked();
        return i0;
    }

    /** j(F)V */
    public static void j(Object self, float targetProgress) throws Throwable {
        int bits1 = Float.floatToRawIntBits(targetProgress);
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress = i0;
                case 4:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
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
    public static float l(Object self, float frame) throws Throwable {
        int bits1 = Float.floatToRawIntBits(frame);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) o0).getComposition();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o0).f());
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
    public static Object m(Object self, int color) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        i0 = api.android.graphics.Color.red(color);
        l0 = Double.doubleToRawLongBits((double) i0);
        l2 = 4643176031446892544L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        i4 = api.android.graphics.Color.green(color);
        l4 = Double.doubleToRawLongBits((double) i4);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
        color = api.android.graphics.Color.blue(color);
        l6 = Double.doubleToRawLongBits((double) color);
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
    public static Object n(Object self, float startProgress, float endProgress, Object onEnd) throws Throwable {
        int bits1 = Float.floatToRawIntBits(startProgress);
        int bits2 = Float.floatToRawIntBits(endProgress);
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
                    bits2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).simpleAnimation;
                    if (bits2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    l0 = ((api.com.airbnb.lottie.LottieAnimationView) oA2).getDuration();
                    block = 3; continue;
                case 2:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).phaseDurationMs;
                case 3:
                    ((api.android.animation.ValueAnimator) oA1).setDuration(l0);
                    oA2 = api.k5.a.$allocate();
                    ((api.k5.a) oA2).$init(self);
                    ((api.android.animation.ValueAnimator) oA1).addUpdateListener(oA2);
                    oA2 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$d) oA2).$init(onEnd);
                    ((api.android.animation.Animator) oA1).addListener(oA2);
                    ((api.android.animation.ValueAnimator) oA1).start();
                    oA2 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA1, oA2);
                    return oA1;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object info) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(info);
                    if (info == null) { block = 2; continue; }
                case 1:
                    o0 = "android.widget.Switch";
                    ((api.android.view.accessibility.AccessibilityNodeInfo) info).setClassName(o0);
                    i0 = 1;
                    ((api.android.view.accessibility.AccessibilityNodeInfo) info).setCheckable(i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).isChecked();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) info).setChecked(i0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).talkback;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    o1 = ((api.l5.SwitchState) o1).a();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).c(o1);
                    ((api.android.view.accessibility.AccessibilityNodeInfo) info).setText(o0);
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
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress = i0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = o0;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
        return;
    }

    /** q(Lk5/g;Lk5/h;)Lcom/airbnb/lottie/h; */
    public static Object q(Object self, Object spec, Object colors) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "-";
                    i1 = ((api.k5.SwitchColorScheme) colors).b();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.k5.SwitchColorScheme) colors).a();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    i4 = ((api.k5.LottieCompositionSpec) spec).b();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i2 = i3;
                case 6:
                    if (i1 == 0) { block = 13; continue; }
                case 7:
                    if (i2 == 0) { block = 13; continue; }
                case 8:
                    try {
                        i1 = ((api.k5.SwitchColorScheme) colors).b();
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m(i1);
                        i2 = ((api.k5.SwitchColorScheme) colors).a();
                        o9 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m(i2);
                        i2 = ((api.k5.SwitchColorScheme) colors).c();
                        if (i2 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        iA2 = ((api.k5.SwitchColorScheme) colors).c();
                        colors = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).m(iA2);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        colors = "";
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        o2 = ((api.android.view.View) self).getContext();
                        o3 = "getContext(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                        i3 = ((api.k5.LottieCompositionSpec) spec).b();
                        o2 = api.y3.StringExtensions.e(o2, i3);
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
                        o4 = colors;
                        o2 = api.N8.o.E(o2, o3, o4, i5, i6, o7);
                        i3 = ((api.k5.LottieCompositionSpec) spec).b();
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
                        ((api.java.lang.StringBuilder) o4).append(colors);
                        colors = ((api.java.lang.StringBuilder) o4).$toString();
                        colors = api.com.airbnb.lottie.LottieCompositionFactory.s(o2, colors);
                        colors = ((api.com.airbnb.lottie.LottieResult) colors).b();
                        colors = bridge.Runtime.cast(colors, api.com.airbnb.lottie.LottieComposition.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return colors;
                case 13:
                    iA2 = ((api.k5.LottieCompositionSpec) spec).a();
                    if (iA2 == 0) { block = 15; continue; }
                case 14:
                    colors = ((api.android.view.View) self).getContext();
                    iA1 = ((api.k5.LottieCompositionSpec) spec).a();
                    spec = api.com.airbnb.lottie.LottieCompositionFactory.v(colors, iA1);
                    spec = ((api.com.airbnb.lottie.LottieResult) spec).b();
                    spec = bridge.Runtime.cast(spec, api.com.airbnb.lottie.LottieComposition.class);
                    return spec;
                case 15:
                    iA1 = 0;
                    spec = null;
                    return spec;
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).simpleAnimation;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
                    i0 = Float.floatToRawIntBits(((api.l5.SwitchAnimationStrategy) o0).d());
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).simpleAnimation;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
                    i0 = Float.floatToRawIntBits(((api.l5.SwitchAnimationStrategy) o0).a());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (checked == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.l5.SwitchState$d.a;
                    block = 3; continue;
                case 2:
                    oA1 = api.l5.SwitchState$b.a;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).y(oA1);
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int checked) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).listener;
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).setOnSwitchCheckedChangeListener(o1);
                    if (checked == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.l5.SwitchState$e.a;
                    block = 3; continue;
                case 2:
                    oA1 = api.l5.SwitchState$c.a;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).y(oA1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).setOnSwitchCheckedChangeListener(o0);
                    return;
            }
        }
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object listener) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).listener = listener;
        return;
    }

    /** setOnSwitchClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnSwitchClickListener(Object self, Object listener) throws Throwable {
        return;
    }

    /** setSwitchCustomEnabled(Ljava/lang/Boolean;)V */
    public static void setSwitchCustomEnabled(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int resId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).talkback;
        o1 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o1).getString(resId);
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).b(oA1);
        return;
    }

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).talkback;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).b(text);
        return;
    }

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.s;
        o0 = "the setThumbTintListColorByAttribute function in the AnimatedSwitch is not supported";
        ((api.C3.Logger) oA1).debug(o0);
        return;
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch.s;
        o0 = "the setTrackTintListColorByAttribute function in the AnimatedSwitch is not supported";
        ((api.C3.Logger) oA1).debug(o0);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView) o0).getProgress());
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o1).pause();
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.ValueAnimator) o1).cancel();
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = o1;
                    i1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress = i1;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    o1 = ((api.l5.SwitchState) o1).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState = o1;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).listener;
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    i3 = ((api.l5.SwitchState) o1).isChecked();
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    ((api.kotlin.jvm.functions.Function1) o2).invoke(o3);
                case 6:
                    i1 = ((api.l5.SwitchState) o1).isChecked();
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = o0;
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).t();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    o0 = ((api.l5.SwitchState) o0).c();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).y(o0);
                case 3:
                    return;
            }
        }
    }

    /** u(Ll5/f;Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object self, Object state, Object listener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).setOnSwitchCheckedChangeListener(o0);
        o0 = api.k5.c.$allocate();
        ((api.k5.c) o0).$init(self, state, listener);
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** w(Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;)V */
    public static void w(Object self, Object compositionMap, Object colors, Object talkbacks, Object phaseDurationMs, Object simpleAnimation, Object strategy) throws Throwable {
        Object o0 = null;
        int iA3 = 0;
        long lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "compositionMap";
                    api.kotlin.jvm.internal.Intrinsics.g(compositionMap, o0);
                    o0 = "colors";
                    api.kotlin.jvm.internal.Intrinsics.g(colors, o0);
                    o0 = "talkbacks";
                    api.kotlin.jvm.internal.Intrinsics.g(talkbacks, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).talkback;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$c) o0).a(talkbacks);
                    if (phaseDurationMs == null) { block = 2; continue; }
                case 1:
                    lA3 = ((api.java.lang.Number) phaseDurationMs).longValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).phaseDurationMs = lA3;
                case 2:
                    if (simpleAnimation == null) { block = 4; continue; }
                case 3:
                    iA3 = ((api.java.lang.Boolean) simpleAnimation).booleanValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).simpleAnimation = iA3;
                case 4:
                    if (strategy == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy = strategy;
                case 6:
                    talkbacks = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).compositions;
                    ((api.java.util.Map) talkbacks).clear();
                    compositionMap = ((api.java.util.Map) compositionMap).entrySet();
                    compositionMap = ((api.java.util.Set) compositionMap).iterator();
                case 7:
                    iA3 = ((api.java.util.Iterator) compositionMap).hasNext();
                    if (iA3 == 0) { block = 9; continue; }
                case 8:
                    talkbacks = ((api.java.util.Iterator) compositionMap).next();
                    talkbacks = bridge.Runtime.cast(talkbacks, api.java.util.Map$Entry.class);
                    phaseDurationMs = ((api.java.util.Map$Entry) talkbacks).getKey();
                    phaseDurationMs = bridge.Runtime.cast(phaseDurationMs, api.l5.CompositionSlot.class);
                    talkbacks = ((api.java.util.Map$Entry) talkbacks).getValue();
                    talkbacks = bridge.Runtime.cast(talkbacks, api.k5.LottieCompositionSpec.class);
                    simpleAnimation = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).compositions;
                    talkbacks = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).q(talkbacks, colors);
                    ((api.java.util.Map) simpleAnimation).put(phaseDurationMs, talkbacks);
                    block = 7; continue;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
                    return;
            }
        }
    }

    /** y(Ll5/f;)V */
    public static void y(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, state);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress;
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    i0 = ((api.l5.SwitchState) o0).isChecked();
                    i1 = ((api.l5.SwitchState) state).isChecked();
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).t();
                    return;
                case 5:
                    i0 = ((api.l5.SwitchState) state).e();
                    if (i0 != 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.l5.SwitchState) state).b();
                    o1 = api.l5.CompositionSlot.Default;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState = state;
                    return;
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState;
                    o0 = ((api.l5.SwitchState) o0).b();
                    o1 = ((api.l5.SwitchState) state).b();
                    o0 = ((api.l5.CompositionSlot) o0).swapTiming(o1);
                    o1 = api.l5.SwapTiming.None;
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
                    i4 = ((api.l5.SwitchState) state).isChecked();
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).s());
                    block = 14; continue;
                case 13:
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).r());
                case 14:
                    i5 = ((api.l5.SwitchState) state).e();
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    i5 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).k();
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    i2 = i3;
                case 17:
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).mainSwitch;
                    i5 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieAnimationView) o5).getProgress());
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentState = state;
                    o6 = api.l5.SwapTiming.Now;
                    if (o0 != o6) { block = 19; continue; }
                case 18:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).i();
                case 19:
                    i0 = ((api.l5.SwitchState) state).d();
                    if (i0 != 0) { block = 22; continue; }
                case 20:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).listener;
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    i6 = ((api.l5.SwitchState) state).isChecked();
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationInProgress = i3;
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).simpleAnimation;
                    if (i0 != 0) { block = 31; continue; }
                case 26:
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    iA1 = ((api.l5.SwitchState) state).isChecked();
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    state = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
                    iA1 = Float.floatToRawIntBits(((api.l5.SwitchAnimationStrategy) state).d());
                    iA1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(iA1)));
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
                    i0 = Float.floatToRawIntBits(((api.l5.SwitchAnimationStrategy) o0).c());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$g) o1).$init(self);
                    state = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0), o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = state;
                    block = 33; continue;
                case 30:
                    state = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
                    iA1 = Float.floatToRawIntBits(((api.l5.SwitchAnimationStrategy) state).a());
                    iA1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(iA1)));
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).animationStrategy;
                    i0 = Float.floatToRawIntBits(((api.l5.SwitchAnimationStrategy) o0).b());
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).l(Float.intBitsToFloat(i0)));
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$h) o1).$init(self);
                    state = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0), o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = state;
                    block = 33; continue;
                case 31:
                    state = api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch$f) state).$init(self);
                    state = ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).n(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4), state);
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).currentAnimator = state;
                    block = 33; continue;
                case 32:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimatedSwitch) self).j(Float.intBitsToFloat(i4));
                case 33:
                    return;
            }
        }
    }
}
