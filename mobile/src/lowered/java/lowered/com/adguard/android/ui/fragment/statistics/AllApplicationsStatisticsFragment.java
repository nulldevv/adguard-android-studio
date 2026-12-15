package lowered.com.adguard.android.ui.fragment.statistics;

/** AllApplicationsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) */
public final class AllApplicationsStatisticsFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object localization;
    /** Le7/g; */
    public Object iconCache;
    /** LN4/Q; */
    public Object recyclerAssistant;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public Object searchView;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recyclerView;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object preloader;
    /** Lg5/q; */
    public Object softInputModeAssistant;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$j.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$j) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$k) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$l) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.AllApplicationsStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$m) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$n.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$n) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).localization = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$i.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$i) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).iconCache = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)Lx5/n; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).getIconCache();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)LF5/f; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).preloader;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)LN4/Q; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).recyclerView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).searchView;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;)LV2/a; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void I(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;LN4/Q;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object K(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).Q(arg2, arg3);
        return arg1;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;LV2/a$b;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).R(arg2, arg3);
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/AllApplicationsStatisticsFragment;LV2/a$b;Landroid/view/View;)V */
    public static void M(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) arg1).S(arg2, arg3);
        return;
    }

    /** N()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** O()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** Q(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object Q(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$e) o0).$init(self, configurationHolder);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** P()LV2/a; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.AllApplicationsStatisticsViewModel.class);
        return o0;
    }

    /** R(LV2/a$b;Landroid/view/View;)V */
    public static void R(Object self, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$f) o4).$init(configuration, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the All statistics screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** S(LV2/a$b;Landroid/view/View;)V */
    public static void S(Object self, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$g) o4).$init(configuration, self);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the app statistics sorting for the All applications screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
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
        iA3 = api.e.g.d0;
        i0 = 0;
        o0 = null;
        inflater = ((api.android.view.LayoutInflater) inflater).inflate(iA3, container, i0);
        return inflater;
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).softInputModeAssistant;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
                    iA2 = api.e.f.z8;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).searchView = savedInstanceState;
                    iA2 = api.e.f.U7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).recyclerView = savedInstanceState;
                    iA2 = api.e.f.u7;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).preloader = savedInstanceState;
                    iA2 = api.e.f.R8;
                    o2 = ((api.android.view.View) view).findViewById(iA2);
                    iA2 = 0;
                    savedInstanceState = null;
                    ((api.android.view.View) o2).setEnabled(iA2);
                    iA2 = api.e.f.x9;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o1 = savedInstanceState;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.TextView.class);
                    iA2 = api.e.f.k2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    o6 = savedInstanceState;
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    iA2 = api.e.f.m2;
                    savedInstanceState = ((api.android.view.View) view).findViewById(iA2);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).getVm();
                    o7 = ((api.V2.AllApplicationsStatisticsViewModel) o0).f();
                    o8 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o0);
                    o9 = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$c.$allocate();
                    o0 = o9;
                    o3 = self;
                    o4 = view;
                    o5 = savedInstanceState;
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$c) o0).$init(o1, o2, o3, o4, o5);
                    view = api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment$d) view).$init(o9);
                    ((api.g5.RealTimeLiveData) o7).observe(o8, view);
                    o3 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    view = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).searchView;
                    if (view != null) { block = 2; continue; }
                case 1:
                    view = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(view);
                    iA1 = 0;
                    view = null;
                case 2:
                    o5 = view;
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.u9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.x9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.z8;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    o0 = api.f7.q.p(o0);
                    o0 = api.e7.Tuples$t.a(view, o0);
                    o7 = api.f7.L.e(o0);
                    i0 = api.e.f.k2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = api.e.f.l2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o1};
                    o0 = api.f7.q.p(o0);
                    view = api.e7.Tuples$t.a(view, o0);
                    o8 = api.f7.L.e(view);
                    o4 = savedInstanceState;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o3).a(o4, o5, o6, o7, o8);
                    view = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).getVm();
                    ((api.V2.AllApplicationsStatisticsViewModel) view).g();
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllApplicationsStatisticsFragment) self).searchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).t();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = ((api.Z4.NavigationFragment) self).$parent$v();
                case 5:
                    return i0;
            }
        }
    }
}
