package lowered.com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) */
public final class CompanyStatisticsFragment {
    /** Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment$e; */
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
        o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$e) o0).$init(o1);
        api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.q = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Z4.NavigationTelemetryTrackingFragment) self).$init();
        o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$B.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$B) o0).$init(o1);
        o2 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$C.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$C) o2).$init(self);
        o3 = api.e7.Lazy$k.NONE;
        o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$D.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$D) o4).$init(o2);
        o2 = api.e7.h.a(o3, o4);
        o3 = api.V2.CompanyStatisticsViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$E.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$E) o4).$init(o2);
        o5 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$F.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$F) o5).$init(o1, o2);
        o0 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o3, o4, o5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).k = o0;
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$z.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$z) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).iconCache = o0;
        o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$A.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$A) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).localization = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)LF5/f; */
    public static Object A(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).getLocalization();
        return arg1;
    }

    /** B(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public static Object B(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).progress;
        return arg1;
    }

    /** C(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object C(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).recycler;
        return arg1;
    }

    /** D(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)LN4/Q; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).recyclerAssistant;
        return arg1;
    }

    /** E(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)LV2/f; */
    public static Object E(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).getVm();
        return arg1;
    }

    /** F(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;ILandroid/os/Bundle;)V */
    public static void F(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.Z4.NavigationFragment) arg1).o(arg2, arg3);
        return;
    }

    /** G(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).R(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** H(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LN4/Q;)V */
    public static void H(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).recyclerAssistant = arg2;
        return;
    }

    /** I(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;LC5/b;Ljava/lang/String;)LN4/Q; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).S(arg2, arg3);
        return arg1;
    }

    /** J(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void J(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).T(arg2, arg3);
        return;
    }

    /** K(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).V(arg2, arg3);
        return;
    }

    /** L(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V */
    public static void L(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).W(arg2, arg3);
        return;
    }

    /** M()Lx5/n; */
    public static Object getIconCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).iconCache;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.x5.MemCache.class);
        return o0;
    }

    /** N()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** P(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Landroid/view/View;)V */
    public static void P(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.h(arg1);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$company";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).getVm();
                    o0 = ((api.V2.CompanyStatisticsViewModel) o0).getConfigurationLiveData();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.C5.OptionalHolder.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.V2.CompanyStatisticsViewModel$f.class);
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o0 = ((api.V2.CompanyStatisticsViewModel$f) o0).i();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).U(o0, arg2, arg3);
                case 5:
                    return;
            }
        }
    }

    /** R(Lcom/adguard/android/ui/view/ConstructTTTS;Ljava/util/Map;LC5/a;LC5/b;LN4/P$b;LN4/e0$a;)V */
    public static void R(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.C5.OptionalHolder) arg4).a();
        o0 = bridge.Runtime.cast(o0, api.F2.SelectedItem3.class);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setItemSelectedQuietly(o0);
        o0 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$t.$allocate();
        o1 = o0;
        o2 = arg4;
        o3 = arg3;
        o4 = arg5;
        o5 = arg6;
        o6 = arg2;
        o7 = self;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$t) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.com.adguard.android.ui.view.ConstructTTTS) arg1).setOnItemSelectedListener(o0);
        return;
    }

    /** U(Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Landroid/view/View;)V */
    public static void U(Object self, Object selectedDatePeriod, Object company, Object sourceView) throws Throwable {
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
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$w) o4).$init(selectedDatePeriod, self, company);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the date period on the Company statistics screen";
                    i2 = 0;
                    o2 = null;
                    o3 = sourceView;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** x(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Landroid/view/View;)V */
    public static void x(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.P(arg1, arg2);
        return;
    }

    /** y(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Ljava/lang/String;Landroid/view/View;)V */
    public static void y(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment.Q(arg1, arg2, arg3);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;)Lx5/n; */
    public static Object z(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) arg1).getIconCache();
        return arg1;
    }

    /** O()LV2/f; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).k;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.V2.CompanyStatisticsViewModel.class);
        return o0;
    }

    /** S(LC5/b;Ljava/lang/String;)LN4/Q; */
    public static Object S(Object self, Object configurationHolder, Object companyName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).recycler;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "recycler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$u) o2).$init(configurationHolder, self, companyName);
                    iA1 = 2;
                    configurationHolder = api.N4.LinearRecyclerPackager$K.d(o0, o1, o2, iA1, o1);
                    return configurationHolder;
            }
        }
    }

    /** T(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void T(Object self, Object selectedSortedBy, Object companyName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$v) o4).$init(selectedSortedBy, self, companyName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the applications sorting on the Company statistics screen";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** V(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Ljava/lang/String;)V */
    public static void V(Object self, Object selectedSortedBy, Object companyName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$x.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$x) o4).$init(selectedSortedBy, self, companyName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the domains sorting on the Company statistics screen";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.C4.SingleChoiceDialogPackager$l.b(o0, o1, o2, o3, o4, i5, o6);
                    return;
            }
        }
    }

    /** W(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V */
    public static void W(Object self, Object selectedNetworkType, Object companyName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$y) o4).$init(selectedNetworkType, self, companyName);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o1 = "Select the network type for data usage on the Company statistics screen";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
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
        iA3 = api.e.g.u0;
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
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).recyclerAssistant = o0;
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    ((api.Z4.NavigationTelemetryTrackingFragment) self).$parent$onViewCreated(view, savedInstanceState);
                    savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getArguments();
                    i0 = 0;
                    o0 = null;
                    if (savedInstanceState == null) { block = 4; continue; }
                case 1:
                    o1 = "company name";
                    savedInstanceState = ((api.android.os.BaseBundle) savedInstanceState).getString(o1);
                    if (savedInstanceState != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = api.e.f.U7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).recycler = o1;
                    i1 = api.e.f.x7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).progress = o1;
                    i1 = api.e.f.m2;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView.class);
                    i2 = api.e.f.I2;
                    o2 = ((api.android.view.View) view).findViewById(i2);
                    o9 = o2;
                    o9 = bridge.Runtime.cast(o9, api.android.widget.ImageView.class);
                    ((api.android.view.View) o9).setEnabled(i0);
                    i0 = api.e.f.z9;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o4 = o0;
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    i0 = api.e.f.V5;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.android.widget.ImageView.class);
                    i0 = api.e.f.l2;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    i0 = api.e.f.n1;
                    view = ((api.android.view.View) view).findViewById(i0);
                    o0 = api.l2.w.$allocate();
                    ((api.l2.w) o0).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o0);
                    view = api.l2.x.$allocate();
                    ((api.l2.x) view).$init(self, savedInstanceState);
                    ((api.android.view.View) o9).setOnClickListener(view);
                    view = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).getVm();
                    view = ((api.V2.CompanyStatisticsViewModel) view).getConfigurationLiveData();
                    o0 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
                    o2 = "getViewLifecycleOwner(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o10 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r.$allocate();
                    o2 = o10;
                    o3 = self;
                    o7 = savedInstanceState;
                    o8 = o1;
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$r) o2).$init(o3, o4, o5, o6, o7, o8, o9);
                    o2 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$s.$allocate();
                    ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$s) o2).$init(o10);
                    ((api.g5.RealTimeLiveData) view).observe(o0, o2);
                    view = api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView$FadeStrategy.FadeInFadeOut;
                    i0 = api.e.f.l2;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = api.f7.q.e(o0);
                    o0 = api.e7.Tuples$t.a(view, o0);
                    o0 = api.f7.L.e(o0);
                    i2 = api.e.f.V5;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.f.z9;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o2, (api.java.lang.Integer) o3};
                    o2 = api.f7.q.p(o2);
                    view = api.e7.Tuples$t.a(view, o2);
                    view = api.f7.L.e(view);
                    ((api.com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView) o1).i(o0, view);
                    view = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment) self).getVm();
                    ((api.V2.CompanyStatisticsViewModel) view).l(savedInstanceState);
                    return;
                case 4:
                    iA1 = 3;
                    iA2 = 0;
                    savedInstanceState = null;
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.b(self, i0, savedInstanceState, iA1, savedInstanceState);
                    return;
            }
        }
    }
}
