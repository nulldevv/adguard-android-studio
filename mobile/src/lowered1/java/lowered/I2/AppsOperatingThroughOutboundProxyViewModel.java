package lowered.I2;

/** AppsOperatingThroughOutboundProxyViewModel.kt (I2.l) */
public final class AppsOperatingThroughOutboundProxyViewModel {
    /** Lh/d; */
    public Object appsProvider;
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** LI0/d; */
    public Object outboundProxyManager;
    /** Ln0/b; */
    public Object integrationManager;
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

    /** <init>(Lh/d;Lcom/adguard/android/management/filtering/a;LI0/d;Ln0/b;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object appsProvider, Object filteringManager, Object outboundProxyManager, Object integrationManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        o0 = "appsProvider";
        api.kotlin.jvm.internal.Intrinsics.g(appsProvider, o0);
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.g(filteringManager, o0);
        o0 = "outboundProxyManager";
        api.kotlin.jvm.internal.Intrinsics.g(outboundProxyManager, o0);
        o0 = "integrationManager";
        api.kotlin.jvm.internal.Intrinsics.g(integrationManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).appsProvider = appsProvider;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).filteringManager = filteringManager;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).outboundProxyManager = outboundProxyManager;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).integrationManager = integrationManager;
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).bus = bus;
        appsProvider = api.g5.RealTimeLiveData.$allocate();
        ((api.g5.RealTimeLiveData) appsProvider).$init();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).configurationLiveData = appsProvider;
        appsProvider = api.C5.OptionalHolder.$allocate();
        iA2 = 0;
        filteringManager = null;
        iA3 = 1;
        ((api.C5.OptionalHolder) appsProvider).$init(filteringManager, iA3, filteringManager);
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).configurationHolder = appsProvider;
        appsProvider = "operating-through-outbound-proxy-apps";
        appsProvider = ((api.m3.Threading) threading).b(appsProvider);
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread = appsProvider;
        appsProvider = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) appsProvider).$init();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).subscriptions = appsProvider;
        o5 = api.I2.AppsOperatingThroughOutboundProxyViewModel$a.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$a) o5).$init(self);
        filteringManager = api.I0.OutboundProxyManager$a.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(filteringManager);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = bus;
        filteringManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) appsProvider).add(filteringManager);
        o5 = api.I2.AppsOperatingThroughOutboundProxyViewModel$b.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$b) o5).$init(self);
        filteringManager = api.u1.SystemLocaleChangeReceiver$b.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(filteringManager);
        filteringManager = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) appsProvider).add(filteringManager);
        return;
    }

    /** a(LI2/l;)LC5/b; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) arg1).configurationHolder;
        return arg1;
    }

    /** b(LI2/l;)LI0/d; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) arg1).outboundProxyManager;
        return arg1;
    }

    /** c(LI2/l;LI0/d$a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) arg1).n(arg2);
        return;
    }

    /** d(LI2/l;Lu1/f$b;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) arg1).o(arg2);
        return;
    }

    /** e(LI2/l;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) arg1).p();
        return;
    }

    /** f(LI2/l;Z)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel) arg1).r(arg2);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o2 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).outboundProxyManager;
                    i6 = ((api.I0.OutboundProxyManager) o2).f0();
                    o2 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).integrationManager;
                    o2 = ((api.n0.IntegrationManager) o2).d5();
                    o3 = api.e3.IntegrationInfo$d.b;
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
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
                    i4 = 1;
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    i8 = ((api.java.util.List) o3).size();
                    if (i8 <= i4) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.Integer.valueOf(i5);
                    o5 = ((api.e7.Tuples$n) o0).c();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map.class);
                    ((api.java.util.Map) o5).put(o4, o3);
                    block = 6; continue;
                case 9:
                    i5 = ((api.java.util.List) o3).size();
                    if (i5 != i4) { block = 6; continue; }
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
                    o5 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o5).$init(i3);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o3).getKey();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Number.class);
                    i8 = ((api.java.lang.Number) o8).intValue();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    o9 = api.I2.AppsOperatingThroughOutboundProxyViewModel$c.$allocate();
                    i10 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).m(i8);
                    i11 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).l(i8);
                    ((api.I2.AppsOperatingThroughOutboundProxyViewModel$c) o9).$init(i8, o3, i10, i11);
                    ((api.java.util.Collection) o5).add(o9);
                    block = 12; continue;
                case 14:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    o8 = api.I2.AppsOperatingThroughOutboundProxyViewModel$d.$allocate();
                    i9 = ((api.h.AppsProvider$d) o3).c();
                    i9 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).m(i9);
                    i10 = ((api.h.AppsProvider$d) o3).c();
                    i10 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).l(i10);
                    ((api.I2.AppsOperatingThroughOutboundProxyViewModel$d) o8).$init(o3, i9, i10);
                    ((api.java.util.Collection) o2).add(o8);
                    block = 15; continue;
                case 17:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).configurationHolder;
                    o9 = api.I2.AppsOperatingThroughOutboundProxyViewModel$e.$allocate();
                    if (i6 != 0) { block = 19; continue; }
                case 18:
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    i1 = i4;
                case 20:
                    o8 = api.X4.ViewColorStrategyExtensions.j(i1);
                    o3 = o9;
                    o4 = o5;
                    o5 = o2;
                    ((api.I2.AppsOperatingThroughOutboundProxyViewModel$e) o3).$init(o4, o5, i6, i7, o8);
                    ((api.C5.OptionalHolder) o0).e(o9);
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).configurationLiveData;
                    o1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).configurationHolder;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }

    /** g(IZ)V */
    public static void g(Object self, int uid, int processThroughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o1 = api.I2.AppsOperatingThroughOutboundProxyViewModel$f.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$f) o1).$init(self, uid, processThroughOutboundProxy);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o1 = api.I2.AppsOperatingThroughOutboundProxyViewModel$g.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$g) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o1 = api.I2.AppsOperatingThroughOutboundProxyViewModel$h.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$h) o1).$init(self);
        o0 = api.m3.WorkExecutor$Q.a(o0, o1);
        ((api.m3.Future) o0).c();
        return;
    }

    /** j()Lg5/l; */
    public static Object getConfigurationLiveData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).configurationLiveData;
        return o0;
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o1 = api.I2.AppsOperatingThroughOutboundProxyViewModel$i.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$i) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** l(I)Z */
    public static int l(Object self, int uid) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).outboundProxyManager;
        uid = ((api.I0.OutboundProxyManager) o0).S4(uid);
        return uid;
    }

    /** m(I)Z */
    public static int m(Object self, int uid) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).filteringManager;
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

    /** n(LI0/d$a;)V */
    public static void n(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o0 = api.I2.AppsOperatingThroughOutboundProxyViewModel$j.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$j) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** o(Lu1/f$b;)V */
    public static void o(Object self, Object event) throws Throwable {
        Object o0 = null;
        event = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o0 = api.I2.AppsOperatingThroughOutboundProxyViewModel$k.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$k) o0).$init(self);
        ((api.m3.WorkExecutor$P) event).d(o0);
        return;
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).bus;
        o1 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** q(Z)V */
    public static void q(Object self, int enabled) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).singleThread;
        o1 = api.I2.AppsOperatingThroughOutboundProxyViewModel$l.$allocate();
        ((api.I2.AppsOperatingThroughOutboundProxyViewModel$l) o1).$init(self, enabled);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** r(Z)V */
    public static void r(Object self, int processThroughOutboundProxy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).appsProvider;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).a(i1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    i2 = ((api.h.AppsProvider$d) o2).c();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).outboundProxyManager;
                    oA1 = ((api.I0.OutboundProxyManager) o0).S6(o1, processThroughOutboundProxy);
                    ((api.m3.Future) oA1).c();
                    ((api.I2.AppsOperatingThroughOutboundProxyViewModel) self).p();
                    return;
            }
        }
    }
}
