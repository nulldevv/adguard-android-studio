package lowered.V2;

/** AllApplicationsStatisticsViewModel.kt (V2.a$c) */
public final class AllApplicationsStatisticsViewModel$c {
    /** LV2/a; */
    public Object e;

    /** <init>(LV2/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.V2.AllApplicationsStatisticsViewModel$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.AllApplicationsStatisticsViewModel$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o14 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o0 = api.V2.AllApplicationsStatisticsViewModel.e(o0);
                    o0 = ((api.j1.UiSettingsManager) o0).F2();
                    o1 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o1 = api.V2.AllApplicationsStatisticsViewModel.e(o1);
                    o1 = ((api.j1.UiSettingsManager) o1).s();
                    o2 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o2 = api.V2.AllApplicationsStatisticsViewModel.a(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.AppsProvider) o2).a(i3);
                    o3 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o3 = api.V2.AllApplicationsStatisticsViewModel.d(o3);
                    o4 = api.g.DatePeriodExtensions.b(o0);
                    o3 = ((api.c1.n) o3).D(o4);
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.AggregatedAppStatistics.class);
                    o7 = api.V2.AllApplicationsStatisticsViewModel.b(o5);
                    ((api.W2.AppsAndCompaniesStatisticsAssistant) o7).b(o4, o6, o2);
                    block = 1; continue;
                case 3:
                    o2 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o2 = api.V2.AllApplicationsStatisticsViewModel.b(o2);
                    o3 = ((api.java.util.HashMap) o4).values();
                    o4 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o2 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o2).i(o3, o1);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o2, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.W2.AppStatisticsData.class);
                    o14 = api.V2.AllApplicationsStatisticsViewModel$a.$allocate();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o6 = ((api.h.AppsProvider$d) o5).b();
                    o5 = ((api.W2.AppStatisticsData) o4).b();
                    o7 = ((api.h.AppsProvider$d) o5).a();
                    l8 = ((api.W2.AppStatisticsData) o4).a();
                    l10 = ((api.W2.AppStatisticsData) o4).d();
                    l12 = ((api.W2.AppStatisticsData) o4).c();
                    o5 = o14;
                    ((api.V2.AllApplicationsStatisticsViewModel$a) o5).$init(o6, o7, l8, l10, l12);
                    ((api.java.util.Collection) o3).add(o14);
                    block = 4; continue;
                case 6:
                    o2 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o2 = api.V2.AllApplicationsStatisticsViewModel.c(o2);
                    o4 = api.V2.AllApplicationsStatisticsViewModel$b.$allocate();
                    ((api.V2.AllApplicationsStatisticsViewModel$b) o4).$init(o3, o0, o1);
                    ((api.C5.OptionalHolder) o2).e(o4);
                    o0 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o0 = ((api.V2.AllApplicationsStatisticsViewModel) o0).f();
                    o1 = ((api.V2.AllApplicationsStatisticsViewModel$c) self).e;
                    o1 = api.V2.AllApplicationsStatisticsViewModel.c(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
