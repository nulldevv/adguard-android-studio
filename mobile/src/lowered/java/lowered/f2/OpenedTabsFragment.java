package lowered.f2;

/** OpenedTabsFragment.kt (f2.w) */
public final class OpenedTabsFragment {
    /** Lf2/w$a; */
    public static Object p;
    /** Le7/g; */
    public Object m;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lb5/c; */
    public Object tabClosedSnack;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.f2.OpenedTabsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.OpenedTabsFragment$a) o0).$init(o1);
        api.f2.OpenedTabsFragment.p = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.f2.FragmentExtensions$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.f2.FragmentExtensions$h) o0).$init(o1);
        o2 = api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o3 = api.f2.FragmentViewModelLazy$i.$allocate();
        ((api.f2.FragmentViewModelLazy$i) o3).$init(self);
        o4 = api.f2.FragmentViewModelLazy$j.$allocate();
        ((api.f2.FragmentViewModelLazy$j) o4).$init(o1, self);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o2, o3, o4, o0);
        ((api.f2.OpenedTabsFragment) self).m = o0;
        return;
    }

    /** B(Lf2/w;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        api.f2.OpenedTabsFragment.K(arg1, arg2);
        return;
    }

    /** C(Lf2/w;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2) throws Throwable {
        api.f2.OpenedTabsFragment.J(arg1, arg2);
        return;
    }

    /** D(Lf2/w;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.f2.OpenedTabsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** E(Lf2/w;)Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.f2.OpenedTabsFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lf2/w;LN4/Q;)V */
    public static void F(Object arg1, Object arg2) throws Throwable {
        ((api.f2.OpenedTabsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** G(Lf2/w;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object G(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.f2.OpenedTabsFragment) arg1).L(arg2, arg3);
        return arg1;
    }

    /** I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.f2.OpenedTabsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel.class);
        return o0;
    }

    /** J(Lf2/w;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg1 = ((api.f2.OpenedTabsFragment) arg1).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
        return;
    }

    /** K(Lf2/w;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        api.kotlin.jvm.internal.Intrinsics.d(arg2);
        ((api.f2.OpenedTabsFragment) arg1).M(arg2);
        return;
    }

    /** L(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object L(Object self, Object recyclerView, Object tabsConfigurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.f2.OpenedTabsFragment$e.$allocate();
        ((api.f2.OpenedTabsFragment$e) o0).$init(tabsConfigurationHolder, self);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** H()V */
    public static void H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.OpenedTabsFragment) self).tabClosedSnack;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.b5.SnackbarWrapper) o0).b();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.snackbar.BaseTransientBottomBar) o0).getView();
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = 8;
                    ((api.android.view.View) o0).setVisibility(i2);
                case 7:
                    o0 = ((api.f2.OpenedTabsFragment) self).tabClosedSnack;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.b5.SnackbarWrapper) o0).a();
                case 9:
                    ((api.f2.OpenedTabsFragment) self).tabClosedSnack = o1;
                    return;
            }
        }
    }

    /** M(Landroid/view/View;)V */
    public static void M(Object self, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.y4.DialogThemeStrategy.FollowParent;
                    o2 = api.f2.OpenedTabsFragment$f.$allocate();
                    ((api.f2.OpenedTabsFragment$f) o2).$init(self);
                    o3 = "Close all tabs dialog";
                    api.C4.DefaultDialogPackager$c.a(o0, o3, o1, sourceView, o2);
                    return;
            }
        }
    }

    /** N(Ljava/lang/String;)V */
    public static void N(Object self, Object sessionId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sessionId";
                    api.kotlin.jvm.internal.Intrinsics.g(sessionId, o0);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getView();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = api.e.f.h2;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
                    o2 = ((api.f2.OpenedTabsFragment) self).tabClosedSnack;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.b5.SnackbarWrapper) o2).a();
                case 4:
                    o2 = api.a5.Snack$h.$allocate();
                    ((api.a5.Snack$h) o2).$init(o0);
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o0 = ((api.a5.AbstractSnackBuilder) o2).f(o1);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = api.e.l.mA;
                    o0 = ((api.a5.AbstractSnackBuilder) o0).r(i1);
                    o0 = bridge.Runtime.cast(o0, api.a5.SnackMessageBuilder.class);
                    i1 = 1;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.a5.SnackMessageBuilder$a.a(o0, i1, o3, i2, o3);
                    o0 = bridge.Runtime.cast(o0, api.a5.Snack$h.class);
                    i1 = api.e.l.nA;
                    o2 = api.f2.OpenedTabsFragment$g.$allocate();
                    ((api.f2.OpenedTabsFragment$g) o2).$init(self, sessionId);
                    sessionId = ((api.a5.DefaultSnackBuilder) o0).D(i1, o2);
                    sessionId = bridge.Runtime.cast(sessionId, api.a5.Snack$h.class);
                    i0 = 5000;
                    sessionId = ((api.a5.AbstractSnackBuilder) sessionId).k(i0);
                    sessionId = bridge.Runtime.cast(sessionId, api.a5.Snack$h.class);
                    sessionId = ((api.a5.AbstractSnackBuilder) sessionId).j();
                    ((api.f2.OpenedTabsFragment) self).tabClosedSnack = sessionId;
                    if (sessionId == null) { block = 6; continue; }
                case 5:
                    ((api.b5.SnackbarWrapper) sessionId).d();
                case 6:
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
        iA3 = api.e.g.m1;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        ((api.f2.OpenedTabsFragment) self).H();
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onHiddenChanged(Z)V */
    public static void onHiddenChanged(Object self, int hidden) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.fragment.app.Fragment) self).$parent$onHiddenChanged(hidden);
                    if (hidden == 0) { block = 3; continue; }
                case 1:
                    oA1 = ((api.f2.OpenedTabsFragment) self).tabClosedSnack;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    ((api.b5.SnackbarWrapper) oA1).a();
                case 3:
                    return;
            }
        }
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
        iA2 = api.e.f.J0;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
        o0 = api.f2.u.$allocate();
        ((api.f2.u) o0).$init(self);
        ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
        iA2 = api.e.f.h2;
        savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
        savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.Button.class);
        o0 = api.f2.v.$allocate();
        ((api.f2.v) o0).$init(self);
        ((api.android.view.View) savedInstanceState).setOnClickListener(o0);
        iA2 = api.e.f.U7;
        view = ((api.android.view.View) view).findViewById(iA2);
        view = bridge.Runtime.cast(view, api.androidx.recyclerview.widget.RecyclerView.class);
        savedInstanceState = ((api.f2.OpenedTabsFragment) self).getVm();
        savedInstanceState = ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) savedInstanceState).getOpenedTabsLiveData();
        o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o1 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o1 = api.f2.OpenedTabsFragment$c.$allocate();
        ((api.f2.OpenedTabsFragment$c) o1).$init(self, view);
        view = api.f2.OpenedTabsFragment$d.$allocate();
        ((api.f2.OpenedTabsFragment$d) view).$init(o1);
        ((api.g5.RealTimeLiveData) savedInstanceState).observe(o0, view);
        view = ((api.f2.OpenedTabsFragment) self).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) view).V0();
        return;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.f2.OpenedTabsFragment) self).getVm();
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) o0).K0();
        i0 = 1;
        return i0;
    }
}
