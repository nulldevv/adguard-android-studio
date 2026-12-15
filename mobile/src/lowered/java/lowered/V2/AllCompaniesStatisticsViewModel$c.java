package lowered.V2;

/** AllCompaniesStatisticsViewModel.kt (V2.b$c) */
public final class AllCompaniesStatisticsViewModel$c {
    /** LV2/b; */
    public Object e;
    public String i;

    /** <init>(LV2/b;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.V2.AllCompaniesStatisticsViewModel$c) self).e = arg1;
        ((api.V2.AllCompaniesStatisticsViewModel$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.AllCompaniesStatisticsViewModel$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o14 = null;
        int i5 = 0, i6 = 0;
        long l10 = 0L, l12 = 0L, l14 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o1 = api.V2.AllCompaniesStatisticsViewModel.d(o1);
                    o1 = ((api.j1.UiSettingsManager) o1).F2();
                    o2 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o2 = api.V2.AllCompaniesStatisticsViewModel.d(o2);
                    o2 = ((api.j1.UiSettingsManager) o2).d1();
                    o3 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o3 = api.V2.AllCompaniesStatisticsViewModel.c(o3);
                    o4 = api.g.DatePeriodExtensions.b(o1);
                    o5 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).i;
                    o3 = ((api.c1.n) o3).E(o4, o5);
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.AggregatedCompanyStatistics.class);
                    o7 = api.V2.AllCompaniesStatisticsViewModel.a(o5);
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) o7).c(o4, o6);
                    block = 1; continue;
                case 3:
                    o3 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o3 = api.V2.AllCompaniesStatisticsViewModel.a(o3);
                    o4 = ((api.java.util.HashMap) o4).values();
                    o5 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o3 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o3).j(o4, o2);
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o3, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o5 = bridge.Runtime.cast(o5, api.W2.SimplifiedCompanyStatisticsData.class);
                    o14 = api.V2.AllCompaniesStatisticsViewModel$a.$allocate();
                    o7 = ((api.W2.SimplifiedCompanyStatisticsData) o5).e();
                    o8 = ((api.W2.SimplifiedCompanyStatisticsData) o5).c();
                    o9 = ((api.W2.SimplifiedCompanyStatisticsData) o5).d();
                    l10 = ((api.W2.SimplifiedCompanyStatisticsData) o5).a();
                    l12 = ((api.W2.SimplifiedCompanyStatisticsData) o5).b();
                    l15 = ((api.W2.SimplifiedCompanyStatisticsData) o5).f();
                    o6 = o14;
                    o5 = o14;
                    l14 = l15;
                    ((api.V2.AllCompaniesStatisticsViewModel$a) o6).$init(o7, o8, o9, l10, l12, l14);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 4; continue;
                case 6:
                    o3 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o3 = api.V2.AllCompaniesStatisticsViewModel.b(o3);
                    o5 = api.V2.AllCompaniesStatisticsViewModel$b.$allocate();
                    ((api.V2.AllCompaniesStatisticsViewModel$b) o5).$init(o4, o1, o2);
                    ((api.C5.OptionalHolder) o3).e(o5);
                    o1 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o1 = ((api.V2.AllCompaniesStatisticsViewModel) o1).e();
                    o2 = ((api.V2.AllCompaniesStatisticsViewModel$c) o0).e;
                    o2 = api.V2.AllCompaniesStatisticsViewModel.b(o2);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }
}
