package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment) */
public final class UpdatesFragment {
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment$b; */
    public static Object I;
    /** LJ5/a; */
    public Object dnsFiltersStateBox;
    /** LJ5/a; */
    public Object extensionsStateBox;
    public boolean updateFiltersViewExpanded;
    public boolean updateDnsFiltersViewExpanded;
    public boolean updateExtensionsViewExpanded;
    /** Lz2/b; */
    public Object serialSnackHandler;
    /** Lb5/b; */
    public Object progressSnackWrapper;
    /** Lb5/a; */
    public Object snackWrapper;
    /** Le7/g; */
    public Object configurations;
    /** Le7/g; */
    public Object n;
    /** Le7/g; */
    public Object links;
    /** Le7/g; */
    public Object applicationUpdateManager;
    /** Landroid/widget/Button; */
    public Object updateAppButton;
    /** Landroid/widget/Button; */
    public Object checkUpdatesButton;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object updateApplicationView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object updateFiltersView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object updateSafebrowsingView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object updateDnsFiltersView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public Object updateExtensionsView;
    /** LJ5/a; */
    public Object applicationStateBox;
    /** LJ5/a; */
    public Object filtersStateBox;
    /** LJ5/a; */
    public Object safebrowsingStateBox;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$b) o0).$init(o1);
        api.com.adguard.android.ui.fragment.UpdatesFragment.I = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$a0.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$a0) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).configurations = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$d0) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$e0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$e0) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.UpdatesFragment$f0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$f0) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.UpdatesViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.UpdatesFragment$g0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$g0) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.UpdatesFragment$h0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$h0) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).n = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$b0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$b0) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).links = o0;
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c0.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$c0) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).applicationUpdateManager = o0;
        return;
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment.C0(arg1, arg2);
        return;
    }

    /** C(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment.x0(arg1, arg2);
        return;
    }

    /** C0(LL4/b;Landroid/view/View;)V */
    public static void C0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).g0(arg2);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).applicationStateBox;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).checkUpdatesButton;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).dnsFiltersStateBox;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILjava/util/List;ZI)Ljava/lang/String; */
    public static Object H(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).k0(arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a; */
    public static Object I(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).extensionsStateBox;
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a; */
    public static Object J(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).filtersStateBox;
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LD1/h; */
    public static Object K(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).getLinks();
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/b; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).progressSnackWrapper;
        return arg1;
    }

    /** M(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LJ5/a; */
    public static Object M(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).safebrowsingStateBox;
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lb5/a; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).snackWrapper;
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Landroid/widget/Button; */
    public static Object O(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateAppButton;
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateApplicationView;
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z */
    public static int Q(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateDnsFiltersViewExpanded;
        return iA0;
    }

    /** R(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z */
    public static int R(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateExtensionsViewExpanded;
        return iA0;
    }

    /** S(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Z */
    public static int S(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateFiltersViewExpanded;
        return iA0;
    }

    /** T(Lcom/adguard/android/ui/fragment/UpdatesFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI; */
    public static Object T(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateSafebrowsingView;
        return arg1;
    }

    /** U(Lcom/adguard/android/ui/fragment/UpdatesFragment;)LI2/d0; */
    public static Object U(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).getVm();
        return arg1;
    }

    /** V(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILandroid/view/View;)V */
    public static void V(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).o0(arg2, arg3);
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/UpdatesFragment;[IILandroid/os/Bundle;)V */
    public static void W(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void X(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).p0();
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/b;)V */
    public static void Y(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).progressSnackWrapper = arg2;
        return;
    }

    /** Z(Lcom/adguard/android/ui/fragment/UpdatesFragment;Lb5/a;)V */
    public static void Z(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).snackWrapper = arg2;
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;LC5/b;)V */
    public static void a0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).E0(arg2, arg3);
        return;
    }

    /** b0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V */
    public static void b0(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateDnsFiltersViewExpanded = arg2;
        return;
    }

    /** c0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V */
    public static void c0(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateExtensionsViewExpanded = arg2;
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Z)V */
    public static void d0(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).updateFiltersViewExpanded = arg2;
        return;
    }

    /** e0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V */
    public static void e0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).G0(arg2, arg3);
        return;
    }

    /** f0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;Li/a$b$a;)V */
    public static void f0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).H0(arg2, arg3);
        return;
    }

    /** l0(Lcom/adguard/android/ui/fragment/UpdatesFragment;ILjava/util/List;ZIILjava/lang/Object;)Ljava/lang/String; */
    public static Object l0(Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = i0;
                case 2:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg5 = i0;
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).k0(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** m0()LD1/h; */
    public static Object getLinks(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).links;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Links.class);
        return o0;
    }

    /** x0(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/View;)V */
    public static void x0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).getVm();
        o0 = api.z.EventName.CheckForUpdatesClick;
        o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).j0();
        ((api.M5.TelemetryViewModel) arg2).a(o0, o1);
        arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).getVm();
        ((api.I2.UpdatesViewModel) arg1).K();
        return;
    }

    /** A0(Landroid/view/View;)V */
    public static void A0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.P3;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).updateFiltersView = o0;
                    o1 = api.J5.StateBoxBuilder.$allocate();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "updateFiltersView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.J5.StateBoxBuilder) o1).$init(o0);
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Latest;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$C.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$C) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o1).a(o0, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.InProgress;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$D.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$D) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Updated;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$E.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$E) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Error;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$F.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$F) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.NotAvailable;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$G.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$G) o2).$init(view, self);
                    view = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    view = ((api.J5.StateBoxBuilder) view).b();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).filtersStateBox = view;
                    return;
            }
        }
    }

    /** B0(Landroid/view/View;)V */
    public static void B0(Object self, Object option) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.w;
        o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$H.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$H) o1).$init(self);
        o0 = api.L4.PopupPackager$f.a(option, i0, o1);
        o1 = api.P1.I0.$allocate();
        ((api.P1.I0) o1).$init(o0);
        ((api.android.view.View) option).setOnClickListener(o1);
        return;
    }

    /** D0(Landroid/view/View;)V */
    public static void D0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.s8;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).updateSafebrowsingView = o0;
                    o1 = api.J5.StateBoxBuilder.$allocate();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "updateSafebrowsingView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.J5.StateBoxBuilder) o1).$init(o0);
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Latest;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$I.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$I) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o1).a(o0, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.InProgress;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$J.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$J) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Updated;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$K.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$K) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Error;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$L.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$L) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.NotAvailable;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$M.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$M) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$c.Hidden;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$N.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$N) o2).$init(view, self);
                    view = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    view = ((api.J5.StateBoxBuilder) view).b();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).safebrowsingStateBox = view;
                    return;
            }
        }
    }

    /** E0(Landroid/view/View;LC5/b;)V */
    public static void E0(Object self, Object view, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i4 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = configuration;
                    o2 = ((api.android.view.View) view).getContext();
                    i3 = api.e.l.AE;
                    o5 = ((api.android.content.Context) o2).getText(i3);
                    o2 = ((api.android.view.View) view).getContext();
                    i3 = api.e.l.zE;
                    o6 = ((api.android.content.Context) o2).getText(i3);
                    o8 = api.com.adguard.android.ui.fragment.UpdatesFragment$P.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$P) o8).$init(o0);
                    o7 = api.com.adguard.android.ui.fragment.UpdatesFragment$Q.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$Q) o7).$init(o0);
                    o2 = api.z2.SerialSnackBundle.$allocate();
                    o9 = api.com.adguard.android.ui.fragment.UpdatesFragment$R.e;
                    o10 = api.com.adguard.android.ui.fragment.UpdatesFragment$S.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$S) o10).$init(o0);
                    o12 = api.com.adguard.android.ui.fragment.UpdatesFragment$T.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$T) o12).$init(o1);
                    i13 = 64;
                    i14 = 0;
                    o14 = null;
                    i11 = 0;
                    o11 = null;
                    o4 = o2;
                    ((api.z2.SerialSnackBundle) o4).$init(o5, o6, o7, o8, o9, o10, o11, o12, i13, o14);
                    o3 = ((api.android.view.View) view).getContext();
                    i4 = api.e.l.CE;
                    o6 = ((api.android.content.Context) o3).getText(i4);
                    o3 = ((api.android.view.View) view).getContext();
                    i4 = api.e.l.BE;
                    o7 = ((api.android.content.Context) o3).getText(i4);
                    o3 = api.z2.SerialSnackBundle.$allocate();
                    o8 = api.com.adguard.android.ui.fragment.UpdatesFragment$U.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$U) o8).$init(o0);
                    o9 = api.com.adguard.android.ui.fragment.UpdatesFragment$V.e;
                    o10 = api.com.adguard.android.ui.fragment.UpdatesFragment$W.e;
                    o11 = api.com.adguard.android.ui.fragment.UpdatesFragment$X.e;
                    o13 = api.com.adguard.android.ui.fragment.UpdatesFragment$O.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$O) o13).$init(o1);
                    i14 = 64;
                    i15 = 0;
                    o15 = null;
                    i12 = 0;
                    o12 = null;
                    o5 = o3;
                    ((api.z2.SerialSnackBundle) o5).$init(o6, o7, o8, o9, o10, o11, o12, o13, i14, o15);
                    o1 = new api.z2.SerialSnackBundle[] {(api.z2.SerialSnackBundle) o2, (api.z2.SerialSnackBundle) o3};
                    o1 = api.f7.q.p(o1);
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) o0).serialSnackHandler;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = api.z2.SerialSnackHandler.$allocate();
                    o3 = view;
                    ((api.z2.SerialSnackHandler) o2).$init(o3, o1);
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) o0).serialSnackHandler = o2;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) o0).serialSnackHandler;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.z2.SerialSnackHandler) o1).d();
                case 4:
                    return;
            }
        }
    }

    /** F0(Landroid/view/View;)V */
    public static void F0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = api.e.f.M9;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o1 = "findViewById(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).updateAppButton = o0;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        o0 = ((api.I2.UpdatesViewModel) o0).getApkDownloadingLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$Y.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$Y) o2).$init(self, view);
        view = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) view).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, view);
        return;
    }

    /** G0(Li/c;Landroid/view/View;)V */
    public static void G0(Object self, Object updateResponse, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.i.AppBackendUpdateInfo) updateResponse).a();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    updateResponse = ((api.i.AppBackendUpdateInfo) updateResponse).d();
                    if (updateResponse != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o4 = api.com.adguard.android.ui.fragment.UpdatesFragment$Z.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$Z) o4).$init(updateResponse, o0, o1);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Release notes";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** H0(Landroid/view/View;Li/a$b$a;)V */
    public static void H0(Object self, Object view, Object cause) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$e.a;
                    iA2 = ((api.java.lang.Enum) cause).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 != i0) { block = 3; continue; }
                case 1:
                    iA2 = api.e.l.ZD;
                case 2:
                    i1 = iA2;
                    block = 4; continue;
                case 3:
                    iA2 = api.e.l.aE;
                    block = 2; continue;
                case 4:
                    iA2 = 0;
                    cause = null;
                    o2 = new api.java.lang.Object[iA2];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    cause = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).snackWrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 6:
                    o0 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o0).$init(view);
                    view = ((api.a5.AbstractSnackBuilder) o0).v(cause);
                    view = bridge.Runtime.cast(view, api.a5.Snack$h.class);
                    view = ((api.a5.AbstractSnackBuilder) view).j();
                    view = bridge.Runtime.cast(view, api.b5.DefaultSnackbarWrapper.class);
                    if (view == null) { block = 8; continue; }
                case 7:
                    ((api.b5.SnackbarWrapper) view).d();
                case 8:
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).snackWrapper = view;
                    return;
            }
        }
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).j0();
        return o0;
    }

    /** g0(Landroid/view/ViewGroup;)V */
    public static void g0(Object self, Object rootView) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.transition.AutoTransition.$allocate();
        ((api.androidx.transition.AutoTransition) o0).$init();
        i1 = api.e.f.M9;
        i2 = 1;
        o0 = ((api.androidx.transition.TransitionSet) o0).excludeTarget(i1, i2);
        i1 = api.e.f.a2;
        o0 = ((api.androidx.transition.Transition) o0).excludeTarget(i1, i2);
        o1 = "excludeTarget(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.transition.TransitionManager.beginDelayedTransition(rootView, o0);
        return;
    }

    /** h0()Li/d; */
    public static Object getApplicationUpdateManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).applicationUpdateManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.i.ApplicationUpdateManager.class);
        return o0;
    }

    /** i0()LD1/a; */
    public static Object getConfigurations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).configurations;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.D1.Configurations.class);
        return o0;
    }

    /** j0()Lz/e; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.UpdatesScreen;
        return o0;
    }

    /** k0(ILjava/util/List;ZI)Ljava/lang/String; */
    public static Object k0(Object self, int plural, Object updatedEntities, int expandedMessage, int zeroSizeStringRes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA1 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = "";
                    return oA1;
                case 2:
                    if (zeroSizeStringRes == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.List) updatedEntities).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.android.content.Context) o0).getString(zeroSizeStringRes);
                    updatedEntities = "getString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA1, updatedEntities);
                    return oA1;
                case 5:
                    if (expandedMessage != 0) { block = 7; continue; }
                case 6:
                    iA2 = ((api.java.util.List) updatedEntities).size();
                    updatedEntities = api.java.lang.Integer.valueOf(iA2);
                    updatedEntities = new api.java.lang.Object[] {(api.java.lang.Object) updatedEntities};
                    oA1 = ((api.android.content.Context) o0).getString(plural, updatedEntities);
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    block = 8; continue;
                case 7:
                    i8 = 60;
                    i9 = 0;
                    o9 = null;
                    o2 = "\n";
                    o3 = "\n";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = updatedEntities;
                    updatedEntities = api.f7.q.u0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    updatedEntities = new api.java.lang.Object[] {(api.java.lang.Object) updatedEntities};
                    oA1 = ((api.android.content.Context) o0).getString(plural, updatedEntities);
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                case 8:
                    return oA1;
            }
        }
    }

    /** n0()LI2/d0; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).n;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.UpdatesViewModel.class);
        return o0;
    }

    /** o0(ILandroid/view/View;)V */
    public static void o0(Object self, int initialPercent, Object view) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a5.Snack$i.$allocate();
                    ((api.a5.Snack$i) o0).$init(view);
                    iA2 = api.e.l.YD;
                    view = ((api.a5.AbstractSnackBuilder) o0).r(iA2);
                    view = bridge.Runtime.cast(view, api.a5.Snack$i.class);
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$f) o0).$init(self);
                    i1 = 1;
                    view = ((api.a5.ProgressSnackBuilder) view).B(i1, o0);
                    view = bridge.Runtime.cast(view, api.a5.Snack$i.class);
                    view = ((api.a5.AbstractSnackBuilder) view).j();
                    view = bridge.Runtime.cast(view, api.b5.ProgressSnackbarWrapper.class);
                    if (view == null) { block = 2; continue; }
                case 1:
                    ((api.b5.ProgressSnackbarWrapper) view).e(initialPercent);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    view = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).progressSnackWrapper = view;
                    return;
            }
        }
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.p2;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).snackWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).snackWrapper = o0;
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).progressSnackWrapper;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.b5.SnackbarWrapper) o1).a();
                case 4:
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).progressSnackWrapper = o0;
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).serialSnackHandler;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.z2.SerialSnackHandler) o1).b();
                case 6:
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).serialSnackHandler = o0;
                    return;
            }
        }
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onResume();
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        i1 = 0;
        o1 = null;
        ((api.I2.UpdatesViewModel) o0).setIsFixAutoUpdatesSnackShown(i1);
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        ((api.I2.UpdatesViewModel) o0).H();
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getApplicationUpdateManager();
        ((api.i.ApplicationUpdateManager) o0).Ab();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.i7;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        api.kotlin.jvm.internal.Intrinsics.d(savedInstanceState);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).B0(savedInstanceState);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).w0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).F0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).v0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).q0();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).A0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).t0();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).D0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).u0();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).y0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).r0();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).z0(view);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).s0();
        savedInstanceState = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        savedInstanceState = ((api.I2.UpdatesViewModel) savedInstanceState).getSnackLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$l) o2).$init(self, view);
        view = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) view).$init(o2);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        view = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        view = ((api.I2.UpdatesViewModel) view).getButtonsStateLiveData();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
        o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$m) o0).$init(self);
        o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) o1).$init(o0);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
        view = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        ((api.I2.UpdatesViewModel) view).K();
        view = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        ((api.I2.UpdatesViewModel) view).H();
        view = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        iA2 = 0;
        savedInstanceState = null;
        i0 = 1;
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, view, savedInstanceState, i0, savedInstanceState);
        return;
    }

    /** p0()V */
    public static void p0(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = api.e.f.D0;
        i1 = 0;
        o1 = null;
        i2 = 2;
        api.Z4.NavigationFragment.p(self, i0, o1, i2, o1);
        return;
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        o0 = ((api.I2.UpdatesViewModel) o0).getAppUpdateLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$g) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** r0()V */
    public static void r0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        o0 = ((api.I2.UpdatesViewModel) o0).getDnsFiltersLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$h) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        o0 = ((api.I2.UpdatesViewModel) o0).getExtensionsLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$i) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** t0()V */
    public static void t0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        o0 = ((api.I2.UpdatesViewModel) o0).getFiltersLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$j) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** u0()V */
    public static void u0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getVm();
        o0 = ((api.I2.UpdatesViewModel) o0).getSafebrowsingLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$k) o2).$init(self);
        o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$n) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** v0(Landroid/view/View;)V */
    public static void v0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.f1;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).updateApplicationView = o0;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "updateApplicationView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    i2 = api.e.l.jE;
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).getConfigurations();
                    o1 = ((api.D1.Configurations) o1).c();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o1, i2, o3, o4, i5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o0).setMiddleTitle(o1);
                    o0 = api.J5.StateBoxBuilder.$allocate();
                    o1 = api.java.lang.Object.$allocate();
                    ((api.java.lang.Object) o1).$init();
                    ((api.J5.StateBoxBuilder) o0).$init(o1);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Latest;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$o.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$o) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Checking;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$p) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.UpdateAvailable;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Error;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$r) o2).$init(view, self);
                    view = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    view = ((api.J5.StateBoxBuilder) view).b();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).applicationStateBox = view;
                    return;
            }
        }
    }

    /** w0(Landroid/view/View;)V */
    public static void w0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.f.a2;
        view = ((api.android.view.View) view).findViewById(i0);
        o0 = view;
        o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
        o1 = api.P1.J0.$allocate();
        ((api.P1.J0) o1).$init(self);
        ((api.android.view.View) o0).setOnClickListener(o1);
        o1 = "apply(...)";
        api.kotlin.jvm.internal.Intrinsics.f(view, o1);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).checkUpdatesButton = o0;
        return;
    }

    /** y0(Landroid/view/View;)V */
    public static void y0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.d3;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).updateDnsFiltersView = o0;
                    o1 = api.J5.StateBoxBuilder.$allocate();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "updateDnsFiltersView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.J5.StateBoxBuilder) o1).$init(o0);
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Latest;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$s) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o1).a(o0, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.InProgress;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$t) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Updated;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$u) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Error;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.NotAvailable;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$w) o2).$init(view, self);
                    view = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    view = ((api.J5.StateBoxBuilder) view).b();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).dnsFiltersStateBox = view;
                    return;
            }
        }
    }

    /** z0(Landroid/view/View;)V */
    public static void z0(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.D3;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).updateExtensionsView = o0;
                    o1 = api.J5.StateBoxBuilder.$allocate();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "updateExtensionsView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.J5.StateBoxBuilder) o1).$init(o0);
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Latest;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$x) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o1).a(o0, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.InProgress;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$y) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Updated;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$z.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$z) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Error;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$A.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$A) o2).$init(view, self);
                    o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.NotAvailable;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment$B.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$B) o2).$init(view, self);
                    view = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
                    view = ((api.J5.StateBoxBuilder) view).b();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment) self).extensionsStateBox = view;
                    return;
            }
        }
    }
}
