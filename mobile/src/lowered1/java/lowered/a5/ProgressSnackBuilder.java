package lowered.a5;

/** ProgressSnackBuilder.kt (a5.g) */
public final class ProgressSnackBuilder {
    /** Landroid/graphics/drawable/Drawable; */
    public Object icon;
    public boolean addCloseIcon;
    /** Lt7/a; */
    public Object onClose;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object rootView) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
        i0 = api.i3.b.V;
        ((api.a5.AbstractSnackBuilder) self).$init(rootView, i0);
        iA1 = 1;
        ((api.a5.ProgressSnackBuilder) self).addCloseIcon = iA1;
        return;
    }

    /** A(La5/g;)Lt7/a; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.a5.ProgressSnackBuilder) arg1).onClose;
        return arg1;
    }

    /** B(ZLt7/a;)La5/g; */
    public static Object B(Object self, int addCloseIcon, Object onClose) throws Throwable {
        Object oA1 = null;
        ((api.a5.ProgressSnackBuilder) self).addCloseIcon = addCloseIcon;
        ((api.a5.ProgressSnackBuilder) self).onClose = onClose;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.ProgressSnackBuilder";
        api.kotlin.jvm.internal.Intrinsics.e(self, oA1);
        return self;
    }

    /** C(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP; */
    public static Object C(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = api.android.view.LayoutInflater.from(context);
        i0 = api.i3.g.r;
        i1 = 0;
        o1 = null;
        context = ((api.android.view.LayoutInflater) context).inflate(i0, o1);
        o0 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP";
        api.kotlin.jvm.internal.Intrinsics.e(context, o0);
        context = bridge.Runtime.cast(context, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP.class);
        return context;
    }

    /** D(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void D(Object self, Object contentView, Object snackbar) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "contentView";
                    api.kotlin.jvm.internal.Intrinsics.g(contentView, o0);
                    o0 = "snackbar";
                    api.kotlin.jvm.internal.Intrinsics.g(snackbar, o0);
                    i0 = ((api.a5.ProgressSnackBuilder) self).addCloseIcon;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.a5.ProgressSnackBuilder$a.$allocate();
                    ((api.a5.ProgressSnackBuilder$a) o0).$init(self, snackbar);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP) contentView).setEndIconClickListener(o0);
                    block = 3; continue;
                case 2:
                    iA2 = 4;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP) contentView).setEndIconVisibility(iA2);
                case 3:
                    snackbar = ((api.a5.ProgressSnackBuilder) self).icon;
                    if (snackbar == null) { block = 5; continue; }
                case 4:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    api.p5.StartImage$a.b(contentView, snackbar, i2, i0, o1);
                case 5:
                    return;
            }
        }
    }

    /** E(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIP;)Lb5/b; */
    public static Object E(Object self, Object snackbar, Object contentView) throws Throwable {
        Object o0 = null;
        o0 = "snackbar";
        api.kotlin.jvm.internal.Intrinsics.g(snackbar, o0);
        o0 = api.b5.ProgressSnackbarWrapper.$allocate();
        ((api.b5.ProgressSnackbarWrapper) o0).$init(snackbar, contentView);
        return o0;
    }

    /** p(Landroid/content/Context;)Landroid/view/View; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = ((api.a5.ProgressSnackBuilder) self).C(arg1);
        return arg1;
    }

    /** x(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP.class);
        ((api.a5.ProgressSnackBuilder) self).D(arg1, arg2);
        return;
    }

    /** z(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)Lb5/c; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIP.class);
        arg1 = ((api.a5.ProgressSnackBuilder) self).E(arg1, arg2);
        return arg1;
    }
}
