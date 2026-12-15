package lowered.com.adguard.android.ui.fragment;

/** HomeFragment.kt (com.adguard.android.ui.fragment.HomeFragment$h) */
public final class HomeFragment$h {
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public Object ads;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public Object stealth;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public Object annoyances;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public Object dns;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public Object firewall;
    /** Landroid/widget/ImageView; */
    public Object integrationView;
    /** Lcom/adguard/android/ui/fragment/HomeFragment; */
    public Object g;

    /** <init>(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = api.e.f.I0;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).ads = arg1;
        iA1 = api.e.f.d9;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).stealth = arg1;
        iA1 = api.e.f.L6;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).annoyances = arg1;
        iA1 = api.e.f.g3;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).dns = arg1;
        iA1 = api.e.f.V3;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructCheckBox.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).firewall = arg1;
        iA1 = api.e.f.f6;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).integrationView = arg1;
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)Z */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.adguard.android.ui.fragment.HomeFragment$h.v(arg1, arg2);
        return iA0;
    }

    /** b(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V */
    public static void b(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$h.s(arg1, arg2, arg3);
        return;
    }

    /** c(Lt7/a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.HomeFragment$h.x(arg1, arg2);
        return;
    }

    /** d(Lcom/adguard/android/ui/fragment/HomeFragment;ILandroid/os/Bundle;Landroid/view/View;)Z */
    public static int d(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.com.adguard.android.ui.fragment.HomeFragment$h.t(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** e(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).ads;
        return arg1;
    }

    /** f(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).annoyances;
        return arg1;
    }

    /** g(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).dns;
        return arg1;
    }

    /** h(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).firewall;
        return arg1;
    }

    /** i(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Landroid/widget/ImageView; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).integrationView;
        return arg1;
    }

    /** j(Lcom/adguard/android/ui/fragment/HomeFragment$h;)Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).stealth;
        return arg1;
    }

    /** k(Lcom/adguard/android/ui/fragment/HomeFragment$h;IILandroid/os/Bundle;)V */
    public static void k(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).p(arg2, arg3, arg4);
        return;
    }

    /** l(Lcom/adguard/android/ui/fragment/HomeFragment$h;ZLI2/G$n;Landroid/view/View;)V */
    public static void l(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).q(arg2, arg3, arg4);
        return;
    }

    /** m(Lcom/adguard/android/ui/fragment/HomeFragment$h;Ljava/lang/String;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).z(arg2, arg3);
        return;
    }

    /** n(Lcom/adguard/android/ui/fragment/HomeFragment$h;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.HomeFragment$h) arg1).A(arg2);
        return;
    }

    /** s(Lkotlin/jvm/functions/Function1;Landroid/widget/CompoundButton;Z)V */
    public static void s(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "$onCheckChanged";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = api.java.lang.Boolean.valueOf(arg3);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return;
    }

    /** t(Lcom/adguard/android/ui/fragment/HomeFragment;ILandroid/os/Bundle;Landroid/view/View;)Z */
    public static int t(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0, iA3 = 0;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "$bundle";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
        iA3 = api.e.f.k5;
        arg4 = new int[] {iA3};
        api.com.adguard.android.ui.fragment.HomeFragment.M(arg1, arg4, arg2, arg3);
        iA0 = 1;
        return iA0;
    }

    /** v(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)Z */
    public static int v(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, iA0 = 0, iA1 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        iA1 = api.e.f.k5;
        arg2 = new int[] {iA1};
        i0 = api.e.f.c4;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = ((api.com.adguard.android.ui.fragment.HomeFragment) arg1).f0();
        o1 = api.x3.BundleExtensions.i(o1, o2);
        api.com.adguard.android.ui.fragment.HomeFragment.M(arg1, arg2, i0, o1);
        iA0 = 1;
        return iA0;
    }

    /** x(Lt7/a;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        arg2 = "$onClickListener";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** A(Landroid/view/View;)V */
    public static void A(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment.I(o1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = api.com.adguard.android.ui.fragment.HomeFragment$h$m.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$m) o2).$init(o3, o0, sourceView);
                    ((api.x5.TaskAutomaticQueue) o1).c(o2);
                    return;
            }
        }
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;Z)V */
    public static void o(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.e.e.G3;
                    block = 3; continue;
                case 2:
                    arg2 = api.e.e.F3;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.TextView) arg1).setCompoundDrawablesRelativeWithIntrinsicBounds(arg2, i0, i0, i0);
                    return;
            }
        }
    }

    /** p(IILandroid/os/Bundle;)V */
    public static void p(Object self, int parentId, int id, Object bundle) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavController) o0).navigate(parentId);
                case 2:
                    oA1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(oA1);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.navigation.NavOptions$Builder.$allocate();
                    ((api.androidx.navigation.NavOptions$Builder) o0).$init();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i1 = id;
                    o0 = api.androidx.navigation.NavOptions$Builder.setPopUpTo$default(o0, i1, i2, i3, i4, o5);
                    o0 = ((api.androidx.navigation.NavOptions$Builder) o0).build();
                    ((api.androidx.navigation.NavController) oA1).navigate(id, bundle, o0);
                case 4:
                    return;
            }
        }
    }

    /** q(ZLI2/G$n;Landroid/view/View;)V */
    public static void q(Object self, int isChecked, Object config, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.I2.HomeViewModel$n) config).c();
                    if (isChecked == 0) { block = 5; continue; }
                case 1:
                    iA2 = ((api.java.util.List) o2).isEmpty();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    config = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    config = api.com.adguard.android.ui.fragment.HomeFragment.I(config);
                    if (config == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o6 = api.com.adguard.android.ui.fragment.HomeFragment$h$b.$allocate();
                    o0 = o6;
                    o3 = sourceView;
                    i4 = isChecked;
                    o5 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$b) o0).$init(o1, o2, o3, i4, o5);
                    ((api.x5.TaskAutomaticQueue) config).c(o6);
                    block = 6; continue;
                case 5:
                    config = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    config = api.com.adguard.android.ui.fragment.HomeFragment.K(config);
                    ((api.I2.HomeViewModel) config).z0(isChecked);
                case 6:
                    return;
            }
        }
    }

    /** r(Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;ZILandroid/os/Bundle;Lkotlin/jvm/functions/Function1;)V */
    public static void r(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, oA2 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        o3 = api.P1.y.$allocate();
        ((api.P1.y) o3).$init(arg5);
        i4 = 2;
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = arg1;
        i1 = arg2;
        api.com.adguard.mobile.multikit.common.ui.extension.CompoundButtonExtensions.c(o0, i1, i2, o3, i4, o5);
        oA2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
        arg5 = api.P1.z.$allocate();
        ((api.P1.z) arg5).$init(oA2, arg3, arg4);
        ((api.android.view.View) arg1).setOnLongClickListener(arg5);
        arg2 = 0;
        oA2 = null;
        ((api.com.google.android.material.checkbox.MaterialCheckBox) arg1).setEnabled(arg2);
        return;
    }

    /** u(Landroid/widget/ImageView;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
        o1 = api.P1.w.$allocate();
        ((api.P1.w) o1).$init(o0);
        ((api.android.view.View) arg1).setOnLongClickListener(o1);
        i0 = 0;
        o0 = null;
        ((api.android.view.View) arg1).setEnabled(i0);
        return;
    }

    /** w(LI2/G$l;)V */
    public static void w(Object self, Object integrationState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "integrationState";
                    api.kotlin.jvm.internal.Intrinsics.g(integrationState, o0);
                    o0 = api.I2.HomeViewModel$l$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    o0 = api.I2.HomeViewModel$l$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.I2.HomeViewModel$l$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    integrationState = api.com.adguard.android.ui.fragment.HomeFragment$a.Disabled;
                    block = 18; continue;
                case 6:
                    o0 = api.I2.HomeViewModel$l$f.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    o0 = api.I2.HomeViewModel$l$g.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.I2.HomeViewModel$l$d.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    integrationState = api.com.adguard.android.ui.fragment.HomeFragment$a.EnabledWithCollectiveWorkOrOnlyAdGuardVpnWork;
                    block = 18; continue;
                case 12:
                    o0 = api.I2.HomeViewModel$l$e.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o0 = api.I2.HomeViewModel$l$h.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    integrationState = api.com.adguard.android.ui.fragment.HomeFragment$a.EnabledWithoutCollectiveWork;
                    block = 18; continue;
                case 16:
                    o0 = api.I2.HomeViewModel$l$i.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(integrationState, o0);
                    if (iA1 == 0) { block = 39; continue; }
                case 17:
                    integrationState = api.com.adguard.android.ui.fragment.HomeFragment$a.Hidden;
                case 18:
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$h$a.a;
                    iA1 = ((api.java.lang.Enum) integrationState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA1 == i0) { block = 32; continue; }
                case 19:
                    i2 = 2;
                    if (iA1 == i2) { block = 29; continue; }
                case 20:
                    i0 = 3;
                    if (iA1 == i0) { block = 26; continue; }
                case 21:
                    i0 = 4;
                    if (iA1 != i0) { block = 25; continue; }
                case 22:
                    iA1 = 0;
                    integrationState = null;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$h$f.e;
                    integrationState = api.e7.Tuples$t.a(integrationState, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.H(o0);
                    if (o0 != null) { block = 24; continue; }
                case 23:
                    block = 35; continue;
                case 24:
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o0).setCollectiveWorkWithAdGuardVpn(i1);
                    block = 35; continue;
                case 25:
                    integrationState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) integrationState).$init();
                    throw (Throwable) integrationState;
                case 26:
                    iA1 = api.e.e.Q;
                    integrationState = api.java.lang.Integer.valueOf(iA1);
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$h$e.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$e) o0).$init(o2);
                    integrationState = api.e7.Tuples$t.a(integrationState, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.H(o0);
                    if (o0 != null) { block = 28; continue; }
                case 27:
                    block = 35; continue;
                case 28:
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o0).setCollectiveWorkWithAdGuardVpn(i1);
                    block = 35; continue;
                case 29:
                    iA1 = api.e.e.R;
                    integrationState = api.java.lang.Integer.valueOf(iA1);
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment$h$d.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$d) o1).$init(o2);
                    integrationState = api.e7.Tuples$t.a(integrationState, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o1 = api.com.adguard.android.ui.fragment.HomeFragment.H(o1);
                    if (o1 != null) { block = 31; continue; }
                case 30:
                    block = 35; continue;
                case 31:
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o1).setCollectiveWorkWithAdGuardVpn(i0);
                    block = 35; continue;
                case 32:
                    iA1 = api.e.e.Q;
                    integrationState = api.java.lang.Integer.valueOf(iA1);
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment$h$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$c) o0).$init(self, o2);
                    integrationState = api.e7.Tuples$t.a(integrationState, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.H(o0);
                    if (o0 != null) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    ((api.com.adguard.android.ui.fragment.HomeFragment$i) o0).setCollectiveWorkWithAdGuardVpn(i1);
                case 35:
                    o0 = ((api.e7.Tuples$n) integrationState).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    integrationState = ((api.e7.Tuples$n) integrationState).b();
                    integrationState = bridge.Runtime.cast(integrationState, api.t7.Functions$a.class);
                    if (o0 == null) { block = 37; continue; }
                case 36:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).integrationView;
                    ((api.android.widget.ImageView) o1).setImageResource(i0);
                    block = 38; continue;
                case 37:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).integrationView;
                    i1 = 8;
                    ((api.android.widget.ImageView) o0).setVisibility(i1);
                case 38:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).integrationView;
                    o1 = api.P1.x.$allocate();
                    ((api.P1.x) o1).$init(integrationState);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    return;
                case 39:
                    integrationState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) integrationState).$init();
                    throw (Throwable) integrationState;
            }
        }
    }

    /** y(LI2/G$n;)V */
    public static void y(Object self, Object config) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "config";
                    api.kotlin.jvm.internal.Intrinsics.g(config, o0);
                    i0 = ((api.I2.HomeViewModel$n) config).b();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).ads;
                    i6 = ((api.I2.HomeViewModel$n) config).a();
                    i7 = api.e.f.b4;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment) o4).f0();
                    o8 = api.x3.BundleExtensions.i(o0, o4);
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment$h$g.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$g) o9).$init(o0);
                    o4 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) o4).r(o5, i6, i7, o8, o9);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).ads;
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 3:
                    i0 = ((api.I2.HomeViewModel$n) config).h();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).dns;
                    i6 = ((api.I2.HomeViewModel$n) config).g();
                    i7 = api.e.f.v4;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment) o4).f0();
                    o8 = api.x3.BundleExtensions.i(o0, o4);
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment$h$h.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$h) o9).$init(o0);
                    o4 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) o4).r(o5, i6, i7, o8, o9);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).dns;
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 6:
                    i0 = ((api.I2.HomeViewModel$n) config).e();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).annoyances;
                    i6 = ((api.I2.HomeViewModel$n) config).d();
                    i7 = api.e.f.h4;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment) o4).f0();
                    o8 = api.x3.BundleExtensions.i(o0, o4);
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment$h$i.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$i) o9).$init(self, config, o0);
                    o4 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) o4).r(o5, i6, i7, o8, o9);
                    block = 9; continue;
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).annoyances;
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 9:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).integrationView;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).u(o0);
                    o0 = ((api.I2.HomeViewModel$n) config).k();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i0 = ((api.L0.FullFunctionalityStrategy) o0).a();
                    if (i0 != i2) { block = 12; continue; }
                case 11:
                    i0 = i2;
                    block = 13; continue;
                case 12:
                    i0 = i3;
                case 13:
                    i4 = ((api.I2.HomeViewModel$n) config).n();
                    if (i4 == 0) { block = 19; continue; }
                case 14:
                    o6 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).stealth;
                    i4 = ((api.I2.HomeViewModel$n) config).m();
                    if (i4 == 0) { block = 17; continue; }
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    i7 = i2;
                    block = 18; continue;
                case 17:
                    i7 = i3;
                case 18:
                    i8 = api.e.f.x5;
                    o4 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o4).$init();
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment) o5).f0();
                    o9 = api.x3.BundleExtensions.i(o4, o5);
                    o10 = api.com.adguard.android.ui.fragment.HomeFragment$h$j.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$j) o10).$init(o4, i0, self);
                    o5 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) o5).r(o6, i7, i8, o9, o10);
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).stealth;
                    i4 = ((api.I2.HomeViewModel$n) config).o();
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).o(o0, i4);
                    block = 20; continue;
                case 19:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).stealth;
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 20:
                    i0 = ((api.I2.HomeViewModel$n) config).j();
                    if (i0 == 0) { block = 25; continue; }
                case 21:
                    o5 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).firewall;
                    i0 = ((api.I2.HomeViewModel$n) config).p();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    i0 = ((api.I2.HomeViewModel$n) config).i();
                    i6 = i0;
                    block = 24; continue;
                case 23:
                    i6 = i3;
                case 24:
                    i7 = api.e.f.L4;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment) o1).f0();
                    o8 = api.x3.BundleExtensions.i(o0, o1);
                    o9 = api.com.adguard.android.ui.fragment.HomeFragment$h$k.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$k) o9).$init(o0, config, self);
                    o4 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h) o4).r(o5, i6, i7, o8, o9);
                    block = 26; continue;
                case 25:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).firewall;
                    api.W4.VisibilityExtensions.b(o0, i3, i2, o1);
                case 26:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = ((api.I2.HomeViewModel$n) config).b();
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).ads;
                    ((api.java.util.List) o0).add(o1);
                case 28:
                    i1 = ((api.I2.HomeViewModel$n) config).n();
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).stealth;
                    ((api.java.util.List) o0).add(o1);
                case 30:
                    i1 = ((api.I2.HomeViewModel$n) config).e();
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).annoyances;
                    ((api.java.util.List) o0).add(o1);
                case 32:
                    i1 = ((api.I2.HomeViewModel$n) config).h();
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).dns;
                    ((api.java.util.List) o0).add(o1);
                case 34:
                    i1 = ((api.I2.HomeViewModel$n) config).j();
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    o1 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).firewall;
                    ((api.java.util.List) o0).add(o1);
                case 36:
                    iA1 = ((api.I2.HomeViewModel$n) config).b();
                    if (iA1 == 0) { block = 38; continue; }
                case 37:
                    config = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).integrationView;
                    ((api.java.util.List) o0).add(config);
                case 38:
                    iA1 = ((api.java.util.Collection) o0).isEmpty();
                    iA1 = iA1 ^ i2;
                    if (iA1 == 0) { block = 40; continue; }
                case 39:
                    o4 = api.h5.Animation.a;
                    config = new api.android.view.View[i3];
                    config = ((api.java.util.Collection) o0).toArray(config);
                    config = bridge.Runtime.cast(config, api.android.view.View[].class);
                    i0 = java.lang.reflect.Array.getLength(config);
                    config = api.java.util.Arrays.copyOf(config, i0);
                    o5 = config;
                    o5 = bridge.Runtime.cast(o5, api.android.view.View[].class);
                    i9 = 4;
                    i10 = 0;
                    o10 = null;
                    i6 = 1;
                    l7 = 0L;
                    api.h5.Animation.h(o4, o5, i6, l7, i9, o10);
                case 40:
                    return;
            }
        }
    }

    /** z(Ljava/lang/String;Landroid/view/View;)V */
    public static void z(Object self, Object privacyUrl, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o3 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o0 = api.com.adguard.android.ui.fragment.HomeFragment.I(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o7 = api.com.adguard.android.ui.fragment.HomeFragment$h$l.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.HomeFragment$h) self).g;
                    o1 = o7;
                    o4 = sourceView;
                    o5 = privacyUrl;
                    o6 = self;
                    ((api.com.adguard.android.ui.fragment.HomeFragment$h$l) o1).$init(o2, o3, o4, o5, o6);
                    ((api.x5.TaskAutomaticQueue) o0).c(o7);
                    return;
            }
        }
    }
}
