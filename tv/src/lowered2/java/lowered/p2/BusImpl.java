package lowered.p2;

/** BusImpl.kt (p2.f) */
public final class BusImpl {
    /** Lp2/f$a; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Lp2/d; */
    public static Object h;
    /** Lt2/b; */
    public Object singleThreadScheduler;
    /** Lt2/b; */
    public Object mainThreadScheduler;
    /** Ljava/lang/Object; */
    public Object sync;
    /** Lu2/b; */
    public Object realTimeSubject;
    /** Ljava/util/HashMap; */
    public Object typeHashesWithReplaySubjects;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.p2.BusImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p2.BusImpl$a) o0).$init(o1);
        api.p2.BusImpl.f = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.p2.BusImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.p2.BusImpl.g = o0;
        o0 = api.p2.AtomicLong.$allocate();
        l1 = 0L;
        ((api.p2.AtomicLong) o0).$init(l1);
        api.p2.BusImpl.h = o0;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize(Object self, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = api.t2.ExecutorServiceScheduler.$allocate();
        o1 = api.p2.BusImpl.f;
        o1 = ((api.p2.BusImpl$a) o1).b();
        o1 = ((api.p2.Threading) threading).b(o1);
        ((api.t2.ExecutorServiceScheduler) o0).$init(o1);
        o1 = api.t2.ExecutorServiceScheduler.$allocate();
        threading = ((api.p2.Threading) threading).getMain();
        ((api.t2.ExecutorServiceScheduler) o1).$init(threading);
        ((api.p2.BusImpl) self).$init(o0, o1);
        return;
    }

    /** <init>(Lt2/b;Lt2/b;)V */
    public static void initialize$2(Object self, Object singleThreadScheduler, Object mainThreadScheduler) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.p2.BusImpl) self).singleThreadScheduler = singleThreadScheduler;
        ((api.p2.BusImpl) self).mainThreadScheduler = mainThreadScheduler;
        singleThreadScheduler = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) singleThreadScheduler).$init();
        ((api.p2.BusImpl) self).sync = singleThreadScheduler;
        singleThreadScheduler = api.u2.Subject.$allocate();
        ((api.u2.Subject) singleThreadScheduler).$init();
        ((api.p2.BusImpl) self).realTimeSubject = singleThreadScheduler;
        singleThreadScheduler = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) singleThreadScheduler).$init();
        ((api.p2.BusImpl) self).typeHashesWithReplaySubjects = singleThreadScheduler;
        return;
    }

    /** f()Lp2/d; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.p2.BusImpl.h;
        return o0;
    }

    /** a(Ls2/a;Z)V */
    public static void a(Object self, Object subscription, int useDebugLog) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (subscription != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.p2.BusImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        ((api.p2.BusImpl) self).i(subscription, useDebugLog);
                        subscription = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(o0);
                    return;
                case 5:
                    subscription = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) subscription;
            }
        }
    }

    /** b(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void b(Object self, Object dataType, Object data) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.Intrinsics.f(dataType, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.Intrinsics.f(data, o0);
                    o0 = ((api.p2.BusImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.p2.BusImpl) self).realTimeSubject;
                        ((api.u2.Subject) o1).a(dataType, data);
                        i1 = api.t4.TypeFunctions.a(dataType);
                        o2 = ((api.p2.BusImpl) self).typeHashesWithReplaySubjects;
                        o1 = ((api.p2.BusImpl) self).g(o2, i1);
                        ((api.u2.ReplaySubject) o1).a(dataType, data);
                        dataType = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    dataType = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) dataType;
            }
        }
    }

    /** c(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Ls2/a; */
    public static Object c(Object self, Object dataType, int receiveOnUi, int receiveLastEvent, int useDebugLog, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.Intrinsics.f(dataType, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    o0 = ((api.p2.BusImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.t4.TypeFunctions.a(dataType);
                        o2 = api.p2.BusImpl$b.$allocate();
                        ((api.p2.BusImpl$b) o2).$init(i1, arg5);
                        if (receiveLastEvent == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        oA3 = ((api.p2.BusImpl) self).typeHashesWithReplaySubjects;
                        oA3 = ((api.p2.BusImpl) self).g(oA3, i1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        dataType = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA3 = ((api.p2.BusImpl) self).realTimeSubject;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (receiveOnUi == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        oA2 = ((api.p2.BusImpl) self).mainThreadScheduler;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        oA2 = ((api.p2.BusImpl) self).singleThreadScheduler;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        oA2 = ((api.u2.Subject) oA3).c(oA2, dataType, o2);
                        oA3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA3).$init();
                        arg5 = "Payload has been subscribed, parameterType=[";
                        ((api.java.lang.StringBuilder) oA3).append(arg5);
                        ((api.java.lang.StringBuilder) oA3).append$2(dataType);
                        dataType = "]";
                        ((api.java.lang.StringBuilder) oA3).append(dataType);
                        dataType = ((api.java.lang.StringBuilder) oA3).$toString();
                        if (useDebugLog == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        oA3 = api.p2.BusImpl.g;
                        ((api.F2.Logger) oA3).debug(dataType);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        oA3 = api.p2.BusImpl.g;
                        ((api.F2.Logger) oA3).info(dataType);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return oA2;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) dataType;
            }
        }
    }

    /** d(Ljava/util/List;Z)V */
    public static void d(Object self, Object subscriptions, int useDebugLog) throws Throwable {
        Object o0 = null;
        o0 = "subscriptions";
        api.kotlin.jvm.internal.Intrinsics.f(subscriptions, o0);
        ((api.p2.BusImpl) self).h(subscriptions, useDebugLog);
        ((api.java.util.List) subscriptions).clear();
        return;
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object dataType) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.Intrinsics.f(dataType, o0);
                    o0 = ((api.p2.BusImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.p2.BusImpl) self).typeHashesWithReplaySubjects;
                        iA1 = api.t4.TypeFunctions.a(dataType);
                        dataType = api.java.lang.Integer.valueOf(iA1);
                        dataType = ((api.java.util.HashMap) o1).get(dataType);
                        dataType = bridge.Runtime.cast(dataType, api.u2.ReplaySubject.class);
                        if (dataType == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.u2.ReplaySubject) dataType).e();
                        dataType = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    dataType = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) dataType;
            }
        }
    }

    /** g(Ljava/util/Map;I)Lu2/a; */
    public static Object g(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    o0 = ((api.java.util.Map) arg1).get(oA2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.u2.ReplaySubject.$allocate();
                    i1 = 1;
                    ((api.u2.ReplaySubject) o0).$init(i1);
                    ((api.java.util.Map) arg1).put(oA2, o0);
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.u2.ReplaySubject.class);
                    return o0;
            }
        }
    }

    /** h(Ljava/util/List;Z)V */
    public static void h(Object self, Object subscriptions, int useDebugLog) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "subscriptions";
                    api.kotlin.jvm.internal.Intrinsics.f(subscriptions, o0);
                    o0 = ((api.p2.BusImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        subscriptions = ((api.java.lang.Iterable) subscriptions).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) subscriptions).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) subscriptions).next();
                        o1 = bridge.Runtime.cast(o1, api.s2.Subscription.class);
                        ((api.p2.BusImpl) self).i(o1, useDebugLog);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        subscriptions = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        subscriptions = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) subscriptions;
            }
        }
    }

    /** i(Ls2/a;Z)V */
    public static void i(Object self, Object subscription, int useDebugLog) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.BusImpl) self).realTimeSubject;
                    ((api.u2.Subject) o0).d(subscription);
                    o0 = ((api.p2.BusImpl) self).typeHashesWithReplaySubjects;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.u2.ReplaySubject.class);
                    ((api.u2.Subject) o1).d(subscription);
                    block = 1; continue;
                case 3:
                    subscription = ((api.s2.Subscription) subscription).a();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Subscription has been unsubscribed, type=[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(subscription);
                    subscription = "]";
                    ((api.java.lang.StringBuilder) o0).append(subscription);
                    subscription = ((api.java.lang.StringBuilder) o0).$toString();
                    if (useDebugLog == 0) { block = 5; continue; }
                case 4:
                    oA2 = api.p2.BusImpl.g;
                    ((api.F2.Logger) oA2).debug(subscription);
                    block = 6; continue;
                case 5:
                    oA2 = api.p2.BusImpl.g;
                    ((api.F2.Logger) oA2).info(subscription);
                case 6:
                    return;
            }
        }
    }
}
