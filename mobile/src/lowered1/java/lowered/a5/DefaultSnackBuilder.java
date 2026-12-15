package lowered.a5;

/** DefaultSnackBuilder.kt (a5.e) */
public final class DefaultSnackBuilder {
    public boolean startAnimation;
    public boolean addCloseIcon;
    /** Lt7/a; */
    public Object onClose;
    public int actionTextColor;
    public int action2TextColor;
    public boolean actionAllCaps;
    public boolean action2AllCaps;
    /** Lkotlin/jvm/functions/Function1; */
    public Object actionLambda;
    /** Ljava/lang/CharSequence; */
    public Object actionText;
    /** Ljava/lang/CharSequence; */
    public Object action2Text;
    /** Lkotlin/jvm/functions/Function1; */
    public Object action2Lambda;
    /** Landroid/graphics/drawable/Drawable; */
    public Object icon;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object rootView) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
        i0 = api.i3.b.U;
        ((api.a5.AbstractSnackBuilder) self).$init(rootView, i0);
        i0 = 1;
        ((api.a5.DefaultSnackBuilder) self).addCloseIcon = i0;
        o0 = ((api.android.view.View) rootView).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i2 = api.i3.b.U;
        o0 = api.y3.StyleExtensions.c(o0, i2);
        i2 = api.i3.b.W0;
        i0 = api.y3.ResourceExtensions.a(o0, i2);
        ((api.a5.DefaultSnackBuilder) self).actionTextColor = i0;
        rootView = ((api.android.view.View) rootView).getContext();
        api.kotlin.jvm.internal.Intrinsics.f(rootView, o1);
        i0 = api.i3.b.U;
        rootView = api.y3.StyleExtensions.c(rootView, i0);
        i0 = api.i3.b.h1;
        iA1 = api.y3.ResourceExtensions.a(rootView, i0);
        ((api.a5.DefaultSnackBuilder) self).action2TextColor = iA1;
        return;
    }

    /** A(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.a5.DefaultSnackBuilder.J(arg1, arg2, arg3);
        return;
    }

    /** B(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.a5.DefaultSnackBuilder.K(arg1, arg2, arg3);
        return;
    }

    /** C(La5/e;)Lt7/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.a5.DefaultSnackBuilder) arg1).onClose;
        return arg1;
    }

    /** J(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.a5.DefaultSnackBuilder) arg1).actionLambda;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                case 2:
                    ((api.com.google.android.material.snackbar.Snackbar) arg2).dismiss();
                    return;
            }
        }
    }

    /** K(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.a5.DefaultSnackBuilder) arg1).action2Lambda;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                case 2:
                    ((api.com.google.android.material.snackbar.Snackbar) arg2).dismiss();
                    return;
            }
        }
    }

    /** D(ILkotlin/jvm/functions/Function1;)La5/e; */
    public static Object D(Object self, int actionTextId, Object action) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.g(action, o0);
                    if (actionTextId == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.a5.AbstractSnackBuilder) self).getRootView();
                    o0 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o0).getString(actionTextId);
                    ((api.a5.DefaultSnackBuilder) self).actionText = oA1;
                    ((api.a5.DefaultSnackBuilder) self).actionLambda = action;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
                    api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
                    return self;
            }
        }
    }

    /** E(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/e; */
    public static Object E(Object self, Object actionText, Object action) throws Throwable {
        ((api.a5.DefaultSnackBuilder) self).actionText = actionText;
        ((api.a5.DefaultSnackBuilder) self).actionLambda = action;
        actionText = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, actionText);
        return self;
    }

    /** F(ZLt7/a;)La5/e; */
    public static Object F(Object self, int addCloseIcon, Object onClose) throws Throwable {
        Object oA1 = null;
        ((api.a5.DefaultSnackBuilder) self).addCloseIcon = addCloseIcon;
        ((api.a5.DefaultSnackBuilder) self).onClose = onClose;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** G(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB; */
    public static Object G(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = api.android.view.LayoutInflater.from(context);
        i0 = api.i3.g.q;
        i1 = 0;
        o1 = null;
        context = ((api.android.view.LayoutInflater) context).inflate(i0, o1);
        o0 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB";
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = bridge.Runtime.cast(context, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        return context;
    }

    /** H(IZ)La5/e; */
    public static Object H(Object self, int iconId, int startAnimation) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (iconId == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.a5.AbstractSnackBuilder) self).getRootView();
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = api.i3.b.U;
                    o0 = api.y3.StyleExtensions.a(o0, i1);
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, iconId);
                    ((api.a5.DefaultSnackBuilder) self).icon = oA1;
                    ((api.a5.DefaultSnackBuilder) self).startAnimation = startAnimation;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
                    api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
                    return self;
            }
        }
    }

    /** I(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void I(Object self, Object contentView, Object snackbar) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "contentView";
                    api.kotlin.jvm.internal.Intrinsics.g(contentView, o0);
                    o0 = "snackbar";
                    api.kotlin.jvm.internal.Intrinsics.g(snackbar, o0);
                    o0 = ((api.a5.DefaultSnackBuilder) self).actionText;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonText(o0);
                    i0 = ((api.a5.DefaultSnackBuilder) self).actionAllCaps;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).r();
                    o0 = api.a5.c.$allocate();
                    ((api.a5.c) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonClickListener(o0);
                    i0 = ((api.a5.DefaultSnackBuilder) self).actionTextColor;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonTextColor(i0);
                case 3:
                    o0 = ((api.a5.DefaultSnackBuilder) self).action2Text;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonText(o0);
                    i0 = ((api.a5.DefaultSnackBuilder) self).action2AllCaps;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).s();
                    o0 = api.a5.d.$allocate();
                    ((api.a5.d) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonClickListener(o0);
                    i0 = ((api.a5.DefaultSnackBuilder) self).action2TextColor;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonTextColor(i0);
                case 6:
                    i0 = ((api.a5.DefaultSnackBuilder) self).addCloseIcon;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setEndIconVisibility(i0);
                    o0 = api.a5.DefaultSnackBuilder$a.$allocate();
                    ((api.a5.DefaultSnackBuilder$a) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setEndIconClickListener(o0);
                    block = 9; continue;
                case 8:
                    iA2 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setEndIconVisibility(iA2);
                case 9:
                    snackbar = ((api.a5.DefaultSnackBuilder) self).icon;
                    if (snackbar == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.a5.DefaultSnackBuilder) self).startAnimation;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).g(snackbar, i0);
                case 11:
                    return;
            }
        }
    }

    /** L(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;)Lb5/a; */
    public static Object L(Object self, Object snackbar, Object contentView) throws Throwable {
        contentView = "snackbar";
        api.kotlin.jvm.internal.Intrinsics.g(snackbar, contentView);
        contentView = api.b5.DefaultSnackbarWrapper.$allocate();
        ((api.b5.DefaultSnackbarWrapper) contentView).$init(snackbar);
        return contentView;
    }

    /** a(IZ)La5/j; */
    public static Object a(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.a5.DefaultSnackBuilder) self).H(arg1, arg2);
        return oA1;
    }

    /** b(ZLt7/a;)La5/j; */
    public static Object b(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.a5.DefaultSnackBuilder) self).F(arg1, arg2);
        return oA1;
    }

    /** p(Landroid/content/Context;)Landroid/view/View; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = ((api.a5.DefaultSnackBuilder) self).G(arg1);
        return arg1;
    }

    /** x(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        ((api.a5.DefaultSnackBuilder) self).I(arg1, arg2);
        return;
    }

    /** z(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)Lb5/c; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        arg1 = ((api.a5.DefaultSnackBuilder) self).L(arg1, arg2);
        return arg1;
    }
}
