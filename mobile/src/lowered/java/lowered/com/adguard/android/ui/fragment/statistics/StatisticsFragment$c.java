package lowered.com.adguard.android.ui.fragment.statistics;

/** StatisticsFragment.kt (com.adguard.android.ui.fragment.statistics.StatisticsFragment$c) */
public final class StatisticsFragment$c {
    public double batteryUsageMah;
    /** Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment; */
    public Object h;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/StatisticsFragment;D)V */
    public static void initialize(Object self, Object arg1, double arg2) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c) self).h = arg1;
        i1 = api.e.g.z4;
        o2 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$a) o2).$init(arg1, Double.longBitsToDouble(bits2));
        o4 = api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c$b) o4).$init(Double.longBitsToDouble(bits2));
        i7 = 52;
        i8 = 0;
        o8 = null;
        i3 = 0;
        o3 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.N4.RecyclerEntities$A) o0).$init(i1, o2, o3, o4, o5, i6, i7, o8);
        ((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c) self).batteryUsageMah = Double.longBitsToDouble(bits2);
        return;
    }

    /** i()D */
    public static double getBatteryUsageMah(Object self) throws Throwable {
        long l0 = 0L;
        l0 = Double.doubleToRawLongBits(((api.com.adguard.android.ui.fragment.statistics.StatisticsFragment$c) self).batteryUsageMah);
        return Double.longBitsToDouble(l0);
    }
}
