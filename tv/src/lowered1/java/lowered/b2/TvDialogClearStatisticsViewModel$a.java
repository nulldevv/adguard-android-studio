package lowered.b2;

/** TvDialogClearStatisticsViewModel.kt (b2.m$a) */
public final class TvDialogClearStatisticsViewModel$a {
    /** Lb2/m; */
    public Object e;

    /** <init>(Lb2/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.b2.TvDialogClearStatisticsViewModel$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.b2.TvDialogClearStatisticsViewModel$a) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvDialogClearStatisticsViewModel$a) self).e;
        o0 = api.b2.TvDialogClearStatisticsViewModel.a(o0);
        ((api.n.BatteryManager) o0).h();
        o0 = ((api.b2.TvDialogClearStatisticsViewModel$a) self).e;
        o0 = api.b2.TvDialogClearStatisticsViewModel.c(o0);
        ((api.W0.d) o0).t();
        o0 = ((api.b2.TvDialogClearStatisticsViewModel$a) self).e;
        o0 = api.b2.TvDialogClearStatisticsViewModel.b(o0);
        ((api.E.FilteringLogManager) o0).d2();
        return;
    }
}
