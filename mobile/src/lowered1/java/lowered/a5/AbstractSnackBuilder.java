package lowered.a5;

/** AbstractSnackBuilder.kt (a5.b) */
public abstract class AbstractSnackBuilder {
    /** La5/b$b; */
    public static Object r;
    /** Le7/g; */
    public static Object s;
    /** Landroid/view/View; */
    public Object rootView;
    public int styleId;
    /** Landroid/view/View; */
    public Object contentView;
    public boolean messageAllCaps;
    public int duration;
    /** Lkotlin/jvm/functions/Function1; */
    public Object messageLambda;
    /** Lt7/a; */
    public Object dismissLambda;
    /** Ljava/lang/CharSequence; */
    public Object messageText;
    /** Landroid/view/View; */
    public Object anchorView;
    /** Ljava/lang/Integer; */
    public Object gravity;
    /** La5/k; */
    public Object widthStrategy;
    /** Ljava/lang/Integer; */
    public Object marginStart;
    /** Ljava/lang/Integer; */
    public Object marginEnd;
    /** Ljava/lang/Integer; */
    public Object marginTop;
    /** Ljava/lang/Integer; */
    public Object marginBottom;
    public int textColor;
    public int backgroundColor;

    /** p(Landroid/content/Context;)Landroid/view/View; */
    public abstract Object p(Object context);

    /** z(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)Lb5/c; */
    public abstract Object z(Object snackbar, Object contentView);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.a5.AbstractSnackBuilder$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.a5.AbstractSnackBuilder$b) o0).$init(o1);
        api.a5.AbstractSnackBuilder.r = o0;
        o0 = api.a5.AbstractSnackBuilder$a.e;
        o0 = api.e7.h.b(o0);
        api.a5.AbstractSnackBuilder.s = o0;
        return;
    }

    /** <init>(Landroid/view/View;I)V */
    public static void initialize(Object self, Object rootView, int styleId) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
        ((api.java.lang.Object) self).$init();
        ((api.a5.AbstractSnackBuilder) self).rootView = rootView;
        ((api.a5.AbstractSnackBuilder) self).styleId = styleId;
        o0 = api.a5.WidthStrategy$b.a;
        ((api.a5.AbstractSnackBuilder) self).widthStrategy = o0;
        rootView = ((api.android.view.View) rootView).getContext();
        o0 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
        rootView = api.y3.StyleExtensions.c(rootView, styleId);
        styleId = api.i3.b.Y0;
        iA1 = api.y3.ResourceExtensions.a(rootView, styleId);
        ((api.a5.AbstractSnackBuilder) self).textColor = iA1;
        return;
    }

    /** c(La5/b;Landroid/view/View;ILandroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        arg1 = api.a5.AbstractSnackBuilder.h(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** d()Le7/g; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.a5.AbstractSnackBuilder.s;
        return o0;
    }

    /** h(La5/b;Landroid/view/View;ILandroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object h(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$snackView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    arg4 = "windowInsets";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg4);
                    iA3 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    arg4 = ((api.androidx.core.view.WindowInsetsCompat) arg5).getInsets(iA3);
                    arg5 = "getInsets(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, arg5);
                    iA3 = ((api.androidx.core.graphics.Insets) arg4).bottom;
                    iA4 = 0;
                    arg5 = null;
                    if (iA3 <= 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.a5.AbstractSnackBuilder) arg1).m(arg2);
                    iA3 = iA3 - iA0;
                    iA4 = api.z7.l.c(iA3, iA4);
                case 2:
                    arg1 = ((api.android.view.View) arg2).getLayoutParams();
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    iA3 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    arg4 = arg1;
                    arg4 = bridge.Runtime.cast(arg4, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 6; continue;
                case 5:
                    iA3 = 0;
                    arg4 = null;
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA4 = iA4 + arg3;
                    ((api.android.view.ViewGroup$MarginLayoutParams) arg4).bottomMargin = iA4;
                case 9:
                    ((api.android.view.View) arg2).setLayoutParams(arg1);
                    arg1 = api.androidx.core.view.WindowInsetsCompat.CONSUMED;
                    return arg1;
                case 10:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    arg2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams";
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l()LC3/a; */
    public static Object l() throws Throwable {
        Object o0 = null;
        o0 = api.a5.AbstractSnackBuilder.r;
        o0 = ((api.a5.AbstractSnackBuilder$b) o0).a();
        return o0;
    }

    /** e(Landroid/view/View;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.a5.AbstractSnackBuilder$d.$allocate();
        o1 = api.androidx.core.view.GestureDetectorCompat.$allocate();
        o2 = api.a5.AbstractSnackBuilder$c.$allocate();
        o3 = api.a5.AbstractSnackBuilder$e.$allocate();
        ((api.a5.AbstractSnackBuilder$e) o3).$init(arg3, arg1);
        ((api.a5.AbstractSnackBuilder$c) o2).$init(o3);
        ((api.androidx.core.view.GestureDetectorCompat) o1).$init(arg2, o2);
        ((api.a5.AbstractSnackBuilder$d) o0).$init(o1);
        ((api.android.view.View) arg1).setOnTouchListener(o0);
        return;
    }

    /** f(Landroid/view/View;)La5/b; */
    public static Object f(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.a5.AbstractSnackBuilder) self).anchorView = view;
        view = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, view);
        return self;
    }

    /** g(Landroid/view/View;)V */
    public static void g(Object self, Object snackView) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) snackView).getLayoutParams();
                    i1 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o1 = api.a5.a.$allocate();
                    ((api.a5.a) o1).$init(self, snackView, i0);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(snackView, o1);
                    return;
            }
        }
    }

    /** i(Landroid/view/View;Landroid/content/Context;)V */
    public static void i(Object self, Object snackView, Object styledContext) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) snackView).getLayoutParams();
                    i1 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = ((api.a5.AbstractSnackBuilder) self).q(o0);
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o1 = ((api.a5.AbstractSnackBuilder) self).gravity;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    block = 10; continue;
                case 9:
                    i1 = api.i3.b.j1;
                    i3 = 80;
                    i1 = api.y3.IntegerExtensions.a(styledContext, i1, i3);
                case 10:
                    i3 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).gravity = i1;
                    block = 14; continue;
                case 12:
                    i3 = (o0 instanceof api.android.widget.FrameLayout$LayoutParams ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.FrameLayout$LayoutParams.class);
                    ((api.android.widget.FrameLayout$LayoutParams) o3).gravity = i1;
                case 14:
                    o1 = ((api.a5.AbstractSnackBuilder) self).widthStrategy;
                    i3 = (o1 instanceof api.a5.WidthStrategy$a ? 1 : 0);
                    if (i3 == 0) { block = 17; continue; }
                case 15:
                    o1 = bridge.Runtime.cast(o1, api.a5.WidthStrategy$a.class);
                    i1 = ((api.a5.WidthStrategy$a) o1).getWidth();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i3 = ((api.java.lang.Number) o1).intValue();
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    o2 = o1;
                    block = 19; continue;
                case 17:
                    i1 = (o1 instanceof api.a5.WidthStrategy$b ? 1 : 0);
                    if (i1 == 0) { block = 39; continue; }
                case 18:
                    i1 = api.i3.b.o1;
                    o2 = ((api.a5.AbstractSnackBuilder) self).n(styledContext, i1);
                case 19:
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    i1 = ((api.java.lang.Integer) o2).intValue();
                    block = 22; continue;
                case 21:
                    i1 = -1;
                case 22:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).width = i1;
                    o1 = ((api.a5.AbstractSnackBuilder) self).marginStart;
                    if (o1 != null) { block = 24; continue; }
                case 23:
                    i1 = api.i3.b.m1;
                    o1 = ((api.a5.AbstractSnackBuilder) self).n(styledContext, i1);
                case 24:
                    if (o1 == null) { block = 26; continue; }
                case 25:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMarginStart(i1);
                case 26:
                    o1 = ((api.a5.AbstractSnackBuilder) self).marginEnd;
                    if (o1 != null) { block = 28; continue; }
                case 27:
                    i1 = api.i3.b.l1;
                    o1 = ((api.a5.AbstractSnackBuilder) self).n(styledContext, i1);
                case 28:
                    if (o1 == null) { block = 30; continue; }
                case 29:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMarginEnd(i1);
                case 30:
                    o1 = ((api.a5.AbstractSnackBuilder) self).marginTop;
                    if (o1 != null) { block = 32; continue; }
                case 31:
                    i1 = api.i3.b.n1;
                    o1 = ((api.a5.AbstractSnackBuilder) self).n(styledContext, i1);
                case 32:
                    if (o1 == null) { block = 34; continue; }
                case 33:
                    i1 = ((api.java.lang.Number) o1).intValue();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin = i1;
                case 34:
                    o1 = ((api.a5.AbstractSnackBuilder) self).marginBottom;
                    if (o1 != null) { block = 36; continue; }
                case 35:
                    i1 = api.i3.b.k1;
                    o1 = ((api.a5.AbstractSnackBuilder) self).n(styledContext, i1);
                case 36:
                    if (o1 == null) { block = 38; continue; }
                case 37:
                    iA2 = ((api.java.lang.Number) o1).intValue();
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin = iA2;
                case 38:
                    ((api.android.view.View) snackView).setLayoutParams(o0);
                    return;
                case 39:
                    snackView = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) snackView).$init();
                    throw (Throwable) snackView;
            }
        }
    }

    /** j()Lb5/c; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "getContext(...)";
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.a5.AbstractSnackBuilder) self).rootView;
                        o2 = ((api.android.view.View) o2).getContext();
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                        i3 = ((api.a5.AbstractSnackBuilder) self).styleId;
                        o2 = api.y3.StyleExtensions.a(o2, i3);
                        o3 = ((api.a5.AbstractSnackBuilder) self).rootView;
                        o4 = "";
                        i5 = ((api.a5.AbstractSnackBuilder) self).duration;
                        o3 = api.com.google.android.material.snackbar.Snackbar.make(o2, o3, o4, i5);
                        o4 = "make(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                        o4 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o3).getView();
                        o5 = "getView(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                        ((api.a5.AbstractSnackBuilder) self).i(o4, o2);
                        o5 = ((api.a5.AbstractSnackBuilder) self).anchorView;
                        if (o5 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o3).setAnchorView(o5);
                        i5 = 1;
                        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o3).setAnchorViewLayoutListenerEnabled(i5);
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 38; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).anchorView;
                        if (o5 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.a5.AbstractSnackBuilder) self).g(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).p(o2);
                        ((api.a5.AbstractSnackBuilder) self).contentView = o5;
                        if (o5 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        o6 = api.android.view.ViewGroup$LayoutParams.$allocate();
                        i7 = -1;
                        i8 = -2;
                        ((api.android.view.ViewGroup$LayoutParams) o6).$init(i7, i8);
                        ((api.android.view.View) o5).setLayoutParams(o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o5 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.p5.MiddleTextBlock.class);
                        o6 = ((api.a5.AbstractSnackBuilder) self).messageText;
                        ((api.p5.MiddleTextBlock) o5).setMiddleTitle(o6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o5 == null) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.p5.MiddleTextBlock.class);
                        i6 = ((api.a5.AbstractSnackBuilder) self).messageAllCaps;
                        ((api.p5.MiddleTextBlock) o5).setMiddleTitleAllCaps(i6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o5 == null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.p5.MiddleTextBlock.class);
                        i6 = api.i3.b.Z0;
                        i7 = 3;
                        i6 = api.y3.IntegerExtensions.b(o2, i6, i7);
                        ((api.p5.MiddleTextBlock) o5).setMiddleTitleMaxLines(i6);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o5 == null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.p5.MiddleTextBlock.class);
                        ((api.p5.MiddleTextBlock) o5).l();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        i5 = ((api.a5.AbstractSnackBuilder) self).textColor;
                        if (i5 == 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    try {
                        o6 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o6 == null) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 19:
                    try {
                        o6 = bridge.Runtime.cast(o6, api.p5.MiddleTextBlock.class);
                        ((api.p5.MiddleTextBlock) o6).setMiddleTitleColor(i5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 20:
                    try {
                        i5 = ((api.a5.AbstractSnackBuilder) self).backgroundColor;
                        if (i5 == 0) { block = 24; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 21:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).rootView;
                        o5 = ((api.android.view.View) o5).getContext();
                        i6 = ((api.a5.AbstractSnackBuilder) self).backgroundColor;
                        i5 = api.androidx.core.content.ContextCompat.getColor(o5, i6);
                        o5 = api.android.content.res.ColorStateList.valueOf(i5);
                        o6 = "valueOf(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                        ((api.android.view.View) o4).setBackgroundTintList(o5);
                        o6 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o6 != null) { block = 23; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 22:
                    try {
                        block = 24; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 23:
                    try {
                        ((api.android.view.View) o6).setBackgroundTintList(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 24:
                    try {
                        o5 = ((api.a5.AbstractSnackBuilder) self).messageLambda;
                        if (o5 == null) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 25:
                    try {
                        o6 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o6 == null) { block = 27; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 26:
                    try {
                        o7 = ((api.android.view.View) o4).getContext();
                        api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                        ((api.a5.AbstractSnackBuilder) self).e(o6, o7, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 27:
                    try {
                        o0 = ((api.a5.AbstractSnackBuilder) self).dismissLambda;
                        if (o0 == null) { block = 29; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 28:
                    try {
                        o5 = api.a5.DismissCallback.$allocate();
                        ((api.a5.DismissCallback) o5).$init(o0);
                        ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o3).addCallback(o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 29:
                    try {
                        o0 = o4;
                        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.snackbar.Snackbar$SnackbarLayout.class);
                        o0 = api.androidx.core.view.ViewGroupKt.getChildren(o0);
                        o0 = ((api.M8.Sequence) o0).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 30:
                    try {
                        i5 = ((api.java.util.Iterator) o0).hasNext();
                        if (i5 == 0) { block = 37; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 31:
                    try {
                        o5 = ((api.java.util.Iterator) o0).next();
                        o6 = o5;
                        o6 = bridge.Runtime.cast(o6, api.android.view.View.class);
                        i6 = (o6 instanceof api.com.google.android.material.snackbar.SnackbarContentLayout ? 1 : 0);
                        if (i6 == 0) { block = 30; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 32:
                    try {
                        o0 = "null cannot be cast to non-null type com.google.android.material.snackbar.SnackbarContentLayout";
                        api.kotlin.jvm.internal.Intrinsics.e(o5, o0);
                        o5 = bridge.Runtime.cast(o5, api.com.google.android.material.snackbar.SnackbarContentLayout.class);
                        o0 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o0 == null) { block = 34; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 33:
                    try {
                        ((api.a5.AbstractSnackBuilder) self).x(o0, o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 34:
                    try {
                        ((api.android.view.ViewGroup) o5).removeAllViews();
                        o0 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        ((api.android.view.ViewGroup) o5).addView(o0);
                        o0 = o4;
                        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.snackbar.Snackbar$SnackbarLayout.class);
                        i6 = 0x42c60000;
                        ((api.android.view.View) o0).setTranslationZ(Float.intBitsToFloat(i6));
                        ((api.android.view.View) o0).setOutlineProvider(o1);
                        i0 = 0;
                        o0 = null;
                        ((api.android.view.View) o4).setPadding(i0, i0, i0, i0);
                        ((api.android.view.View) o5).setPadding(i0, i0, i0, i0);
                        i0 = api.i3.b.i1;
                        i0 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(o2, i0));
                        o2 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        if (o2 == null) { block = 36; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 35:
                    try {
                        o5 = api.W4.MakeRoundedExtensions$l.All;
                        api.W4.MakeRoundedExtensions$g.b(o2, Float.intBitsToFloat(i0), o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 36:
                    try {
                        o2 = api.W4.MakeRoundedExtensions$l.All;
                        api.W4.MakeRoundedExtensions$g.b(o4, Float.intBitsToFloat(i0), o2);
                        o0 = ((api.a5.AbstractSnackBuilder) self).contentView;
                        o0 = ((api.a5.AbstractSnackBuilder) self).z(o3, o0);
                        return o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 37:
                    try {
                        o0 = api.java.util.NoSuchElementException.$allocate();
                        o2 = "Sequence contains no element matching the predicate.";
                        ((api.java.util.NoSuchElementException) o0).$init(o2);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 38:
                    o2 = api.a5.AbstractSnackBuilder.l();
                    o3 = "The error occurred while making the snackbar";
                    ((api.C3.AsyncLoggerDecorator) o2).error(o3, o0);
                    return o1;
            }
        }
    }

    /** k(I)La5/b; */
    public static Object k(Object self, int duration) throws Throwable {
        Object oA1 = null;
        ((api.a5.AbstractSnackBuilder) self).duration = duration;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** m(Landroid/view/View;)I */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = 2;
                    o1 = new int[i1];
                    ((api.android.view.View) arg1).getLocationInWindow(o1);
                    i2 = 1;
                    o1 = api.f7.i.N(o1, i2);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    o2 = ((api.android.view.View) arg1).getRootView();
                    i2 = ((api.android.view.View) o2).getHeight();
                    i3 = ((api.android.view.View) arg1).getHeight();
                    i1 = i1 + i3;
                    i2 = i2 - i1;
                    iA1 = ((api.android.view.View) arg1).getPaddingBottom();
                    i2 = i2 + iA1;
                    iA1 = api.z7.l.c(i2, i0);
                    return iA1;
                case 7:
                    return i0;
            }
        }
    }

    /** n(Landroid/content/Context;I)Ljava/lang/Integer; */
    public static Object n(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(arg1, arg2));
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    arg2 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    i0 = 0;
                    o0 = null;
                    arg2 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                    i0 = 1;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    arg2 = arg2 ^ i0;
                    i0 = 0;
                    o0 = null;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = o0;
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    o0 = api.java.lang.Integer.valueOf(iA1);
                case 8:
                    return o0;
            }
        }
    }

    /** o()Landroid/view/View; */
    public static Object getRootView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a5.AbstractSnackBuilder) self).rootView;
        return o0;
    }

    /** q(Landroid/view/ViewGroup$MarginLayoutParams;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.a5.AbstractSnackBuilder) self).anchorView;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    iA1 = (arg1 instanceof api.android.widget.FrameLayout$LayoutParams ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** r(I)La5/b; */
    public static Object r(Object self, int messageTextId) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a5.AbstractSnackBuilder) self).rootView;
        o0 = ((api.android.view.View) o0).getContext();
        oA1 = ((api.android.content.Context) o0).getString(messageTextId);
        ((api.a5.AbstractSnackBuilder) self).messageText = oA1;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** s(ILkotlin/jvm/functions/Function1;)La5/b; */
    public static Object s(Object self, int messageTextId, Object action) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.a5.AbstractSnackBuilder) self).rootView;
        o0 = ((api.android.view.View) o0).getContext();
        oA1 = ((api.android.content.Context) o0).getString(messageTextId);
        ((api.a5.AbstractSnackBuilder) self).messageText = oA1;
        ((api.a5.AbstractSnackBuilder) self).messageLambda = action;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** t(Ljava/lang/CharSequence;)La5/b; */
    public static Object t(Object self, Object messageText) throws Throwable {
        Object o0 = null;
        o0 = "messageText";
        api.kotlin.jvm.internal.Intrinsics.g(messageText, o0);
        ((api.a5.AbstractSnackBuilder) self).messageText = messageText;
        messageText = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, messageText);
        return self;
    }

    /** u(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/b; */
    public static Object u(Object self, Object messageText, Object action) throws Throwable {
        Object o0 = null;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        ((api.a5.AbstractSnackBuilder) self).messageText = messageText;
        ((api.a5.AbstractSnackBuilder) self).messageLambda = action;
        messageText = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, messageText);
        return self;
    }

    /** v(Ljava/lang/String;)La5/b; */
    public static Object v(Object self, Object messageText) throws Throwable {
        Object o0 = null;
        o0 = "messageText";
        api.kotlin.jvm.internal.Intrinsics.g(messageText, o0);
        ((api.a5.AbstractSnackBuilder) self).messageText = messageText;
        messageText = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, messageText);
        return self;
    }

    /** w(Lt7/a;)La5/b; */
    public static Object w(Object self, Object action) throws Throwable {
        Object o0 = null;
        o0 = "action";
        api.kotlin.jvm.internal.Intrinsics.g(action, o0);
        ((api.a5.AbstractSnackBuilder) self).dismissLambda = action;
        action = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.AbstractSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, action);
        return self;
    }

    /** x(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void x(Object self, Object contentView, Object snackbar) throws Throwable {
        Object o0 = null;
        o0 = "contentView";
        api.kotlin.jvm.internal.Intrinsics.g(contentView, o0);
        contentView = "snackbar";
        api.kotlin.jvm.internal.Intrinsics.g(snackbar, contentView);
        return;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a5.AbstractSnackBuilder) self).j();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).d();
                    o0 = api.e7.Unit.a;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.a5.AbstractSnackBuilder.l();
                    o1 = "Failed to create a snackbar";
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                case 5:
                    return;
            }
        }
    }
}
