package lowered.E0;

/** PlusManagerImpl.kt (E0.b) */
public final class PlusManagerImpl {
    /** LE0/b$b; */
    public static Object n;
    /** LF2/n; */
    public static Object o;
    /** Lt1/L; */
    public Object storage;
    /** LH0/e; */
    public Object backendSupporter;
    /** LH0/g; */
    public Object notificationAssistant;
    /** LM2/s; */
    public Object eventsManager;
    /** Lp2/e; */
    public Object bus;
    /** Lp2/K; */
    public Object singleThread;
    /** LE0/b$a; */
    public Object assistant;
    /** Ljava/lang/Object; */
    public Object listenersSync;
    /** Ljava/util/List; */
    public Object listeners;
    /** Lm2/a; */
    public Object supportedStateFromBackend;
    /** LH0/i; */
    public Object _state;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E0.PlusManagerImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E0.PlusManagerImpl$b) o0).$init(o1);
        api.E0.PlusManagerImpl.n = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.E0.PlusManagerImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.E0.PlusManagerImpl.o = o0;
        return;
    }

    /** <init>(Lt1/L;LH0/e;LH0/g;LM2/s;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object storage, Object backendSupporter, Object notificationAssistant, Object eventsManager, Object bus, Object threading) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0, iA3 = 0;
        long lA2 = 0L;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        o0 = "backendSupporter";
        api.kotlin.jvm.internal.Intrinsics.f(backendSupporter, o0);
        o0 = "notificationAssistant";
        api.kotlin.jvm.internal.Intrinsics.f(notificationAssistant, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.f(eventsManager, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E0.PlusManagerImpl) self).storage = storage;
        ((api.E0.PlusManagerImpl) self).backendSupporter = backendSupporter;
        ((api.E0.PlusManagerImpl) self).notificationAssistant = notificationAssistant;
        ((api.E0.PlusManagerImpl) self).eventsManager = eventsManager;
        ((api.E0.PlusManagerImpl) self).bus = bus;
        storage = "plus-manager";
        storage = ((api.p2.Threading) threading).b(storage);
        ((api.E0.PlusManagerImpl) self).singleThread = storage;
        storage = api.E0.PlusManagerImpl$a.$allocate();
        iA2 = 0;
        backendSupporter = null;
        iA3 = 1;
        ((api.E0.PlusManagerImpl$a) storage).$init(backendSupporter, iA3, backendSupporter);
        ((api.E0.PlusManagerImpl) self).assistant = storage;
        storage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) storage).$init();
        ((api.E0.PlusManagerImpl) self).listenersSync = storage;
        storage = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) storage).$init();
        ((api.E0.PlusManagerImpl) self).listeners = storage;
        storage = api.m2.CacheBox.$allocate();
        o1 = api.m2.CacheExpire$a.$allocate();
        lA2 = 1800000L;
        ((api.m2.CacheExpire$a) o1).$init(lA2);
        o4 = api.E0.PlusManagerImpl$f.$allocate();
        ((api.E0.PlusManagerImpl$f) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = storage;
        ((api.m2.CacheBox) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.E0.PlusManagerImpl) self).supportedStateFromBackend = storage;
        return;
    }

    /** O0(LE0/b;)Lp2/e; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.E0.PlusManagerImpl) arg1).bus;
        return arg1;
    }

    /** R1(LE0/b;)Ljava/util/List; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.E0.PlusManagerImpl) arg1).listeners;
        return arg1;
    }

    /** S1(LE0/b;)Ljava/lang/Object; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.E0.PlusManagerImpl) arg1).listenersSync;
        return arg1;
    }

    /** T1(LE0/b;LE0/a$a;LE0/a$e;)LH0/i; */
    public static Object T1(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.E0.PlusManagerImpl) arg1).Y1(arg2, arg3);
        return arg1;
    }

    /** Z1(LE0/b;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i; */
    public static Object Z1(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.E0.PlusManager$a$a.a;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.E0.PlusManager$e$b.b;
                case 4:
                    arg1 = ((api.E0.PlusManagerImpl) arg1).Y1(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** z0(LE0/b;)LH0/e; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.E0.PlusManagerImpl) arg1).backendSupporter;
        return arg1;
    }

    /** B0()LH0/i; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E0.PlusManagerImpl) self).singleThread;
        o1 = api.E0.PlusManagerImpl$e.$allocate();
        ((api.E0.PlusManagerImpl$e) o1).$init(self);
        o0 = ((api.p2.SerialWorkExecutor$K) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.H0.PlusState.class);
        return o0;
    }

    /** H1(I)V */
    public static void H1(Object self, int id) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.PlusManagerImpl) self).notificationAssistant;
        ((api.H0.PlusManagerNotificationAssistant) o0).a(id);
        return;
    }

    /** L1()LH0/i; */
    public static Object L1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.PlusManagerImpl) self).getState();
        return o0;
    }

    /** O(Ljava/lang/String;)LH0/d; */
    public static Object O(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(key, o0);
        o0 = ((api.E0.PlusManagerImpl) self).singleThread;
        o1 = api.E0.PlusManagerImpl$c.$allocate();
        ((api.E0.PlusManagerImpl$c) o1).$init(self, key);
        key = ((api.p2.SerialWorkExecutor$K) o0).b(o1);
        key = bridge.Runtime.cast(key, api.H0.LicenseActivationState.class);
        return key;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.PlusManagerImpl) self).U1();
        return o0;
    }

    /** U1()LY/a; */
    public static Object U1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y.PlusSettingsImpExData.$allocate();
        o1 = ((api.E0.PlusManagerImpl) self).W1();
        ((api.Y.PlusSettingsImpExData) o0).$init(o1);
        return o0;
    }

    /** V1()LH0/i; */
    public static Object getCachedState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.PlusManagerImpl) self).assistant;
                    o0 = ((api.E0.PlusManagerImpl$a) o0).getDefaultCachedPlusState();
                case 2:
                    return o0;
            }
        }
    }

    /** W1()Ljava/lang/String; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.PlusManagerImpl) self).getCachedState();
                    i1 = (o0 instanceof api.H0.PlusState$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.BlockedLicense";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.PlusState$b.class);
                    o0 = ((api.H0.PlusState$b) o0).a();
                    block = 28; continue;
                case 2:
                    i1 = (o0 instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidSubscription";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.PlusState$o.class);
                    o0 = ((api.H0.PlusState$o) o0).c();
                    block = 28; continue;
                case 4:
                    i1 = (o0 instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidLicense";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.PlusState$n.class);
                    o0 = ((api.H0.PlusState$n) o0).c();
                    block = 28; continue;
                case 6:
                    i1 = (o0 instanceof api.H0.PlusState$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.CachedPaid";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.PlusState$e.class);
                    o0 = ((api.H0.PlusState$e) o0).a();
                    block = 28; continue;
                case 8:
                    i1 = (o0 instanceof api.H0.PlusState$p ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PastDueSubscription";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.PlusState$p.class);
                    o0 = ((api.H0.PlusState$p) o0).b();
                    block = 28; continue;
                case 10:
                    i1 = (o0 instanceof api.H0.PlusState$i ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.E0.PlusManagerImpl) self).storage;
                    o0 = ((api.t1.PlusSettingsStorage) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.ExpiredLicense";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.PlusState$i.class);
                    o0 = ((api.H0.PlusState$i) o0).a();
                    block = 28; continue;
                case 12:
                    i1 = (o0 instanceof api.H0.PlusState$t ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 27; continue;
                case 14:
                    i1 = (o0 instanceof api.H0.PlusState$k ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    i1 = (o0 instanceof api.H0.PlusState$a ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i1 = (o0 instanceof api.H0.PlusState$s ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i1 = (o0 instanceof api.H0.PlusState$j ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i1 = (o0 instanceof api.H0.PlusState$c ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i1 = (o0 instanceof api.H0.PlusState$d ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = (o0 instanceof api.H0.PlusState$f ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    i0 = 0;
                    o0 = null;
                case 28:
                    return o0;
                case 29:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** X1()LH0/i; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.PlusManagerImpl) self)._state;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.PlusManagerImpl) self).getCachedState();
                    ((api.E0.PlusManagerImpl) self)._state = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** Y0(LE0/a$a;LE0/a$e;)LH0/i; */
    public static Object Y0(Object self, Object cacheStrategy, Object retryStrategy) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "cacheStrategy";
        api.kotlin.jvm.internal.Intrinsics.f(cacheStrategy, o0);
        o0 = "retryStrategy";
        api.kotlin.jvm.internal.Intrinsics.f(retryStrategy, o0);
        o0 = ((api.E0.PlusManagerImpl) self).singleThread;
        o1 = api.E0.PlusManagerImpl$d.$allocate();
        ((api.E0.PlusManagerImpl$d) o1).$init(self, cacheStrategy, retryStrategy);
        cacheStrategy = api.p2.WorkExecutor$P.a(o0, o1);
        cacheStrategy = ((api.p2.Future) cacheStrategy).c();
        cacheStrategy = bridge.Runtime.cast(cacheStrategy, api.H0.PlusState.class);
        return cacheStrategy;
    }

    /** Y1(LE0/a$a;LE0/a$e;)LH0/i; */
    public static Object Y1(Object self, Object cacheStrategy, Object retryStrategy) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (cacheStrategy instanceof api.E0.PlusManager$a$b ? 1 : 0);
                    retryStrategy = ((api.E0.PlusManagerImpl) self).a2(i0, retryStrategy);
                    if (retryStrategy == null) { block = 2; continue; }
                case 1:
                    ((api.E0.PlusManagerImpl) self).setState(retryStrategy);
                case 2:
                    o0 = api.E0.PlusManager$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(cacheStrategy, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.E0.PlusManager$a$b$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(cacheStrategy, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    retryStrategy = ((api.E0.PlusManagerImpl) self).getState();
                    block = 9; continue;
                case 6:
                    o0 = api.E0.PlusManager$a$b$b.a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(cacheStrategy, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 7:
                    if (retryStrategy != null) { block = 9; continue; }
                case 8:
                    retryStrategy = api.H0.PlusState$t.e;
                case 9:
                    return retryStrategy;
                case 10:
                    cacheStrategy = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) cacheStrategy).$init();
                    throw (Throwable) cacheStrategy;
            }
        }
    }

    /** Z0(LE0/a$d;)V */
    public static void Z0(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
                    o0 = ((api.E0.PlusManagerImpl) self).listenersSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E0.PlusManagerImpl) self).listeners;
                        ((api.java.util.List) o1).add(listener);
                        listener = api.m6.Unit.a;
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

    /** a2(ZLE0/a$e;)LH0/i; */
    public static Object a2(Object self, int resetCache, Object retryStrategy) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (resetCache == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.E0.PlusManagerImpl) self).supportedStateFromBackend;
                    ((api.m2.CacheBox) oA1).g();
                case 2:
                    oA1 = ((api.E0.PlusManagerImpl) self).supportedStateFromBackend;
                    resetCache = ((api.m2.CacheBox) oA1).d();
                    i0 = 0;
                    o0 = null;
                    if (resetCache != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    oA1 = ((api.E0.PlusManagerImpl) self).supportedStateFromBackend;
                    oA1 = ((api.m2.CacheBox) oA1).b();
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.H0.PlusState.class);
                    o2 = api.H0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = o0;
                case 7:
                    oA1 = bridge.Runtime.cast(oA1, api.H0.PlusState.class);
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    return oA1;
                case 9:
                    resetCache = (retryStrategy instanceof api.E0.PlusManager$e$b ? 1 : 0);
                    if (resetCache == 0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    resetCache = (retryStrategy instanceof api.E0.PlusManager$e$c ? 1 : 0);
                    if (resetCache == 0) { block = 21; continue; }
                case 12:
                    retryStrategy = bridge.Runtime.cast(retryStrategy, api.E0.PlusManager$e$c.class);
                    resetCache = ((api.E0.PlusManager$e$c) retryStrategy).getRetryCount();
                case 13:
                    if (resetCache <= 0) { block = 20; continue; }
                case 14:
                    retryStrategy = api.E0.PlusManagerImpl.o;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to get state from backend. Remaining retry count: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(resetCache);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) retryStrategy).debug(o1);
                    retryStrategy = ((api.E0.PlusManagerImpl) self).supportedStateFromBackend;
                    ((api.m2.CacheBox) retryStrategy).g();
                    retryStrategy = ((api.E0.PlusManagerImpl) self).supportedStateFromBackend;
                    retryStrategy = ((api.m2.CacheBox) retryStrategy).b();
                    o1 = retryStrategy;
                    o1 = bridge.Runtime.cast(o1, api.H0.PlusState.class);
                    o2 = api.H0.PlusState$t.e;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    retryStrategy = o0;
                case 17:
                    retryStrategy = bridge.Runtime.cast(retryStrategy, api.H0.PlusState.class);
                    if (retryStrategy == null) { block = 19; continue; }
                case 18:
                    return retryStrategy;
                case 19:
                    resetCache = resetCache + -1;
                    block = 13; continue;
                case 20:
                    return o0;
                case 21:
                    oA1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** b2(LH0/i;)V */
    public static void b2(Object self, Object newState) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.PlusManagerImpl) self).storage;
        ((api.t1.PlusSettingsStorage) o0).a(newState);
        return;
    }

    /** c2(LH0/i;LH0/i;)V */
    public static void c2(Object self, Object old, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(old, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.E0.PlusManagerImpl) self).bus;
                    o1 = api.H0.PlusStateChanged.$allocate();
                    ((api.H0.PlusStateChanged) o1).$init(old, arg2);
                    o2 = api.H0.PlusStateChanged.class;
                    o2 = api.kotlin.jvm.internal.Reflection.b(o2);
                    ((api.p2.Bus) o0).b(o2, o1);
                    i0 = api.G0.PlusStateExtensions.c(old);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = api.G0.PlusStateExtensions.d(old);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i3 = api.G0.PlusStateExtensions.c(arg2);
                    i4 = api.G0.PlusStateExtensions.d(arg2);
                    i5 = api.G0.PlusStateExtensions.d(old);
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
                    i4 = (old instanceof api.H0.PlusState$s ? 1 : 0);
                    i6 = (arg2 instanceof api.H0.PlusState$j ? 1 : 0);
                    if (i4 == 0) { block = 21; continue; }
                case 19:
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    i4 = i2;
                    block = 22; continue;
                case 21:
                    i4 = i1;
                case 22:
                    i6 = (old instanceof api.H0.PlusState$n ? 1 : 0);
                    if (i6 != 0) { block = 26; continue; }
                case 23:
                    i6 = (old instanceof api.H0.PlusState$o ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i6 = i1;
                    block = 27; continue;
                case 26:
                    i6 = i2;
                case 27:
                    i7 = (arg2 instanceof api.H0.PlusState$i ? 1 : 0);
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
                    o0 = ((api.E0.PlusManagerImpl) self).eventsManager;
                    o1 = api.M2.EventEntity.$allocate();
                    o2 = api.x.EventName.TrialLicenseActivated;
                    o2 = ((api.x.EventName) o2).getTitle();
                    o3 = api.x.EventRefererPage.Background;
                    o3 = ((api.x.EventRefererPage) o3).getTitle();
                    ((api.M2.EventEntity) o1).$init(o2, o3);
                    ((api.M2.EventsManager) o0).b(o1);
                    block = 40; continue;
                case 35:
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o0 = ((api.E0.PlusManagerImpl) self).eventsManager;
                    o1 = api.M2.EventEntity.$allocate();
                    o2 = api.x.EventName.TrialLicenseExpired;
                    o2 = ((api.x.EventName) o2).getTitle();
                    o3 = api.x.EventRefererPage.Background;
                    o3 = ((api.x.EventRefererPage) o3).getTitle();
                    ((api.M2.EventEntity) o1).$init(o2, o3);
                    ((api.M2.EventsManager) o0).b(o1);
                    block = 40; continue;
                case 37:
                    if (i1 == 0) { block = 40; continue; }
                case 38:
                    o0 = ((api.E0.PlusManagerImpl) self).eventsManager;
                    o1 = api.M2.EventEntity.$allocate();
                    o2 = api.x.EventName.LicenseExpired;
                    o2 = ((api.x.EventName) o2).getTitle();
                    o3 = api.x.EventRefererPage.Background;
                    o3 = ((api.x.EventRefererPage) o3).getTitle();
                    ((api.M2.EventEntity) o1).$init(o2, o3);
                    ((api.M2.EventsManager) o0).b(o1);
                    block = 40; continue;
                case 39:
                    o0 = ((api.E0.PlusManagerImpl) self).eventsManager;
                    o1 = api.M2.EventEntity.$allocate();
                    o2 = api.x.EventName.LicenseActivated;
                    o2 = ((api.x.EventName) o2).getTitle();
                    o3 = api.x.EventRefererPage.Background;
                    o3 = ((api.x.EventRefererPage) o3).getTitle();
                    ((api.M2.EventEntity) o1).$init(o2, o3);
                    ((api.M2.EventsManager) o0).b(o1);
                case 40:
                    iA1 = api.G0.PlusStateExtensions.a(old);
                    iA2 = api.G0.PlusStateExtensions.a(arg2);
                    if (iA1 != iA2) { block = 42; continue; }
                case 41:
                    return;
                case 42:
                    o0 = ((api.E0.PlusManagerImpl) self).bus;
                    o1 = api.H0.FunctionalityAvailableStateChanged.$allocate();
                    ((api.H0.FunctionalityAvailableStateChanged) o1).$init(iA1, iA2);
                    old = api.H0.FunctionalityAvailableStateChanged.class;
                    old = api.kotlin.jvm.internal.Reflection.b(old);
                    ((api.p2.Bus) o0).b(old, o1);
                    return;
            }
        }
    }

    /** d2(LH0/i;)V */
    public static void setState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.PlusManagerImpl) self)._state;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.PlusManagerImpl) self).getCachedState();
                case 2:
                    ((api.E0.PlusManagerImpl) self)._state = arg1;
                    ((api.E0.PlusManagerImpl) self).b2(arg1);
                    o1 = ((api.E0.PlusManagerImpl) self).notificationAssistant;
                    ((api.H0.PlusManagerNotificationAssistant) o1).b(arg1);
                    ((api.E0.PlusManagerImpl) self).c2(o0, arg1);
                    return;
            }
        }
    }
}
