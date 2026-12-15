package lowered.com.adguard.android.ui.fragment.statistics;

/** AllSubdomainsStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) */
public final class AllSubdomainsStatisticsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment$a; */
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
        o0 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.P1.BackButtonTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$i.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$i) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$j.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$j) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$k.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$k) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.AllSubdomainsStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$l.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$l) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$m.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$m) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).m = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$h.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$h) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).localization = o0;
        o0 = api.g5.SoftInputModeAssistant.$allocate();
        ((api.g5.SoftInputModeAssistant) o0).$init(self);
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).softInputModeAssistant = o0;
        return;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)LF5/f; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).preloader;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).recyclerView;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).searchView;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;)LV2/d; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void H(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;LN4/Q;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object J(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).O(arg2, arg3);
        return arg1;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;LV2/d$a;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).P(arg2, arg3, arg4, arg5);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/AllSubdomainsStatisticsFragment;Ljava/lang/String;Ljava/lang/String;LV2/d$a;Landroid/view/View;)V */
    public static void L(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) arg1).Q(arg2, arg3, arg4, arg5);
        return;
    }

    /** M()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** O(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q; */
    public static Object O(Object self, Object recyclerView, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$e) o0).$init(self, configurationHolder);
        iA2 = 2;
        i1 = 0;
        o1 = null;
        recyclerView = api.N4.LinearRecyclerPackager$K.d(recyclerView, o1, o0, iA2, o1);
        return recyclerView;
    }

    /** N()LV2/d; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).m;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.AllSubdomainsStatisticsViewModel.class);
        return o0;
    }

    /** P(Ljava/lang/String;Ljava/lang/String;LV2/d$a;Landroid/view/View;)V */
    public static void P(Object self, Object companyName, Object domain, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$f) o4).$init(configuration, self, companyName, domain);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the \'Subdomains statistics\' screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** Q(Ljava/lang/String;Ljava/lang/String;LV2/d$a;Landroid/view/View;)V */
    public static void Q(Object self, Object companyName, Object domain, Object configuration, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$g.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$g) o4).$init(configuration, self, companyName, domain);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the subdomains statistics sorting for the \'Subdomains Statistics\' screen";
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
        iA3 = api.e.g.g0;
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
        ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o4 = view;
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
                    ((api.P1.BackButtonTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o3 = "company name";
                    o10 = ((api.android.os.BaseBundle) o0).getString(o3);
                    if (o10 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    block = 11; continue;
                case 3:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o3 = "domain";
                    o11 = ((api.android.os.BaseBundle) o0).getString(o3);
                    if (o11 != null) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) o8).softInputModeAssistant;
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) o4).findViewById(i1);
                    o3 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.g5.SoftInputModeAssistant) o0).A(o1);
                    i0 = api.e.f.z8;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) o8).searchView = o0;
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) o8).recyclerView = o0;
                    i0 = api.e.f.u7;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) o8).preloader = o0;
                    i0 = api.e.f.k2;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o15 = o0;
                    o15 = bridge.Runtime.cast(o15, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i0 = api.e.f.m2;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o13 = o0;
                    o13 = bridge.Runtime.cast(o13, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i0 = api.e.f.R8;
                    o1 = ((api.android.view.View) o4).findViewById(i0);
                    ((api.android.view.View) o1).setEnabled(i2);
                    i0 = api.e.f.x9;
                    o0 = ((api.android.view.View) o4).findViewById(i0);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.widget.TextView.class);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).getVm();
                    o12 = ((api.V2.AllSubdomainsStatisticsViewModel) o0).d();
                    o14 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o0 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o0);
                    o7 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c.$allocate();
                    o0 = o7;
                    o3 = self;
                    o4 = view;
                    o5 = o13;
                    o6 = o10;
                    o9 = o7;
                    o7 = o11;
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$c) o0).$init(o1, o2, o3, o4, o5, o6, o7);
                    o0 = api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment$d) o0).$init(o9);
                    ((api.g5.RealTimeLiveData) o12).observe(o14, o0);
                    o12 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator.a;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) o8).searchView;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = "searchView";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i14 = 0;
                    o14 = null;
                    block = 9; continue;
                case 8:
                    o14 = o0;
                case 9:
                    o0 = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i1 = api.e.f.u9;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.x9;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.z8;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o1 = api.f7.q.p(o1);
                    o1 = api.e7.Tuples$t.a(o0, o1);
                    o16 = api.f7.L.e(o1);
                    i1 = api.e.f.k2;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.f.l2;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    o1 = api.f7.q.p(o1);
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o17 = api.f7.L.e(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingViewOrchestrator) o12).a(o13, o14, o15, o16, o17);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).getVm();
                    ((api.V2.AllSubdomainsStatisticsViewModel) o0).e(o10, o11);
                    return;
                case 10:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o8, i2, o0, i1, o0);
                    return;
                case 11:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(o8, i2, o0, i1, o0);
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.AllSubdomainsStatisticsFragment) self).searchView;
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
