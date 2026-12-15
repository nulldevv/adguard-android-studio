package lowered.com.adguard.android.ui.fragment.statistics;

/** DomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) */
public final class DomainStatisticsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment$f; */
    public static Object s;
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
    public String company;
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$f) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$x.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$x) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$y) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$z) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.DomainStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$A) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$B.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$B) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$v) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$w.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$w) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).progress;
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).recycler;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)LN4/Q; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)LV2/j; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void E(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void F(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).M(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;LN4/Q;)V */
    public static void G(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;LC5/b;)LN4/Q; */
    public static Object H(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).N(arg2);
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).O(arg2, arg3, arg4, arg5);
        return;
    }

    /** J()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** K()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).localization;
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
        o0 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$s.$allocate();
        o1 = o0;
        o2 = arg4;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        o6 = arg2;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$s) o1).$init(o2, o3, o4, o5, o6, o7);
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
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).recycler;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recycler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$t) o2).$init(configurationHolder, self);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)Ljava/lang/String; */
    public static Object x(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).company;
        return arg1;
    }

    /** y(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)Lx5/n; */
    public static Object y(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).getIconCache();
        return arg1;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/DomainStatisticsFragment;)LF5/f; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** L()LV2/j; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.DomainStatisticsViewModel.class);
        return o0;
    }

    /** O(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V */
    public static void O(Object self, Object selectedDatePeriod, Object companyName, Object domain, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$u) o4).$init(selectedDatePeriod, self, companyName, domain);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the \'Domain statistics\' screen";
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
        iA3 = api.e.g.G0;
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
        ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                    if (savedInstanceState == null) { block = 10; continue; }
                case 1:
                    o3 = "domain";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o3);
                    if (savedInstanceState != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).domain = savedInstanceState;
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 9; continue; }
                case 4:
                    o3 = "company name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o3);
                    if (savedInstanceState != null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).company = savedInstanceState;
                    o3 = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).domain;
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
                case 8:
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).recycler = o0;
                    i0 = api.e.f.x7;
                    view = ((api.android.view.View) view).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(view, o1);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).progress = view;
                    view = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).getVm();
                    view = ((api.V2.DomainStatisticsViewModel) view).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$q) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$r.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment$r) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = ((api.com.adguard.android.ui.fragment.statistics.DomainStatisticsFragment) self).getVm();
                    ((api.V2.DomainStatisticsViewModel) view).h(savedInstanceState, o3);
                    return;
                case 9:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
                case 10:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i1, o2, i0, o2);
                    return;
            }
        }
    }
}
