package lowered.X3;

/** X3.e */
public final class e {
    public boolean A;
    public boolean B;
    /** LB6/a; */
    public Object C;
    public int D;
    public int E;
    public boolean t;
    public boolean u;
    /** Lkotlin/jvm/functions/Function1; */
    public Object v;
    /** Ljava/lang/CharSequence; */
    public Object w;
    /** Ljava/lang/CharSequence; */
    public Object x;
    /** Lkotlin/jvm/functions/Function1; */
    public Object y;
    /** Landroid/graphics/drawable/Drawable; */
    public Object z;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        o0 = "rootView";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = api.l2.b.P;
        ((api.X3.b) self).$init(arg1, i0);
        i0 = 1;
        ((api.X3.e) self).B = i0;
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        i2 = api.l2.b.P;
        o0 = api.B2.l.c(o0, i2);
        i2 = api.l2.b.n0;
        i0 = api.B2.j.a(o0, i2);
        ((api.X3.e) self).D = i0;
        arg1 = ((api.android.view.View) arg1).getContext();
        api.kotlin.jvm.internal.p.e(arg1, o1);
        i0 = api.l2.b.P;
        arg1 = api.B2.l.c(arg1, i0);
        i0 = api.l2.b.r0;
        iA1 = api.B2.j.a(arg1, i0);
        ((api.X3.e) self).E = iA1;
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.X3.e) arg1).v;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.c(arg3);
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
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    arg1 = ((api.X3.e) arg1).y;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.c(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                case 2:
                    ((api.com.google.android.material.snackbar.Snackbar) arg2).dismiss();
                    return;
            }
        }
    }

    /** w(LX3/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.X3.e.C(arg1, arg2, arg3);
        return;
    }

    /** x(LX3/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.X3.e.D(arg1, arg2, arg3);
        return;
    }

    /** y(LX3/e;)LB6/a; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.X3.e) arg1).C;
        return arg1;
    }

    /** A(IZ)LX3/e; */
    public static Object A(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.X3.b) self).m();
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    i1 = api.l2.b.P;
                    o0 = api.B2.l.a(o0, i1);
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
                    ((api.X3.e) self).z = oA1;
                    ((api.X3.e) self).A = arg2;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
                    api.kotlin.jvm.internal.p.d(self, oA1);
                    return self;
            }
        }
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "contentView";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "snackbar";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.X3.e) self).w;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonText(o0);
                    i0 = ((api.X3.e) self).t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).k();
                    o0 = api.X3.c.$allocate();
                    ((api.X3.c) o0).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonClickListener(o0);
                    i0 = ((api.X3.e) self).D;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonTextColor(i0);
                case 3:
                    o0 = ((api.X3.e) self).x;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonText(o0);
                    i0 = ((api.X3.e) self).u;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).l();
                    o0 = api.X3.d.$allocate();
                    ((api.X3.d) o0).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonClickListener(o0);
                    i0 = ((api.X3.e) self).E;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonTextColor(i0);
                case 6:
                    i0 = ((api.X3.e) self).B;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setEndIconVisibility(i0);
                    o0 = api.X3.e$a.$allocate();
                    ((api.X3.e$a) o0).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setEndIconClickListener(o0);
                    block = 9; continue;
                case 8:
                    iA2 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setEndIconVisibility(iA2);
                case 9:
                    arg2 = ((api.X3.e) self).z;
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.X3.e) self).A;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).b(arg2, i0);
                case 11:
                    return;
            }
        }
    }

    /** E(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;)LY3/a; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "snackbar";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg2 = api.Y3.a.$allocate();
        ((api.Y3.a) arg2).$init(arg1);
        return arg2;
    }

    /** a(IZ)LX3/h; */
    public static Object a(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.X3.e) self).A(arg1, arg2);
        return oA1;
    }

    /** n(Landroid/content/Context;)Landroid/view/View; */
    public static Object n(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X3.e) self).z(arg1);
        return arg1;
    }

    /** s(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void s(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        ((api.X3.e) self).B(arg1, arg2);
        return;
    }

    /** v(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)LY3/b; */
    public static Object v(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        arg1 = ((api.X3.e) self).E(arg1, arg2);
        return arg1;
    }

    /** z(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB; */
    public static Object z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.android.view.LayoutInflater.from(arg1);
        i0 = api.l2.f.d;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(i0, o1);
        o0 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB";
        api.kotlin.jvm.internal.p.d(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        return arg1;
    }
}
