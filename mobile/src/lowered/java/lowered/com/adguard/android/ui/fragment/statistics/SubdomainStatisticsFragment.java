package lowered.com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) */
public final class SubdomainStatisticsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment$f; */
    public static Object t;
    /** Le7/g; */
    public Object k;
    /** Le7/g; */
    public Object iconCache;
    /** Le7/g; */
    public Object localization;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object recycler;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object progress;
    public String domain;
    public String subdomain;
    public String company;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$f) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment.t = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$t.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$t) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$u) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$v) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.SubdomainStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$w) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$x) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$r.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$r) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$s.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$s) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).progress;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).recycler;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)LV2/n; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void E(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void F(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).M(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LN4/Q;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LC5/b;)LN4/Q; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).N(arg2);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).O(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** J()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** K()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** M(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void M(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.C5.OptionalHolder) arg4).a();
        o0 = bridge.Runtime.cast(o0, api.F2.SelectedItem3.class);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setItemSelectedQuietly(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$o.$allocate();
        o1 = o0;
        o2 = arg4;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        o6 = arg2;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$o) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setOnItemSelectedListener(o0);
        return;
    }

    /** N(LC5/b;)LN4/Q; */
    public static Object N(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).recycler;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recycler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$p) o2).$init(configurationHolder, self);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)Ljava/lang/String; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).company;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)Lx5/n; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).getIconCache();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;)LF5/f; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** L()LV2/n; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.SubdomainStatisticsViewModel.class);
        return o0;
    }

    /** O(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void O(Object self, Object selectedDatePeriod, Object companyName, Object domain, Object subdomain, Object sourceView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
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
                    o7 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q.$allocate();
                    o1 = o7;
                    o2 = selectedDatePeriod;
                    o3 = self;
                    o4 = companyName;
                    o5 = domain;
                    o6 = subdomain;
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$q) o1).$init(o2, o3, o4, o5, o6);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the \'Subdomain statistics\' screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    o4 = o7;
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
        iA3 = api.e.g.i2;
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
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 3;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (savedInstanceState == null) { block = 16; continue; }
                case 1:
                    o3 = "domain";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o3);
                    if (savedInstanceState != null) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).domain = savedInstanceState;
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 15; continue; }
                case 4:
                    o3 = "subdomain";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o3);
                    if (savedInstanceState != null) { block = 6; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).subdomain = savedInstanceState;
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 14; continue; }
                case 7:
                    o3 = "company name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o3);
                    if (savedInstanceState != null) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).company = savedInstanceState;
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).domain;
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
                case 11:
                    o4 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).subdomain;
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
                case 13:
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).recycler = o0;
                    i0 = api.e.f.x7;
                    view = ((api.android.view.View) view).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(view, o1);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).progress = view;
                    view = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).getVm();
                    view = ((api.V2.SubdomainStatisticsViewModel) view).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$m.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$m) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$n.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$n) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment) self).getVm();
                    ((api.V2.SubdomainStatisticsViewModel) view).h(savedInstanceState, o3, o4);
                    return;
                case 14:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
                case 15:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
                case 16:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
            }
        }
    }
}
