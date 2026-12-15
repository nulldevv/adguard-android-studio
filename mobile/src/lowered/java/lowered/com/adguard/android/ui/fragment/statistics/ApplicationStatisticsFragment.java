package lowered.com.adguard.android.ui.fragment.statistics;

/** ApplicationStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) */
public final class ApplicationStatisticsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment$g; */
    public static Object q;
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
    /** LN4/Q; */
    public Object recyclerAssistant;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$g.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$g) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$w.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$w) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$x.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$x) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$y.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$y) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.ApplicationStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$z) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$A) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$u.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$u) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$v.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$v) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ZZ)I */
    public static int A(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).R(arg2, arg3);
        return iA0;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Z)I */
    public static int B(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).S(arg2);
        return iA0;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)Lx5/n; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).getIconCache();
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)LF5/f; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).progress;
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object F(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).recycler;
        return arg1;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)LN4/Q; */
    public static Object G(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;)LV2/e; */
    public static Object H(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void I(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;[IILandroid/os/Bundle;)V */
    public static void J(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).s(arg2, arg3, arg4);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).W(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LN4/Q;)V */
    public static void L(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** M(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LC5/b;)LN4/Q; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).X(arg2);
        return arg1;
    }

    /** N(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).Y(arg2, arg3, arg4);
        return;
    }

    /** T()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** U()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** X(LC5/b;)LN4/Q; */
    public static Object X(Object self, Object configurationHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).recycler;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recycler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$s) o2).$init(configurationHolder, self);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ZZ)I */
    public static int x(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).O(arg2, arg3);
        return iA0;
    }

    /** y(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;LV2/e$a;)I */
    public static int y(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).P(arg2);
        return iA0;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/ApplicationStatisticsFragment;ZZ)I */
    public static int z(Object arg1, int arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) arg1).Q(arg2, arg3);
        return iA0;
    }

    /** O(ZZ)I */
    public static int O(Object self, int filterTrafficAllowed, int blockAdsAllowed) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (filterTrafficAllowed == 0) { block = 3; continue; }
                case 1:
                    if (blockAdsAllowed == 0) { block = 3; continue; }
                case 2:
                    filterTrafficAllowed = api.e.e.f;
                    block = 4; continue;
                case 3:
                    filterTrafficAllowed = api.e.e.g;
                case 4:
                    return filterTrafficAllowed;
            }
        }
    }

    /** P(LV2/e$a;)I */
    public static int P(Object self, Object settings) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.V2.ApplicationStatisticsViewModel$a) settings).h();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.V2.ApplicationStatisticsViewModel$a) settings).b();
                    if (i0 != 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.V2.ApplicationStatisticsViewModel$a) settings).i();
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    i0 = ((api.V2.ApplicationStatisticsViewModel$a) settings).c();
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    i0 = ((api.V2.ApplicationStatisticsViewModel$a) settings).g();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    block = 8; continue;
                case 7:
                    i0 = 1;
                case 8:
                    iA1 = ((api.V2.ApplicationStatisticsViewModel$a) settings).e();
                    if (iA1 != 0) { block = 12; continue; }
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    iA1 = api.e.e.t1;
                    block = 13; continue;
                case 12:
                    iA1 = api.e.e.s1;
                case 13:
                    return iA1;
            }
        }
    }

    /** Q(ZZ)I */
    public static int Q(Object self, int filterTrafficAllowed, int filterHttpsTraffic) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (filterTrafficAllowed == 0) { block = 3; continue; }
                case 1:
                    if (filterHttpsTraffic == 0) { block = 3; continue; }
                case 2:
                    filterTrafficAllowed = api.e.e.H1;
                    block = 4; continue;
                case 3:
                    filterTrafficAllowed = api.e.e.I1;
                case 4:
                    return filterTrafficAllowed;
            }
        }
    }

    /** R(ZZ)I */
    public static int R(Object self, int filterTrafficAllowed, int proxyAllowed) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (filterTrafficAllowed == 0) { block = 3; continue; }
                case 1:
                    if (proxyAllowed == 0) { block = 3; continue; }
                case 2:
                    filterTrafficAllowed = api.e.e.l2;
                    block = 4; continue;
                case 3:
                    filterTrafficAllowed = api.e.e.m2;
                case 4:
                    return filterTrafficAllowed;
            }
        }
    }

    /** S(Z)I */
    public static int S(Object self, int filterTrafficAllowed) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (filterTrafficAllowed == 0) { block = 2; continue; }
                case 1:
                    filterTrafficAllowed = api.e.e.k;
                    block = 3; continue;
                case 2:
                    filterTrafficAllowed = api.e.e.l;
                case 3:
                    return filterTrafficAllowed;
            }
        }
    }

    /** V()LV2/e; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.ApplicationStatisticsViewModel.class);
        return o0;
    }

    /** W(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void W(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.C5.OptionalHolder) arg4).a();
        o0 = bridge.Runtime.cast(o0, api.F2.SelectedItem3.class);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setItemSelectedQuietly(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$r.$allocate();
        o1 = o0;
        o2 = arg4;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        o6 = arg2;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$r) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setOnItemSelectedListener(o0);
        return;
    }

    /** Y(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V */
    public static void Y(Object self, Object selectedDatePeriod, Object packageName, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$t) o4).$init(selectedDatePeriod, self, packageName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the Application statistics screen";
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
        iA3 = api.e.g.j0;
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
        ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    o0 = "package_name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o0);
                    if (savedInstanceState != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = api.e.f.U7;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).recycler = o0;
                    i0 = api.e.f.x7;
                    view = ((api.android.view.View) view).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(view, o1);
                    view = bridge.Runtime.cast(view, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).progress = view;
                    view = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).getVm();
                    view = ((api.V2.ApplicationStatisticsViewModel) view).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o1 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$p.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$p) o1).$init(self);
                    o2 = api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$q.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment$q) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = ((api.com.adguard.android.ui.fragment.statistics.ApplicationStatisticsFragment) self).getVm();
                    ((api.V2.ApplicationStatisticsViewModel) view).m(savedInstanceState);
                    return;
                case 4:
                    iA1 = 0;
                    view = null;
                    iA2 = 3;
                    i0 = 0;
                    o0 = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, iA1, o0, iA2, o0);
                    return;
            }
        }
    }
}
