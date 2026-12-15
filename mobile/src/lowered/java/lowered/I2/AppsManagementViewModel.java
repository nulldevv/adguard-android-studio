package lowered.I2;

/** AppsManagementViewModel.kt (I2.k) */
public final class AppsManagementViewModel {
    /** LK0/a; */
    public Object plusManager;
    /** Lh/d; */
    public Object appsProvider;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LJ/i; */
    public Object httpsFilteringManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** LH/x; */
    public Object firewallManager;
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
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <init>(LK0/a;Lh/d;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;LH/x;Lr/a;Lm3/e;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object plusManager, Object appsProvider, Object filteringManager, Object httpsFilteringManager, Object outboundProxyManager, Object firewallManager, Object browsersManager, Object bus, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0, iA4 = 0, iA5 = 0, iA6 = 0, iA7 = 0;
        o0 = "plusManager";
        api.kotlin.jvm.internal.Intrinsics.g(plusManager, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(httpsFilteringManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "firewallManager";
        api.kotlin.jvm.internal.Intrinsics.g(firewallManager, o0);
        o0 = "browsersManager";
        api.kotlin.jvm.internal.Intrinsics.g(browsersManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.M5.TelemetryViewModel) self).$init(eventsManager);
        ((api.I2.AppsManagementViewModel) self).plusManager = plusManager;
        ((api.I2.AppsManagementViewModel) self).appsProvider = appsProvider;
        ((api.I2.AppsManagementViewModel) self).filteringManager = filteringManager;
        ((api.I2.AppsManagementViewModel) self).httpsFilteringManager = httpsFilteringManager;
        ((api.I2.AppsManagementViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.I2.AppsManagementViewModel) self).firewallManager = firewallManager;
        ((api.I2.AppsManagementViewModel) self).browsersManager = browsersManager;
        ((api.I2.AppsManagementViewModel) self).bus = bus;
        plusManager = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) plusManager).$init();
        ((api.I2.AppsManagementViewModel) self).configurationLiveData = plusManager;
        plusManager = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        appsProvider = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) plusManager).$init(appsProvider, iA3, appsProvider);
        ((api.I2.AppsManagementViewModel) self).configurationHolder = plusManager;
        plusManager = "apps-management";
        plusManager = ((api.m3.Threading) threading).b(plusManager);
        ((api.I2.AppsManagementViewModel) self).singleThread = plusManager;
        plusManager = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) plusManager).$init();
        ((api.I2.AppsManagementViewModel) self).subscriptions = plusManager;
        browsersManager = api.I2.AppsManagementViewModel$a.$allocate();
        ((api.I2.AppsManagementViewModel$a) browsersManager).$init(self);
        appsProvider = api.com.adguard.android.management.filtering.FilteringManager$a.class;
        filteringManager = api.kotlin.jvm.internal.Reflection.b(appsProvider);
        iA4 = 0;
        httpsFilteringManager = null;
        iA5 = 0;
        outboundProxyManager = null;
        iA6 = 1;
        appsProvider = bus;
        appsProvider = ((api.m3.Bus$e) appsProvider).b(filteringManager, iA4, iA5, iA6, browsersManager);
        ((api.java.util.ArrayList) plusManager).add(appsProvider);
        appsProvider = api.I2.AppsManagementViewModel$b.$allocate();
        ((api.I2.AppsManagementViewModel$b) appsProvider).$init(self);
        filteringManager = api.u1.SystemLocaleChangeReceiver$b.class;
        httpsFilteringManager = api.kotlin.jvm.internal.Reflection.b(filteringManager);
        iA6 = 0;
        firewallManager = null;
        iA7 = 1;
        filteringManager = bus;
        bus = appsProvider;
        appsProvider = ((api.m3.Bus$e) filteringManager).b(httpsFilteringManager, iA5, iA6, iA7, bus);
        ((api.java.util.ArrayList) plusManager).add(appsProvider);
        return;
    }

    /** C(I)Z */
    public static int C(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel) self).filteringManager;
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

    /** E(Lu1/f$b;)V */
    public static void E(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.I2.AppsManagementViewModel) self).singleThread;
        o0 = api.I2.AppsManagementViewModel$n.$allocate();
        ((api.I2.AppsManagementViewModel$n) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** F()V */
    public static void F(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o1 = ((api.I2.AppsManagementViewModel) self).plusManager;
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    o1 = api.K0.PlusManager$b.a(o1, o2, o2, i3, o2);
                    i1 = api.M0.PlusStateExtensions.a(o1);
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    i4 = ((api.h.AppsProvider$d) o4).c();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = ((api.java.util.Map) o2).get(o4);
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o2).put(o4, o5);
                case 4:
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    ((api.java.util.List) o5).add(o3);
                    block = 1; continue;
                case 5:
                    o0 = api.e7.Tuples$n.$allocate();
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    ((api.e7.Tuples$n) o0).$init(o3, o4);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i5 = ((api.java.util.List) o3).size();
                    i6 = 1;
                    if (i5 <= i6) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = ((api.e7.Tuples$n) o0).c();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map.class);
                    ((api.java.util.Map) o5).put(o4, o3);
                    block = 6; continue;
                case 9:
                    i4 = ((api.java.util.List) o3).size();
                    if (i4 != i6) { block = 6; continue; }
                case 10:
                    o4 = ((api.e7.Tuples$n) o0).d();
                    o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                    o3 = api.f7.q.l0(o3);
                    ((api.java.util.ArrayList) o4).add(o3);
                    block = 6; continue;
                case 11:
                    o2 = ((api.e7.Tuples$n) o0).a();
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o4 = ((api.I2.AppsManagementViewModel) self).K(o4, i5, i1);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 12; continue;
                case 14:
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o0, i4);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.h.AppsProvider$d.class);
                    o4 = ((api.I2.AppsManagementViewModel) self).L(o4, i1);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 15; continue;
                case 17:
                    o0 = ((api.I2.AppsManagementViewModel) self).configurationHolder;
                    o4 = api.I2.AppsManagementViewModel$e.$allocate();
                    o5 = api.X4.ViewColorStrategyExtensions.j(i1);
                    ((api.I2.AppsManagementViewModel$e) o4).$init(o3, o2, i1, o5);
                    ((api.C5.OptionalHolder) o0).e(o4);
                    o0 = ((api.I2.AppsManagementViewModel) self).configurationLiveData;
                    o1 = ((api.I2.AppsManagementViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** c(LI2/k;)Lh/d; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).appsProvider;
        return arg1;
    }

    /** d(LI2/k;)Lr/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).browsersManager;
        return arg1;
    }

    /** e(LI2/k;)LC5/b; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** f(LI2/k;)Lcom/adguard/android/management/filtering/a; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).filteringManager;
        return arg1;
    }

    /** g(LI2/k;)LH/x; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).firewallManager;
        return arg1;
    }

    /** h(LI2/k;)LJ/i; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).httpsFilteringManager;
        return arg1;
    }

    /** i(LI2/k;)LI0/d; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** j(LI2/k;)LK0/a; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).plusManager;
        return arg1;
    }

    /** k(LI2/k;I)Z */
    public static int k(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.AppsManagementViewModel) arg1).x(arg2);
        return iA0;
    }

    /** l(LI2/k;I)Z */
    public static int l(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.AppsManagementViewModel) arg1).y(arg2);
        return iA0;
    }

    /** m(LI2/k;Lcom/adguard/android/management/filtering/a$a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppsManagementViewModel) arg1).D(arg2);
        return;
    }

    /** n(LI2/k;Lu1/f$b;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppsManagementViewModel) arg1).E(arg2);
        return;
    }

    /** o(LI2/k;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.I2.AppsManagementViewModel) arg1).F();
        return;
    }

    /** p(LI2/k;Ljava/util/List;IZ)LI2/k$c; */
    public static Object p(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).K(arg2, arg3, arg4);
        return arg1;
    }

    /** q(LI2/k;Lh/d$d;Z)LI2/k$d; */
    public static Object q(Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = ((api.I2.AppsManagementViewModel) arg1).L(arg2, arg3);
        return arg1;
    }

    /** x(I)Z */
    public static int x(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel) self).filteringManager;
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).C1();
                    oA1 = api.java.lang.Integer.valueOf(uid);
                    oA1 = ((api.java.util.Map) o0).get(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.F.FilteringPermissionsBundle.class);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    oA1 = ((api.z1.PersistentFilteringPermissionsBundle) oA1).getBlockAds();
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    uid = ((api.java.lang.Boolean) oA1).booleanValue();
                    block = 4; continue;
                case 3:
                    uid = 1;
                case 4:
                    return uid;
            }
        }
    }

    /** y(I)Z */
    public static int y(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel) self).filteringManager;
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

    /** A(I)Z */
    public static int A(Object self, int uid) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I2.AppsManagementViewModel) self).httpsFilteringManager;
        o0 = ((api.J.HttpsFilteringManager) o0).m4();
        i1 = 0;
        o1 = null;
        uid = ((api.J.HttpsFilteringChecker) o0).c(uid, i1, i1);
        return uid;
    }

    /** B(I)Z */
    public static int B(Object self, int uid) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).outboundProxyManager;
        uid = ((api.I0.OutboundProxyManager) o0).S4(uid);
        return uid;
    }

    /** D(Lcom/adguard/android/management/filtering/a$a;)V */
    public static void D(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.I2.AppsManagementViewModel) self).singleThread;
        o0 = api.I2.AppsManagementViewModel$m.$allocate();
        ((api.I2.AppsManagementViewModel$m) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** G()LI2/k$f; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$o.$allocate();
        ((api.I2.AppsManagementViewModel$o) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.I2.AppsManagementViewModel$f.class);
        return o0;
    }

    /** H()LI2/k$g; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$p.$allocate();
        ((api.I2.AppsManagementViewModel$p) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        o0 = ((api.m3.Future) o0).c();
        o0 = bridge.Runtime.cast(o0, api.I2.AppsManagementViewModel$g.class);
        return o0;
    }

    /** I(ZZZZZ)V */
    public static void I(Object self, int resetRouting, int resetFiltering, int resetHttpsFiltering, int resetProxy, int resetFirewall) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o8 = null, oA1 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o8 = api.I2.AppsManagementViewModel$q.$allocate();
        o1 = o8;
        i2 = resetRouting;
        o3 = self;
        i4 = resetFiltering;
        i5 = resetHttpsFiltering;
        i6 = resetProxy;
        i7 = resetFirewall;
        ((api.I2.AppsManagementViewModel$q) o1).$init(i2, o3, i4, i5, i6, i7);
        oA1 = api.m3.WorkExecutor$Q.a(o0, o8);
        ((api.m3.Future) oA1).c();
        return;
    }

    /** J(Ljava/util/List;Z)V */
    public static void J(Object self, Object uids, int filterTrafficAllowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$r.$allocate();
        ((api.I2.AppsManagementViewModel$r) o1).$init(self, uids, filterTrafficAllowed);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** K(Ljava/util/List;IZ)LI2/k$c; */
    public static Object K(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i2 = arg2;
                    i1 = 1;
                    i3 = 0;
                    o3 = null;
                    o4 = arg1;
                    if (arg3 != 0) { block = 9; continue; }
                case 1:
                    i5 = (o4 instanceof api.java.util.Collection ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 2:
                    i5 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o5 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 6:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.h.AppsProvider$d.class);
                    o7 = ((api.I2.AppsManagementViewModel) o0).browsersManager;
                    o6 = ((api.h.AppsProvider$d) o6).b();
                    i6 = ((api.r.BrowsersManager) o7).a(o6);
                    if (i6 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i6 = i3;
                    block = 10; continue;
                case 9:
                    i6 = i1;
                case 10:
                    i5 = ((api.I2.AppsManagementViewModel) self).C(i2);
                    o12 = api.I2.AppsManagementViewModel$c.$allocate();
                    o7 = api.X4.ViewColorStrategyExtensions.j(i5);
                    i8 = ((api.I2.AppsManagementViewModel) self).x(i2);
                    if (i8 == 0) { block = 13; continue; }
                case 11:
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    i8 = i1;
                    block = 14; continue;
                case 13:
                    i8 = i3;
                case 14:
                    i9 = ((api.I2.AppsManagementViewModel) self).y(i2);
                    i10 = ((api.I2.AppsManagementViewModel) self).A(i2);
                    i11 = ((api.I2.AppsManagementViewModel) self).B(i2);
                    i13 = ((api.I2.AppsManagementViewModel) self).z(i2);
                    o1 = o12;
                    i2 = arg2;
                    o3 = arg1;
                    o4 = o7;
                    i7 = i8;
                    i8 = i9;
                    i9 = i10;
                    i10 = i11;
                    i11 = i13;
                    ((api.I2.AppsManagementViewModel$c) o1).$init(i2, o3, o4, i5, i6, i7, i8, i9, i10, i11);
                    return o12;
            }
        }
    }

    /** L(Lh/d$d;Z)LI2/k$d; */
    public static Object L(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.I2.AppsManagementViewModel) self).browsersManager;
                    o2 = ((api.h.AppsProvider$d) arg1).b();
                    arg2 = ((api.r.BrowsersManager) oA2).a(o2);
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i6 = i1;
                    block = 5; continue;
                case 4:
                    i6 = i0;
                case 5:
                    arg2 = ((api.h.AppsProvider$d) arg1).c();
                    i5 = ((api.I2.AppsManagementViewModel) self).C(arg2);
                    oA2 = api.I2.AppsManagementViewModel$d.$allocate();
                    o4 = api.X4.ViewColorStrategyExtensions.j(i5);
                    i2 = ((api.h.AppsProvider$d) arg1).c();
                    i2 = ((api.I2.AppsManagementViewModel) self).x(i2);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    i7 = i0;
                    block = 9; continue;
                case 8:
                    i7 = i1;
                case 9:
                    i0 = ((api.h.AppsProvider$d) arg1).c();
                    i8 = ((api.I2.AppsManagementViewModel) self).y(i0);
                    i0 = ((api.h.AppsProvider$d) arg1).c();
                    i9 = ((api.I2.AppsManagementViewModel) self).A(i0);
                    i0 = ((api.h.AppsProvider$d) arg1).c();
                    i10 = ((api.I2.AppsManagementViewModel) self).B(i0);
                    i0 = ((api.h.AppsProvider$d) arg1).c();
                    i11 = ((api.I2.AppsManagementViewModel) self).z(i0);
                    o2 = oA2;
                    o3 = arg1;
                    ((api.I2.AppsManagementViewModel$d) o2).$init(o3, o4, i5, i6, i7, i8, i9, i10, i11);
                    return oA2;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.M5.ViewModel) self).onCleared();
        o0 = ((api.I2.AppsManagementViewModel) self).bus;
        o1 = ((api.I2.AppsManagementViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** r(Ljava/util/List;Z)V */
    public static void r(Object self, Object uids, int blockAdsAllowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$h.$allocate();
        ((api.I2.AppsManagementViewModel$h) o1).$init(self, uids, blockAdsAllowed);
        uids = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) uids).c();
        return;
    }

    /** s(Ljava/util/List;Z)V */
    public static void s(Object self, Object uids, int filterTrafficAllowed) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "uids";
        api.kotlin.jvm.internal.Intrinsics.g(uids, o0);
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$i.$allocate();
        ((api.I2.AppsManagementViewModel$i) o1).$init(self, uids, filterTrafficAllowed);
        uids = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) uids).c();
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$j.$allocate();
        ((api.I2.AppsManagementViewModel$j) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$k.$allocate();
        ((api.I2.AppsManagementViewModel$k) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** v()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).configurationLiveData;
        return o0;
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsManagementViewModel) self).singleThread;
        o1 = api.I2.AppsManagementViewModel$l.$allocate();
        ((api.I2.AppsManagementViewModel$l) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** z(I)Z */
    public static int z(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsManagementViewModel) self).firewallManager;
                    oA1 = ((api.H.FirewallManager) o0).Z6(uid);
                    i0 = (oA1 instanceof api.H.FirewallStrategies$w ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    uid = 0;
                    oA1 = null;
                    block = 6; continue;
                case 2:
                    i0 = (oA1 instanceof api.H.FirewallStrategies$v ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    uid = i1;
                    block = 6; continue;
                case 4:
                    if (oA1 != null) { block = 7; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    return uid;
                case 7:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }
}
