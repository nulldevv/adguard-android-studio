package lowered.com.adguard.android.ui.fragment.statistics;

/** CompanyStatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) */
public final class CompanyStatisticsFragment$g {
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public Object networkType;
    public String companyName;
    /** Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/CompanyStatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "networkType";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "companyName";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) self).i = arg1;
        i2 = api.e.g.x4;
        o3 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$a) o3).$init(arg2, arg1, arg3);
        o5 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$b.e;
        o6 = api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$c.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) self).networkType = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) self).companyName = arg3;
        return;
    }

    /** i()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object getNetworkType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.CompanyStatisticsFragment$g) self).networkType;
        return o0;
    }
}
