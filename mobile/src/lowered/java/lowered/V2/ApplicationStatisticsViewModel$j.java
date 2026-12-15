package lowered.V2;

/** ApplicationStatisticsViewModel.kt (V2.e$j) */
public final class ApplicationStatisticsViewModel$j {
    /** LV2/e; */
    public Object e;
    public String i;

    /** <init>(LV2/e;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.V2.ApplicationStatisticsViewModel$j) self).e = arg1;
        ((api.V2.ApplicationStatisticsViewModel$j) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.ApplicationStatisticsViewModel$j) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l2 = 0L, l6 = 0L, l8 = 0L, l9 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o0 = api.V2.ApplicationStatisticsViewModel.h(o0);
                    o5 = ((api.j1.UiSettingsManager) o0).F2();
                    o0 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o0 = api.V2.ApplicationStatisticsViewModel.b(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    o0 = api.h.ManagedAppsProvider$a.a(o0, i1, i2, o3);
                    o1 = ((api.V2.ApplicationStatisticsViewModel$j) self).i;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = ((api.h.AppsProvider$d) o4).b();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o1);
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    o3 = o2;
                case 4:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o1 = api.V2.ApplicationStatisticsViewModel.c(o0);
                    ((api.C5.OptionalHolder) o1).d();
                    o1 = ((api.V2.ApplicationStatisticsViewModel) o0).getConfigurationLiveData();
                    o0 = api.V2.ApplicationStatisticsViewModel.c(o0);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
                case 6:
                    o1 = api.V2.ApplicationStatisticsViewModel$b.$allocate();
                    ((api.V2.ApplicationStatisticsViewModel$b) o1).$init();
                    o0 = api.C5.Holder.$allocate();
                    l2 = api.java.lang.System.currentTimeMillis();
                    o2 = api.java.lang.Long.valueOf(l2);
                    ((api.C5.Holder) o0).$init(o2);
                    o2 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o2 = api.V2.ApplicationStatisticsViewModel.f(o2);
                    o3 = api.g.DatePeriodExtensions.b(o5);
                    o6 = ((api.V2.ApplicationStatisticsViewModel$j) self).i;
                    o2 = ((api.c1.n) o2).T(o3, o6);
                    l6 = ((api.c1.ApplicationStatistics) o2).f();
                    o3 = api.java.lang.Long.valueOf(l6);
                    ((api.C5.Holder) o0).b(o3);
                    o3 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getBundleForRequests();
                    o6 = ((api.c1.ApplicationStatistics) o2).a();
                    l6 = ((api.c1.Statistics3) o6).a();
                    ((api.V2.ApplicationStatisticsViewModel$e) o3).d(l6);
                    o6 = ((api.c1.ApplicationStatistics) o2).a();
                    l6 = ((api.c1.Statistics3) o6).b();
                    ((api.V2.ApplicationStatisticsViewModel$e) o3).e(l6);
                    o6 = ((api.c1.ApplicationStatistics) o2).a();
                    l6 = ((api.c1.Statistics3) o6).c();
                    ((api.V2.ApplicationStatisticsViewModel$e) o3).f(l6);
                    o3 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getBundleForDataUsage();
                    o6 = ((api.c1.ApplicationStatistics) o2).e();
                    l6 = ((api.c1.Statistics3) o6).a();
                    ((api.V2.ApplicationStatisticsViewModel$c) o3).e(l6);
                    o6 = ((api.c1.ApplicationStatistics) o2).e();
                    l6 = ((api.c1.Statistics3) o6).b();
                    ((api.V2.ApplicationStatisticsViewModel$c) o3).f(l6);
                    o6 = ((api.c1.ApplicationStatistics) o2).e();
                    l6 = ((api.c1.Statistics3) o6).c();
                    ((api.V2.ApplicationStatisticsViewModel$c) o3).d(l6);
                    o3 = ((api.c1.ApplicationStatistics) o2).b();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.LongPoints3.class);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForRequestsBlockedAds();
                    l8 = ((api.c1.LongPoints3) o6).a();
                    l10 = ((api.c1.LongPoints3) o6).b();
                    api.W2.ChartPoints.a(o7, l8, l10);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForRequestsBlockedTrackers();
                    l8 = ((api.c1.LongPoints3) o6).a();
                    l10 = ((api.c1.LongPoints3) o6).c();
                    api.W2.ChartPoints.a(o7, l8, l10);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForRequestsTotalRequests();
                    l8 = ((api.c1.LongPoints3) o6).a();
                    l10 = ((api.c1.LongPoints3) o6).d();
                    api.W2.ChartPoints.a(o7, l8, l10);
                    block = 7; continue;
                case 9:
                    o3 = ((api.c1.ApplicationStatistics) o2).c();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 10:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.c1.LongPoints3.class);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForDataUsageSaved();
                    l8 = ((api.c1.LongPoints3) o6).a();
                    l10 = ((api.c1.LongPoints3) o6).b();
                    api.W2.ChartPoints.a(o7, l8, l10);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForDataUsageReceived();
                    l8 = ((api.c1.LongPoints3) o6).a();
                    l10 = ((api.c1.LongPoints3) o6).c();
                    api.W2.ChartPoints.a(o7, l8, l10);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForDataUsageSent();
                    l8 = ((api.c1.LongPoints3) o6).a();
                    l10 = ((api.c1.LongPoints3) o6).d();
                    api.W2.ChartPoints.a(o7, l8, l10);
                    block = 10; continue;
                case 12:
                    l6 = api.java.lang.System.currentTimeMillis();
                    o8 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForRequestsBlockedAds();
                    o9 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForRequestsBlockedTrackers();
                    o10 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForRequestsTotalRequests();
                    o11 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForDataUsageSaved();
                    o12 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForDataUsageSent();
                    o13 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getChartPointsForDataUsageReceived();
                    o3 = new api.java.util.HashMap[] {(api.java.util.HashMap) o8, (api.java.util.HashMap) o9, (api.java.util.HashMap) o10, (api.java.util.HashMap) o11, (api.java.util.HashMap) o12, (api.java.util.HashMap) o13};
                    o3 = api.f7.q.p(o3);
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 13:
                    i8 = ((api.java.util.Iterator) o3).hasNext();
                    if (i8 == 0) { block = 16; continue; }
                case 14:
                    o8 = ((api.java.util.Iterator) o3).next();
                    o8 = bridge.Runtime.cast(o8, api.java.util.HashMap.class);
                    i9 = ((api.java.util.HashMap) o8).size();
                    i10 = 2;
                    if (i9 >= i10) { block = 13; continue; }
                case 15:
                    l9 = 0L;
                    api.W2.ChartPoints.a(o8, l6, l9);
                    block = 13; continue;
                case 16:
                    o2 = ((api.c1.ApplicationStatistics) o2).d();
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 17:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o3).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.c1.CompanyRequestsStatisticsData.class);
                    o7 = ((api.V2.ApplicationStatisticsViewModel$b) o1).getBundleForCompanyStatisticsData();
                    ((api.java.util.Map) o7).put(o6, o3);
                    block = 17; continue;
                case 19:
                    o2 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    l6 = ((api.java.lang.Number) o0).longValue();
                    o6 = api.V2.ApplicationStatisticsViewModel.g(o2, o5, l6);
                    o0 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    i2 = ((api.h.AppsProvider$d) o4).c();
                    o7 = api.V2.ApplicationStatisticsViewModel.a(o0, i2);
                    o0 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o0 = api.V2.ApplicationStatisticsViewModel.c(o0);
                    o2 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o2 = api.V2.ApplicationStatisticsViewModel.d(o2);
                    o3 = ((api.V2.ApplicationStatisticsViewModel$j) self).i;
                    o1 = ((api.V2.ApplicationStatisticsViewModel$b) o1).a(o2, o3, o4, o5, o6, o7);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    o0 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o0 = ((api.V2.ApplicationStatisticsViewModel) o0).getConfigurationLiveData();
                    o1 = ((api.V2.ApplicationStatisticsViewModel$j) self).e;
                    o1 = api.V2.ApplicationStatisticsViewModel.c(o1);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
