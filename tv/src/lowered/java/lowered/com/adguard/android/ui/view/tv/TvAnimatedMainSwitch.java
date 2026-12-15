package lowered.com.adguard.android.ui.view.tv;

/** TvAnimatedMainSwitch.kt (com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) */
public final class TvAnimatedMainSwitch {
    /** Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$b; */
    public static Object m;
    /** LF2/a; */
    public static Object n;
    /** Lkotlin/jvm/functions/Function1; */
    public Object listener;
    public String talkbackText;
    /** Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a; */
    public Object currentAnimation;
    /** Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView; */
    public Object mainSwitch;
    public boolean isCheckedPrivate;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$b) o0).$init(o1);
        api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.m = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.n = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(context, attrs, defStyleAttr);
        context = api.android.view.LayoutInflater.from(context);
        iA2 = api.e.f.C0;
        ((api.android.view.LayoutInflater) context).inflate(iA2, self);
        iA1 = api.e.e.E;
        context = ((api.android.view.View) self).findViewById(iA1);
        attrs = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.e(context, attrs);
        context = bridge.Runtime.cast(context, api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView.class);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch = context;
        iA1 = ((api.android.view.View) self).isFocused();
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setSwitchAnimation(iA1);
        context = api.W1.b.$allocate();
        ((api.W1.b) context).$init(self);
        ((api.android.view.View) self).setOnClickListener(context);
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
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;ZZLkotlin/jvm/functions/Function1;)V */
    public static void a(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.f(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.c(arg1, arg2);
        return;
    }

    /** c(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).toggle();
        return;
    }

    /** f(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;ZZLkotlin/jvm/functions/Function1;)V */
    public static void f(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$listener";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).setIsCheckedPrivate(arg2);
                    if (arg3 == 0) { block = 5; continue; }
                case 1:
                    oA2 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).mainSwitch;
                    ((api.android.view.View) oA2).clearAnimation();
                    if (arg2 == 0) { block = 4; continue; }
                case 2:
                    oA1 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).mainSwitch;
                    arg3 = 0x3f800000;
                case 3:
                    ((api.com.airbnb.lottie.LottieAnimationView) oA1).setProgress(Float.intBitsToFloat(arg3));
                    block = 5; continue;
                case 4:
                    oA1 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).mainSwitch;
                    arg3 = 0;
                    oA2 = null;
                    block = 3; continue;
                case 5:
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) arg1).setOnSwitchCheckedChangeListener(arg4);
                    return;
            }
        }
    }

    /** setCheckedPrivate(Z)V */
    public static void setIsCheckedPrivate(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isCheckedPrivate;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isCheckedPrivate = arg1;
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).currentAnimation;
                    o1 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$a.Switch;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.view.View) self).isFocused();
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setSwitchAnimation(i0);
                case 4:
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).listener;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.java.lang.Boolean.valueOf(arg1);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                case 6:
                    arg1 = arg1 ^ 1;
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).d(arg1);
                    return;
            }
        }
    }

    /** setFocusAnimation(Z)V */
    public static void setFocusAnimation(Object self, int isChecked) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (isChecked == 0) { block = 2; continue; }
                case 1:
                    isChecked = api.e.i.d;
                    block = 3; continue;
                case 2:
                    isChecked = api.e.i.f;
                case 3:
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o0).setAnimation(isChecked);
                    oA1 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$a.Focus;
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).currentAnimation = oA1;
                    return;
            }
        }
    }

    /** setSwitchAnimation(Z)V */
    public static void setSwitchAnimation(Object self, int hasFocus) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (hasFocus == 0) { block = 2; continue; }
                case 1:
                    hasFocus = api.e.i.e;
                    block = 3; continue;
                case 2:
                    hasFocus = api.e.i.g;
                case 3:
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) o0).setAnimation(hasFocus);
                    oA1 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$a.Switch;
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).currentAnimation = oA1;
                    return;
            }
        }
    }

    /** d(Z)V */
    public static void d(Object self, int reverse) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (reverse == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    i0 = -1082130432;
                    ((api.com.airbnb.lottie.LottieAnimationView) oA1).setSpeed(Float.intBitsToFloat(i0));
                    oA1 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) oA1).G();
                    block = 3; continue;
                case 2:
                    oA1 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    i0 = 0x3f800000;
                    ((api.com.airbnb.lottie.LottieAnimationView) oA1).setSpeed(Float.intBitsToFloat(i0));
                    oA1 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    ((api.com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) oA1).G();
                case 3:
                    return;
            }
        }
    }

    /** e(ZZLkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, int checked, int withoutAnimation, Object listener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setOnSwitchCheckedChangeListener(o0);
        o0 = api.W1.a.$allocate();
        ((api.W1.a) o0).$init(self, checked, withoutAnimation, listener);
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).talkbackText;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isChecked();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.e.j.s3;
                case 3:
                    o0 = ((api.android.content.Context) o0).getString(i1);
                    block = 5; continue;
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.e.j.r3;
                    block = 3; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 6:
                    return o0;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isCheckedPrivate;
        return i0;
    }

    /** onFocusChanged(ZILandroid/graphics/Rect;)V */
    public static void onFocusChanged(Object self, int gainFocus, int direction, Object previouslyFocusedRect) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onFocusChanged(gainFocus, direction, previouslyFocusedRect);
                    oA2 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).currentAnimation;
                    previouslyFocusedRect = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch$a.Focus;
                    if (oA2 == previouslyFocusedRect) { block = 2; continue; }
                case 1:
                    direction = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isCheckedPrivate;
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setFocusAnimation(direction);
                case 2:
                    gainFocus = gainFocus ^ 1;
                    ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).d(gainFocus);
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object info) throws Throwable {
        Object o0 = null;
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
                    i0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isChecked();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) info).setChecked(i0);
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).g();
                    ((api.android.view.accessibility.AccessibilityNodeInfo) info).setText(o0);
                case 2:
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setIsCheckedPrivate(checked);
        return;
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int checked) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).listener;
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setOnSwitchCheckedChangeListener(o1);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setIsCheckedPrivate(checked);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setOnSwitchCheckedChangeListener(o0);
        return;
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object listener) throws Throwable {
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).listener = listener;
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
                    o0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).mainSwitch;
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int resId) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(resId);
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).talkbackText = oA1;
        return;
    }

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback2(Object self, Object text) throws Throwable {
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).talkbackText = text;
        return;
    }

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.n;
        o0 = "the setThumbTintListColorByAttribute function in the TvAnimatedMainSwitch.kt is not supported";
        ((api.F2.AsyncLoggerDecorator) oA1).debug(o0);
        return;
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null, oA1 = null;
        oA1 = api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch.n;
        o0 = "the setTrackTintListColorByAttribute function in the TvAnimatedMainSwitch.kt is not supported";
        ((api.F2.AsyncLoggerDecorator) oA1).debug(o0);
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).isCheckedPrivate;
        i0 = i0 ^ 1;
        ((api.com.adguard.android.ui.view.tv.TvAnimatedMainSwitch) self).setIsCheckedPrivate(i0);
        return;
    }
}
