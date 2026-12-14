package lowered.a5;

/** a5.e */
public final class e {
    public boolean A;
    public boolean B;
    /** Lt7/a; */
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
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = api.i3.b.U;
        ((api.a5.b) self).$init(arg1, i0);
        i0 = 1;
        ((api.a5.e) self).B = i0;
        o0 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i2 = api.i3.b.U;
        o0 = api.y3.l.c(o0, i2);
        i2 = api.i3.b.W0;
        i0 = api.y3.j.a(o0, i2);
        ((api.a5.e) self).D = i0;
        arg1 = ((api.android.view.View) arg1).getContext();
        api.kotlin.jvm.internal.p.f(arg1, o1);
        i0 = api.i3.b.U;
        arg1 = api.y3.l.c(arg1, i0);
        i0 = api.i3.b.h1;
        iA1 = api.y3.j.a(arg1, i0);
        ((api.a5.e) self).E = iA1;
        return;
    }

    /** A(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.a5.e.J(arg1, arg2, arg3);
        return;
    }

    /** B(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.a5.e.K(arg1, arg2, arg3);
        return;
    }

    /** C(La5/e;)Lt7/a; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.a5.e) arg1).C;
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.a5.e) arg1).v;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(arg3);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$snackbar";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.a5.e) arg1).y;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg3);
                case 2:
                    ((api.com.google.android.material.snackbar.Snackbar) arg2).dismiss();
                    return;
            }
        }
    }

    /** D(ILkotlin/jvm/functions/Function1;)La5/e; */
    public static Object D(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.a5.b) self).o();
                    o0 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o0).getString(arg1);
                    ((api.a5.e) self).w = oA1;
                    ((api.a5.e) self).v = arg2;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
                    api.kotlin.jvm.internal.p.e(self, oA1);
                    return self;
            }
        }
    }

    /** E(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)La5/e; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.a5.e) self).w = arg1;
        ((api.a5.e) self).v = arg2;
        arg1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
        api.kotlin.jvm.internal.p.e(self, arg1);
        return self;
    }

    /** F(ZLt7/a;)La5/e; */
    public static Object F(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.a5.e) self).B = arg1;
        ((api.a5.e) self).C = arg2;
        oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
        api.kotlin.jvm.internal.p.e(self, oA1);
        return self;
    }

    /** G(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.android.view.LayoutInflater.from(arg1);
        i0 = api.i3.g.q;
        i1 = 0;
        o1 = null;
        arg1 = ((api.android.view.LayoutInflater) arg1).inflate(i0, o1);
        o0 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        return arg1;
    }

    /** H(IZ)La5/e; */
    public static Object H(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.a5.b) self).o();
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    i1 = api.i3.b.U;
                    o0 = api.y3.l.a(o0, i1);
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
                    ((api.a5.e) self).z = oA1;
                    ((api.a5.e) self).A = arg2;
                case 2:
                    oA1 = "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.ui.snack.DefaultSnackBuilder";
                    api.kotlin.jvm.internal.p.e(self, oA1);
                    return self;
            }
        }
    }

    /** I(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void I(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "contentView";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "snackbar";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.a5.e) self).w;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonText(o0);
                    i0 = ((api.a5.e) self).t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).r();
                    o0 = api.a5.c.$allocate();
                    ((api.a5.c) o0).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonClickListener(o0);
                    i0 = ((api.a5.e) self).D;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setFirstBottomButtonTextColor(i0);
                case 3:
                    o0 = ((api.a5.e) self).x;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonText(o0);
                    i0 = ((api.a5.e) self).u;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonTextAllCaps(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).s();
                    o0 = api.a5.d.$allocate();
                    ((api.a5.d) o0).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonClickListener(o0);
                    i0 = ((api.a5.e) self).E;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setSecondBottomButtonTextColor(i0);
                case 6:
                    i0 = ((api.a5.e) self).B;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setEndIconVisibility(i0);
                    o0 = api.a5.e$a.$allocate();
                    ((api.a5.e$a) o0).$init(self, arg2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setEndIconClickListener(o0);
                    block = 9; continue;
                case 8:
                    iA2 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).setEndIconVisibility(iA2);
                case 9:
                    arg2 = ((api.a5.e) self).z;
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    i0 = ((api.a5.e) self).A;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB) arg1).g(arg2, i0);
                case 11:
                    return;
            }
        }
    }

    /** L(Lcom/google/android/material/snackbar/Snackbar;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;)Lb5/a; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = "snackbar";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        arg2 = api.b5.a.$allocate();
        ((api.b5.a) arg2).$init(arg1);
        return arg2;
    }

    /** a(IZ)La5/j; */
    public static Object a(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.a5.e) self).H(arg1, arg2);
        return oA1;
    }

    /** b(ZLt7/a;)La5/j; */
    public static Object b(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.a5.e) self).F(arg1, arg2);
        return oA1;
    }

    /** p(Landroid/content/Context;)Landroid/view/View; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = ((api.a5.e) self).G(arg1);
        return arg1;
    }

    /** x(Landroid/view/View;Lcom/google/android/material/snackbar/Snackbar;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        ((api.a5.e) self).I(arg1, arg2);
        return;
    }

    /** z(Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)Lb5/c; */
    public static Object z(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIBB.class);
        arg1 = ((api.a5.e) self).L(arg1, arg2);
        return arg1;
    }
}
