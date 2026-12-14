package lowered.V1;

/** V1.e */
public abstract class e {
    /** Le7/g; */
    public Object e;
    /** LI2/T$b$a; */
    public Object i;
    /** LI2/T$c; */
    public Object j;
    /** LV1/e$a; */
    public Object k;
    /** LJ5/a; */
    public Object l;
    /** Landroid/widget/Button; */
    public Object m;
    /** Le7/g; */
    public Object n;
    /** Ljava/util/ArrayList; */
    public Object o;

    /** L(Landroid/view/View;)V */
    public abstract void L(Object arg1);

    /** M(Landroid/view/View;)V */
    public abstract void M(Object arg1);

    /** w()I */
    public abstract int w();

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$init(arg1);
        oA1 = api.V1.e$o.$allocate();
        i0 = 0;
        o0 = null;
        ((api.V1.e$o) oA1).$init(o0);
        o1 = api.I2.T.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = api.V1.e$p.$allocate();
        ((api.V1.e$p) o2).$init(self);
        o3 = api.V1.e$q.$allocate();
        ((api.V1.e$q) o3).$init(o0, self);
        oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o1, o2, o3, oA1);
        ((api.V1.e) self).e = oA1;
        oA1 = api.V1.e$a.Undefined;
        ((api.V1.e) self).k = oA1;
        oA1 = api.v3.d.a;
        oA1 = api.V1.e$r.$allocate();
        ((api.V1.e$r) oA1).$init(o0);
        oA1 = api.e7.h.b(oA1);
        ((api.V1.e) self).n = oA1;
        oA1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA1).$init();
        ((api.V1.e) self).o = oA1;
        return;
    }

    /** F(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$config";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.I2.T$b$a) arg2).e();
                    o5 = ((api.I2.T$b$a) arg2).a();
                    o4 = ((api.I2.T$b$a) arg2).c();
                    o6 = ((api.V1.e) arg1).x();
                    o7 = ((api.V1.e) arg1).u();
                    api.kotlin.jvm.internal.p.d(arg3);
                    o9 = api.V1.e$g.$allocate();
                    ((api.V1.e$g) o9).$init(arg1);
                    o10 = api.V1.e$h.$allocate();
                    ((api.V1.e$h) o10).$init(arg1);
                    o1 = arg1;
                    o8 = arg3;
                    api.w2.i.a(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    return;
            }
        }
    }

    /** I(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg3);
                    arg3 = "$config";
                    api.kotlin.jvm.internal.p.g(arg2, arg3);
                    arg3 = ((api.V1.e) arg1).x();
                    o0 = api.z.d.GetTrialClick;
                    o1 = ((api.V1.e) arg1).u();
                    ((api.M5.a) arg3).a(o0, o1);
                    arg3 = ((api.V1.e) arg1).x();
                    ((api.I2.T) arg3).u();
                    o0 = api.g5.k.a;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.I2.T$b$a) arg2).b();
                    i5 = 12;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.g5.k.F(o0, o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** K(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.p.g(arg1, arg5);
                    arg5 = "$config";
                    api.kotlin.jvm.internal.p.g(arg3, arg5);
                    arg5 = "$positiveButton";
                    api.kotlin.jvm.internal.p.g(arg4, arg5);
                    arg5 = ((api.V1.e) arg1).x();
                    o0 = api.z.d.PurchaseClick;
                    o1 = ((api.V1.e) arg1).u();
                    ((api.M5.a) arg5).a(o0, o1);
                    arg5 = ((api.V1.e) arg1).x();
                    ((api.I2.T) arg5).u();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.T$b$a) arg3).d();
                case 2:
                    o2 = arg2;
                    o0 = api.g5.k.a;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o3 = arg4;
                    api.g5.k.F(o0, o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** O(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "insets";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
        o1 = "getInsets(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        i1 = ((api.android.view.View) arg1).getPaddingLeft();
        i2 = ((api.android.view.View) arg1).getPaddingTop();
        i3 = ((api.android.view.View) arg1).getPaddingRight();
        ((api.android.view.View) arg1).setPadding(i1, i2, i3, i0);
        return arg2;
    }

    /** g(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = api.V1.e.O(arg1, arg2);
        return arg1;
    }

    /** h(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.V1.e.K(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** j(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.V1.e.F(arg1, arg2, arg3);
        return;
    }

    /** k(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.V1.e.I(arg1, arg2, arg3);
        return;
    }

    /** l(LV1/e;)LV1/e$a; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.V1.e) arg1).k;
        return arg1;
    }

    /** m(LV1/e;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V1.e) arg1).v(arg2);
        return arg1;
    }

    /** n(LV1/e;Lw2/c;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.V1.e) arg1).z(arg2);
        return;
    }

    /** o(LV1/e;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.V1.e) arg1).C();
        return;
    }

    /** p(LV1/e;LI2/T$b$a;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        ((api.V1.e) arg1).i = arg2;
        return;
    }

    /** q(LV1/e;LV1/e$a;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.V1.e) arg1).k = arg2;
        return;
    }

    /** r(LV1/e;LI2/T$c;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.V1.e) arg1).j = arg2;
        return;
    }

    /** s(LV1/e;LI2/T$d;)LV1/e$a; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V1.e) arg1).P(arg2);
        return arg1;
    }

    /** t()Lm3/e; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V1.e) self).n;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.e.class);
        return o0;
    }

    /** A(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "positiveButton";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "neutralButton";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = "alreadyPurchasedButton";
                    api.kotlin.jvm.internal.p.g(arg3, arg1);
                    arg1 = "preloader";
                    api.kotlin.jvm.internal.p.g(arg4, arg1);
                    arg1 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) arg1).finish();
                case 2:
                    return;
            }
        }
    }

    /** B(LI2/T$c;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V1.e) self).k;
                    o1 = api.V1.e$a.Undefined;
                    if (o0 == o1) { block = 6; continue; }
                case 1:
                    o1 = api.V1.e$a.Premium;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.V1.e) self).m;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = ((api.V1.e) self).w();
                    ((api.V1.e) self).J(o0, i1);
                case 6:
                    return;
            }
        }
    }

    /** D(LV1/e$a;)Le7/E; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "premiumState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V1.e) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.J5.a) o0).a(arg1);
                    arg1 = api.e7.E.a;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** E(Landroid/widget/Button;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "alreadyPurchasedButton";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V1.e) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.W4.r.c(arg1);
                    o1 = api.V1.b.$allocate();
                    ((api.V1.b) o1).$init(self, o0);
                    ((api.android.view.View) arg1).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** G(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V */
    public static void G(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = "positiveButton";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "neutralButton";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "alreadyPurchasedButton";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "preloader";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.V1.e) self).m = arg1;
        o0 = api.J5.b.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.J5.b) o0).$init(o1);
        o1 = api.V1.e$a.Undefined;
        o2 = api.V1.e$i.$allocate();
        ((api.V1.e$i) o2).$init(arg1, arg2, arg3, arg4);
        o0 = ((api.J5.b) o0).a(o1, o2);
        o2 = api.V1.e$a.FreeTrialAvailable;
        o9 = api.V1.e$j.$allocate();
        o3 = o9;
        o4 = arg4;
        o5 = arg1;
        o6 = arg2;
        o7 = arg3;
        o8 = self;
        ((api.V1.e$j) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.b) o0).a(o2, o9);
        o2 = api.V1.e$a.FreeTrialUnavailable;
        o9 = api.V1.e$k.$allocate();
        o3 = o9;
        ((api.V1.e$k) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.b) o0).a(o2, o9);
        o2 = api.V1.e$a.Trial;
        o9 = api.V1.e$l.$allocate();
        o3 = o9;
        ((api.V1.e$l) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.b) o0).a(o2, o9);
        o2 = api.V1.e$a.ExpiredLicenseOrSubscription;
        o9 = api.V1.e$m.$allocate();
        o3 = o9;
        ((api.V1.e$m) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.b) o0).a(o2, o9);
        o2 = api.V1.e$a.Premium;
        o9 = api.V1.e$n.$allocate();
        o3 = o9;
        o4 = self;
        o8 = arg4;
        ((api.V1.e$n) o3).$init(o4, o5, o6, o7, o8);
        arg1 = ((api.J5.b) o0).a(o2, o9);
        arg1 = ((api.J5.b) arg1).b();
        ((api.J5.a) arg1).a(o1);
        ((api.V1.e) self).l = arg1;
        return;
    }

    /** H(Landroid/widget/Button;Ljava/lang/CharSequence;)V */
    public static void H(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "neutralButton";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "text";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.V1.e) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.W4.r.c(arg1);
                    ((api.android.widget.TextView) arg1).setText(arg2);
                    arg2 = api.V1.c.$allocate();
                    ((api.V1.c) arg2).$init(self, o0);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                    return;
            }
        }
    }

    /** J(Landroid/widget/Button;I)V */
    public static void J(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "positiveButton";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.V1.e) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.V1.e) self).j;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.I2.T$c) o1).d();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.R0.a) o1).a();
                    block = 8; continue;
                case 7:
                    o3 = o2;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.R0.a) o1).b();
                case 10:
                    api.W4.r.c(arg1);
                    if (o3 == null) { block = 13; continue; }
                case 11:
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    ((api.android.widget.TextView) arg1).setText(o3);
                    block = 14; continue;
                case 13:
                    ((api.android.widget.TextView) arg1).setText(arg2);
                case 14:
                    oA2 = api.V1.a.$allocate();
                    ((api.V1.a) oA2).$init(self, o2, o0, arg1);
                    ((api.android.view.View) arg1).setOnClickListener(oA2);
                    return;
            }
        }
    }

    /** N(Landroid/view/View;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.f.I1;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o1 = api.V1.d.$allocate();
        ((api.V1.d) o1).$init();
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
        ((api.V1.e) self).M(arg1);
        return;
    }

    /** P(LI2/T$d;)LV1/e$a; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V1.e$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = api.V1.e$a.ExpiredLicenseOrSubscription;
                    block = 11; continue;
                case 6:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.V1.e$a.Premium;
                    block = 11; continue;
                case 8:
                    arg1 = api.V1.e$a.Trial;
                    block = 11; continue;
                case 9:
                    arg1 = api.V1.e$a.FreeTrialAvailable;
                    block = 11; continue;
                case 10:
                    arg1 = api.V1.e$a.FreeTrialUnavailable;
                case 11:
                    return arg1;
            }
        }
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        i0 = 0;
        o0 = null;
        ((api.V1.e) self).l = o0;
        ((api.V1.e) self).m = o0;
        o1 = ((api.V1.e) self).t();
        o2 = ((api.V1.e) self).o;
        i3 = 0;
        o3 = null;
        i4 = 2;
        api.m3.e$a.c(o1, o2, i3, i4, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
        ((api.V1.e) self).N(arg1);
        ((api.V1.e) self).L(arg1);
        ((api.V1.e) self).y();
        arg1 = ((api.V1.e) self).x();
        arg1 = ((api.I2.T) arg1).o();
        arg2 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.V1.e$d.$allocate();
        ((api.V1.e$d) o0).$init(self);
        o1 = api.V1.e$f.$allocate();
        ((api.V1.e$f) o1).$init(o0);
        ((api.g5.l) arg1).observe(arg2, o1);
        arg1 = ((api.V1.e) self).x();
        ((api.I2.T) arg1).t();
        arg1 = ((api.V1.e) self).o;
        o0 = ((api.V1.e) self).t();
        o5 = api.V1.e$e.$allocate();
        ((api.V1.e$e) o5).$init(self);
        arg2 = api.w2.c.class;
        o1 = api.kotlin.jvm.internal.H.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        arg2 = ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** u()Lz/e; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.e.SellingScreen;
        return o0;
    }

    /** v(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V1.e) self).i;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.T$b$a) o0).f();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.N0.k$k ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.N0.k$k.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (o0 == null) { block = 13; continue; }
                case 7:
                    o0 = ((api.N0.k$k) o0).a();
                    if (o0 == null) { block = 13; continue; }
                case 8:
                    o0 = ((api.L0.a) o0).b();
                    if (o0 == null) { block = 13; continue; }
                case 9:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    if (i2 <= 0) { block = 11; continue; }
                case 10:
                    o1 = o0;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    block = 14; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    i1 = api.e.j.i;
                    i2 = api.e.l.ft;
                    o3 = api.java.lang.Integer.valueOf(i0);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    arg1 = api.y3.k.c(arg1, i1, i0, i2, o3);
                    return arg1;
            }
        }
    }

    /** x()LI2/T; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V1.e) self).e;
        o0 = ((api.e7.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.T.class);
        return o0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.V1.e) self).x();
        o0 = ((api.I2.T) o0).n();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.p.f(o1, o2);
        o2 = api.V1.e$c.$allocate();
        ((api.V1.e$c) o2).$init(self);
        o3 = api.V1.e$f.$allocate();
        ((api.V1.e$f) o3).$init(o2);
        ((api.g5.l) o0).observe(o1, o3);
        return;
    }

    /** z(Lw2/c;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.V1.e) self).t();
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = api.kotlin.jvm.internal.H.b(arg1);
        ((api.m3.e) o0).d(arg1);
        arg1 = ((api.V1.e) self).x();
        ((api.I2.T) arg1).u();
        return;
    }
}
