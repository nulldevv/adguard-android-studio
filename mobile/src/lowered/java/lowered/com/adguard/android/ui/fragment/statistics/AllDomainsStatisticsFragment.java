package lowered.com.adguard.android.ui.fragment.statistics;

/** AllDomainsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) */
public final class AllDomainsStatisticsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment$a; */
    public static Object t;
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

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.AllDomainsStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).localization = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)LF5/f; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).preloader;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).recyclerView;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).searchView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;)LV2/c; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).O(arg2, arg3);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;Ljava/lang/String;LV2/c$a;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).P(arg2, arg3, arg4);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/AllDomainsStatisticsFragment;Ljava/lang/String;LV2/c$a;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) arg1).Q(arg2, arg3, arg4);
        return;
    }

    /** M()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object O(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$e) o0).$init(self, configurationHolder);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** N()LV2/c; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.AllDomainsStatisticsViewModel.class);
        return o0;
    }

    /** P(Ljava/lang/String;LV2/c$a;Landroid/view/View;)V */
    public static void P(Object self, Object companyName, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$f) o4).$init(configuration, self, companyName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the \'All domains statistics\' screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Q(Ljava/lang/String;LV2/c$a;Landroid/view/View;)V */
    public static void Q(Object self, Object companyName, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$g) o4).$init(configuration, self, companyName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the domains statistics sorting for the \'All domains Statistics\' screen";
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
        iA3 = api.e.g.f0;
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
        ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (savedInstanceState == null) { block = 7; continue; }
                case 1:
                    o2 = "company name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o2);
                    if (savedInstanceState != null) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).softInputModeAssistant;
                    i3 = api.e.f.U7;
                    o3 = ((api.android.view.View) view).findViewById(i3);
                    o4 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o2).A(o3);
                    i2 = api.e.f.z8;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).searchView = o2;
                    i2 = api.e.f.U7;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).recyclerView = o2;
                    i2 = api.e.f.u7;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).preloader = o2;
                    i2 = api.e.f.R8;
                    o4 = ((api.android.view.View) view).findViewById(i2);
                    ((api.android.view.View) o4).setEnabled(i0);
                    i0 = api.e.f.x9;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i2 = api.e.f.m2;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).getVm();
                    o10 = ((api.V2.AllDomainsStatisticsViewModel) o3).d();
                    o11 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o3 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o3);
                    o12 = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$c.$allocate();
                    o3 = o12;
                    o6 = self;
                    o7 = view;
                    o8 = o2;
                    o9 = savedInstanceState;
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$c) o3).$init(o4, o5, o6, o7, o8, o9);
                    view = api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment$d) view).$init(o12);
                    ((api.g5.RealTimeLiveData) o10).observe(o11, view);
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    view = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).searchView;
                    if (view != null) { block = 5; continue; }
                case 4:
                    view = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(view);
                    o8 = o1;
                    block = 6; continue;
                case 5:
                    o8 = view;
                case 6:
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.u9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i3 = api.e.f.x9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.f.z8;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o3, (api.java.lang.Integer) o4};
                    o1 = api.f7.q.p(o1);
                    o1 = api.e7.Tuples$t.a(view, o1);
                    o10 = api.f7.L.e(o1);
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i3 = api.e.f.l2;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o3};
                    o1 = api.f7.q.p(o1);
                    view = api.e7.Tuples$t.a(view, o1);
                    o11 = api.f7.L.e(view);
                    o7 = o2;
                    o9 = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o6).a(o7, o8, o9, o10, o11);
                    view = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).getVm();
                    ((api.V2.AllDomainsStatisticsViewModel) view).e(savedInstanceState);
                    return;
                case 7:
                    iA1 = 3;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i0, o1, iA1, o1);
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllDomainsStatisticsFragment) self).searchView;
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
