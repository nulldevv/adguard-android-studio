package lowered.q2;

/** Butler.kt (q2.c) */
public final class Butler {
    /** Ljava/lang/Object; */
    public Object sync;

    /** <init>(Lm2/a;Lp2/M;Lq2/a;)V */
    public static void initialize(Object self, Object data, Object threading, Object busType) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.f(data, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.Intrinsics.f(busType, o0);
        ((api.q2.SimpleButler) self).$init(data, busType, threading);
        data = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) data).$init();
        ((api.q2.Butler) self).sync = data;
        return;
    }

    /** <init>(Lp2/M;Lm2/b;Lq2/a;)V */
    public static void initialize$2(Object self, Object threading, Object cacheExpire, Object busType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "cacheExpire";
        api.kotlin.jvm.internal.Intrinsics.f(cacheExpire, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.Intrinsics.f(busType, o0);
        o0 = api.m2.CacheBox.$allocate();
        o5 = api.q2.Butler$a.e;
        i6 = 4;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o2 = cacheExpire;
        ((api.m2.CacheBox) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.q2.Butler) self).$init(o0, threading, busType);
        return;
    }

    /** j(Lq2/c;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)Lq2/d; */
    public static Object j(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = ((api.q2.Butler) arg1).i(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;Z)Lq2/d; */
    public static Object i(Object self, Object lambda, int onUiThread) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lambda";
                    api.kotlin.jvm.internal.Intrinsics.f(lambda, o0);
                    o0 = ((api.q2.Butler) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.q2.SimpleButler) self).getData();
                        i1 = ((api.m2.CacheBox) o1).d();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.q2.SimpleButler) self).getBusWrapper();
                        o1 = ((api.q2.BusWrapper) o1).getState();
                        o2 = api.q2.State.Finished;
                        if (o1 != o2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.q2.SimpleButler) self).getData();
                        ((api.m2.CacheBox) o1).g();
                        o1 = ((api.q2.SimpleButler) self).getBusWrapper();
                        ((api.q2.BusWrapper) o1).e();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        lambda = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    o0 = api.v2.CleverSubscriber.$allocate();
                    ((api.v2.CleverSubscriber) o0).$init(lambda);
                case 7:
                    try {
                        o1 = ((api.q2.SimpleButler) self).getBusWrapper();
                        o1 = ((api.q2.BusWrapper) o1).getBus();
                        if (onUiThread == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        oA2 = api.W5.AndroidSchedulers.e();
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        lambda = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        oA2 = api.p2.Commons$i.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        oA2 = ((api.X5.Observable) o1).f(oA2);
                        o1 = api.q2.Butler$b.$allocate();
                        ((api.q2.Butler$b) o1).$init(lambda);
                        lambda = ((api.X5.Observable) oA2).h(o0, o1);
                        ((api.v2.Subscriber) o0).setDisposableSubscriberPart(lambda);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    oA2 = api.q2.SimpleButler.f();
                    o0 = "Error occurred while subscribing a new consumer inside butler. Perhaps, the subscriber has been disposed too quickly";
                    ((api.F2.Logger) oA2).error(o0, lambda);
                case 14:
                    lambda = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.concurrent.butler.SimpleButler<T of com.adguard.mobile.multikit.common.concurrent.butler.Butler, R of com.adguard.mobile.multikit.common.concurrent.butler.Butler.subscribe>";
                    api.kotlin.jvm.internal.Intrinsics.d(self, lambda);
                    return self;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) lambda;
            }
        }
    }
}
