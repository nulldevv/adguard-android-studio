package lowered.I2;

/** CatalogViewModel.kt (I2.p) */
public final class CatalogViewModel {
    /** Lo2/m; */
    public Object supply;

    /** <init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V */
    public static void initialize(Object self, Object eventsManager, Object bus, Object store, Object threadName, Object catalog, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "store";
        api.kotlin.jvm.internal.Intrinsics.g(store, o0);
        o0 = "threadName";
        api.kotlin.jvm.internal.Intrinsics.g(threadName, o0);
        o0 = "catalog";
        api.kotlin.jvm.internal.Intrinsics.g(catalog, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o6 = api.I2.CatalogViewModel$a.$allocate();
        ((api.I2.CatalogViewModel$a) o6).$init(catalog, store);
        o1 = self;
        o2 = eventsManager;
        o3 = bus;
        o4 = store;
        o5 = threadName;
        o7 = threading;
        ((api.I2.CatalogViewModel) o1).$init(o2, o3, o4, o5, o6, o7);
        return;
    }

    /** <init>(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lt7/a;Lm3/N;)V */
    public static void initialize$2(Object self, Object eventsManager, Object bus, Object store, Object threadName, Object seed, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "store";
        api.kotlin.jvm.internal.Intrinsics.g(store, o0);
        o0 = "threadName";
        api.kotlin.jvm.internal.Intrinsics.g(threadName, o0);
        o0 = "seed";
        api.kotlin.jvm.internal.Intrinsics.g(seed, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        eventsManager = api.o2.CatalogSupply.$allocate();
        o6 = api.I2.CatalogViewModel$b.$allocate();
        ((api.I2.CatalogViewModel$b) o6).$init(self);
        o1 = eventsManager;
        o2 = bus;
        o3 = threadName;
        o4 = store;
        o5 = seed;
        o7 = threading;
        ((api.o2.CatalogSupply) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.I2.CatalogViewModel) self).supply = eventsManager;
        return;
    }

    /** c()Lg5/l; */
    public static Object getRowsLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.CatalogViewModel) self).supply;
        o0 = ((api.o2.CatalogSupply) o0).getRowsLiveData();
        return o0;
    }

    /** d()Lo2/m; */
    public static Object getSupply(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.CatalogViewModel) self).supply;
        return o0;
    }

    /** e(Lo2/n;)V */
    public static void e(Object self, Object updated) throws Throwable {
        Object o0 = null;
        o0 = "updated";
        api.kotlin.jvm.internal.Intrinsics.g(updated, o0);
        return;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.CatalogViewModel) self).supply;
        ((api.o2.CatalogSupply) o0).w();
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.CatalogViewModel) self).supply;
        ((api.o2.CatalogSupply) o0).o();
        ((api.M5.ViewModel) self).onCleared();
        return;
    }
}
