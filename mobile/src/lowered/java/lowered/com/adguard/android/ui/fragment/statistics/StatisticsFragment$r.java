package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment$r) */
public final class StatisticsFragment$r {
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public Object statisticsSortedBy;
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "statisticsSortedBy";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r) self).h = arg1;
        i2 = api.e.g.x4;
        o3 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$a) o3).$init(arg2, arg1);
        o5 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$b.e;
        o6 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$c.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r$c) o6).$init(arg2);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.RecyclerEntities$S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r) self).statisticsSortedBy = arg2;
        return;
    }

    /** i()Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy; */
    public static Object getStatisticsSortedBy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$r) self).statisticsSortedBy;
        return o0;
    }
}
