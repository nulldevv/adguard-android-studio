package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment) */
public final class AppsManagementFragment {
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$c; */
    public static Object v;
    /** LC3/n; */
    public static Object w;
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object threading;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** LA2/b; */
    public Object transitiveWarningHandler;
    /** Landroidx/navigation/NavController$OnDestinationChangedListener; */
    public Object onDestinationChangedListener;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$c) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.v = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.w = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$w.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$w) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$x) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$y) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.I2.AppsManagementViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$z) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$A) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$u) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$v) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).threading = o0;
        o0 = api.W1.C.$allocate();
        ((api.W1.C) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).onDestinationChangedListener = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** A0(Landroid/view/View;LC5/b;)V */
    public static void A0(Object self, Object view, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o0).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o6 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$q) o6).$init(self);
                    o1 = api.A2.TransitiveWarningBundle.$allocate();
                    o2 = ((api.android.view.View) view).getContext();
                    i3 = api.e.l.kj;
                    o3 = ((api.android.content.Context) o2).getText(i3);
                    o2 = ((api.android.view.View) view).getContext();
                    i4 = api.e.l.GB;
                    o4 = ((api.android.content.Context) o2).getText(i4);
                    o5 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) o5).$init(self, o6);
                    o7 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$s.$allocate();
                    o2 = configuration;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$s) o7).$init(o2);
                    i13 = 992;
                    i14 = 0;
                    o14 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    o2 = o1;
                    ((api.A2.TransitiveWarningBundle) o2).$init(o3, o4, o5, o6, o7, o8, o9, i10, i11, i12, i13, o14);
                    o1 = api.f7.q.e(o1);
                    o2 = api.A2.TransitiveWarningHandler.$allocate();
                    o3 = view;
                    ((api.A2.TransitiveWarningHandler) o2).$init(o3, o1);
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o0).transitiveWarningHandler = o2;
                    return;
            }
        }
    }

    /** B(LL4/b;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.y0(arg1, arg2);
        return;
    }

    /** B0(Landroid/view/View;)V */
    public static void B0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Reset to default filtering";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** C(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void C(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.r0(arg1, arg2, arg3, arg4);
        return;
    }

    /** D(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LC5/a;IZZZZ)V */
    public static void D(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, int arg7, int arg8) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).e0(arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** E(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I */
    public static int E(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).f0(arg2);
        return iA0;
    }

    /** F(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I */
    public static int F(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).g0(arg2);
        return iA0;
    }

    /** G(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I */
    public static int G(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).h0(arg2);
        return iA0;
    }

    /** H(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I */
    public static int H(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).i0(arg2);
        return iA0;
    }

    /** I(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Z)I */
    public static int I(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).j0(arg2);
        return iA0;
    }

    /** J(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b; */
    public static Object J(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).k0(arg2);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f; */
    public static Object K(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).l0(arg2);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)Lx5/n; */
    public static Object L(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).getIconCache();
        return arg1;
    }

    /** M()LC3/n; */
    public static Object M() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.w;
        return o0;
    }

    /** N(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LN4/Q; */
    public static Object N(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** O(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object O(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).recyclerView;
        return arg1;
    }

    /** P(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).searchView;
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)Lm3/N; */
    public static Object Q(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).getThreading();
        return arg1;
    }

    /** R(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LA2/b; */
    public static Object R(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).transitiveWarningHandler;
        return arg1;
    }

    /** S(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)LI2/k; */
    public static Object S(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).getVm();
        return arg1;
    }

    /** T(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;I)V */
    public static void T(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).q0(arg2);
        return;
    }

    /** U(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V */
    public static void U(Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).s0();
        return;
    }

    /** V(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LN4/Q;)V */
    public static void V(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** W(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;)V */
    public static void W(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).t0(arg2);
        return;
    }

    /** X(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;)V */
    public static void X(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).u0(arg2);
        return;
    }

    /** Y(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ZLandroid/view/View;)V */
    public static void Y(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).v0(arg2, arg3);
        return;
    }

    /** Z(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).w0(arg2);
        return;
    }

    /** a0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;LC5/b;)V */
    public static void a0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).x0(arg2, arg3);
        return;
    }

    /** b0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object b0(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).z0(arg2, arg3);
        return arg1;
    }

    /** c0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;LC5/b;)V */
    public static void c0(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).A0(arg2, arg3);
        return;
    }

    /** d0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroid/view/View;)V */
    public static void d0(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) arg1).B0(arg2);
        return;
    }

    /** n0()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** o0()Lm3/N; */
    public static Object getThreading(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).threading;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Threading.class);
        return o0;
    }

    /** r0(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V */
    public static void r0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg2 = "destination";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA1 = api.e.f.Q4;
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                    iA3 = api.e.f.k5;
                    arg4 = api.java.lang.Integer.valueOf(iA3);
                    i0 = api.e.f.q5;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.f5;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    arg2 = new api.java.lang.Integer[] {(api.java.lang.Integer) arg2, (api.java.lang.Integer) arg4, (api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    arg2 = api.f7.q.p(arg2);
                    iA2 = ((api.androidx.navigation.NavDestination) arg3).getId();
                    arg3 = api.java.lang.Integer.valueOf(iA2);
                    iA1 = ((api.java.util.List) arg2).contains(arg3);
                    if (iA1 == 0) { block = 5; continue; }
                case 1:
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    arg1 = ((api.androidx.navigation.NavController) arg1).getCurrentBackStackEntry();
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.androidx.navigation.NavBackStackEntry) arg1).getSavedStateHandle();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = "recent_list_state";
                    arg1 = ((api.androidx.lifecycle.SavedStateHandle) arg1).remove(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.os.Parcelable.class);
                case 5:
                    return;
            }
        }
    }

    /** y0(LL4/b;Landroid/view/View;)V */
    public static void y0(Object arg1, Object arg2) throws Throwable {
        arg2 = "$popup";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.L4.PopupInterface$b) arg1).show();
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).m0();
        return o0;
    }

    /** e0(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LC5/a;IZZZZ)V */
    public static void e0(Object self, Object view, Object checkedHolder, int uid, int adBlockingEnabled, int httpsFilteringEnabled, int proxyEnabled, int firewallEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null, oA4 = null, oA6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o7 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h.$allocate();
        o0 = o7;
        o1 = view;
        o2 = self;
        i3 = adBlockingEnabled;
        i4 = httpsFilteringEnabled;
        i5 = proxyEnabled;
        i6 = firewallEnabled;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h) o0).$init(o1, o2, i3, i4, i5, i6);
        oA4 = ((api.C5.Holder) checkedHolder).a();
        oA4 = bridge.Runtime.cast(oA4, api.java.lang.Boolean.class);
        httpsFilteringEnabled = ((api.java.lang.Boolean) oA4).booleanValue();
        oA6 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$g.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$g) oA6).$init(checkedHolder, o7, self, uid);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) view).s(httpsFilteringEnabled, oA6);
        ((api.kotlin.jvm.functions.Function1) o7).invoke(oA4);
        return;
    }

    /** f0(Z)I */
    public static int f0(Object self, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.f;
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.g;
                case 3:
                    return enabled;
            }
        }
    }

    /** g0(Z)I */
    public static int g0(Object self, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.k;
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.l;
                case 3:
                    return enabled;
            }
        }
    }

    /** h0(Z)I */
    public static int h0(Object self, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.s1;
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.t1;
                case 3:
                    return enabled;
            }
        }
    }

    /** i0(Z)I */
    public static int i0(Object self, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.H1;
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.I1;
                case 3:
                    return enabled;
            }
        }
    }

    /** j0(Z)I */
    public static int j0(Object self, int enabled) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (enabled == 0) { block = 2; continue; }
                case 1:
                    enabled = api.e.e.l2;
                    block = 3; continue;
                case 2:
                    enabled = api.e.e.m2;
                case 3:
                    return enabled;
            }
        }
    }

    /** k0(LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b; */
    public static Object k0(Object self, Object groupToShow) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o5 = api.g.AppExtensions.a(o0, o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o1 = "";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i2 = api.e.j.c;
                    o3 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    i3 = ((api.java.util.List) o3).size();
                    o4 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    i4 = ((api.java.util.List) o4).size();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                    i6 = 0;
                    o6 = null;
                    o0 = api.y3.StringExtensions.c(o0, i2, i3, i6, o4);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    o6 = o1;
                case 5:
                    o0 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i4 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = ((api.h.AppsProvider$d) o4).b();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 6; continue;
                case 8:
                    o0 = api.f7.q.Q0(o2);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o8 = o1;
                    block = 11; continue;
                case 10:
                    o8 = o0;
                case 11:
                    i4 = ((api.I2.AppsManagementViewModel$c) groupToShow).i();
                    o0 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    o7 = api.java.util.ArrayList.$allocate();
                    i1 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o7).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h.AppsProvider$d.class);
                    o1 = ((api.h.AppsProvider$d) o1).b();
                    ((api.java.util.Collection) o7).add(o1);
                    block = 12; continue;
                case 14:
                    o9 = api.C5.Holder.$allocate();
                    i0 = ((api.I2.AppsManagementViewModel$c) groupToShow).c();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.C5.Holder) o9).$init(o0);
                    o10 = ((api.I2.AppsManagementViewModel$c) groupToShow).f();
                    i11 = ((api.I2.AppsManagementViewModel$c) groupToShow).h();
                    i12 = ((api.I2.AppsManagementViewModel$c) groupToShow).a();
                    i13 = ((api.I2.AppsManagementViewModel$c) groupToShow).e();
                    i14 = ((api.I2.AppsManagementViewModel$c) groupToShow).g();
                    i15 = ((api.I2.AppsManagementViewModel$c) groupToShow).d();
                    i0 = ((api.I2.AppsManagementViewModel$c) groupToShow).h();
                    if (i0 != 0) { block = 17; continue; }
                case 15:
                    i0 = api.e.l.jj;
                    o0 = api.java.lang.Integer.valueOf(i0);
                case 16:
                    o16 = o0;
                    block = 18; continue;
                case 17:
                    i0 = 0;
                    o0 = null;
                    block = 16; continue;
                case 18:
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b.$allocate();
                    o2 = o0;
                    o3 = self;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b) o2).$init(o3, i4, o5, o6, o7, o8, o9, o10, i11, i12, i13, i14, i15, o16);
                    return o0;
            }
        }
    }

    /** l0(LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f; */
    public static Object l0(Object self, Object groupToShow) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    o1 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    o5 = api.g.AppExtensions.a(o0, o1);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getContext();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = api.e.j.c;
                    o2 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    i2 = ((api.java.util.List) o2).size();
                    o3 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    i3 = ((api.java.util.List) o3).size();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    i4 = 0;
                    o4 = null;
                    o0 = api.y3.StringExtensions.c(o0, i1, i2, i4, o3);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o6 = o0;
                    block = 5; continue;
                case 4:
                    o0 = "";
                    block = 3; continue;
                case 5:
                    o0 = api.C5.OptionalHolder.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    ((api.C5.OptionalHolder) o0).$init(o2, i1, o2);
                    o1 = ((api.I2.AppsManagementViewModel$c) groupToShow).b();
                    o13 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o13).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o3 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d.$allocate();
                    o9 = ((api.h.AppsProvider$d) o2).a();
                    o10 = ((api.h.AppsProvider$d) o2).b();
                    i11 = ((api.h.AppsProvider$d) o2).c();
                    o7 = o3;
                    o8 = self;
                    o12 = o0;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d) o7).$init(o8, o9, o10, i11, o12);
                    ((api.java.util.Collection) o13).add(o3);
                    block = 6; continue;
                case 8:
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f.$allocate();
                    i4 = ((api.I2.AppsManagementViewModel$c) groupToShow).i();
                    o8 = api.C5.Holder.$allocate();
                    groupToShow = api.java.lang.Boolean.FALSE;
                    ((api.C5.Holder) o8).$init(groupToShow);
                    o2 = o1;
                    o3 = self;
                    o7 = o13;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f) o2).$init(o3, i4, o5, o6, o7, o8);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    return o1;
            }
        }
    }

    /** m0()Lz/e; */
    public static Object m0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.AppManagementScreen;
        return o0;
    }

    /** onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View; */
    public static Object onCreateView(Object self, Object inflater, Object container, Object savedInstanceState) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        savedInstanceState = "inflater";
        api.kotlin.jvm.internal.Intrinsics.g(inflater, savedInstanceState);
        iA3 = api.e.g.s1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).recyclerAssistant = o0;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).transitiveWarningHandler;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.TransitiveWarningHandler) o1).b();
                case 2:
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).transitiveWarningHandler = o0;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).onDestinationChangedListener;
                    ((api.androidx.navigation.NavController) o1).removeOnDestinationChangedListener(o2);
                case 4:
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    o1 = ((api.androidx.navigation.NavController) o1).getPreviousBackStackEntry();
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.navigation.NavBackStackEntry) o1).getSavedStateHandle();
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o1).set(o2, o0);
                case 8:
                    return;
            }
        }
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onPause();
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i2 = api.e.f.m2;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).o();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o2 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                case 8:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o3 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o9).softInputModeAssistant;
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) o3).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o0).A(o1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o9).onDestinationChangedListener;
                    ((api.androidx.navigation.NavController) o0).addOnDestinationChangedListener(o1);
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    i10 = 0;
                    o10 = null;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "recent_list_state";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                    o7 = o0;
                    block = 7; continue;
                case 6:
                    o7 = o10;
                case 7:
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o9).searchView = o0;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o9).recyclerView = o0;
                    i0 = api.e.f.u7;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i0 = api.e.f.i7;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) o4).setEnabled(i0);
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o14 = o0;
                    o14 = bridge.Runtime.cast(o14, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o12 = o0;
                    o12 = bridge.Runtime.cast(o12, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i0 = api.e.f.V5;
                    o0 = ((api.android.view.View) o3).findViewById(i0);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.ImageView.class);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).getVm();
                    o11 = ((api.I2.AppsManagementViewModel) o0).getConfigurationLiveData();
                    o13 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o0);
                    o15 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i.$allocate();
                    o0 = o15;
                    o2 = self;
                    o3 = view;
                    o6 = o12;
                    o8 = o14;
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8);
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$j.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$j) o0).$init(o15);
                    ((api.g5.RealTimeLiveData) o11).observe(o13, o0);
                    o11 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o13 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) o9).searchView;
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.z9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.V5;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.z8;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.f.m9;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i5 = api.e.f.X6;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4, (api.java.lang.Integer) o5};
                    o1 = api.f7.q.p(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o15 = api.f7.L.e(o1);
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.l2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    o1 = api.f7.q.p(o1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o16 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o11).a(o12, o13, o14, o15, o16);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).getVm();
                    ((api.I2.AppsManagementViewModel) o0).w();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).getVm();
                    i1 = 1;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(o9, o0, o10, i1, o10);
                    return;
            }
        }
    }

    /** p0()LI2/k; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.AppsManagementViewModel.class);
        return o0;
    }

    /** q0(I)V */
    public static void q0(Object self, int uid) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        i0 = api.e.f.h;
        o1 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o1).$init();
        o2 = "uid";
        ((api.android.os.BaseBundle) o1).putInt(o2, uid);
        oA1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).m0();
        api.x3.BundleExtensions.i(o1, oA1);
        oA1 = api.e7.Unit.a;
        ((api.Z4.NavigationFragment) self).o(i0, o1);
        return;
    }

    /** s0()V */
    public static void s0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).recyclerView;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getLayoutManager();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).onSaveInstanceState();
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    o2 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).set(o2, o1);
                case 8:
                    return;
            }
        }
    }

    /** t0(Landroid/view/View;)V */
    public static void t0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Disable ad blocking for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** u0(Landroid/view/View;)V */
    public static void u0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Disable traffic filtering for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.DefaultDialogPackager$c.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o1 = "is_collapsing_view_collapsed";
                    ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment) self).searchView;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    block = 8; continue;
                case 7:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                case 8:
                    return i0;
            }
        }
    }

    /** v0(ZLandroid/view/View;)V */
    public static void v0(Object self, int fullFunctionalityAvailable, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m) o4).$init(self, fullFunctionalityAvailable);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Enable ad blocking for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** w0(Landroid/view/View;)V */
    public static void w0(Object self, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n) o4).$init(self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Enable traffic filtering for all apps";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SceneDialogPackager$i.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** x0(Landroid/view/View;LC5/b;)V */
    public static void x0(Object self, Object option, Object holder) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.h.v;
        o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o) o1).$init(self, option, holder);
        holder = api.L4.PopupPackager$f.a(option, i0, o1);
        o0 = api.W1.B.$allocate();
        ((api.W1.B) o0).$init(holder);
        ((api.android.view.View) option).setOnClickListener(o0);
        return;
    }

    /** z0(LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q; */
    public static Object z0(Object self, Object holder, Object recyclerView) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p) o0).$init(self, holder);
        iA1 = 2;
        i1 = 0;
        o1 = null;
        holder = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA1, o1);
        return holder;
    }
}
