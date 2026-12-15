package lowered.G;

/** FilteringLogManager.kt (G.n) */
public final class FilteringLogManager {
    /** LG/n$c; */
    public static Object s;
    /** LC3/n; */
    public static Object t;
    /** LA1/c; */
    public Object storage;
    /** Lm3/e; */
    public Object bus;
    /** LD1/a; */
    public Object configurations;
    /** Lq4/a; */
    public Object fsAdapter;
    /** Lr4/b; */
    public Object zipperFactory;
    /** Lh/l; */
    public Object appsProvider;
    /** LX3/c; */
    public Object jsonSerializer;
    /** LG/c; */
    public Object filterAppsStore;
    /** Lm3/N; */
    public Object threading;
    /** Lm3/L; */
    public Object singleThread;
    /** LG/n$b; */
    public Object assistant;
    /** Lm3/H; */
    public Object updatePersistentFilteringLogTaskId;
    /** Lcom/adguard/corelibs/proxy/DefaultFilteringSettings; */
    public Object defaultFilteringSettings;
    /** LG/b; */
    public Object filterAppsHandler;
    /** Le7/g; */
    public Object events;
    /** Le7/g; */
    public Object idFactory;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G.FilteringLogManager$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.FilteringLogManager$c) o0).$init(o1);
        api.G.FilteringLogManager.s = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.G.FilteringLogManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.G.FilteringLogManager.t = o0;
        return;
    }

    /** <init>(LA1/c;Lm3/e;LD1/a;Lq4/a;Lr4/b;Lh/l;LX3/c;LG/c;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object bus, Object configurations, Object fsAdapter, Object zipperFactory, Object appsProvider, Object jsonSerializer, Object filterAppsStore, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.Intrinsics.g(configurations, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.Intrinsics.g(zipperFactory, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o0);
        o0 = "filterAppsStore";
        api.kotlin.jvm.internal.Intrinsics.g(filterAppsStore, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.FilteringLogManager) self).storage = storage;
        ((api.G.FilteringLogManager) self).bus = bus;
        ((api.G.FilteringLogManager) self).configurations = configurations;
        ((api.G.FilteringLogManager) self).fsAdapter = fsAdapter;
        ((api.G.FilteringLogManager) self).zipperFactory = zipperFactory;
        ((api.G.FilteringLogManager) self).appsProvider = appsProvider;
        ((api.G.FilteringLogManager) self).jsonSerializer = jsonSerializer;
        ((api.G.FilteringLogManager) self).filterAppsStore = filterAppsStore;
        ((api.G.FilteringLogManager) self).threading = threading;
        storage = "filtering-log";
        storage = ((api.m3.Threading) threading).b(storage);
        ((api.G.FilteringLogManager) self).singleThread = storage;
        configurations = api.G.FilteringLogManager$b.$allocate();
        ((api.G.FilteringLogManager$b) configurations).$init();
        ((api.G.FilteringLogManager) self).assistant = configurations;
        configurations = api.com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        ((api.G.FilteringLogManager) self).defaultFilteringSettings = configurations;
        configurations = api.G.FilterAppsHandler.$allocate();
        ((api.G.FilterAppsHandler) configurations).$init(bus, appsProvider, filterAppsStore, threading);
        ((api.G.FilteringLogManager) self).filterAppsHandler = configurations;
        bus = api.G.FilteringLogManager$j.$allocate();
        ((api.G.FilteringLogManager$j) bus).$init(self);
        bus = api.e7.h.b(bus);
        ((api.G.FilteringLogManager) self).events = bus;
        bus = api.G.FilteringLogManager$n.$allocate();
        ((api.G.FilteringLogManager$n) bus).$init(self);
        bus = api.e7.h.b(bus);
        ((api.G.FilteringLogManager) self).idFactory = bus;
        bus = api.G.FilteringLogManager$a.e;
        ((api.m3.WorkExecutor$P) storage).d(bus);
        return;
    }

    /** Ab(LG/n;)Lq4/a; */
    public static Object Ab(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).fsAdapter;
        return arg1;
    }

    /** Bb(LG/n;)LG/n$h; */
    public static Object Bb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).getIdFactory();
        return arg1;
    }

    /** Cb(LG/n;)LX3/c; */
    public static Object Cb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).jsonSerializer;
        return arg1;
    }

    /** Db()LC3/n; */
    public static Object Db() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogManager.t;
        return o0;
    }

    /** Eb(LG/n;)Lm3/L; */
    public static Object Eb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).singleThread;
        return arg1;
    }

    /** Fb(LG/n;)LA1/c; */
    public static Object Fb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).storage;
        return arg1;
    }

    /** Gb(LG/n;)Lm3/H; */
    public static Object Gb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).updatePersistentFilteringLogTaskId;
        return arg1;
    }

    /** Hb(LG/n;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V */
    public static void Hb(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.G.FilteringLogManager) arg1).ac(arg2, arg3);
        return;
    }

    /** Ib(LG/n;)V */
    public static void Ib(Object arg1) throws Throwable {
        ((api.G.FilteringLogManager) arg1).jc();
        return;
    }

    /** Jb(LG/n;Lm3/H;)V */
    public static void Jb(Object arg1, Object arg2) throws Throwable {
        ((api.G.FilteringLogManager) arg1).updatePersistentFilteringLogTaskId = arg2;
        return;
    }

    /** Kb(LG/n;Ljava/util/List;)Ljava/util/List; */
    public static Object Kb(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).lc(arg2);
        return arg1;
    }

    /** Lb(LG/n;)V */
    public static void Lb(Object arg1) throws Throwable {
        ((api.G.FilteringLogManager) arg1).mc();
        return;
    }

    /** bc(LG/n;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void bc(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 500;
                    arg2 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    ((api.G.FilteringLogManager) arg1).ac(arg2, arg3);
                    return;
            }
        }
    }

    /** wb(LG/n;LB1/g;)LG/h; */
    public static Object wb(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).Pb(arg2);
        return arg1;
    }

    /** xb(LG/n;Landroid/net/Uri;LG/n$g;)V */
    public static void xb(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.G.FilteringLogManager) arg1).Rb(arg2, arg3);
        return;
    }

    /** yb(LG/n;)Lm3/e; */
    public static Object yb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).bus;
        return arg1;
    }

    /** zb(LG/n;)Ljava/util/ArrayDeque; */
    public static Object zb(Object arg1) throws Throwable {
        arg1 = ((api.G.FilteringLogManager) arg1).getEvents();
        return arg1;
    }

    /** A5()Ljava/util/Set; */
    public static Object getFilterRequestOrigins(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    o0 = ((api.A1.FilteringLogStorage) o0).T2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    o0 = ((api.G.FilteringLogManager$b) o0).getDefaultFilterRequestOrigins();
                case 2:
                    return o0;
            }
        }
    }

    /** C7()Z */
    public static int C7(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).getFilterRequestTypes();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    o1 = ((api.G.FilteringLogManager$b) o1).getDefaultFilterRequestTypes();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).getFilterRequestOrigins();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    o1 = ((api.G.FilteringLogManager$b) o1).getDefaultFilterRequestOrigins();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.G.FilteringLogManager) self).getFilterEventTypes();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    o1 = ((api.G.FilteringLogManager$b) o1).getDefaultFilterEventTypes();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.G.FilteringLogManager) self).getFilterResourceTypes();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    o1 = ((api.G.FilteringLogManager$b) o1).getDefaultFilterResourceTypes();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    o0 = ((api.G.FilteringLogManager) self).getFilterApps();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    o1 = ((api.G.FilteringLogManager$b) o1).getDefaultFilterApps();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 5:
                    o0 = ((api.G.FilteringLogManager) self).getFilterCompanies();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    o1 = ((api.G.FilteringLogManager$b) o1).getDefaultFilterCompanies();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i0 = ((api.G.FilteringLogManager) self).getShowUniqueUrlsOnly();
                    o1 = ((api.G.FilteringLogManager) self).assistant;
                    i1 = ((api.G.FilteringLogManager$b) o1).getDefaultShowUniqueUrlsOnly();
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                    block = 10; continue;
                case 9:
                    i0 = 1;
                case 10:
                    return i0;
            }
        }
    }

    /** D(Ljava/util/Set;)V */
    public static void setFilterApps(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.G.FilteringLogManager) self).filterAppsHandler;
        ((api.G.FilterAppsHandler) o0).setFilterApps(arg1);
        return;
    }

    /** K1()Ljava/util/Set; */
    public static Object getFilterCompanies(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    o0 = ((api.A1.FilteringLogStorage) o0).K1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    o0 = ((api.G.FilteringLogManager$b) o0).getDefaultFilterCompanies();
                case 2:
                    return o0;
            }
        }
    }

    /** Mb(LW/a;)V */
    public static void Mb(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "params";
                    api.kotlin.jvm.internal.Intrinsics.g(params, o0);
                    o0 = ((api.W.FilteringLogImpExData) params).getFilterRequestTypes();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.G.FilteringLogManager) self).storage;
                    ((api.A1.FilteringLogStorage) o1).a3(o0);
                case 2:
                    o0 = ((api.W.FilteringLogImpExData) params).getFilterRequestOrigins();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.G.FilteringLogManager) self).storage;
                    ((api.A1.FilteringLogStorage) o1).Z2(o0);
                case 4:
                    o0 = ((api.W.FilteringLogImpExData) params).getFilterEventTypes();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.G.FilteringLogManager) self).storage;
                    ((api.A1.FilteringLogStorage) o1).O2(o0);
                case 6:
                    o0 = ((api.W.FilteringLogImpExData) params).getFilterResourceTypes();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = ((api.G.FilteringLogManager) self).storage;
                    ((api.A1.FilteringLogStorage) o1).e2(o0);
                case 8:
                    o0 = ((api.W.FilteringLogImpExData) params).getFilterApps();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.G.FilteringLogManager) self).filterAppsHandler;
                    ((api.G.FilterAppsHandler) o1).setFilterApps(o0);
                case 10:
                    o0 = ((api.W.FilteringLogImpExData) params).getFilterCompanies();
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = ((api.G.FilteringLogManager) self).storage;
                    ((api.A1.FilteringLogStorage) o1).c2(o0);
                case 12:
                    params = ((api.W.FilteringLogImpExData) params).getShowUniqueUrlsOnly();
                    if (params == null) { block = 14; continue; }
                case 13:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    ((api.A1.FilteringLogStorage) o0).U2(params);
                case 14:
                    return;
            }
        }
    }

    /** N6()V */
    public static void N6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.G.FilteringLogManager) self).storage;
        i1 = 0;
        o1 = null;
        ((api.A1.FilteringLogStorage) o0).a3(o1);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).Z2(o1);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).O2(o1);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).e2(o1);
        o0 = ((api.G.FilteringLogManager) self).filterAppsHandler;
        ((api.G.FilterAppsHandler) o0).setFilterApps(o1);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).c2(o1);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).U2(o1);
        return;
    }

    /** Nb()V */
    public static void Nb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$i.$allocate();
        ((api.G.FilteringLogManager$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** O2(Ljava/util/Set;)V */
    public static void setFilterEventTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).O2(arg1);
        return;
    }

    /** Ob()LW/a; */
    public static Object Ob(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.W.FilteringLogImpExData.$allocate();
        ((api.W.FilteringLogImpExData) o0).$init();
        o1 = ((api.G.FilteringLogManager) self).storage;
        o1 = ((api.A1.FilteringLogStorage) o1).W2();
        ((api.W.FilteringLogImpExData) o0).setFilterRequestTypes(o1);
        o1 = ((api.G.FilteringLogManager) self).storage;
        o1 = ((api.A1.FilteringLogStorage) o1).T2();
        ((api.W.FilteringLogImpExData) o0).setFilterRequestOrigins(o1);
        o1 = ((api.G.FilteringLogManager) self).storage;
        o1 = ((api.A1.FilteringLogStorage) o1).S2();
        ((api.W.FilteringLogImpExData) o0).setFilterEventTypes(o1);
        o1 = ((api.G.FilteringLogManager) self).storage;
        o1 = ((api.A1.FilteringLogStorage) o1).R0();
        ((api.W.FilteringLogImpExData) o0).setFilterResourceTypes(o1);
        o1 = ((api.G.FilteringLogManager) self).filterAppsHandler;
        o1 = ((api.G.FilterAppsHandler) o1).getFilterApps();
        ((api.W.FilteringLogImpExData) o0).setFilterApps(o1);
        o1 = ((api.G.FilteringLogManager) self).storage;
        o1 = ((api.A1.FilteringLogStorage) o1).K1();
        ((api.W.FilteringLogImpExData) o0).setFilterCompanies(o1);
        o1 = ((api.G.FilteringLogManager) self).storage;
        o1 = ((api.A1.FilteringLogStorage) o1).z();
        ((api.W.FilteringLogImpExData) o0).setShowUniqueUrlsOnly(o1);
        return o0;
    }

    /** Pb(LB1/g;)LG/h; */
    public static Object Pb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).jsonSerializer;
                    o1 = ((api.B1.PersistentFilteringLogData) arg1).a();
                    o2 = api.G.h.e;
                    o0 = ((api.X3.JsonSerializer) o0).b(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.h.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.G.FilteringLogManager.t;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to deserialize event ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(arg1);
                    i0 = 0;
                    o0 = null;
                case 2:
                    return o0;
            }
        }
    }

    /** Qb(Landroid/net/Uri;)V */
    public static void Qb(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.FilteringLogManager) self).threading;
        o0 = ((api.m3.Threading) o0).getBackground();
        o1 = api.G.FilteringLogManager$k.$allocate();
        ((api.G.FilteringLogManager$k) o1).$init(self, uri);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** R0()Ljava/util/Set; */
    public static Object getFilterResourceTypes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    o0 = ((api.A1.FilteringLogStorage) o0).R0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    o0 = ((api.G.FilteringLogManager$b) o0).getDefaultFilterResourceTypes();
                case 2:
                    return o0;
            }
        }
    }

    /** Rb(Landroid/net/Uri;LG/n$g;)V */
    public static void Rb(Object self, Object uri, Object progressHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.FilteringLogManager.t;
                    o1 = "Recent activity export is starting...";
                    ((api.C3.Logger) o0).info(o1);
                    ((api.G.FilteringLogManager$g) progressHolder).c();
                case 1:
                    try {
                        o1 = ((api.G.FilteringLogManager) self).ic();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 2:
                    o2 = "Request \'provide filtering log events as JSON\' received";
                    ((api.C3.Logger) o0).info(o2);
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.G.h.class);
                    o5 = api.G.FilteringLogManager$e.$allocate();
                    ((api.G.FilteringLogManager$e) o5).$init(l3, o2);
                    ((api.java.util.Collection) o0).add(o5);
                    block = 3; continue;
                case 5:
                    o1 = ((api.G.FilteringLogManager) self).jsonSerializer;
                    o2 = api.a4.ListSerializer.$allocate();
                    ((api.a4.ListSerializer) o2).$init(o0);
                    o0 = ((api.X3.JsonSerializer) o1).c(o2);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "[]";
                case 7:
                    l1 = 4630826316843712512L;
                    ((api.G.FilteringLogManager$g) progressHolder).d(Double.longBitsToDouble(l1));
                    o1 = ((api.G.FilteringLogManager) self).zipperFactory;
                    o2 = ((api.G.FilteringLogManager) self).fsAdapter;
                    o1 = ((api.r4.AndroidZipperFactory) o1).a(o2);
                    o2 = api.r4.Zippable$c.$allocate();
                    o3 = "recent_activity.json";
                    ((api.r4.Zippable$c) o2).$init(o0, o3);
                    o0 = api.f7.q.e(o2);
                    o2 = api.r4.ZipCompression.BestCompression;
                    o3 = api.G.FilteringLogManager$l.$allocate();
                    ((api.G.FilteringLogManager$l) o3).$init(progressHolder);
                    iA1 = ((api.r4.AndroidZipper) o1).b(o0, uri, o2, o3);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    l0 = 4636385447633747968L;
                    ((api.G.FilteringLogManager$g) progressHolder).d(Double.longBitsToDouble(l0));
                    ((api.G.FilteringLogManager$g) progressHolder).a();
                    return;
                case 9:
                    uri = api.java.io.IOException.$allocate();
                    progressHolder = "Failed to create ZIP archive";
                    ((api.java.io.IOException) uri).$init(progressHolder);
                    throw (Throwable) uri;
                case 10:
                    uri = caughtError;
                    progressHolder = api.l3.KitUncaughtErrorHandler$f.a();
                    o0 = "filtering-log";
                    ((api.kotlin.jvm.functions.Function2) progressHolder).invoke(uri, o0);
                    throw (Throwable) uri;
            }
        }
    }

    /** S2()Ljava/util/Set; */
    public static Object getFilterEventTypes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    o0 = ((api.A1.FilteringLogStorage) o0).S2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    o0 = ((api.G.FilteringLogManager$b) o0).getDefaultFilterEventTypes();
                case 2:
                    return o0;
            }
        }
    }

    /** Sb()Lm3/s; */
    public static Object Sb(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$m.$allocate();
        ((api.G.FilteringLogManager$m) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        return o0;
    }

    /** T9()Ljava/util/Set; */
    public static Object getFilterRequestTypes(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    o0 = ((api.A1.FilteringLogStorage) o0).W2();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    o0 = ((api.G.FilteringLogManager$b) o0).getDefaultFilterRequestTypes();
                case 2:
                    return o0;
            }
        }
    }

    /** Tb()Ljava/lang/String; */
    public static Object Tb(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.java.text.SimpleDateFormat.$allocate();
        o1 = "ddMM_HHmmss";
        o2 = api.java.util.Locale.US;
        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
        o1 = api.java.util.Date.$allocate();
        ((api.java.util.Date) o1).$init();
        o0 = ((api.java.text.DateFormat) o0).format(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "adguard_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "recent_activity";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "_";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o3 = ((api.G.FilteringLogManager) self).configurations;
        o3 = ((api.D1.Configurations) o3).b();
        ((api.java.lang.StringBuilder) o1).append(o3);
        ((api.java.lang.StringBuilder) o1).append(o2);
        o3 = ((api.G.FilteringLogManager) self).configurations;
        i3 = ((api.D1.Configurations) o3).e();
        ((api.java.lang.StringBuilder) o1).append(i3);
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = api.B5.FileType.Zip;
        o0 = ((api.B5.FileType) o0).getExtensionWithDot();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** U0()Ljava/util/Set; */
    public static Object getFilterApps(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).filterAppsHandler;
                    o0 = ((api.G.FilterAppsHandler) o0).getFilterApps();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    o0 = ((api.G.FilteringLogManager$b) o0).getDefaultFilterApps();
                case 2:
                    return o0;
            }
        }
    }

    /** Ub()Ljava/util/ArrayDeque; */
    public static Object getEvents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager) self).events;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.java.util.ArrayDeque.class);
        return o0;
    }

    /** Vb()LG/n$h; */
    public static Object getIdFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager) self).idFactory;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.G.FilteringLogManager$h.class);
        return o0;
    }

    /** Wb(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V */
    public static void Wb(Object self, Object event, Object requestEvent, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.g(event, o0);
        o0 = "requestEvent";
        api.kotlin.jvm.internal.Intrinsics.g(requestEvent, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$o.$allocate();
        ((api.G.FilteringLogManager$o) o1).$init(self, packageName, event, requestEvent);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Xb(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V */
    public static void Xb(Object self, Object event, Object upstreams) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.g(event, o0);
        o0 = "upstreams";
        api.kotlin.jvm.internal.Intrinsics.g(upstreams, o0);
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$p.$allocate();
        ((api.G.FilteringLogManager$p) o1).$init(self, event, upstreams);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Yb(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V */
    public static void Yb(Object self, Object connectionInfo, Object protocol) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.Intrinsics.g(connectionInfo, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$r.$allocate();
        ((api.G.FilteringLogManager$r) o1).$init(self, connectionInfo, protocol);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** Zb(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V */
    public static void Zb(Object self, Object event, Object requestEvent, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "event";
        api.kotlin.jvm.internal.Intrinsics.g(event, o0);
        o0 = "requestEvent";
        api.kotlin.jvm.internal.Intrinsics.g(requestEvent, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$s.$allocate();
        ((api.G.FilteringLogManager$s) o1).$init(self, packageName, event, requestEvent);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** ac(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V */
    public static void ac(Object self, Object pageSize, Object process) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (pageSize == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) pageSize).intValue();
                    block = 3; continue;
                case 2:
                    iA1 = i0;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.G.FilteringLogManager) self).storage;
                    o2 = ((api.A1.FilteringLogStorage) o2).X2(iA1, i1);
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    ((api.kotlin.jvm.functions.Function1) process).invoke(o2);
                    if (iA1 == i0) { block = 8; continue; }
                case 7:
                    i1 = i1 + iA1;
                    block = 4; continue;
                case 8:
                    return;
            }
        }
    }

    /** c2(Ljava/util/Set;)V */
    public static void setFilterCompanies(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).c2(arg1);
        return;
    }

    /** cc(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void cc(Object self, Object event, Object tlsInfo) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) event).host;
                    o1 = ((api.G.FilteringLogManager) self).defaultFilteringSettings;
                    o1 = ((api.com.adguard.corelibs.proxy.DefaultFilteringSettings) o1).getInjectionsHost();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.G.FilteringLogManager) self).singleThread;
                    o1 = api.G.FilteringLogManager$t.$allocate();
                    ((api.G.FilteringLogManager$t) o1).$init(self, event, tlsInfo);
                    ((api.m3.WorkExecutor$P) o0).d(o1);
                    return;
            }
        }
    }

    /** dc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LH/w;)V */
    public static void dc(Object self, Object connectionInfo, Object protocol, Object firewallBlockingStrategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.Intrinsics.g(connectionInfo, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
        o0 = "firewallBlockingStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(firewallBlockingStrategy, o0);
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$u.$allocate();
        ((api.G.FilteringLogManager$u) o1).$init(self, connectionInfo, protocol, firewallBlockingStrategy);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** e2(Ljava/util/Set;)V */
    public static void setFilterResourceTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).e2(arg1);
        return;
    }

    /** ec(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/network/Protocol;)V */
    public static void ec(Object self, Object connectionInfo, Object rule, Object protocol) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "connectionInfo";
        api.kotlin.jvm.internal.Intrinsics.g(connectionInfo, o0);
        o0 = "rule";
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = "protocol";
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$v.$allocate();
        ((api.G.FilteringLogManager$v) o1).$init(self, connectionInfo, protocol, rule);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** fa(Z)V */
    public static void setShowUniqueUrlsOnly(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.G.FilteringLogManager) self).storage;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.A1.FilteringLogStorage) o0).U2(oA1);
        return;
    }

    /** fc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V */
    public static void fc(Object self, Object connectionInfo, Object protocol, long sent, long received) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null;
        long l5 = 0L, l7 = 0L;
        o0 = "connectionInfo";
        o3 = connectionInfo;
        api.kotlin.jvm.internal.Intrinsics.g(connectionInfo, o0);
        o0 = "protocol";
        o4 = protocol;
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
        o0 = self;
        o9 = ((api.G.FilteringLogManager) o0).singleThread;
        o10 = api.G.FilteringLogManager$w.$allocate();
        o1 = o10;
        o2 = self;
        l5 = sent;
        l7 = received;
        ((api.G.FilteringLogManager$w) o1).$init(o2, o3, o4, l5, l7);
        ((api.m3.WorkExecutor$P) o9).d(o10);
        return;
    }

    /** gc(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V */
    public static void gc(Object self, Object connectionInfo, Object protocol, Object rule, long sent, long received) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        long l6 = 0L, l8 = 0L;
        o0 = "connectionInfo";
        o3 = connectionInfo;
        api.kotlin.jvm.internal.Intrinsics.g(connectionInfo, o0);
        o0 = "protocol";
        o4 = protocol;
        api.kotlin.jvm.internal.Intrinsics.g(protocol, o0);
        o0 = "rule";
        o5 = rule;
        api.kotlin.jvm.internal.Intrinsics.g(rule, o0);
        o0 = self;
        o10 = ((api.G.FilteringLogManager) o0).singleThread;
        o11 = api.G.FilteringLogManager$x.$allocate();
        o1 = o11;
        o2 = self;
        l6 = sent;
        l8 = received;
        ((api.G.FilteringLogManager$x) o1).$init(o2, o3, o4, o5, l6, l8);
        ((api.m3.WorkExecutor$P) o10).d(o11);
        return;
    }

    /** hc(J)LG/h; */
    public static Object hc(Object self, long id) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$y.$allocate();
        ((api.G.FilteringLogManager$y) o1).$init(self, id);
        oA1 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        oA1 = bridge.Runtime.cast(oA1, api.C5.OptionalHolder.class);
        oA1 = ((api.C5.OptionalHolder) oA1).a();
        oA1 = bridge.Runtime.cast(oA1, api.G.h.class);
        return oA1;
    }

    /** ic()Ljava/util/List; */
    public static Object ic(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.FilteringLogManager) self).singleThread;
        o1 = api.G.FilteringLogManager$z.$allocate();
        ((api.G.FilteringLogManager$z) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** jc()V */
    public static void jc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).updatePersistentFilteringLogTaskId;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.G.FilteringLogManager) self).threading;
                    o0 = ((api.m3.Threading) o0).getBackground();
                    o1 = api.G.FilteringLogManager$A.$allocate();
                    ((api.G.FilteringLogManager$A) o1).$init(self);
                    l2 = 300000L;
                    o0 = ((api.m3.WorkExecutor$P) o0).a(l2, o1);
                    ((api.G.FilteringLogManager) self).updatePersistentFilteringLogTaskId = o0;
                    o1 = api.G.FilteringLogManager.t;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Filtering log events saving has been scheduled. TaskID: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).debug(o0);
                    return;
            }
        }
    }

    /** kc(Le7/n;)LB1/g; */
    public static Object kc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.e7.Tuples$n) arg1).d();
                    i1 = (o0 instanceof api.X3.JsonSerializable ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.X3.JsonSerializable.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.G.FilteringLogManager) self).jsonSerializer;
                    o0 = ((api.X3.JsonSerializer) o1).c(o0);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "";
                case 6:
                    o1 = api.B1.PersistentFilteringLogData.$allocate();
                    ((api.B1.PersistentFilteringLogData) o1).$init(o0);
                    arg1 = ((api.e7.Tuples$n) arg1).c();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l2 = ((api.java.lang.Number) arg1).longValue();
                    ((api.B1.PersistentFilteringLogData) o1).c(l2);
                    return o1;
            }
        }
    }

    /** lc(Ljava/util/List;)Ljava/util/List; */
    public static Object lc(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l1 = 0L, l3 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.java.util.List) arg1).isEmpty();
                        if (i0 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.G.Comparisons$B.$allocate();
                        ((api.G.Comparisons$B) o0).$init();
                        o0 = api.f7.q.S0(arg1, o0);
                        o1 = api.f7.q.w0(o0);
                        o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                        o1 = ((api.e7.Tuples$n) o1).c();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                        l1 = ((api.java.lang.Number) o1).longValue();
                        l3 = 100000L;
                        i1 = Long.compare(l1, l3);
                        if (i1 >= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = api.f7.q.K0(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.java.util.Collection) o0).iterator();
                        i2 = 0;
                        o2 = null;
                        i3 = i2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        i5 = 0;
                        o5 = null;
                        if (i4 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        i6 = ((api.java.util.Collection) o0).size();
                        i6 = i6 + -1;
                        if (i3 != i6) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        i5 = i3 + 1;
                        o5 = api.f7.q.f0(o0, i5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.e7.Tuples$n.class);
                        o6 = o4;
                        o6 = bridge.Runtime.cast(o6, api.e7.Tuples$n.class);
                        if (o5 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o6 = ((api.e7.Tuples$n) o6).c();
                        o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                        l6 = ((api.java.lang.Number) o6).longValue();
                        o5 = ((api.e7.Tuples$n) o5).c();
                        o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                        l8 = ((api.java.lang.Number) o5).longValue();
                        l10 = 1L;
                        l8 = l8 - l10;
                        i5 = Long.compare(l6, l8);
                        if (i5 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o5 = o4;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        i3 = i3 + 1;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.e7.Tuples$n.class);
                        if (o5 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        arg1 = api.f7.q.K0(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    try {
                        i1 = ((api.java.util.List) o0).indexOf(o5);
                        i1 = i1 + 1;
                        o2 = ((api.java.util.List) o0).subList(i2, i1);
                        i3 = ((api.java.util.List) o0).size();
                        o0 = ((api.java.util.List) o0).subList(i1, i3);
                        o0 = api.f7.q.H0(o0, o2);
                        arg1 = api.f7.q.K0(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 17:
                    return arg1;
                case 18:
                    o1 = api.G.FilteringLogManager.t;
                    o2 = "Failed to sort events with ID";
                    ((api.C3.Logger) o1).warn(o2, o0);
                    return arg1;
            }
        }
    }

    /** mc()V */
    public static void mc(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.FilteringLogManager.t;
                    o1 = "Request \'update persistent filtering log\' received";
                    ((api.C3.Logger) o0).info(o1);
                case 1:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o0).$init();
                        o1 = ((api.G.FilteringLogManager) self).getEvents();
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = 10;
                        i4 = api.f7.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i4);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o1).hasNext();
                        if (i4 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o1).next();
                        o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                        o4 = ((api.e7.Tuples$n) o4).c();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        l4 = ((api.java.lang.Number) o4).longValue();
                        o4 = api.java.lang.Long.valueOf(l4);
                        ((api.java.util.Collection) o2).add(o4);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.f7.q.d1(o2);
                        o2 = api.G.FilteringLogManager$C.$allocate();
                        ((api.G.FilteringLogManager$C) o2).$init(o1, self, o0);
                        i1 = 1;
                        i4 = 0;
                        o4 = null;
                        api.G.FilteringLogManager.bc(self, o4, o2, i1, o4);
                        o1 = ((api.G.FilteringLogManager) self).storage;
                        ((api.A1.FilteringLogStorage) o1).V2(o0);
                        o0 = ((api.G.FilteringLogManager) self).storage;
                        o1 = ((api.G.FilteringLogManager) self).getEvents();
                        o2 = api.java.util.ArrayList.$allocate();
                        i3 = api.f7.q.x(o1, i3);
                        ((api.java.util.ArrayList) o2).$init(i3);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                        api.kotlin.jvm.internal.Intrinsics.d(o3);
                        o3 = ((api.G.FilteringLogManager) self).kc(o3);
                        ((api.java.util.Collection) o2).add(o3);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.A1.FilteringLogStorage) o0).Y2(o2);
                        ((api.G.FilteringLogManager) self).updatePersistentFilteringLogTaskId = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = api.G.FilteringLogManager.t;
                    o2 = "Can\'t update persistent filtering log";
                    ((api.C3.Logger) o1).error(o2, o0);
                case 11:
                    return;
            }
        }
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.W.FilteringLogImpExData.class);
        ((api.G.FilteringLogManager) self).Mb(arg1);
        return;
    }

    /** o7(Ljava/util/Set;)V */
    public static void setFilterRequestTypes(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).a3(arg1);
        return;
    }

    /** s6(Ljava/util/Set;)V */
    public static void setFilterRequestOrigins(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.G.FilteringLogManager) self).storage;
        ((api.A1.FilteringLogStorage) o0).Z2(arg1);
        return;
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilteringLogManager) self).Ob();
        return o0;
    }

    /** z()Z */
    public static int getShowUniqueUrlsOnly(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager) self).storage;
                    o0 = ((api.A1.FilteringLogStorage) o0).z();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    o0 = ((api.G.FilteringLogManager) self).assistant;
                    i0 = ((api.G.FilteringLogManager$b) o0).getDefaultShowUniqueUrlsOnly();
                case 3:
                    return i0;
            }
        }
    }
}
