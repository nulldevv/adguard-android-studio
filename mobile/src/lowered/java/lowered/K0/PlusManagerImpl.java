package lowered.K0;

/** PlusManagerImpl.kt (K0.b) */
public final class PlusManagerImpl {
    /** LK0/b$b; */
    public static Object n;
    /** LC3/n; */
    public static Object o;
    /** LE1/L; */
    public Object storage;
    /** LN0/g; */
    public Object backendSupporter;
    /** LN0/i; */
    public Object notificationAssistant;
    /** LJ3/t; */
    public Object eventsManager;
    /** Lm3/e; */
    public Object bus;
    /** Lm3/L; */
    public Object singleThread;
    /** LK0/b$a; */
    public Object assistant;
    /** Ljava/lang/Object; */
    public Object listenersSync;
    /** Ljava/util/List; */
    public Object listeners;
    /** Lj3/a; */
    public Object supportedStateFromBackend;
    /** LN0/k; */
    public Object _state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K0.PlusManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K0.PlusManagerImpl$b) o0).$init(o1);
        api.K0.PlusManagerImpl.n = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.K0.PlusManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.K0.PlusManagerImpl.o = o0;
        return;
    }

    /** <init>(LE1/L;LN0/g;LN0/i;LJ3/t;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object storage, Object backendSupporter, Object notificationAssistant, Object eventsManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0, iA3 = 0;
        long lA2 = 0L;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.g(storage, o0);
        o0 = "backendSupporter";
        api.kotlin.jvm.internal.Intrinsics.g(backendSupporter, o0);
        o0 = "notificationAssistant";
        api.kotlin.jvm.internal.Intrinsics.g(notificationAssistant, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K0.PlusManagerImpl) self).storage = storage;
        ((api.K0.PlusManagerImpl) self).backendSupporter = backendSupporter;
        ((api.K0.PlusManagerImpl) self).notificationAssistant = notificationAssistant;
        ((api.K0.PlusManagerImpl) self).eventsManager = eventsManager;
        ((api.K0.PlusManagerImpl) self).bus = bus;
        storage = "plus-manager";
        storage = ((api.m3.Threading) threading).b(storage);
        ((api.K0.PlusManagerImpl) self).singleThread = storage;
        storage = api.K0.PlusManagerImpl$a.$allocate();
        iA2 = 0;
        backendSupporter = null;
        iA3 = 1;
        ((api.K0.PlusManagerImpl$a) storage).$init(backendSupporter, iA3, backendSupporter);
        ((api.K0.PlusManagerImpl) self).assistant = storage;
        storage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) storage).$init();
        ((api.K0.PlusManagerImpl) self).listenersSync = storage;
        storage = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) storage).$init();
        ((api.K0.PlusManagerImpl) self).listeners = storage;
        storage = api.j3.CacheBox.$allocate();
        o1 = api.j3.CacheExpire$a.$allocate();
        lA2 = 1800000L;
        ((api.j3.CacheExpire$a) o1).$init(lA2);
        o4 = api.K0.PlusManagerImpl$h.$allocate();
        ((api.K0.PlusManagerImpl$h) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = storage;
        ((api.j3.CacheBox) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.K0.PlusManagerImpl) self).supportedStateFromBackend = storage;
        return;
    }

    /** C7(LK0/b;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k; */
    public static Object C7(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.K0.PlusManager$a$a.a;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.K0.PlusManager$e$b.b;
                case 4:
                    arg1 = ((api.K0.PlusManagerImpl) arg1).o7(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** D(LK0/b;)LN0/g; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.K0.PlusManagerImpl) arg1).backendSupporter;
        return arg1;
    }

    /** K1(LK0/b;)Ljava/lang/Object; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.K0.PlusManagerImpl) arg1).listenersSync;
        return arg1;
    }

    /** R0(LK0/b;)Lm3/e; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.K0.PlusManagerImpl) arg1).bus;
        return arg1;
    }

    /** U0(LK0/b;)Ljava/util/List; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.K0.PlusManagerImpl) arg1).listeners;
        return arg1;
    }

    /** c2(LK0/b;LK0/a$a;LK0/a$e;)LN0/k; */
    public static Object c2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.K0.PlusManagerImpl) arg1).o7(arg2, arg3);
        return arg1;
    }

    /** z(LK0/b;Ljava/lang/String;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.K0.PlusManagerImpl) arg1).O2(arg2);
        return;
    }

    /** A5()LN0/k; */
    public static Object getCachedState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.PlusManagerImpl) self).assistant;
                    o0 = ((api.K0.PlusManagerImpl$a) o0).getDefaultCachedPlusState();
                case 2:
                    return o0;
            }
        }
    }

    /** Ha(I)V */
    public static void Ha(Object self, int id) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.PlusManagerImpl) self).notificationAssistant;
        ((api.N0.PlusManagerNotificationAssistant) o0).b(id);
        return;
    }

    /** N6()LN0/k; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.PlusManagerImpl) self)._state;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.PlusManagerImpl) self).getCachedState();
                    ((api.K0.PlusManagerImpl) self)._state = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** O2(Ljava/lang/String;)V */
    public static void O2(Object self, Object licenseKey) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (licenseKey == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.PlusManagerImpl) self).backendSupporter;
                    ((api.N0.PlusManagerBackendSupporter) o0).Y1(licenseKey);
                    licenseKey = ((api.K0.PlusManagerImpl) self).supportedStateFromBackend;
                    ((api.j3.CacheBox) licenseKey).g();
                case 2:
                    return;
            }
        }
    }

    /** S2()Lc0/a; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c0.PlusSettingsImpExData.$allocate();
        o1 = ((api.K0.PlusManagerImpl) self).s6();
        ((api.c0.PlusSettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** T9(ZLK0/a$e;)LN0/k; */
    public static Object T9(Object self, int resetCache, Object retryStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (resetCache == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.K0.PlusManagerImpl) self).supportedStateFromBackend;
                    ((api.j3.CacheBox) oA1).g();
                case 2:
                    oA1 = ((api.K0.PlusManagerImpl) self).supportedStateFromBackend;
                    resetCache = ((api.j3.CacheBox) oA1).d();
                    i0 = 0;
                    o0 = null;
                    if (resetCache != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    oA1 = ((api.K0.PlusManagerImpl) self).supportedStateFromBackend;
                    oA1 = ((api.j3.CacheBox) oA1).b();
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState.class);
                    o2 = api.N0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = o0;
                case 7:
                    oA1 = bridge.Runtime.cast(oA1, api.N0.PlusState.class);
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    return oA1;
                case 9:
                    resetCache = (retryStrategy instanceof api.K0.PlusManager$e$b ? 1 : 0);
                    if (resetCache == 0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    resetCache = (retryStrategy instanceof api.K0.PlusManager$e$c ? 1 : 0);
                    if (resetCache == 0) { block = 21; continue; }
                case 12:
                    retryStrategy = bridge.Runtime.cast(retryStrategy, api.K0.PlusManager$e$c.class);
                    resetCache = ((api.K0.PlusManager$e$c) retryStrategy).getRetryCount();
                case 13:
                    if (resetCache <= 0) { block = 20; continue; }
                case 14:
                    retryStrategy = api.K0.PlusManagerImpl.o;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to get state from backend. Remaining retry count: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(resetCache);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) retryStrategy).debug(o1);
                    retryStrategy = ((api.K0.PlusManagerImpl) self).supportedStateFromBackend;
                    ((api.j3.CacheBox) retryStrategy).g();
                    retryStrategy = ((api.K0.PlusManagerImpl) self).supportedStateFromBackend;
                    retryStrategy = ((api.j3.CacheBox) retryStrategy).b();
                    o1 = retryStrategy;
                    o1 = bridge.Runtime.cast(o1, api.N0.PlusState.class);
                    o2 = api.N0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    retryStrategy = o0;
                case 17:
                    retryStrategy = bridge.Runtime.cast(retryStrategy, api.N0.PlusState.class);
                    if (retryStrategy == null) { block = 19; continue; }
                case 18:
                    return retryStrategy;
                case 19:
                    resetCache = resetCache + -1;
                    block = 13; continue;
                case 20:
                    return o0;
                case 21:
                    oA1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** V4()LN0/k; */
    public static Object V4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K0.PlusManagerImpl) self).singleThread;
        o1 = api.K0.PlusManagerImpl$g.$allocate();
        ((api.K0.PlusManagerImpl$g) o1).$init(self);
        o0 = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.N0.PlusState.class);
        return o0;
    }

    /** Y1(Ljava/lang/String;)LN0/f; */
    public static Object Y1(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = ((api.K0.PlusManagerImpl) self).singleThread;
        o1 = api.K0.PlusManagerImpl$c.$allocate();
        ((api.K0.PlusManagerImpl$c) o1).$init(self, key);
        key = ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        key = bridge.Runtime.cast(key, api.N0.LicenseActivationState.class);
        return key;
    }

    /** cb()LN0/k; */
    public static Object cb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.PlusManagerImpl) self).getState();
        return o0;
    }

    /** e2(Lc0/a;)V */
    public static void e2(Object self, Object params) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "params";
        api.kotlin.jvm.internal.Intrinsics.g(params, o0);
        o0 = ((api.K0.PlusManagerImpl) self).singleThread;
        o1 = api.K0.PlusManagerImpl$d.$allocate();
        ((api.K0.PlusManagerImpl$d) o1).$init(self, params);
        ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        return;
    }

    /** fa(LN0/k;)V */
    public static void fa(Object self, Object newState) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.PlusManagerImpl) self).storage;
        ((api.E1.PlusSettingsStorage) o0).a(newState);
        return;
    }

    /** l7(LK0/a$a;LK0/a$e;)LN0/k; */
    public static Object l7(Object self, Object cacheStrategy, Object retryStrategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "cacheStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(cacheStrategy, o0);
        o0 = "retryStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(retryStrategy, o0);
        o0 = ((api.K0.PlusManagerImpl) self).singleThread;
        o1 = api.K0.PlusManagerImpl$f.$allocate();
        ((api.K0.PlusManagerImpl$f) o1).$init(self, cacheStrategy, retryStrategy);
        cacheStrategy = api.m3.WorkExecutor$Q.a(o0, o1);
        cacheStrategy = ((api.m3.Future) cacheStrategy).c();
        cacheStrategy = bridge.Runtime.cast(cacheStrategy, api.N0.PlusState.class);
        return cacheStrategy;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c0.PlusSettingsImpExData.class);
        ((api.K0.PlusManagerImpl) self).e2(arg1);
        return;
    }

    /** o7(LK0/a$a;LK0/a$e;)LN0/k; */
    public static Object o7(Object self, Object cacheStrategy, Object retryStrategy) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (cacheStrategy instanceof api.K0.PlusManager$a$b ? 1 : 0);
                    retryStrategy = ((api.K0.PlusManagerImpl) self).T9(i0, retryStrategy);
                    if (retryStrategy == null) { block = 2; continue; }
                case 1:
                    ((api.K0.PlusManagerImpl) self).setState(retryStrategy);
                case 2:
                    o0 = api.K0.PlusManager$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(cacheStrategy, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.K0.PlusManager$a$b$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(cacheStrategy, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    retryStrategy = ((api.K0.PlusManagerImpl) self).getState();
                    block = 9; continue;
                case 6:
                    o0 = api.K0.PlusManager$a$b$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(cacheStrategy, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 7:
                    if (retryStrategy != null) { block = 9; continue; }
                case 8:
                    retryStrategy = api.N0.PlusState$t.e;
                case 9:
                    return retryStrategy;
                case 10:
                    cacheStrategy = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) cacheStrategy).$init();
                    throw (Throwable) cacheStrategy;
            }
        }
    }

    /** s6()Ljava/lang/String; */
    public static Object s6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.PlusManagerImpl) self).getCachedState();
                    i1 = (o0 instanceof api.N0.PlusState$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.BlockedLicense";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$b.class);
                    o0 = ((api.N0.PlusState$b) o0).c();
                    block = 28; continue;
                case 2:
                    i1 = (o0 instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidSubscription";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$o.class);
                    o0 = ((api.N0.PlusState$o) o0).c();
                    block = 28; continue;
                case 4:
                    i1 = (o0 instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidLicense";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$n.class);
                    o0 = ((api.N0.PlusState$n) o0).c();
                    block = 28; continue;
                case 6:
                    i1 = (o0 instanceof api.N0.PlusState$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.CachedPaid";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$e.class);
                    o0 = ((api.N0.PlusState$e) o0).a();
                    block = 28; continue;
                case 8:
                    i1 = (o0 instanceof api.N0.PlusState$p ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PastDueSubscription";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$p.class);
                    o0 = ((api.N0.PlusState$p) o0).c();
                    block = 28; continue;
                case 10:
                    i1 = (o0 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.K0.PlusManagerImpl) self).storage;
                    o0 = ((api.E1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.ExpiredLicense";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$i.class);
                    o0 = ((api.N0.PlusState$i) o0).c();
                    block = 28; continue;
                case 12:
                    i1 = (o0 instanceof api.N0.PlusState$t ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 27; continue;
                case 14:
                    i1 = (o0 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    i1 = (o0 instanceof api.N0.PlusState$a ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i1 = (o0 instanceof api.N0.PlusState$s ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i1 = (o0 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i1 = (o0 instanceof api.N0.PlusState$c ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i1 = (o0 instanceof api.N0.PlusState$d ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = (o0 instanceof api.N0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    i0 = 0;
                    o0 = null;
                case 28:
                    return o0;
                case 29:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.PlusManagerImpl) self).S2();
        return o0;
    }

    /** wb(LN0/k;LN0/k;)V */
    public static void wb(Object self, Object old, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(old, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.K0.PlusManagerImpl) self).bus;
                    o1 = api.N0.PlusStateChanged.$allocate();
                    ((api.N0.PlusStateChanged) o1).$init(old, arg2);
                    o2 = api.N0.PlusStateChanged.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.m3.Bus$e) o0).a(o2, o1);
                    i0 = api.M0.PlusStateExtensions.c(old);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = api.M0.PlusStateExtensions.d(old);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i3 = api.M0.PlusStateExtensions.c(arg2);
                    i4 = api.M0.PlusStateExtensions.d(arg2);
                    i5 = api.M0.PlusStateExtensions.d(old);
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i5 = i2;
                    block = 10; continue;
                case 9:
                    i5 = i1;
                case 10:
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i3 = i2;
                    block = 14; continue;
                case 13:
                    i3 = i1;
                case 14:
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    i0 = i2;
                    block = 18; continue;
                case 17:
                    i0 = i1;
                case 18:
                    i4 = (old instanceof api.N0.PlusState$s ? 1 : 0);
                    i6 = (arg2 instanceof api.N0.PlusState$j ? 1 : 0);
                    if (i4 == 0) { block = 21; continue; }
                case 19:
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    i4 = i2;
                    block = 22; continue;
                case 21:
                    i4 = i1;
                case 22:
                    i6 = (old instanceof api.N0.PlusState$n ? 1 : 0);
                    if (i6 != 0) { block = 26; continue; }
                case 23:
                    i6 = (old instanceof api.N0.PlusState$o ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i6 = i1;
                    block = 27; continue;
                case 26:
                    i6 = i2;
                case 27:
                    i7 = (arg2 instanceof api.N0.PlusState$i ? 1 : 0);
                    if (i6 == 0) { block = 30; continue; }
                case 28:
                    if (i7 == 0) { block = 30; continue; }
                case 29:
                    i1 = i2;
                case 30:
                    if (i5 != 0) { block = 39; continue; }
                case 31:
                    if (i3 == 0) { block = 33; continue; }
                case 32:
                    block = 39; continue;
                case 33:
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = ((api.K0.PlusManagerImpl) self).eventsManager;
                    o1 = api.J3.EventEntity.$allocate();
                    o2 = api.z.EventName.TrialLicenseActivated;
                    o2 = ((api.z.EventName) o2).getTitle();
                    o3 = api.z.EventRefererPage.Background;
                    o3 = ((api.z.EventRefererPage) o3).getTitle();
                    ((api.J3.EventEntity) o1).$init(o2, o3);
                    ((api.J3.EventsManager) o0).c(o1);
                    block = 40; continue;
                case 35:
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o0 = ((api.K0.PlusManagerImpl) self).eventsManager;
                    o1 = api.J3.EventEntity.$allocate();
                    o2 = api.z.EventName.TrialLicenseExpired;
                    o2 = ((api.z.EventName) o2).getTitle();
                    o3 = api.z.EventRefererPage.Background;
                    o3 = ((api.z.EventRefererPage) o3).getTitle();
                    ((api.J3.EventEntity) o1).$init(o2, o3);
                    ((api.J3.EventsManager) o0).c(o1);
                    block = 40; continue;
                case 37:
                    if (i1 == 0) { block = 40; continue; }
                case 38:
                    o0 = ((api.K0.PlusManagerImpl) self).eventsManager;
                    o1 = api.J3.EventEntity.$allocate();
                    o2 = api.z.EventName.LicenseExpired;
                    o2 = ((api.z.EventName) o2).getTitle();
                    o3 = api.z.EventRefererPage.Background;
                    o3 = ((api.z.EventRefererPage) o3).getTitle();
                    ((api.J3.EventEntity) o1).$init(o2, o3);
                    ((api.J3.EventsManager) o0).c(o1);
                    block = 40; continue;
                case 39:
                    o0 = ((api.K0.PlusManagerImpl) self).eventsManager;
                    o1 = api.J3.EventEntity.$allocate();
                    o2 = api.z.EventName.LicenseActivated;
                    o2 = ((api.z.EventName) o2).getTitle();
                    o3 = api.z.EventRefererPage.Background;
                    o3 = ((api.z.EventRefererPage) o3).getTitle();
                    ((api.J3.EventEntity) o1).$init(o2, o3);
                    ((api.J3.EventsManager) o0).c(o1);
                case 40:
                    iA1 = api.M0.PlusStateExtensions.a(old);
                    iA2 = api.M0.PlusStateExtensions.a(arg2);
                    if (iA1 != iA2) { block = 42; continue; }
                case 41:
                    return;
                case 42:
                    o0 = ((api.K0.PlusManagerImpl) self).bus;
                    o1 = api.N0.FunctionalityAvailableStateChanged.$allocate();
                    ((api.N0.FunctionalityAvailableStateChanged) o1).$init(iA1, iA2);
                    old = api.N0.FunctionalityAvailableStateChanged.class;
                    old = api.kotlin.jvm.internal.Reflection.b(old);
                    ((api.m3.Bus$e) o0).a(old, o1);
                    return;
            }
        }
    }

    /** x9(LK0/a$d;)V */
    public static void x9(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.K0.PlusManagerImpl) self).listenersSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.K0.PlusManagerImpl) self).listeners;
                        ((api.java.util.List) o1).add(listener);
                        listener = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    listener = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) listener;
            }
        }
    }

    /** xb(LN0/k;)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.PlusManagerImpl) self)._state;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.PlusManagerImpl) self).getCachedState();
                case 2:
                    ((api.K0.PlusManagerImpl) self)._state = arg1;
                    ((api.K0.PlusManagerImpl) self).fa(arg1);
                    o1 = ((api.K0.PlusManagerImpl) self).notificationAssistant;
                    ((api.N0.PlusManagerNotificationAssistant) o1).a(arg1);
                    ((api.K0.PlusManagerImpl) self).wb(o0, arg1);
                    return;
            }
        }
    }

    /** z6(LK0/c;)V */
    public static void z6(Object self, Object plusSettings) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "plusSettings";
        api.kotlin.jvm.internal.Intrinsics.g(plusSettings, o0);
        o0 = ((api.K0.PlusManagerImpl) self).singleThread;
        o1 = api.K0.PlusManagerImpl$e.$allocate();
        ((api.K0.PlusManagerImpl$e) o1).$init(self, plusSettings);
        ((api.m3.SerialWorkExecutor$L) o0).b(o1);
        return;
    }
}
