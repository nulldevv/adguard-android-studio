package lowered.V2;

/** DomainStatisticsViewModel.kt (V2.j$h) */
public final class DomainStatisticsViewModel$h {
    /** LV2/j; */
    public Object e;
    public String i;
    public String j;

    /** <init>(LV2/j;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.V2.DomainStatisticsViewModel$h) self).e = arg1;
        ((api.V2.DomainStatisticsViewModel$h) self).i = arg2;
        ((api.V2.DomainStatisticsViewModel$h) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.DomainStatisticsViewModel$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o14 = null;
        int i3 = 0, i4 = 0, i7 = 0;
        long l5 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o1 = api.V2.DomainStatisticsViewModel.e(o1);
                    o1 = ((api.j1.UiSettingsManager) o1).F2();
                    o2 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o2 = api.V2.DomainStatisticsViewModel.a(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.h.AppsProvider) o2).a(i3);
                    i3 = 10;
                    i3 = api.f7.q.x(o2, i3);
                    i3 = api.f7.L.d(i3);
                    i4 = 16;
                    i3 = api.z7.l.c(i3, i4);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                    o5 = ((api.h.AppsProvider$d) o5).b();
                    ((api.java.util.Map) o4).put(o5, o3);
                    block = 1; continue;
                case 3:
                    o2 = api.V2.DomainStatisticsViewModel$a.$allocate();
                    ((api.V2.DomainStatisticsViewModel$a) o2).$init();
                    o3 = api.C5.Holder.$allocate();
                    l5 = api.java.lang.System.currentTimeMillis();
                    o5 = api.java.lang.Long.valueOf(l5);
                    ((api.C5.Holder) o3).$init(o5);
                    o5 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o5 = api.V2.DomainStatisticsViewModel.c(o5);
                    o6 = api.g.DatePeriodExtensions.b(o1);
                    o7 = ((api.V2.DomainStatisticsViewModel$h) o0).i;
                    o5 = ((api.c1.n) o5).V(o6, o7);
                    l6 = ((api.c1.DomainStatistics) o5).f();
                    o6 = api.java.lang.Long.valueOf(l6);
                    ((api.C5.Holder) o3).b(o6);
                    o6 = ((api.V2.DomainStatisticsViewModel$a) o2).e();
                    o7 = ((api.c1.DomainStatistics) o5).a();
                    l7 = ((api.c1.Statistics3) o7).a();
                    ((api.V2.DomainStatisticsViewModel$d) o6).d(l7);
                    o7 = ((api.c1.DomainStatistics) o5).a();
                    l7 = ((api.c1.Statistics3) o7).b();
                    ((api.V2.DomainStatisticsViewModel$d) o6).e(l7);
                    o7 = ((api.c1.DomainStatistics) o5).a();
                    l7 = ((api.c1.Statistics3) o7).c();
                    ((api.V2.DomainStatisticsViewModel$d) o6).f(l7);
                    o6 = ((api.V2.DomainStatisticsViewModel$a) o2).d();
                    o7 = ((api.c1.DomainStatistics) o5).e();
                    l7 = ((api.c1.Statistics3) o7).a();
                    ((api.V2.DomainStatisticsViewModel$b) o6).e(l7);
                    o7 = ((api.c1.DomainStatistics) o5).e();
                    l7 = ((api.c1.Statistics3) o7).b();
                    ((api.V2.DomainStatisticsViewModel$b) o6).f(l7);
                    o7 = ((api.c1.DomainStatistics) o5).e();
                    l7 = ((api.c1.Statistics3) o7).c();
                    ((api.V2.DomainStatisticsViewModel$b) o6).d(l7);
                    o6 = ((api.c1.DomainStatistics) o5).c();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 4:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.LongPoints3.class);
                    o8 = ((api.V2.DomainStatisticsViewModel$a) o2).i();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).b();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.DomainStatisticsViewModel$a) o2).j();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).c();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.DomainStatisticsViewModel$a) o2).k();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).d();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    block = 4; continue;
                case 6:
                    o6 = ((api.c1.DomainStatistics) o5).d();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 7:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 9; continue; }
                case 8:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.c1.LongPoints3.class);
                    o8 = ((api.V2.DomainStatisticsViewModel$a) o2).g();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).b();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.DomainStatisticsViewModel$a) o2).h();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).c();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    o8 = ((api.V2.DomainStatisticsViewModel$a) o2).f();
                    l9 = ((api.c1.LongPoints3) o7).a();
                    o9 = api.java.lang.Long.valueOf(l9);
                    o10 = api.m5.Points$k.$allocate();
                    l11 = ((api.c1.LongPoints3) o7).a();
                    l13 = ((api.c1.LongPoints3) o7).d();
                    ((api.m5.Points$k) o10).$init(l11, l13);
                    ((api.java.util.Map) o8).put(o9, o10);
                    block = 7; continue;
                case 9:
                    o6 = ((api.c1.DomainStatistics) o5).b();
                    o6 = ((api.java.util.Map) o6).entrySet();
                    o6 = ((api.java.util.Set) o6).iterator();
                case 10:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 11:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o7).getKey();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.c1.AppRequestsStatisticsData.class);
                    o9 = ((api.java.util.Map) o4).get(o8);
                    o11 = o9;
                    o11 = bridge.Runtime.cast(o11, api.h.AppsProvider$d.class);
                    if (o11 != null) { block = 13; continue; }
                case 12:
                    block = 10; continue;
                case 13:
                    o9 = ((api.V2.DomainStatisticsViewModel$a) o2).c();
                    o14 = api.W2.AppStatisticsData.$allocate();
                    l12 = ((api.c1.AppRequestsStatisticsData) o7).a();
                    l15 = ((api.c1.AppRequestsStatisticsData) o7).c();
                    l17 = ((api.c1.AppRequestsStatisticsData) o7).b();
                    o10 = o14;
                    o7 = o14;
                    l14 = l15;
                    l16 = l17;
                    ((api.W2.AppStatisticsData) o10).$init(o11, l12, l14, l16);
                    ((api.java.util.Map) o9).put(o8, o7);
                    block = 10; continue;
                case 14:
                    o4 = ((api.V2.DomainStatisticsViewModel$a) o2).m();
                    o5 = ((api.c1.DomainStatistics) o5).g();
                    ((api.java.util.HashMap) o4).putAll(o5);
                    o4 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o3 = ((api.C5.Holder) o3).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l5 = ((api.java.lang.Number) o3).longValue();
                    o3 = api.V2.DomainStatisticsViewModel.d(o4, o1, l5);
                    o4 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o4 = api.V2.DomainStatisticsViewModel.b(o4);
                    o5 = ((api.V2.DomainStatisticsViewModel$h) o0).j;
                    o6 = ((api.V2.DomainStatisticsViewModel$h) o0).i;
                    o1 = ((api.V2.DomainStatisticsViewModel$a) o2).a(o5, o6, o1, o3);
                    ((api.C5.OptionalHolder) o4).e(o1);
                    o1 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o1 = ((api.V2.DomainStatisticsViewModel) o1).getConfigurationLiveData();
                    o2 = ((api.V2.DomainStatisticsViewModel$h) o0).e;
                    o2 = api.V2.DomainStatisticsViewModel.b(o2);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }
}
