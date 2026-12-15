package lowered.com.adguard.android.ui.fragment.statistics;

/** AllCompaniesStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) */
public final class AllCompaniesStatisticsFragment {
    /** Le7/g; */
    public Object m;
    /** Le7/g; */
    public Object localization;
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
        o0 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.AllCompaniesStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).localization = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)LF5/f; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).preloader;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).recyclerView;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).searchView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;)LV2/b; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).O(arg2, arg3);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$b;Ljava/lang/String;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).P(arg2, arg3, arg4);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/AllCompaniesStatisticsFragment;LV2/b$b;Ljava/lang/String;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) arg1).Q(arg2, arg3, arg4);
        return;
    }

    /** M()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object O(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$e) o0).$init(self, configurationHolder);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** N()LV2/b; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.AllCompaniesStatisticsViewModel.class);
        return o0;
    }

    /** P(LV2/b$b;Ljava/lang/String;Landroid/view/View;)V */
    public static void P(Object self, Object configuration, Object packageName, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$f) o4).$init(configuration, self, packageName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the All companies screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Q(LV2/b$b;Ljava/lang/String;Landroid/view/View;)V */
    public static void Q(Object self, Object configuration, Object packageName, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$g) o4).$init(configuration, self, packageName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the company statistics sorting for the All companies screen";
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
        iA3 = api.e.g.e0;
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
        ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).softInputModeAssistant;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) savedInstanceState).A(o0);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 2; continue; }
                case 1:
                    o2 = "package_name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o2);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o0;
                case 3:
                    i2 = api.e.f.z8;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).searchView = o2;
                    i2 = api.e.f.U7;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).recyclerView = o2;
                    i2 = api.e.f.u7;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).preloader = o2;
                    i1 = api.e.f.R8;
                    o4 = ((api.android.view.View) view).findViewById(i1);
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o4).setEnabled(i1);
                    i1 = api.e.f.k2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i2 = api.e.f.m2;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o9 = o2;
                    o9 = bridge.Runtime.cast(o9, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i2 = api.e.f.x9;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).getVm();
                    o10 = ((api.V2.AllCompaniesStatisticsViewModel) o2).e();
                    o11 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o2);
                    o12 = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$c.$allocate();
                    o2 = o12;
                    o5 = self;
                    o6 = view;
                    o7 = o9;
                    o8 = savedInstanceState;
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$c) o2).$init(o3, o4, o5, o6, o7, o8);
                    view = api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment$d) view).$init(o12);
                    ((api.g5.RealTimeLiveData) o10).observe(o11, view);
                    o5 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    view = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).searchView;
                    if (view != null) { block = 5; continue; }
                case 4:
                    view = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(view);
                    o7 = o0;
                    block = 6; continue;
                case 5:
                    o7 = view;
                case 6:
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.u9;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i2 = api.e.f.x9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.z8;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o0 = new api.java.lang.Integer[] {(api.java.lang.Integer) o0, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o0 = api.f7.q.p(o0);
                    o0 = api.e7.Tuples$t.a(view, o0);
                    o0 = api.f7.L.e(o0);
                    i2 = api.e.f.k2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.l2;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    view = api.e7.Tuples$t.a(view, o2);
                    o10 = api.f7.L.e(view);
                    o6 = o9;
                    o8 = o1;
                    o9 = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o5).a(o6, o7, o8, o9, o10);
                    view = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).getVm();
                    ((api.V2.AllCompaniesStatisticsViewModel) view).g(savedInstanceState);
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllCompaniesStatisticsFragment) self).searchView;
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
