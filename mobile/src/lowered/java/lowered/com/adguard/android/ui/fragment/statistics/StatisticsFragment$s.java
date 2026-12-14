package lowered.com.adguard.android.ui.fragment.statistics;

/** com.adguard.android.ui.fragment.statistics.StatisticsFragment$s */
public final class StatisticsFragment$s {
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public Object g;
    /** Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public Object h;
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t;Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "type";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "networkType";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) self).i = arg1;
        i2 = api.e.g.x4;
        o3 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$a) o3).$init(arg2, arg3, arg1);
        o5 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$b.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$b) o5).$init(arg2);
        o6 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$c.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s$c) o6).$init(arg3);
        i8 = 36;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        ((api.N4.S) o1).$init(i2, o3, o4, o5, o6, i7, i8, o9);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) self).g = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) self).h = arg3;
        return;
    }

    /** i()Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) self).h;
        return o0;
    }

    /** j()Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment$t; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$s) self).g;
        return o0;
    }
}
