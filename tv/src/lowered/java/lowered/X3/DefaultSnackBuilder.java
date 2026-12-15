package lowered.X3;

/** DefaultSnackBuilder.kt (X3.e) */
public final class DefaultSnackBuilder {
    public boolean startAnimation;
    public boolean addCloseIcon;
    /** LB6/a; */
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
        api.kotlin.jvm.internal.Intrinsics.f(rootView, o0);
        i0 = api.l2.b.P;
        ((api.X3.AbstractSnackBuilder) self).$init(rootView, i0);
        i0 = 1;
        ((api.X3.DefaultSnackBuilder) self).addCloseIcon = i0;
        o0 = ((api.android.view.View) rootView).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        i2 = api.l2.b.P;
        o0 = api.B2.StyleExtensions.c(o0, i2);
        i2 = api.l2.b.n0;
        i0 = api.B2.ResourceExtensions.a(o0, i2);
        ((api.X3.DefaultSnackBuilder) self).actionTextColor = i0;
        rootView = ((api.android.view.View) rootView).getContext();
        api.kotlin.jvm.internal.Intrinsics.e(rootView, o1);
        i0 = api.l2.b.P;
        rootView = api.B2.StyleExtensions.c(rootView, i0);
        i0 = api.l2.b.r0;
        iA1 = api.B2.ResourceExtensions.a(rootView, i0);
        ((api.X3.DefaultSnackBuilder) self).action2TextColor = iA1;
        return;
    }

    /** C(LX3/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.X3.DefaultSnackBuilder) arg1).actionLambda;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                case 2:
                    ((api.com.google.android.material.snackbar.Snackbar) arg2).dismiss();
                    return;
            }
        }
    }

    /** D(LX3/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.X3.DefaultSnackBuilder) arg1).action2Lambda;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                case 2:
                    ((api.com.google.android.material.snackbar.Snackbar) arg2).dismiss();
                    return;
            }
        }
    }

    /** w(LX3/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.X3.DefaultSnackBuilder.C(arg1, arg2, arg3);
        return;
    }

    /** x(LX3/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.X3.DefaultSnackBuilder.D(arg1, arg2, arg3);
        return;
    }

    /** y(LX3/e;)LB6/a; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.X3.DefaultSnackBuilder) arg1).onClose;
        return arg1;
    }

    /** A(IZ)LX3/e; */
    public static Object A(Object self, int iconId, int startAnimation) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (iconId == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.X3.AbstractSnackBuilder) self).getRootView();
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = api.l2.b.P;
                    o0 = api.B2.StyleExtensions.a(o0, i1);
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, iconId);
                    ((api.X3.DefaultSnackBuilder) self).icon = oA1;
                    ((api.X3.DefaultSnackBuilder) self).startAnimation = startAnimation;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
                    api.kotlin.jvm.internal.Intrinsics.d(self, oA1);
                    return self;
            }
        }
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void B(Object self, Object contentView, Object snackbar) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "contentView";
                    api.kotlin.jvm.internal.Intrinsics.f(contentView, o0);
                    o0 = "snackbar";
                    api.kotlin.jvm.internal.Intrinsics.f(snackbar, o0);
                    o0 = ((api.X3.DefaultSnackBuilder) self).actionText;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonText(o0);
                    i0 = ((api.X3.DefaultSnackBuilder) self).actionAllCaps;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).k();
                    o0 = api.X3.c.$allocate();
                    ((api.X3.c) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonClickListener(o0);
                    i0 = ((api.X3.DefaultSnackBuilder) self).actionTextColor;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setFirstBottomButtonTextColor(i0);
                case 3:
                    o0 = ((api.X3.DefaultSnackBuilder) self).action2Text;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonText(o0);
                    i0 = ((api.X3.DefaultSnackBuilder) self).action2AllCaps;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).l();
                    o0 = api.X3.d.$allocate();
                    ((api.X3.d) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonClickListener(o0);
                    i0 = ((api.X3.DefaultSnackBuilder) self).action2TextColor;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setSecondBottomButtonTextColor(i0);
                case 6:
                    i0 = ((api.X3.DefaultSnackBuilder) self).addCloseIcon;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setEndIconVisibility(i0);
                    o0 = api.X3.DefaultSnackBuilder$a.$allocate();
                    ((api.X3.DefaultSnackBuilder$a) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setEndIconClickListener(o0);
                    block = 9; continue;
                case 8:
                    iA2 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).setEndIconVisibility(iA2);
                case 9:
                    snackbar = ((api.X3.DefaultSnackBuilder) self).icon;
                    if (snackbar == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.X3.DefaultSnackBuilder) self).startAnimation;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) contentView).b(snackbar, i0);
                case 11:
                    return;
            }
        }
    }

    /** E(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;)LY3/a; */
    public static Object E(Object self, Object snackbar, Object contentView) throws Throwable {
        contentView = "snackbar";
        api.kotlin.jvm.internal.Intrinsics.f(snackbar, contentView);
        contentView = api.Y3.DefaultSnackbarWrapper.$allocate();
        ((api.Y3.DefaultSnackbarWrapper) contentView).$init(snackbar);
        return contentView;
    }

    /** a(IZ)LX3/h; */
    public static Object a(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.X3.DefaultSnackBuilder) self).A(arg1, arg2);
        return oA1;
    }

    /** n(Landroid/content/Context;)Landroid/view/View; */
    public static Object n(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X3.DefaultSnackBuilder) self).z(arg1);
        return arg1;
    }

    /** s(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        ((api.X3.DefaultSnackBuilder) self).B(arg1, arg2);
        return;
    }

    /** v(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)LY3/b; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        arg1 = ((api.X3.DefaultSnackBuilder) self).E(arg1, arg2);
        return arg1;
    }

    /** z(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB; */
    public static Object z(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        context = api.android.view.LayoutInflater.from(context);
        i0 = api.l2.f.d;
        i1 = 0;
        o1 = null;
        context = ((api.android.view.LayoutInflater) context).inflate(i0, o1);
        o0 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB";
        api.kotlin.jvm.internal.Intrinsics.d(context, o0);
        context = bridge.Runtime.cast(context, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        return context;
    }
}
