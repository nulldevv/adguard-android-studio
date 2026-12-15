package lowered.G;

/** FilterAppsHandler.kt (G.b) */
public final class FilterAppsHandler {
    /** LG/b$c; */
    public static Object e;
    /** LC3/n; */
    public static Object f;
    /** Lm3/e; */
    public Object bus;
    /** Lh/l; */
    public Object appsProvider;
    /** LG/c; */
    public Object store;
    /** Lm3/N; */
    public Object threading;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G.FilterAppsHandler$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G.FilterAppsHandler$c) o0).$init(o1);
        api.G.FilterAppsHandler.e = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.G.FilterAppsHandler.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.G.FilterAppsHandler.f = o0;
        return;
    }

    /** <init>(Lm3/e;Lh/l;LG/c;Lm3/N;)V */
    public static void initialize(Object self, Object bus, Object appsProvider, Object store, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "store";
        api.kotlin.jvm.internal.Intrinsics.g(store, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G.FilterAppsHandler) self).bus = bus;
        ((api.G.FilterAppsHandler) self).appsProvider = appsProvider;
        ((api.G.FilterAppsHandler) self).store = store;
        ((api.G.FilterAppsHandler) self).threading = threading;
        o6 = api.G.FilterAppsHandler$a.$allocate();
        ((api.G.FilterAppsHandler$a) o6).$init(self);
        appsProvider = api.u1.PackageReceiver$b.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(appsProvider);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = bus;
        ((api.m3.Bus$e) o1).b(o2, i3, i4, i5, o6);
        bus = ((api.m3.Threading) threading).getBackground();
        appsProvider = api.G.FilterAppsHandler$b.$allocate();
        ((api.G.FilterAppsHandler$b) appsProvider).$init(self);
        ((api.m3.WorkExecutor$P) bus).d(appsProvider);
        return;
    }

    /** a()LC3/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.G.FilterAppsHandler.f;
        return o0;
    }

    /** b()Ljava/util/Set; */
    public static Object getFilterApps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.G.FilterAppsHandler) self).store;
        o0 = ((api.G.FilterAppsStore) o0).b();
        return o0;
    }

    /** c(Lu1/d$b;)V */
    public static void c(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = ((api.u1.PackageReceiver$b) event).a();
                    o1 = "android.intent.action.PACKAGE_FULLY_REMOVED";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.u1.PackageReceiver$b) event).a();
                    o1 = "android.intent.action.PACKAGE_REMOVED";
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.u1.PackageReceiver$b) event).b();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    return;
                case 5:
                    try {
                        event = ((api.u1.PackageReceiver$b) event).c();
                        ((api.G.FilterAppsHandler) self).d(event);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    event = caughtError;
                    o0 = api.G.FilterAppsHandler.f;
                    o1 = "Failed to prune filter apps";
                    ((api.C3.Logger) o0).error(o1, event);
                case 8:
                    return;
            }
        }
    }

    /** d(Ljava/lang/String;)V */
    public static void d(Object self, Object packageName) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.FilterAppsHandler) self).store;
        o1 = api.G.FilterAppsHandler$e.$allocate();
        ((api.G.FilterAppsHandler$e) o1).$init(packageName);
        ((api.G.FilterAppsStore) o0).a(o1);
        return;
    }

    /** e()V */
    public static void e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilterAppsHandler) self).appsProvider;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = api.h.ManagedAppsProvider$a.a(o0, i3, i1, o2);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o2 = ((api.h.AppsProvider$d) o2).b();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 3; continue;
                case 5:
                    o0 = api.f7.q.d1(o1);
                    o1 = "com.adguard.system";
                    o0 = api.f7.V.m(o0, o1);
                    o1 = "com.adguard.dns";
                    o0 = api.f7.V.m(o0, o1);
                    o1 = ((api.G.FilterAppsHandler) self).store;
                    o2 = api.G.FilterAppsHandler$f.$allocate();
                    ((api.G.FilterAppsHandler$f) o2).$init(o0);
                    ((api.G.FilterAppsStore) o1).a(o2);
                    return;
            }
        }
    }

    /** f(Ljava/util/Set;)V */
    public static void setFilterApps(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G.FilterAppsHandler) self).store;
        o1 = api.G.FilterAppsHandler$d.$allocate();
        ((api.G.FilterAppsHandler$d) o1).$init(arg1);
        ((api.G.FilterAppsStore) o0).a(o1);
        return;
    }
}
