package lowered.V2;

/** SubdomainStatisticsViewModel.kt (V2.n$h) */
public final class SubdomainStatisticsViewModel$h {
    /** LV2/n; */
    public Object e;
    public String i;
    public String j;
    public String k;

    /** <init>(LV2/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.V2.SubdomainStatisticsViewModel$h) self).e = arg1;
        ((api.V2.SubdomainStatisticsViewModel$h) self).i = arg2;
        ((api.V2.SubdomainStatisticsViewModel$h) self).j = arg3;
        ((api.V2.SubdomainStatisticsViewModel$h) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.SubdomainStatisticsViewModel$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o15 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        long l4 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o1 = api.V2.SubdomainStatisticsViewModel.e(o1);
                    o6 = ((api.j1.UiSettingsManager) o1).F2();
                    o1 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o1 = api.V2.SubdomainStatisticsViewModel.a(o1);
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.AppsProvider) o1).a(i2);
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    i2 = api.f7.L.d(i2);
                    i3 = 16;
                    i2 = api.z7.l.c(i2, i3);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = ((api.h.AppsProvider$d) o4).b();
                    ((api.java.util.Map) o3).put(o4, o2);
                    block = 1; continue;
                case 3:
                    o2 = api.V2.SubdomainStatisticsViewModel$a.$allocate();
                    ((api.V2.SubdomainStatisticsViewModel$a) o2).$init();
                    o1 = api.C5.Holder.$allocate();
                    l4 = api.java.lang.System.currentTimeMillis();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.C5.Holder) o1).$init(o4);
                    o4 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o4 = api.V2.SubdomainStatisticsViewModel.c(o4);
                    o5 = api.g.DatePeriodExtensions.b(o6);
                    o7 = ((api.V2.SubdomainStatisticsViewModel$h) o0).i;
                    o4 = ((api.c1.n) o4).X(o5, o7);
                    l7 = ((api.c1.SubdomainStatistics) o4).f();
                    o5 = api.java.lang.Long.valueOf(l7);
                    ((api.C5.Holder) o1).b(o5);
                    o5 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForRequests();
                    o7 = ((api.c1.SubdomainStatistics) o4).a();
                    l7 = ((api.c1.Statistics3) o7).a();
                    ((api.V2.SubdomainStatisticsViewModel$d) o5).d(l7);
                    o5 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForRequests();
                    o7 = ((api.c1.SubdomainStatistics) o4).a();
                    l7 = ((api.c1.Statistics3) o7).b();
                    ((api.V2.SubdomainStatisticsViewModel$d) o5).e(l7);
                    o5 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForRequests();
                    o7 = ((api.c1.SubdomainStatistics) o4).a();
                    l7 = ((api.c1.Statistics3) o7).c();
                    ((api.V2.SubdomainStatisticsViewModel$d) o5).f(l7);
                    o5 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForDataUsage();
                    o7 = ((api.c1.SubdomainStatistics) o4).e();
                    l7 = ((api.c1.Statistics3) o7).a();
                    ((api.V2.SubdomainStatisticsViewModel$b) o5).e(l7);
                    o5 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForDataUsage();
                    o7 = ((api.c1.SubdomainStatistics) o4).e();
                    l7 = ((api.c1.Statistics3) o7).b();
                    ((api.V2.SubdomainStatisticsViewModel$b) o5).f(l7);
                    o5 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForDataUsage();
                    o7 = ((api.c1.SubdomainStatistics) o4).e();
                    l7 = ((api.c1.Statistics3) o7).c();
                    ((api.V2.SubdomainStatisticsViewModel$b) o5).d(l7);
                    o5 = ((api.c1.SubdomainStatistics) o4).c();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.LongPoints3.class);
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getChartPointsForRequestsBlockedAds();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).b();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getChartPointsForRequestsBlockedTrackers();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).c();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getChartPointsForRequestsTotalRequests();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).d();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    block = 4; continue;
                case 6:
                    o5 = ((api.c1.SubdomainStatistics) o4).d();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o5).hasNext();
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o5).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.LongPoints3.class);
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getChartPointsForDataUsageSaved();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).b();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getChartPointsForDataUsageSent();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).c();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getChartPointsForDataUsageReceived();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).d();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    block = 7; continue;
                case 9:
                    o4 = ((api.c1.SubdomainStatistics) o4).b();
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 10:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 14; continue; }
                case 11:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o5).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.c1.AppRequestsStatisticsData.class);
                    o8 = ((api.java.util.Map) o3).get(o7);
                    o10 = o8;
                    o10 = bridge.Runtime.cast(o10, api.h.AppsProvider$d.class);
                    if (o10 != null) { block = 13; continue; }
                case 12:
                    block = 10; continue;
                case 13:
                    o8 = ((api.V2.SubdomainStatisticsViewModel$a) o2).getBundleForAppStatisticsData();
                    o15 = api.W2.AppStatisticsData.$allocate();
                    l11 = ((api.c1.AppRequestsStatisticsData) o5).a();
                    l13 = ((api.c1.AppRequestsStatisticsData) o5).c();
                    l16 = ((api.c1.AppRequestsStatisticsData) o5).b();
                    o9 = o15;
                    o5 = o15;
                    l15 = l16;
                    ((api.W2.AppStatisticsData) o9).$init(o10, l11, l13, l15);
                    ((api.java.util.Map) o8).put(o7, o5);
                    block = 10; continue;
                case 14:
                    o3 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    l4 = ((api.java.lang.Number) o1).longValue();
                    o7 = api.V2.SubdomainStatisticsViewModel.d(o3, o6, l4);
                    o1 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o1 = api.V2.SubdomainStatisticsViewModel.b(o1);
                    o3 = ((api.V2.SubdomainStatisticsViewModel$h) o0).j;
                    o4 = ((api.V2.SubdomainStatisticsViewModel$h) o0).k;
                    o5 = ((api.V2.SubdomainStatisticsViewModel$h) o0).i;
                    o2 = ((api.V2.SubdomainStatisticsViewModel$a) o2).a(o3, o4, o5, o6, o7);
                    ((api.C5.OptionalHolder) o1).e(o2);
                    o1 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o1 = ((api.V2.SubdomainStatisticsViewModel) o1).getConfigurationLiveData();
                    o2 = ((api.V2.SubdomainStatisticsViewModel$h) o0).e;
                    o2 = api.V2.SubdomainStatisticsViewModel.b(o2);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }
}
