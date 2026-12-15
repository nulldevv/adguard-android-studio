package lowered.com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) */
public final class SubdomainStatisticsFragment$j {
    /** LV2/n$d; */
    public Object bundleForRequests;
    /** LV2/n$e; */
    public Object bundleForRequestsCharts;
    /** Lcom/adguard/android/storage/DatePeriod; */
    public Object selectedDatePeriod;
    /** LC5/a; */
    public Object openedHolder;
    /** LC5/b; */
    public Object selectedHolder;
    /** Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;LV2/n$d;LV2/n$e;Lcom/adguard/android/storage/DatePeriod;LC5/a;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i3 = 0, i6 = 0, i7 = 0, i16 = 0, i17 = 0;
        o8 = self;
        o9 = arg2;
        o10 = arg3;
        o11 = arg4;
        o12 = arg5;
        o13 = arg6;
        o0 = "bundleForRequests";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "bundleForRequestsCharts";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "selectedDatePeriod";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "openedHolder";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "selectedHolder";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o3 = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o8).l = o3;
        i7 = api.e.g.D4;
        o14 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$a.$allocate();
        o0 = o14;
        o1 = arg3;
        o2 = arg4;
        o4 = arg2;
        o5 = arg5;
        o6 = arg6;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$a) o0).$init(o1, o2, o3, o4, o5, o6);
        o6 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$b.e;
        o15 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$c.$allocate();
        o0 = o15;
        o1 = arg2;
        o2 = arg3;
        o3 = arg4;
        o4 = arg5;
        o5 = arg6;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j$c) o0).$init(o1, o2, o3, o4, o5);
        i16 = 4;
        i17 = 0;
        o17 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        i1 = i7;
        o2 = o14;
        o4 = o6;
        o5 = o15;
        i6 = i16;
        o7 = o17;
        ((api.r2.RecyclerEntities$b) o0).$init(i1, o2, o3, o4, o5, i6, o7);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o8).bundleForRequests = o9;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o8).bundleForRequestsCharts = o10;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o8).selectedDatePeriod = o11;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o8).openedHolder = o12;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) o8).selectedHolder = o13;
        return;
    }

    /** i()LV2/n$d; */
    public static Object getBundleForRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) self).bundleForRequests;
        return o0;
    }

    /** j()LV2/n$e; */
    public static Object getBundleForRequestsCharts(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) self).bundleForRequestsCharts;
        return o0;
    }

    /** k()LC5/a; */
    public static Object getOpenedHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) self).openedHolder;
        return o0;
    }

    /** l()Lcom/adguard/android/storage/DatePeriod; */
    public static Object getSelectedDatePeriod(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) self).selectedDatePeriod;
        return o0;
    }

    /** m()LC5/b; */
    public static Object getSelectedHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$j) self).selectedHolder;
        return o0;
    }
}
