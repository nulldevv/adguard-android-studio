package lowered.V2;

/** AllDomainsStatisticsViewModel.kt (V2.c$b) */
public final class AllDomainsStatisticsViewModel$b {
    /** LV2/c; */
    public Object e;
    public String i;

    /** <init>(LV2/c;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.V2.AllDomainsStatisticsViewModel$b) self).e = arg1;
        ((api.V2.AllDomainsStatisticsViewModel$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.AllDomainsStatisticsViewModel$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.V2.AllDomainsStatisticsViewModel$b) self).e;
        o0 = api.V2.AllDomainsStatisticsViewModel.c(o0);
        o0 = ((api.j1.UiSettingsManager) o0).F2();
        o1 = ((api.V2.AllDomainsStatisticsViewModel$b) self).e;
        o1 = api.V2.AllDomainsStatisticsViewModel.c(o1);
        o1 = ((api.j1.UiSettingsManager) o1).a1();
        o2 = ((api.V2.AllDomainsStatisticsViewModel$b) self).e;
        o2 = api.V2.AllDomainsStatisticsViewModel.b(o2);
        o3 = api.g.DatePeriodExtensions.b(o0);
        o4 = ((api.V2.AllDomainsStatisticsViewModel$b) self).i;
        o2 = ((api.c1.n) o2).W(o3, o4);
        o2 = ((api.java.util.Map) o2).values();
        o3 = api.V2.Comparisons$b$b$c$b$b.$allocate();
        ((api.V2.Comparisons$b$b$c$b$b) o3).$init(o1);
        o2 = api.f7.q.S0(o2, o3);
        o3 = ((api.V2.AllDomainsStatisticsViewModel$b) self).e;
        o3 = api.V2.AllDomainsStatisticsViewModel.a(o3);
        o4 = api.V2.AllDomainsStatisticsViewModel$a.$allocate();
        o5 = ((api.V2.AllDomainsStatisticsViewModel$b) self).i;
        ((api.V2.AllDomainsStatisticsViewModel$a) o4).$init(o5, o0, o1, o2);
        ((api.C5.OptionalHolder) o3).e(o4);
        o0 = ((api.V2.AllDomainsStatisticsViewModel$b) self).e;
        o0 = ((api.V2.AllDomainsStatisticsViewModel) o0).d();
        o1 = ((api.V2.AllDomainsStatisticsViewModel$b) self).e;
        o1 = api.V2.AllDomainsStatisticsViewModel.a(o1);
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }
}
