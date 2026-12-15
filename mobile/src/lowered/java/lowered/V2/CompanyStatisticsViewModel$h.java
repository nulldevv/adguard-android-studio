package lowered.V2;

/** CompanyStatisticsViewModel.kt (V2.f$h) */
public final class CompanyStatisticsViewModel$h {
    /** LV2/f; */
    public Object e;
    public String i;

    /** <init>(LV2/f;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.V2.CompanyStatisticsViewModel$h) self).e = arg1;
        ((api.V2.CompanyStatisticsViewModel$h) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.V2.CompanyStatisticsViewModel$h.c(arg1, arg2, arg3);
        return;
    }

    /** b(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.V2.CompanyStatisticsViewModel$h.d(arg1, arg2, arg3);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** d(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.V2.CompanyStatisticsViewModel$h) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i4 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l5 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l12 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o1 = api.V2.CompanyStatisticsViewModel.h(o1);
                    o3 = ((api.j1.UiSettingsManager) o1).F2();
                    o1 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o1 = api.V2.CompanyStatisticsViewModel.h(o1);
                    o7 = ((api.j1.UiSettingsManager) o1).c0();
                    o1 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o1 = api.V2.CompanyStatisticsViewModel.a(o1);
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.AppsProvider) o1).a(i2);
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    i2 = api.f7.L.d(i2);
                    i4 = 16;
                    i2 = api.z7.l.c(i2, i4);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                    o5 = ((api.h.AppsProvider$d) o5).b();
                    ((api.java.util.Map) o4).put(o5, o2);
                    block = 1; continue;
                case 3:
                    o1 = api.C5.Holder.$allocate();
                    l5 = api.java.lang.System.currentTimeMillis();
                    o2 = api.java.lang.Long.valueOf(l5);
                    ((api.C5.Holder) o1).$init(o2);
                    o2 = api.V2.CompanyStatisticsViewModel$a.$allocate();
                    o5 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    ((api.V2.CompanyStatisticsViewModel$a) o2).$init(o5);
                    o5 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o5 = api.V2.CompanyStatisticsViewModel.b(o5);
                    o6 = ((api.V2.CompanyStatisticsViewModel$h) o0).i;
                    o5 = ((api.W2.AppsAndCompaniesStatisticsAssistant) o5).e(o6);
                    o6 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o6 = api.V2.CompanyStatisticsViewModel.g(o6);
                    o8 = api.g.DatePeriodExtensions.b(o3);
                    o9 = ((api.V2.CompanyStatisticsViewModel$h) o0).i;
                    o10 = api.W2.NetworkTypeForUI.a(o7);
                    o6 = ((api.c1.n) o6).U(o8, o9, o10);
                    l8 = ((api.c1.CompanyStatistics) o6).g();
                    o8 = api.java.lang.Long.valueOf(l8);
                    ((api.C5.Holder) o1).b(o8);
                    o8 = ((api.V2.CompanyStatisticsViewModel$a) o2).e();
                    o9 = ((api.c1.CompanyStatistics) o6).a();
                    l9 = ((api.c1.Statistics3) o9).a();
                    ((api.V2.CompanyStatisticsViewModel$d) o8).d(l9);
                    o9 = ((api.c1.CompanyStatistics) o6).a();
                    l9 = ((api.c1.Statistics3) o9).b();
                    ((api.V2.CompanyStatisticsViewModel$d) o8).e(l9);
                    o9 = ((api.c1.CompanyStatistics) o6).a();
                    l9 = ((api.c1.Statistics3) o9).c();
                    ((api.V2.CompanyStatisticsViewModel$d) o8).f(l9);
                    o8 = ((api.V2.CompanyStatisticsViewModel$a) o2).d();
                    o9 = ((api.c1.CompanyStatistics) o6).e();
                    l9 = ((api.c1.Statistics3) o9).a();
                    ((api.V2.CompanyStatisticsViewModel$b) o8).e(l9);
                    o9 = ((api.c1.CompanyStatistics) o6).e();
                    l9 = ((api.c1.Statistics3) o9).b();
                    ((api.V2.CompanyStatisticsViewModel$b) o8).f(l9);
                    o9 = ((api.c1.CompanyStatistics) o6).e();
                    l9 = ((api.c1.Statistics3) o9).c();
                    ((api.V2.CompanyStatisticsViewModel$b) o8).d(l9);
                    o8 = ((api.c1.CompanyStatistics) o6).c();
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 4:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 6; continue; }
                case 5:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.c1.LongPoints3.class);
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).i();
                    l11 = ((api.c1.LongPoints3) o9).a();
                    l13 = ((api.c1.LongPoints3) o9).b();
                    api.W2.ChartPoints.a(o10, l11, l13);
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).j();
                    l11 = ((api.c1.LongPoints3) o9).a();
                    l13 = ((api.c1.LongPoints3) o9).c();
                    api.W2.ChartPoints.a(o10, l11, l13);
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).k();
                    l11 = ((api.c1.LongPoints3) o9).a();
                    l13 = ((api.c1.LongPoints3) o9).d();
                    api.W2.ChartPoints.a(o10, l11, l13);
                    block = 4; continue;
                case 6:
                    o8 = ((api.c1.CompanyStatistics) o6).d();
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 7:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 9; continue; }
                case 8:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.c1.LongPoints3.class);
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).g();
                    l11 = ((api.c1.LongPoints3) o9).a();
                    l13 = ((api.c1.LongPoints3) o9).b();
                    api.W2.ChartPoints.a(o10, l11, l13);
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).h();
                    l11 = ((api.c1.LongPoints3) o9).a();
                    l13 = ((api.c1.LongPoints3) o9).c();
                    api.W2.ChartPoints.a(o10, l11, l13);
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).f();
                    l11 = ((api.c1.LongPoints3) o9).a();
                    l13 = ((api.c1.LongPoints3) o9).d();
                    api.W2.ChartPoints.a(o10, l11, l13);
                    block = 7; continue;
                case 9:
                    l8 = api.java.lang.System.currentTimeMillis();
                    o10 = ((api.V2.CompanyStatisticsViewModel$a) o2).i();
                    o11 = ((api.V2.CompanyStatisticsViewModel$a) o2).j();
                    o12 = ((api.V2.CompanyStatisticsViewModel$a) o2).k();
                    o13 = ((api.V2.CompanyStatisticsViewModel$a) o2).g();
                    o14 = ((api.V2.CompanyStatisticsViewModel$a) o2).h();
                    o15 = ((api.V2.CompanyStatisticsViewModel$a) o2).f();
                    o10 = new api.java.util.HashMap[] {(api.java.util.HashMap) o10, (api.java.util.HashMap) o11, (api.java.util.HashMap) o12, (api.java.util.HashMap) o13, (api.java.util.HashMap) o14, (api.java.util.HashMap) o15};
                    o10 = api.f7.q.p(o10);
                    o10 = ((api.java.lang.Iterable) o10).iterator();
                case 10:
                    i11 = ((api.java.util.Iterator) o10).hasNext();
                    if (i11 == 0) { block = 13; continue; }
                case 11:
                    o11 = ((api.java.util.Iterator) o10).next();
                    o11 = bridge.Runtime.cast(o11, api.java.util.HashMap.class);
                    i12 = ((api.java.util.HashMap) o11).size();
                    i13 = 2;
                    if (i12 >= i13) { block = 10; continue; }
                case 12:
                    l12 = 0L;
                    api.W2.ChartPoints.a(o11, l8, l12);
                    block = 10; continue;
                case 13:
                    o8 = ((api.c1.CompanyStatistics) o6).b();
                    o9 = api.V2.CompanyStatisticsViewModel$h$a.$allocate();
                    ((api.V2.CompanyStatisticsViewModel$h$a) o9).$init(o4, o2);
                    o4 = api.V2.g.$allocate();
                    ((api.V2.g) o4).$init(o9);
                    ((api.java.util.HashMap) o8).forEach(o4);
                    o4 = ((api.c1.CompanyStatistics) o6).f();
                    o6 = api.V2.CompanyStatisticsViewModel$h$b.$allocate();
                    ((api.V2.CompanyStatisticsViewModel$h$b) o6).$init(o2);
                    o8 = api.V2.h.$allocate();
                    ((api.V2.h) o8).$init(o6);
                    ((api.java.util.Map) o4).forEach(o8);
                    o4 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    l8 = ((api.java.lang.Number) o1).longValue();
                    o1 = api.V2.CompanyStatisticsViewModel.d(o4, o3, l8);
                    o4 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o4 = api.V2.CompanyStatisticsViewModel.f(o4);
                    o4 = ((api.F5.Localization) o4).a();
                    o6 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o6 = api.V2.CompanyStatisticsViewModel.c(o6);
                    if (o5 == null) { block = 15; continue; }
                case 14:
                    o8 = ((api.t1.Company) o5).b();
                    block = 16; continue;
                case 15:
                    i8 = 0;
                    o8 = null;
                case 16:
                    o9 = ((api.F5.LocaleInfo) o4).c();
                    o4 = ((api.F5.LocaleInfo) o4).a();
                    o6 = ((api.z1.CompaniesDataProvider) o6).e(o8, o9, o4);
                    o4 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o4 = api.V2.CompanyStatisticsViewModel.h(o4);
                    o8 = ((api.j1.UiSettingsManager) o4).n();
                    o4 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o4 = api.V2.CompanyStatisticsViewModel.h(o4);
                    o9 = ((api.j1.UiSettingsManager) o4).r();
                    o4 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o10 = api.V2.CompanyStatisticsViewModel.e(o4);
                    if (o5 != null) { block = 18; continue; }
                case 17:
                    o11 = api.t1.Company.g;
                    o13 = ((api.V2.CompanyStatisticsViewModel$h) o0).i;
                    i15 = 4;
                    i16 = 0;
                    o16 = null;
                    i14 = 0;
                    o14 = null;
                    o12 = o13;
                    o4 = api.t1.Company$a.b(o11, o12, o13, o14, i15, o16);
                    block = 19; continue;
                case 18:
                    o4 = o5;
                case 19:
                    o5 = o1;
                    o1 = ((api.V2.CompanyStatisticsViewModel$a) o2).a(o3, o4, o5, o6, o7, o8, o9);
                    ((api.C5.OptionalHolder) o10).e(o1);
                    o1 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o1 = ((api.V2.CompanyStatisticsViewModel) o1).getConfigurationLiveData();
                    o2 = ((api.V2.CompanyStatisticsViewModel$h) o0).e;
                    o2 = api.V2.CompanyStatisticsViewModel.e(o2);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }
}
