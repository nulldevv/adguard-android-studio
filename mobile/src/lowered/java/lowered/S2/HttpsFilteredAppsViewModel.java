package lowered.S2;

/** HttpsFilteredAppsViewModel.kt (S2.b) */
public final class HttpsFilteredAppsViewModel {
    /** LS2/b$f; */
    public static Object m;
    /** LC3/n; */
    public static Object n;
    /** LD1/h; */
    public Object links;
    /** Lh/d; */
    public Object appsProvider;
    /** LK0/a; */
    public Object plusManager;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** Lr/a; */
    public Object browsersManager;
    /** Lm3/e; */
    public Object bus;
    /** Lg5/l; */
    public Object configurationLiveData;
    /** LC5/b; */
    public Object configurationHolder;
    /** Lm3/L; */
    public Object singleThread;
    /** LJ/h; */
    public Object checker;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S2.HttpsFilteredAppsViewModel$f.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S2.HttpsFilteredAppsViewModel$f) o0).$init(o1);
        api.S2.HttpsFilteredAppsViewModel.m = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.S2.HttpsFilteredAppsViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.S2.HttpsFilteredAppsViewModel.n = o0;
        return;
    }

    /** <init>(LD1/h;Lh/d;LK0/a;Lcom/adguard/android/management/filtering/a;LJ/i;Lr/a;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object links, Object appsProvider, Object plusManager, Object filteringManager, Object httpsFilteringManager, Object browsersManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "links";
        api.kotlin.jvm.internal.Intrinsics.g(links, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(browsersManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.S2.HttpsFilteredAppsViewModel) self).links = links;
        ((api.S2.HttpsFilteredAppsViewModel) self).appsProvider = appsProvider;
        ((api.S2.HttpsFilteredAppsViewModel) self).plusManager = plusManager;
        ((api.S2.HttpsFilteredAppsViewModel) self).filteringManager = filteringManager;
        ((api.S2.HttpsFilteredAppsViewModel) self).httpsFilteringManager = httpsFilteringManager;
        ((api.S2.HttpsFilteredAppsViewModel) self).browsersManager = browsersManager;
        ((api.S2.HttpsFilteredAppsViewModel) self).bus = bus;
        links = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) links).$init();
        ((api.S2.HttpsFilteredAppsViewModel) self).configurationLiveData = links;
        links = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        appsProvider = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) links).$init(appsProvider, iA3, appsProvider);
        ((api.S2.HttpsFilteredAppsViewModel) self).configurationHolder = links;
        links = "https-filtered-apps";
        links = ((api.m3.Threading) threading).b(links);
        ((api.S2.HttpsFilteredAppsViewModel) self).singleThread = links;
        links = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) links).$init();
        ((api.S2.HttpsFilteredAppsViewModel) self).subscriptions = links;
        o5 = api.S2.HttpsFilteredAppsViewModel$a.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$a) o5).$init(self);
        appsProvider = api.N0.FunctionalityAvailableStateChanged.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(appsProvider);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        appsProvider = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(appsProvider);
        o5 = api.S2.HttpsFilteredAppsViewModel$b.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$b) o5).$init(self);
        appsProvider = api.J.HttpsFilteringManager$a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(appsProvider);
        appsProvider = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) links).add(appsProvider);
        threading = api.S2.HttpsFilteredAppsViewModel$c.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$c) threading).$init(self);
        appsProvider = api.u1.SystemLocaleChangeReceiver$b.class;
        filteringManager = api.kotlin.jvm.internal.Reflection.b(appsProvider);
        iA5 = 0;
        httpsFilteringManager = null;
        iA6 = 0;
        browsersManager = null;
        iA2 = 1;
        plusManager = bus;
        iA7 = iA2;
        appsProvider = ((api.m3.Bus$e) plusManager).b(filteringManager, iA5, iA6, iA7, threading);
        ((api.java.util.ArrayList) links).add(appsProvider);
        return;
    }

    /** a(LS2/b;)Lh/d; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.S2.HttpsFilteredAppsViewModel) arg1).appsProvider;
        return arg1;
    }

    /** b(LS2/b;)Lr/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.S2.HttpsFilteredAppsViewModel) arg1).browsersManager;
        return arg1;
    }

    /** c(LS2/b;)LJ/h; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.S2.HttpsFilteredAppsViewModel) arg1).checker;
        return arg1;
    }

    /** d(LS2/b;)LC5/b; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.S2.HttpsFilteredAppsViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** e(LS2/b;)LJ/i; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.S2.HttpsFilteredAppsViewModel) arg1).httpsFilteringManager;
        return arg1;
    }

    /** f(LS2/b;)LK0/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.S2.HttpsFilteredAppsViewModel) arg1).plusManager;
        return arg1;
    }

    /** g(LS2/b;I)Z */
    public static int g(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.S2.HttpsFilteredAppsViewModel) arg1).t(arg2);
        return iA0;
    }

    /** h(LS2/b;I)Z */
    public static int h(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.S2.HttpsFilteredAppsViewModel) arg1).u(arg2);
        return iA0;
    }

    /** i(LS2/b;LJ/i$a;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.S2.HttpsFilteredAppsViewModel) arg1).v(arg2);
        return;
    }

    /** j(LS2/b;LN0/d;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.S2.HttpsFilteredAppsViewModel) arg1).w(arg2);
        return;
    }

    /** k(LS2/b;Lu1/f$b;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.S2.HttpsFilteredAppsViewModel) arg1).x(arg2);
        return;
    }

    /** l(LS2/b;)V */
    public static void l(Object arg1) throws Throwable {
        ((api.S2.HttpsFilteredAppsViewModel) arg1).y();
        return;
    }

    /** m(LS2/b;LJ/h;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.S2.HttpsFilteredAppsViewModel) arg1).checker = arg2;
        return;
    }

    /** u(I)Z */
    public static int u(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    uid = ((api.F.FilteringPermissionsBundle) oA1).j();
                    block = 3; continue;
                case 2:
                    uid = 1;
                case 3:
                    return uid;
            }
        }
    }

    /** x(Lu1/f$b;)V */
    public static void x(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o0 = api.S2.HttpsFilteredAppsViewModel$o.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$o) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.S2.HttpsFilteredAppsViewModel) o0).appsProvider;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.AppsProvider) o1).a(i2);
                    o3 = ((api.S2.HttpsFilteredAppsViewModel) o0).plusManager;
                    i4 = 0;
                    o4 = null;
                    i5 = 3;
                    o3 = api.K0.PlusManager$b.a(o3, o4, o4, i5, o4);
                    i3 = api.M0.PlusStateExtensions.a(o3);
                    o4 = ((api.S2.HttpsFilteredAppsViewModel) o0).httpsFilteringManager;
                    o4 = ((api.J.HttpsFilteringManager) o4).B4();
                    i8 = ((api.J.HttpsFilteringState) o4).getHttpsFilteringEnabled();
                    i9 = ((api.J.HttpsFilteringState) o4).getCertificateInstalled();
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.h.AppsProvider$d.class);
                    i6 = ((api.h.AppsProvider$d) o6).c();
                    o6 = api.java.lang.Integer.valueOf(i6);
                    o7 = ((api.java.util.Map) o4).get(o6);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    ((api.java.util.Map) o4).put(o6, o7);
                case 4:
                    o7 = bridge.Runtime.cast(o7, api.java.util.List.class);
                    ((api.java.util.List) o7).add(o5);
                    block = 1; continue;
                case 5:
                    o1 = api.e7.Tuples$n.$allocate();
                    o5 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o5).$init();
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    ((api.e7.Tuples$n) o1).$init(o5, o6);
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    i6 = 1;
                    if (i5 == 0) { block = 11; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o5).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Number.class);
                    i7 = ((api.java.lang.Number) o7).intValue();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    i10 = ((api.java.util.List) o5).size();
                    if (i10 <= i6) { block = 9; continue; }
                case 8:
                    o6 = api.java.lang.Integer.valueOf(i7);
                    o7 = ((api.e7.Tuples$n) o1).c();
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map.class);
                    ((api.java.util.Map) o7).put(o6, o5);
                    block = 6; continue;
                case 9:
                    i7 = ((api.java.util.List) o5).size();
                    if (i7 != i6) { block = 6; continue; }
                case 10:
                    o6 = ((api.e7.Tuples$n) o1).d();
                    o6 = bridge.Runtime.cast(o6, api.java.util.ArrayList.class);
                    o5 = api.f7.q.l0(o5);
                    ((api.java.util.ArrayList) o6).add(o5);
                    block = 6; continue;
                case 11:
                    o4 = ((api.e7.Tuples$n) o1).a();
                    o4 = bridge.Runtime.cast(o4, api.java.util.HashMap.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.util.ArrayList.class);
                    o7 = api.java.util.ArrayList.$allocate();
                    i5 = ((api.java.util.Map) o4).size();
                    ((api.java.util.ArrayList) o7).$init(i5);
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 12:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 24; continue; }
                case 13:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o10 = ((api.java.util.Map$Entry) o5).getKey();
                    o10 = bridge.Runtime.cast(o10, api.java.lang.Number.class);
                    i12 = ((api.java.lang.Number) o10).intValue();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    o13 = o5;
                    o13 = bridge.Runtime.cast(o13, api.java.util.List.class);
                    i14 = ((api.S2.HttpsFilteredAppsViewModel) o0).u(i12);
                    i15 = ((api.S2.HttpsFilteredAppsViewModel) o0).t(i12);
                    if (i3 != 0) { block = 22; continue; }
                case 14:
                    i5 = (o13 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    i5 = ((api.java.util.Collection) o13).isEmpty();
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    block = 21; continue;
                case 17:
                    o5 = ((api.java.lang.Iterable) o13).iterator();
                case 18:
                    i10 = ((api.java.util.Iterator) o5).hasNext();
                    if (i10 == 0) { block = 21; continue; }
                case 19:
                    o10 = ((api.java.util.Iterator) o5).next();
                    o10 = bridge.Runtime.cast(o10, api.h.AppsProvider$d.class);
                    o11 = ((api.S2.HttpsFilteredAppsViewModel) o0).browsersManager;
                    o10 = ((api.h.AppsProvider$d) o10).b();
                    i10 = ((api.r.BrowsersManager) o11).a(o10);
                    if (i10 == 0) { block = 18; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i16 = i2;
                    block = 23; continue;
                case 22:
                    i16 = i6;
                case 23:
                    o5 = api.S2.HttpsFilteredAppsViewModel$d.$allocate();
                    o11 = o5;
                    ((api.S2.HttpsFilteredAppsViewModel$d) o11).$init(i12, o13, i14, i15, i16);
                    ((api.java.util.Collection) o7).add(o5);
                    block = 12; continue;
                case 24:
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 25:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 32; continue; }
                case 26:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.h.AppsProvider$d.class);
                    o10 = api.S2.HttpsFilteredAppsViewModel$e.$allocate();
                    i11 = ((api.h.AppsProvider$d) o5).c();
                    i11 = ((api.S2.HttpsFilteredAppsViewModel) o0).u(i11);
                    i12 = ((api.h.AppsProvider$d) o5).c();
                    i12 = ((api.S2.HttpsFilteredAppsViewModel) o0).t(i12);
                    if (i3 != 0) { block = 30; continue; }
                case 27:
                    o13 = ((api.S2.HttpsFilteredAppsViewModel) o0).browsersManager;
                    o14 = ((api.h.AppsProvider$d) o5).b();
                    i13 = ((api.r.BrowsersManager) o13).a(o14);
                    if (i13 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    i13 = i2;
                    block = 31; continue;
                case 30:
                    i13 = i6;
                case 31:
                    ((api.S2.HttpsFilteredAppsViewModel$e) o10).$init(o5, i11, i12, i13);
                    ((api.java.util.Collection) o4).add(o10);
                    block = 25; continue;
                case 32:
                    o1 = ((api.S2.HttpsFilteredAppsViewModel) o0).configurationHolder;
                    o3 = api.S2.HttpsFilteredAppsViewModel$g.$allocate();
                    if (i8 == 0) { block = 35; continue; }
                case 33:
                    if (i9 == 0) { block = 35; continue; }
                case 34:
                    i2 = i6;
                case 35:
                    o10 = api.X4.ViewColorStrategyExtensions.j(i2);
                    o5 = o3;
                    o6 = o7;
                    o7 = o4;
                    ((api.S2.HttpsFilteredAppsViewModel$g) o5).$init(o6, o7, i8, i9, o10);
                    ((api.C5.OptionalHolder) o1).e(o3);
                    o1 = ((api.S2.HttpsFilteredAppsViewModel) o0).configurationLiveData;
                    o2 = ((api.S2.HttpsFilteredAppsViewModel) o0).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }

    /** A()V */
    public static void A(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$q.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$q) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** B(Z)V */
    public static void B(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$r.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$r) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** n(Ljava/util/Map;Z)V */
    public static void n(Object self, Object apps, int filterHttpsTraffic) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "apps";
        api.kotlin.jvm.internal.Intrinsics.g(apps, o0);
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$i.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$i) o1).$init(apps, self, filterHttpsTraffic);
        apps = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) apps).c();
        return;
    }

    /** o(IZ)V */
    public static void o(Object self, int uid, int filterHttpsTraffic) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$j.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$j) o1).$init(self, uid, filterHttpsTraffic);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).bus;
        o1 = ((api.S2.HttpsFilteredAppsViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$k.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$k) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** q()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).configurationLiveData;
        return o0;
    }

    /** r()Ljava/lang/String; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).links;
        o0 = ((api.D1.Links) o0).e0();
        return o0;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$l.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$l) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** t(I)Z */
    public static int t(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.HttpsFilteredAppsViewModel) self).checker;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.J.HttpsFilteringChecker) o0).c(uid, i1, i1);
                    block = 3; continue;
                case 2:
                    oA1 = api.S2.HttpsFilteredAppsViewModel.n;
                    o0 = "Checker for \'filter HTTPS traffic\' doesn\'t exist\'";
                    ((api.C3.Logger) oA1).warn(o0);
                case 3:
                    return i1;
            }
        }
    }

    /** v(LJ/i$a;)V */
    public static void v(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o0 = api.S2.HttpsFilteredAppsViewModel$m.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$m) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** w(LN0/d;)V */
    public static void w(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o0 = api.S2.HttpsFilteredAppsViewModel$n.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$n) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** z()LS2/b$h; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.S2.HttpsFilteredAppsViewModel) self).singleThread;
        o1 = api.S2.HttpsFilteredAppsViewModel$p.$allocate();
        ((api.S2.HttpsFilteredAppsViewModel$p) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.S2.HttpsFilteredAppsViewModel$h.class);
        return o0;
    }
}
