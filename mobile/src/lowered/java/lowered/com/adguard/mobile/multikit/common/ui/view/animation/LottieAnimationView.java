package lowered.com.adguard.mobile.multikit.common.ui.view.animation;

/** LottieAnimationView.kt (com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) */
public final class LottieAnimationView {
    /** Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$d; */
    public static Object E;
    /** LC3/a; */
    public static Object F;
    /** Landroid/util/SparseArray; */
    public static Object G;
    /** Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$b; */
    public Object currentAnimationPhase;
    /** Ljava/lang/Integer; */
    public Object currentRawRes;
    public boolean wasAnimatingOnWindowHidden;
    public int declaredRepeatCount;
    public boolean playOnReady;
    /** Ljava/lang/Integer; */
    public Object compositionRawRes;
    /** Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c; */
    public Object animationStrategy;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$d) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.E = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.airbnb.lottie.LottieAnimationView.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.F = o0;
        o0 = api.android.util.SparseArray.$allocate();
        ((api.android.util.SparseArray) o0).$init();
        api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.G = o0;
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
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.com.airbnb.lottie.LottieAnimationView) self).$init(context, attrs, defStyleAttr);
        iA1 = ((api.com.airbnb.lottie.LottieAnimationView) self).getRepeatCount();
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).declaredRepeatCount = iA1;
        iA1 = 1;
        ((api.com.airbnb.lottie.LottieAnimationView) self).l(iA1);
        context = api.com.airbnb.lottie.RenderMode.HARDWARE;
        ((api.com.airbnb.lottie.LottieAnimationView) self).setRenderMode(context);
        context = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$a) context).$init(self);
        ((api.com.airbnb.lottie.LottieAnimationView) self).g(context);
        return;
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;ILcom/airbnb/lottie/h;)V */
    public static void B(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.M(arg1, arg2, arg3);
        return;
    }

    /** C(ILjava/lang/Throwable;)V */
    public static void C(int arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.N(arg1, arg2);
        return;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).animationStrategy;
        return arg1;
    }

    /** E(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;)V */
    public static void E(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).J();
        return;
    }

    /** M(Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;ILcom/airbnb/lottie/h;)V */
    public static void M(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).currentRawRes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 != arg2) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) arg1).setComposition(arg3);
                case 4:
                    return;
            }
        }
    }

    /** N(ILjava/lang/Throwable;)V */
    public static void N(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.F;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Failed to load Lottie composition for rawRes=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        oA0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.AsyncLoggerDecorator) o0).warn(oA0, arg2);
        return;
    }

    /** F(Lorg/json/JSONObject;)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c; */
    public static Object F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "p1";
                    i1 = ((api.org.json.JSONObject) arg1).has(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = "p2";
                    i2 = ((api.org.json.JSONObject) arg1).has(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a.$allocate();
                    i0 = ((api.org.json.JSONObject) arg1).getInt(o0);
                    iA1 = ((api.org.json.JSONObject) arg1).getInt(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a) o2).$init(i0, iA1);
                    block = 4; continue;
                case 3:
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$b.a;
                case 4:
                    return o2;
            }
        }
    }

    /** G(I)Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c; */
    public static Object G(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.view.View) self).getContext();
                        o0 = ((api.android.content.Context) o0).getResources();
                        o0 = ((api.android.content.res.Resources) o0).openRawResource(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        o1 = api.org.json.JSONObject.$allocate();
                        o2 = api.java.lang.String.$allocate();
                        api.kotlin.jvm.internal.Intrinsics.d(o0);
                        o3 = api.q7.IOStreams.c(o0);
                        o4 = api.N8.Charsets.b;
                        ((api.java.lang.String) o2).$init(o3, o4);
                        ((api.org.json.JSONObject) o1).$init(o2);
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).F(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    try {
                        api.q7.Closeable.a(o0, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 11; continue;
                case 5:
                    o0 = caughtError;
                    block = 10; continue;
                case 6:
                    o1 = caughtError;
                case 7:
                    try {
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    o2 = caughtError;
                case 9:
                    try {
                        api.q7.Closeable.a(o0, o1);
                        throw (Throwable) o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.F;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Error parsing lottie animation strategy for rawRes=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).warn(oA1, o0);
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$b.a;
                case 11:
                    return o1;
            }
        }
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).compositionRawRes;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentRawRes;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).playOnReady = i0;
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).animationStrategy;
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a.class);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a) o0).b();
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).K(i0);
                    block = 8; continue;
                case 4:
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$b ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).L();
                    block = 8; continue;
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.F;
                    o1 = "No animation strategy specified";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                case 8:
                    return;
            }
        }
    }

    /** I(I)V */
    public static void I(Object self, int loopEndFrame) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b.Finish;
        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentAnimationPhase = o0;
        i0 = 0;
        o0 = null;
        ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatCount(i0);
        i0 = 0x7fffffff;
        ((api.com.airbnb.lottie.LottieAnimationView) self).A(loopEndFrame, i0);
        ((api.com.airbnb.lottie.LottieAnimationView) self).u();
        return;
    }

    /** J()V */
    public static void J(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).animationStrategy;
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentAnimationPhase;
                    o2 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b.Loop;
                    if (o1 == o2) { block = 9; continue; }
                case 6:
                    o3 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b.Finish;
                    if (o1 != o3) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentAnimationPhase = o2;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a) o0).b();
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a) o0).a();
                    ((api.com.airbnb.lottie.LottieAnimationView) self).A(i1, i0);
                    i0 = -1;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatCount(i0);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).u();
                case 9:
                    return;
            }
        }
    }

    /** K(I)V */
    public static void K(Object self, int loopStartFrame) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).p();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).i();
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b.Start;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentAnimationPhase = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatCount(i0);
                    loopStartFrame = loopStartFrame + -1;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).A(i0, loopStartFrame);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).u();
                    return;
            }
        }
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).p();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).i();
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentAnimationPhase;
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b.Finish;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setProgress(Float.intBitsToFloat(i0));
                case 4:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$b.Start;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentAnimationPhase = o0;
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).declaredRepeatCount;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).setRepeatCount(i0);
                    ((api.com.airbnb.lottie.LottieAnimationView) self).u();
                    return;
            }
        }
    }

    /** O()V */
    public static void O(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).playOnReady = i0;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).compositionRawRes;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentRawRes;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).animationStrategy;
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a.class);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$a) o0).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).I(i0);
                    block = 7; continue;
                case 4:
                    i1 = (o0 instanceof api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c$b ? 1 : 0);
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.F;
                    o1 = "No animation strategy specified";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                case 7:
                    return;
            }
        }
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).p();
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).wasAnimatingOnWindowHidden = i0;
                    i0 = ((api.com.airbnb.lottie.LottieAnimationView) self).p();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).t();
                case 2:
                    return;
            }
        }
    }

    /** Q()V */
    public static void Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).wasAnimatingOnWindowHidden;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).wasAnimatingOnWindowHidden = i0;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).w();
                    return;
            }
        }
    }

    /** getAnimationCase()Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView$c; */
    public static Object getAnimationCase(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).animationStrategy;
        return o0;
    }

    /** onWindowVisibilityChanged(I)V */
    public static void onWindowVisibilityChanged(Object self, int visibility) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onWindowVisibilityChanged(visibility);
                    if (visibility != 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).Q();
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).P();
                case 3:
                    return;
            }
        }
    }

    /** setAnimation(I)V */
    public static void setAnimation(Object self, int rawRes) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentRawRes;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    if (i0 != rawRes) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.java.lang.Integer.valueOf(rawRes);
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentRawRes = o0;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.G;
                    o1 = ((api.android.util.SparseArray) o0).get(rawRes);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView$c.class);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).G(rawRes);
                    ((api.android.util.SparseArray) o0).put(rawRes, o1);
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).animationStrategy = o1;
                    o0 = ((api.com.airbnb.lottie.LottieAnimationView) self).getComposition();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).$parent$setAnimation(rawRes);
                    block = 9; continue;
                case 8:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.com.airbnb.lottie.LottieCompositionFactory.t(o0, rawRes);
                    o1 = api.l5.b.$allocate();
                    ((api.l5.b) o1).$init(self, rawRes);
                    o0 = ((api.com.airbnb.lottie.LottieTask) o0).d(o1);
                    o1 = api.l5.c.$allocate();
                    ((api.l5.c) o1).$init(rawRes);
                    ((api.com.airbnb.lottie.LottieTask) o0).c(o1);
                case 9:
                    return;
            }
        }
    }

    /** setComposition(Lcom/airbnb/lottie/h;)V */
    public static void setComposition(Object self, Object composition) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "composition";
                    api.kotlin.jvm.internal.Intrinsics.g(composition, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).currentRawRes;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).compositionRawRes = o0;
                    ((api.com.airbnb.lottie.LottieAnimationView) self).$parent$setComposition(composition);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).playOnReady;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    composition = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).playOnReady = iA1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).H();
                case 2:
                    return;
            }
        }
    }

    /** y(Ljava/lang/String;Ljava/lang/String;)V */
    public static void y(Object self, Object jsonString, Object cacheKey) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.airbnb.lottie.LottieAnimationView) self).$parent$y(jsonString, cacheKey);
                case 1:
                    try {
                        cacheKey = api.org.json.JSONObject.$allocate();
                        if (jsonString != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.org.json.JSONObject) cacheKey).$init(jsonString);
                        cacheKey = ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).F(cacheKey);
                        ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) self).animationStrategy = cacheKey;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    cacheKey = caughtError;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.F;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error parsing lottie animation ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(jsonString);
                    jsonString = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(jsonString, cacheKey);
                case 6:
                    return;
            }
        }
    }
}
