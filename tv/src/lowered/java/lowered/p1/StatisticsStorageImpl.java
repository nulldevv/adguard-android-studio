package lowered.p1;

/** StatisticsStorageImpl.kt (p1.f) */
public final class StatisticsStorageImpl {
    /** Lk3/a; */
    public Object dbAdapter;

    /** <init>(Lk3/a;)V */
    public static void initialize(Object self, Object dbAdapter) throws Throwable {
        Object o0 = null;
        o0 = "dbAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(dbAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.p1.StatisticsStorageImpl) self).dbAdapter = dbAdapter;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.p1.StatisticsStorageImpl) self).dbAdapter;
        o1 = api.r1.StatisticsTableInfo.c;
        o2 = "DELETE FROM statistics";
        ((api.k3.DatabaseAdapter) o0).K0(o1, o2);
        return;
    }

    /** b(Ljava/util/Collection;)V */
    public static void b(Object self, Object list) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i5 = 0, i7 = 0;
        long l0 = 0L, l6 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = list;
                    o1 = "list";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.java.util.Collection) list).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = self;
                    o2 = ((api.p1.StatisticsStorageImpl) o1).dbAdapter;
                    o3 = api.r1.StatisticsTableInfo.c;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o0, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o0 = ((api.java.lang.Iterable) list).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o0).next();
                    o5 = bridge.Runtime.cast(o5, api.q1.PersistentStatisticsData.class);
                    o6 = api.l3.ColumnValue$e.$allocate();
                    o7 = ((api.q1.PersistentStatisticsData) o5).i();
                    ((api.l3.ColumnValue$e) o6).$init(o7);
                    o7 = "package_name";
                    o8 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$b.$allocate();
                    o7 = ((api.q1.PersistentStatisticsData) o5).h();
                    i7 = ((api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o7).getCode();
                    ((api.l3.ColumnValue$b) o6).$init(i7);
                    o7 = "network_type";
                    o9 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$c.$allocate();
                    l10 = ((api.q1.PersistentStatisticsData) o5).g();
                    ((api.l3.ColumnValue$c) o6).$init(l10);
                    o7 = "bytes_sent";
                    o10 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$c.$allocate();
                    l11 = ((api.q1.PersistentStatisticsData) o5).e();
                    ((api.l3.ColumnValue$c) o6).$init(l11);
                    o7 = "bytes_received";
                    o11 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$c.$allocate();
                    l12 = ((api.q1.PersistentStatisticsData) o5).f();
                    ((api.l3.ColumnValue$c) o6).$init(l12);
                    o7 = "bytes_saved";
                    o12 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$c.$allocate();
                    l13 = ((api.q1.PersistentStatisticsData) o5).b();
                    ((api.l3.ColumnValue$c) o6).$init(l13);
                    o7 = "blocked_ads";
                    o13 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$c.$allocate();
                    l14 = ((api.q1.PersistentStatisticsData) o5).c();
                    ((api.l3.ColumnValue$c) o6).$init(l14);
                    o7 = "blocked_threats";
                    o14 = api.m6.Tuples$t.a(o7, o6);
                    o6 = api.l3.ColumnValue$c.$allocate();
                    list = o0;
                    l0 = ((api.q1.PersistentStatisticsData) o5).d();
                    ((api.l3.ColumnValue$c) o6).$init(l0);
                    o0 = "blocked_trackers";
                    o15 = api.m6.Tuples$t.a(o0, o6);
                    o0 = api.l3.ColumnValue$c.$allocate();
                    l6 = ((api.q1.PersistentStatisticsData) o5).k();
                    ((api.l3.ColumnValue$c) o0).$init(l6);
                    o1 = "total_requests";
                    o16 = api.m6.Tuples$t.a(o1, o0);
                    o0 = api.l3.ColumnValue$c.$allocate();
                    l6 = ((api.q1.PersistentStatisticsData) o5).a();
                    ((api.l3.ColumnValue$c) o0).$init(l6);
                    o1 = "average_time";
                    o17 = api.m6.Tuples$t.a(o1, o0);
                    o0 = api.l3.ColumnValue$e.$allocate();
                    o1 = ((api.q1.PersistentStatisticsData) o5).j();
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = "";
                case 6:
                    ((api.l3.ColumnValue$e) o0).$init(o1);
                    o1 = "server_address";
                    o18 = api.m6.Tuples$t.a(o1, o0);
                    o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o8, (api.m6.Tuples$n) o9, (api.m6.Tuples$n) o10, (api.m6.Tuples$n) o11, (api.m6.Tuples$n) o12, (api.m6.Tuples$n) o13, (api.m6.Tuples$n) o14, (api.m6.Tuples$n) o15, (api.m6.Tuples$n) o16, (api.m6.Tuples$n) o17, (api.m6.Tuples$n) o18};
                    o0 = api.n6.L.k(o0);
                    ((api.java.util.Collection) o4).add(o0);
                    o1 = self;
                    o0 = list;
                    block = 3; continue;
                case 7:
                    o0 = api.n6.q.b1(o4);
                    o1 = api.n3.UpsertQuery.$allocate();
                    ((api.n3.UpsertQuery) o1).$init(o3, o0);
                    ((api.k3.DatabaseAdapter) o2).l0(o1);
                    return;
            }
        }
    }
}
