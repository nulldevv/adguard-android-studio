package lowered.V2;

/** StatisticsViewModel.kt (V2.m$u) */
public final class StatisticsViewModel$u {
    /** LV2/m; */
    public Object e;

    /** <init>(LV2/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.V2.StatisticsViewModel$u) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.StatisticsViewModel$u) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i2 = 0, i4 = 0;
        long l1 = 0L, l3 = 0L, l11 = 0L;
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = api.V2.StatisticsViewModel.h(o0);
        o5 = ((api.j1.UiSettingsManager) o0).F2();
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = api.V2.StatisticsViewModel.d(o0);
        o1 = api.L5.TimeRangeUnit$d.$allocate();
        ((api.L5.TimeRangeUnit$d) o1).$init();
        o0 = ((api.p.BatteryManager) o0).t(o1);
        l1 = Double.doubleToRawLongBits(((api.p.BatteryUsage) o0).getProcessBatteryUsage());
        l3 = Double.doubleToRawLongBits(((api.p.BatteryUsage) o0).getChildBatteryUsage());
        l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = api.V2.StatisticsViewModel.g(o0);
        o1 = api.g.DatePeriodExtensions.b(o5);
        o3 = ((api.c1.n) o0).D(o1);
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = api.V2.StatisticsViewModel.g(o0);
        o1 = api.g.DatePeriodExtensions.b(o5);
        i2 = 0;
        o2 = null;
        i4 = 2;
        o4 = api.c1.n.F(o0, o1, o2, i4, o2);
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = api.V2.StatisticsViewModel.g(o0);
        o1 = api.g.DatePeriodExtensions.b(o5);
        o2 = ((api.c1.n) o0).I(o1);
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = api.V2.StatisticsViewModel.e(o0);
        o1 = ((api.V2.StatisticsViewModel$u) self).e;
        o6 = api.V2.StatisticsViewModel.h(o1);
        o6 = ((api.j1.UiSettingsManager) o6).n3();
        o7 = ((api.V2.StatisticsViewModel$u) self).e;
        o7 = api.V2.StatisticsViewModel.h(o7);
        o7 = ((api.j1.UiSettingsManager) o7).V1();
        o8 = ((api.V2.StatisticsViewModel$u) self).e;
        o8 = api.V2.StatisticsViewModel.h(o8);
        o8 = ((api.j1.UiSettingsManager) o8).s();
        o9 = ((api.V2.StatisticsViewModel$u) self).e;
        o9 = api.V2.StatisticsViewModel.h(o9);
        o9 = ((api.j1.UiSettingsManager) o9).d1();
        o10 = ((api.V2.StatisticsViewModel$u) self).e;
        o10 = api.V2.StatisticsViewModel.h(o10);
        o10 = ((api.j1.UiSettingsManager) o10).q0();
        o1 = api.V2.StatisticsViewModel.c(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, Double.longBitsToDouble(l11));
        ((api.C5.OptionalHolder) o0).e(o1);
        o0 = ((api.V2.StatisticsViewModel$u) self).e;
        o0 = ((api.V2.StatisticsViewModel) o0).getConfigurationLiveData();
        o1 = ((api.V2.StatisticsViewModel$u) self).e;
        o1 = api.V2.StatisticsViewModel.e(o1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
