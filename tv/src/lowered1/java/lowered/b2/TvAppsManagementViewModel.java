package lowered.b2;

/** TvAppsManagementViewModel.kt (b2.e) */
public final class TvAppsManagementViewModel {
    /** Lh/d; */
    public Object appsProvider;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lp2/e; */
    public Object bus;
    /** Lc4/h; */
    public Object configurationLiveData;
    /** Ly4/b; */
    public Object configurationHolder;
    /** Lp2/K; */
    public Object singleThread;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(Lh/d;Lcom/adguard/android/management/filtering/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object appsProvider, Object filteringManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.f(appsProvider, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvAppsManagementViewModel) self).appsProvider = appsProvider;
        ((api.b2.TvAppsManagementViewModel) self).filteringManager = filteringManager;
        ((api.b2.TvAppsManagementViewModel) self).bus = bus;
        appsProvider = api.c4.RealTimeLiveData.$allocate();
        ((api.c4.RealTimeLiveData) appsProvider).$init();
        ((api.b2.TvAppsManagementViewModel) self).configurationLiveData = appsProvider;
        appsProvider = api.y4.OptionalHolder.$allocate();
        iA2 = 0;
        filteringManager = null;
        i0 = 1;
        ((api.y4.OptionalHolder) appsProvider).$init(filteringManager, i0, filteringManager);
        ((api.b2.TvAppsManagementViewModel) self).configurationHolder = appsProvider;
        appsProvider = "tv-apps-management-vm";
        appsProvider = ((api.p2.Threading) threading).b(appsProvider);
        ((api.b2.TvAppsManagementViewModel) self).singleThread = appsProvider;
        appsProvider = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) appsProvider).$init();
        ((api.b2.TvAppsManagementViewModel) self).subscriptions = appsProvider;
        o5 = api.b2.TvAppsManagementViewModel$a.$allocate();
        ((api.b2.TvAppsManagementViewModel$a) o5).$init(self);
        filteringManager = api.l1.SystemLocaleChangeReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(filteringManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        filteringManager = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) appsProvider).add(filteringManager);
        return;
    }

    /** a(Lb2/e;)Ly4/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvAppsManagementViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** b(Lb2/e;)Lcom/adguard/android/management/filtering/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvAppsManagementViewModel) arg1).filteringManager;
        return arg1;
    }

    /** c(Lb2/e;Ll1/f$b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.b2.TvAppsManagementViewModel) arg1).h(arg2);
        return;
    }

    /** d(Lb2/e;)V */
    public static void d(Object arg1) throws Throwable {
        ((api.b2.TvAppsManagementViewModel) arg1).j();
        return;
    }

    /** e()Lb2/e$d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvAppsManagementViewModel) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    i3 = ((api.h.AppsProvider$d) o3).c();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o1).get(o3);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.java.util.Map) o1).put(o3, o4);
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    ((api.java.util.List) o4).add(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.m6.Tuples$n.$allocate();
                    o2 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    ((api.m6.Tuples$n) o0).$init(o2, o3);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    i4 = ((api.java.util.List) o2).size();
                    i5 = 1;
                    if (i4 <= i5) { block = 9; continue; }
                case 8:
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.m6.Tuples$n) o0).c();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    ((api.java.util.Map) o4).put(o3, o2);
                    block = 6; continue;
                case 9:
                    i3 = ((api.java.util.List) o2).size();
                    if (i3 != i5) { block = 6; continue; }
                case 10:
                    o3 = ((api.m6.Tuples$n) o0).d();
                    o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                    o2 = api.n6.q.m0(o2);
                    ((api.java.util.ArrayList) o3).add(o2);
                    block = 6; continue;
                case 11:
                    o1 = ((api.m6.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.java.util.HashMap.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Map) o1).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o5 = api.b2.TvAppsManagementViewModel$b.$allocate();
                    i6 = ((api.b2.TvAppsManagementViewModel) self).g(i4);
                    ((api.b2.TvAppsManagementViewModel$b) o5).$init(i4, o3, i6);
                    ((api.java.util.Collection) o2).add(o5);
                    block = 12; continue;
                case 14:
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    o4 = api.b2.TvAppsManagementViewModel$c.$allocate();
                    i5 = ((api.h.AppsProvider$d) o3).c();
                    i5 = ((api.b2.TvAppsManagementViewModel) self).g(i5);
                    ((api.b2.TvAppsManagementViewModel$c) o4).$init(o3, i5);
                    ((api.java.util.Collection) o1).add(o4);
                    block = 15; continue;
                case 17:
                    o0 = api.b2.TvAppsManagementViewModel$d.$allocate();
                    ((api.b2.TvAppsManagementViewModel$d) o0).$init(o2, o1);
                    return o0;
            }
        }
    }

    /** f()Lc4/h; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAppsManagementViewModel) self).configurationLiveData;
        return o0;
    }

    /** g(I)Z */
    public static int g(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.TvAppsManagementViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).h1();
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.D.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.D.FilteringPermissionsBundle) oA1).j();
                    block = 3; continue;
                case 2:
                    uid = 1;
                case 3:
                    return uid;
            }
        }
    }

    /** h(Ll1/f$b;)V */
    public static void h(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.b2.TvAppsManagementViewModel) self).singleThread;
        o0 = api.b2.TvAppsManagementViewModel$e.$allocate();
        ((api.b2.TvAppsManagementViewModel$e) o0).$init(self);
        ((api.p2.WorkExecutor$O) event).a(o0);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvAppsManagementViewModel) self).singleThread;
        o1 = api.b2.TvAppsManagementViewModel$f.$allocate();
        ((api.b2.TvAppsManagementViewModel$f) o1).$init(self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvAppsManagementViewModel) self).configurationHolder;
        o1 = ((api.b2.TvAppsManagementViewModel) self).e();
        ((api.y4.OptionalHolder) o0).d(o1);
        o0 = ((api.b2.TvAppsManagementViewModel) self).configurationLiveData;
        o1 = ((api.b2.TvAppsManagementViewModel) self).configurationHolder;
        ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
        return;
    }

    /** k(IZ)V */
    public static void k(Object self, int uid, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.TvAppsManagementViewModel) self).singleThread;
        o1 = api.b2.TvAppsManagementViewModel$g.$allocate();
        ((api.b2.TvAppsManagementViewModel$g) o1).$init(self, uid, enabled);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.TvAppsManagementViewModel) self).bus;
        o1 = ((api.b2.TvAppsManagementViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
