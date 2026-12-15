package lowered.com.adguard.android.ui.fragment.statistics;

/** SubdomainStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h) */
public final class SubdomainStatisticsFragment$h {
    /** Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment; */
    public Object g;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/SubdomainStatisticsFragment;Lcom/adguard/android/storage/DatePeriod;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "datePeriod";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "domain";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "subdomain";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h) self).g = arg1;
        i2 = api.e.g.E4;
        o0 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h$a.$allocate();
        o3 = o0;
        o4 = arg2;
        o5 = arg1;
        o6 = arg3;
        o7 = arg4;
        o8 = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h$a) o3).$init(o4, o5, o6, o7, o8);
        o5 = api.com.adguard.android.ui.fragment.statistics.SubdomainStatisticsFragment$h$b.e;
        i8 = 52;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        return;
    }
}
