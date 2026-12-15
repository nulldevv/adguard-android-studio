package lowered.o1;

/** CompaniesConfigurator.kt (o1.c) */
public final class CompaniesConfigurator {
    /** LW0/b; */
    public Object statisticsDataResolver;

    /** <init>(LW0/b;)V */
    public static void initialize(Object self, Object statisticsDataResolver) throws Throwable {
        Object o0 = null;
        o0 = "statisticsDataResolver";
        api.kotlin.jvm.internal.Intrinsics.f(statisticsDataResolver, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o1.CompaniesConfigurator) self).statisticsDataResolver = statisticsDataResolver;
        return;
    }

    /** a(Lk1/b;)Ljava/util/Map; */
    public static Object a(Object self, Object companiesJson) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (companiesJson == null) { block = 7; continue; }
                case 1:
                    o1 = ((api.k1.CompaniesJson) companiesJson).getTrackerDomains();
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = ((api.java.util.Map) o2).get(o3);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o5 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o5).$init();
                    ((api.java.util.Map) o2).put(o3, o5);
                case 6:
                    o5 = bridge.Runtime.cast(o5, api.java.util.HashSet.class);
                    ((api.java.util.HashSet) o5).add(o4);
                    block = 3; continue;
                case 7:
                    o2 = o0;
                case 8:
                    if (companiesJson == null) { block = 20; continue; }
                case 9:
                    companiesJson = ((api.k1.CompaniesJson) companiesJson).getTrackers();
                    if (companiesJson == null) { block = 20; continue; }
                case 10:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    companiesJson = ((api.java.util.Map) companiesJson).entrySet();
                    companiesJson = ((api.java.util.Set) companiesJson).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) companiesJson).hasNext();
                    if (i3 == 0) { block = 21; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) companiesJson).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.k1.CompaniesJson$b.class);
                    o12 = api.k1.Company.$allocate();
                    o7 = ((api.k1.CompaniesJson$b) o3).c();
                    o5 = ((api.k1.CompaniesJson$b) o3).d();
                    if (o5 != null) { block = 14; continue; }
                case 13:
                    o5 = "";
                case 14:
                    o8 = o5;
                    o5 = ((api.o1.CompaniesConfigurator) self).statisticsDataResolver;
                    i6 = ((api.k1.CompaniesJson$b) o3).a();
                    o9 = ((api.W0.StatisticsDataResolver) o5).b(i6);
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    o5 = ((api.java.util.HashMap) o2).get(o4);
                    o5 = bridge.Runtime.cast(o5, api.java.util.HashSet.class);
                    block = 17; continue;
                case 16:
                    o5 = o0;
                case 17:
                    if (o5 != null) { block = 19; continue; }
                case 18:
                    o5 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o5).$init();
                case 19:
                    o10 = o5;
                    o11 = ((api.k1.CompaniesJson$b) o3).b();
                    o5 = o12;
                    o6 = o4;
                    ((api.k1.Company) o5).$init(o6, o7, o8, o9, o10, o11);
                    ((api.java.util.Map) o1).put(o4, o12);
                    block = 11; continue;
                case 20:
                    o1 = api.n6.L.h();
                case 21:
                    return o1;
            }
        }
    }

    /** b(Lk1/b;)Ljava/util/List; */
    public static Object b(Object self, Object companiesJson) throws Throwable {
        companiesJson = ((api.o1.CompaniesConfigurator) self).a(companiesJson);
        companiesJson = ((api.java.util.Map) companiesJson).values();
        companiesJson = api.n6.q.Z0(companiesJson);
        return companiesJson;
    }
}
