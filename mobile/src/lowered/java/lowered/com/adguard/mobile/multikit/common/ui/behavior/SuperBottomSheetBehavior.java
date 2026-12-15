package lowered.com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt (com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) */
public final class SuperBottomSheetBehavior {
    /** Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$b; */
    public static Object B;
    /** Le7/g; */
    public static Object C;
    /** Landroid/view/View; */
    public Object content;
    /** Landroid/util/AttributeSet; */
    public Object attributeSet;
    /** Lkotlin/jvm/functions/Function1; */
    public Object shadowLambda;
    public int previewId;
    public int contentId;
    public int marginTop;
    public int shadowColor;
    public boolean shadowDisabled;
    public boolean expandOnClick;
    public float shadowAlphaFactor;
    public boolean collapseOnExpandedAppBarDrag;
    public int collapseDragSourceId;
    public int collapseScrollableChildId;
    /** Lkotlin/jvm/functions/Function1; */
    public Object previewExpandLambda;
    /** Lkotlin/jvm/functions/Function1; */
    public Object contentExpandLambda;
    /** Lkotlin/jvm/functions/Function1; */
    public Object previewCollapseLambda;
    /** Lkotlin/jvm/functions/Function1; */
    public Object contentCollapseLambda;
    /** Lkotlin/jvm/functions/Function1; */
    public Object peekHeightChangeLambda;
    /** Landroid/view/View; */
    public Object shadowView;
    public boolean expandToTopMargin;
    public int touchSlop;
    public float initialTouchY;
    public boolean wasAppBarTouched;
    public int vzhuhAnimation;
    public float fadeRatio;
    public int relativePosition;
    /** Landroid/view/View; */
    public Object preview;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B = o0;
        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$a.e;
        o0 = api.e7.h.b(o0);
        api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.C = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object context, Object attributeSet) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$init(context, attributeSet);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).attributeSet = attributeSet;
        iA2 = -16777216;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowColor = iA2;
        iA2 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).expandOnClick = iA2;
        i0 = 0x3f4ccccd;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowAlphaFactor = Float.intBitsToFloat(i0);
        o0 = api.android.view.ViewConfiguration.get(context);
        i0 = ((api.android.view.ViewConfiguration) o0).getScaledTouchSlop();
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).touchSlop = i0;
        i0 = 0x3e4ccccd;
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).fadeRatio = Float.intBitsToFloat(i0);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).q(context);
        iA1 = 0;
        context = null;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setPeekHeight(iA1);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setGestureInsetBottomIgnored(iA2);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setFitToContents(iA1);
        iA2 = 0x38d1b717;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setHalfExpandedRatio(Float.intBitsToFloat(iA2));
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setHideable(iA1);
        iA1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).vzhuhAnimation;
        context = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).i(iA1);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).addBottomSheetCallback(context);
        return;
    }

    /** H(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Landroid/view/View;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = 3;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).setState(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.H(arg1, arg2);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).content;
        return arg1;
    }

    /** c()Le7/g; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.C;
        return o0;
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).preview;
        return arg1;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)Landroid/view/View; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).shadowView;
        return arg1;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).expandToTopMargin = arg2;
        return;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;II)V */
    public static void g(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) arg1).w(arg2, arg3);
        return;
    }

    /** A(I)V */
    public static void setRelativePosition(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).relativePosition = arg1;
        return;
    }

    /** B(F)V */
    public static void setShadowAlphaFactor(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowAlphaFactor = Float.intBitsToFloat(bits1);
        return;
    }

    /** C(I)V */
    public static void setShadowColor(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowColor = arg1;
        return;
    }

    /** D(Z)V */
    public static void setShadowDisabled(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowDisabled = arg1;
        return;
    }

    /** E(I)V */
    public static void setVzhuhAnimation(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).vzhuhAnimation = arg1;
        return;
    }

    /** F(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).contentId;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Content ID has not been specified";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Content already has been initialized";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 4:
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(i1));
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    o1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$k.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$k) o1).$init(o0);
                    o2 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$l.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$l) o2).$init(self, arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).h(o0, o1, o2);
                    arg1 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content = o0;
                    return;
            }
        }
    }

    /** G(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).previewId;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Preview ID has not been specified";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).preview;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Preview already has been initialized";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 4:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).expandOnClick;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.adguard.mobile.multikit.common.ui.behavior.b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.b) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                case 6:
                    o0 = "apply(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).preview = arg1;
                    return;
            }
        }
    }

    /** I(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V */
    public static void I(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowDisabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Shadow is disabled";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 2:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = -1;
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    try {
                        o3 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                        o4 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                        o5 = "null cannot be cast to non-null type V of com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior";
                        api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b) o3).b(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 8; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    i1 = i2;
                case 8:
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Failed to find current child idx";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 10:
                    i0 = 0;
                    o0 = null;
                    if (i1 <= 0) { block = 24; continue; }
                case 11:
                    i3 = i1 + -1;
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i3);
                    i4 = (o3 instanceof api.android.widget.FrameLayout ? 1 : 0);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    o3 = bridge.Runtime.cast(o3, api.android.widget.FrameLayout.class);
                    block = 14; continue;
                case 13:
                    o3 = o0;
                case 14:
                    if (o3 == null) { block = 21; continue; }
                case 15:
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    i4 = (o3 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o3 = bridge.Runtime.cast(o3, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    block = 18; continue;
                case 17:
                    o3 = o0;
                case 18:
                    if (o3 == null) { block = 21; continue; }
                case 19:
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).getBehavior();
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior ? 1 : 0);
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior.class);
                    block = 22; continue;
                case 21:
                    o3 = o0;
                case 22:
                    if (o3 == null) { block = 24; continue; }
                case 23:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.B;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$b.a(arg1);
                    o0 = "Shadow has been added before";
                    ((api.C3.AsyncLoggerDecorator) arg1).debug(o0);
                    return;
                case 24:
                    o3 = ((api.android.view.View) arg1).getContext();
                    o3 = api.android.view.LayoutInflater.from(o3);
                    i4 = api.i3.g.c;
                    o3 = ((api.android.view.LayoutInflater) o3).inflate(i4, o0);
                    o4 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    ((api.android.view.ViewGroup$LayoutParams) o4).$init(i2, i2);
                    ((api.android.view.View) o3).setLayoutParams(o4);
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowColor;
                    ((api.android.view.View) o3).setBackgroundColor(i2);
                    ((api.android.view.ViewGroup) arg1).addView(o3, i1);
                    arg1 = ((api.android.view.View) o3).getLayoutParams();
                    i1 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                case 26:
                    if (o0 != null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior.$allocate();
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowAlphaFactor);
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior) arg1).$init(Float.intBitsToFloat(i1));
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).setBehavior(arg1);
                case 29:
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowView = o3;
                    return;
            }
        }
    }

    /** J(Landroid/view/View;)V */
    public static void J(Object self, Object parent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).preview;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "preview";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 4:
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = ((api.java.lang.Number) o0).intValue();
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    o1 = o0;
                case 6:
                    if (o1 == null) { block = 15; continue; }
                case 7:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    i2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getPeekHeight();
                    if (i0 == i2) { block = 10; continue; }
                case 8:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setPeekHeight(i0);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).peekHeightChangeLambda;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    ((api.kotlin.jvm.functions.Function1) o2).invoke(o1);
                case 10:
                    iA1 = ((api.android.view.View) parent).getHeight();
                    i1 = 0x38d1b717;
                    if (iA1 <= 0) { block = 12; continue; }
                case 11:
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(iA1));
                    iA1 = 0x3f7ff972;
                    i1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1)));
                case 12:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getHalfExpandedRatio());
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setHalfExpandedRatio(Float.intBitsToFloat(i1));
                case 15:
                    return;
            }
        }
    }

    /** h(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$h) o0).$init(arg3, arg2);
                    api.W4.ListenerExtensions.b(arg1, o0);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                case 3:
                    return;
            }
        }
    }

    /** i(I)Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback; */
    public static Object i(Object self, int slideAnimation) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (slideAnimation == 0) { block = 6; continue; }
                case 1:
                    if (slideAnimation == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (slideAnimation != i0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$c) oA1).$init(self);
                    block = 11; continue;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Unknown animation type";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 5:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$g) oA1).$init(self);
                    block = 11; continue;
                case 6:
                    slideAnimation = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).relativePosition;
                    if (slideAnimation == 0) { block = 10; continue; }
                case 7:
                    if (slideAnimation != i0) { block = 9; continue; }
                case 8:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$e) oA1).$init(self);
                    block = 11; continue;
                case 9:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Unknown relative position type";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 10:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$d) oA1).$init(self);
                case 11:
                    return oA1;
            }
        }
    }

    /** j()Lkotlin/jvm/functions/Function1; */
    public static Object getContentCollapseLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).contentCollapseLambda;
        return o0;
    }

    /** k()Lkotlin/jvm/functions/Function1; */
    public static Object getContentExpandLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).contentExpandLambda;
        return o0;
    }

    /** l()F */
    public static float getFadeRatio(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).fadeRatio);
        return Float.intBitsToFloat(i0);
    }

    /** m()Lkotlin/jvm/functions/Function1; */
    public static Object getPreviewCollapseLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).previewCollapseLambda;
        return o0;
    }

    /** n()Lkotlin/jvm/functions/Function1; */
    public static Object getPreviewExpandLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).previewExpandLambda;
        return o0;
    }

    /** o()Lkotlin/jvm/functions/Function1; */
    public static Object getShadowLambda(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).shadowLambda;
        return o0;
    }

    /** onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object parent, Object child, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).collapseOnExpandedAppBarDrag;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$parent$onInterceptTouchEvent(parent, child, event);
                    return iA1;
                case 2:
                    i0 = ((api.android.view.MotionEvent) event).getActionMasked();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 28; continue; }
                case 3:
                    i3 = 1;
                    if (i0 == i3) { block = 27; continue; }
                case 4:
                    i4 = 2;
                    i5 = 3;
                    if (i0 == i4) { block = 7; continue; }
                case 5:
                    if (i0 == i5) { block = 27; continue; }
                case 6:
                    block = 34; continue;
                case 7:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getRawY());
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).initialTouchY);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i4 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).touchSlop;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i0 <= 0) { block = 9; continue; }
                case 8:
                    i0 = i3;
                    block = 10; continue;
                case 9:
                    i0 = i2;
                case 10:
                    i4 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getState();
                    if (i4 != i5) { block = 12; continue; }
                case 11:
                    i2 = i3;
                case 12:
                    i4 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).collapseScrollableChildId;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i5 = ((api.java.lang.Number) o4).intValue();
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o4 = o1;
                case 15:
                    if (o4 == null) { block = 21; continue; }
                case 16:
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    if (o5 != null) { block = 18; continue; }
                case 17:
                    o5 = "content";
                    api.kotlin.jvm.internal.Intrinsics.x(o5);
                    block = 19; continue;
                case 18:
                    o1 = o5;
                case 19:
                    o1 = ((api.android.view.View) o1).findViewById(i4);
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    i4 = -1;
                    i1 = ((api.android.view.View) o1).canScrollVertically(i4);
                    block = 22; continue;
                case 21:
                    i1 = i3;
                case 22:
                    i4 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).wasAppBarTouched;
                    if (i4 == 0) { block = 34; continue; }
                case 23:
                    if (i0 == 0) { block = 34; continue; }
                case 24:
                    if (i2 == 0) { block = 34; continue; }
                case 25:
                    if (i1 != 0) { block = 34; continue; }
                case 26:
                    iA1 = 4;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setState(iA1);
                    return i3;
                case 27:
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).wasAppBarTouched = i2;
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).initialTouchY = Float.intBitsToFloat(i0);
                    block = 34; continue;
                case 28:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getRawY());
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).initialTouchY = Float.intBitsToFloat(i0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).collapseDragSourceId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i3 = ((api.java.lang.Number) o0).intValue();
                    if (i3 == 0) { block = 30; continue; }
                case 29:
                    o1 = o0;
                case 30:
                    if (o1 == null) { block = 33; continue; }
                case 31:
                    i0 = ((api.java.lang.Number) o1).intValue();
                    o0 = ((api.android.view.View) child).findViewById(i0);
                    if (o0 == null) { block = 33; continue; }
                case 32:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getRawX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getRawY());
                    i2 = (int) Float.intBitsToFloat(i2);
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).p(o0, i1, i2);
                case 33:
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).wasAppBarTouched = i2;
                case 34:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$parent$onInterceptTouchEvent(parent, child, event);
                    return iA1;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object parent, Object child, int layoutDirection) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "parent";
        api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
        o0 = "child";
        api.kotlin.jvm.internal.Intrinsics.g(child, o0);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).I(parent);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).G(parent);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).F(parent);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).J(parent);
        iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$parent$onLayoutChild(parent, child, layoutDirection);
        return iA1;
    }

    /** onRestoreInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object parent, Object child, Object state) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    parent = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, parent);
                    parent = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, parent);
                    iA1 = (state instanceof api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    state = bridge.Runtime.cast(state, api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState.class);
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    state = null;
                case 3:
                    if (state == null) { block = 9; continue; }
                case 4:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState) state).a();
                    iA3 = 3;
                    if (iA1 != iA3) { block = 9; continue; }
                case 5:
                    iA1 = ((api.android.view.View) child).isLaidOut();
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    iA1 = ((api.android.view.View) child).isLayoutRequested();
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setState(iA3);
                    block = 9; continue;
                case 8:
                    parent = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$j.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$j) parent).$init(self);
                    ((api.android.view.View) child).addOnLayoutChangeListener(parent);
                case 9:
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self, Object parent, Object child) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "parent";
        api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
        parent = "child";
        api.kotlin.jvm.internal.Intrinsics.g(child, parent);
        parent = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState.$allocate();
        iA2 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getState();
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$SavedState) parent).$init(iA2);
        return parent;
    }

    /** p(Landroid/view/View;II)Z */
    public static int p(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new int[i0];
                    ((api.android.view.View) arg1).getLocationOnScreen(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = ((int[]) o0)[i1];
                    i3 = 1;
                    i0 = ((int[]) o0)[i3];
                    if (arg2 < i2) { block = 5; continue; }
                case 1:
                    i4 = ((api.android.view.View) arg1).getWidth();
                    i2 = i2 + i4;
                    if (arg2 >= i2) { block = 5; continue; }
                case 2:
                    if (arg3 < i0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    i0 = i0 + iA1;
                    if (arg3 >= i0) { block = 5; continue; }
                case 4:
                    i1 = i3;
                case 5:
                    return i1;
            }
        }
    }

    /** q(Landroid/content/Context;)V */
    public static void q(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).attributeSet;
        o2 = api.i3.j.z5;
        o0 = "SuperBottomSheetBehavior";
        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
        o5 = api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$i.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$i) o5).$init(self);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = context;
        api.y3.ResourceExtensions.e(o0, o1, o2, i3, i4, o5, i6, o7);
        return;
    }

    /** r(I)V */
    public static void setCollapseDragSourceId(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).collapseDragSourceId = arg1;
        return;
    }

    /** s(Z)V */
    public static void setCollapseOnExpandedAppBarDrag(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).collapseOnExpandedAppBarDrag = arg1;
        return;
    }

    /** t(I)V */
    public static void setCollapseScrollableChildId(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).collapseScrollableChildId = arg1;
        return;
    }

    /** u(I)V */
    public static void setContentId(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).contentId = arg1;
        return;
    }

    /** v(Z)V */
    public static void setExpandOnClick(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).expandOnClick = arg1;
        return;
    }

    /** w(II)V */
    public static void w(Object self, int contentHeight, int parentHeight) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).marginTop;
                    i1 = contentHeight + i0;
                    if (i1 >= parentHeight) { block = 4; continue; }
                case 1:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).expandToTopMargin;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    parentHeight = parentHeight - contentHeight;
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setExpandedOffset(parentHeight);
                    block = 16; continue;
                case 4:
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setExpandedOffset(i0);
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    parentHeight = 0;
                    oA2 = null;
                    o0 = "content";
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    oA1 = oA2;
                case 6:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o1 = oA2;
                case 8:
                    i1 = ((api.android.view.View) o1).getPaddingLeft();
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o2 = oA2;
                case 10:
                    i2 = ((api.android.view.View) o2).getPaddingTop();
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o3 = oA2;
                case 12:
                    i3 = ((api.android.view.View) o3).getPaddingRight();
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).content;
                    if (o4 != null) { block = 14; continue; }
                case 13:
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    block = 15; continue;
                case 14:
                    oA2 = o4;
                case 15:
                    parentHeight = ((api.android.view.View) oA2).getPaddingBottom();
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).marginTop;
                    parentHeight = parentHeight + i0;
                    ((api.android.view.View) oA1).setPadding(i1, i2, i3, parentHeight);
                case 16:
                    return;
            }
        }
    }

    /** x(F)V */
    public static void setFadeRatio(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).fadeRatio = Float.intBitsToFloat(bits1);
        return;
    }

    /** y(I)V */
    public static void setMarginTop(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).marginTop = arg1;
        return;
    }

    /** z(I)V */
    public static void setPreviewId(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior) self).previewId = arg1;
        return;
    }
}
