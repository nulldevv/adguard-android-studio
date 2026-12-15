package lowered.n3;

/** Butler.kt (n3.c) */
public final class Butler {
    /** Ljava/lang/Object; */
    public Object sync;

    /** <init>(Lj3/a;Lm3/N;Ln3/a;)V */
    public static void initialize(Object self, Object data, Object threading, Object busType) throws Throwable {
        Object o0 = null;
        o0 = "data";
        api.kotlin.jvm.internal.Intrinsics.g(data, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.Intrinsics.g(busType, o0);
        ((api.n3.SimpleButler) self).$init(data, busType, threading);
        data = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) data).$init();
        ((api.n3.Butler) self).sync = data;
        return;
    }

    /** <init>(Lm3/N;Lj3/b;Ln3/a;)V */
    public static void initialize$2(Object self, Object threading, Object cacheExpire, Object busType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "cacheExpire";
        api.kotlin.jvm.internal.Intrinsics.g(cacheExpire, o0);
        o0 = "busType";
        api.kotlin.jvm.internal.Intrinsics.g(busType, o0);
        o0 = api.j3.CacheBox.$allocate();
        o5 = api.n3.Butler$a.e;
        i6 = 4;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = o0;
        o2 = cacheExpire;
        ((api.j3.CacheBox) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.n3.Butler) self).$init(o0, threading, busType);
        return;
    }

    /** j(Ln3/c;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)Ln3/d; */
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
                    arg1 = ((api.n3.Butler) arg1).i(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** i(Lkotlin/jvm/functions/Function1;Z)Ln3/d; */
    public static Object i(Object self, Object lambda, int onUiThread) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lambda";
                    api.kotlin.jvm.internal.Intrinsics.g(lambda, o0);
                    o0 = ((api.n3.Butler) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.n3.SimpleButler) self).getData();
                        i1 = ((api.j3.CacheBox) o1).d();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.n3.SimpleButler) self).getBusWrapper();
                        o1 = ((api.n3.BusWrapper) o1).getState();
                        o2 = api.n3.State.Finished;
                        if (o1 != o2) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.n3.SimpleButler) self).getData();
                        ((api.j3.CacheBox) o1).g();
                        o1 = ((api.n3.SimpleButler) self).getBusWrapper();
                        ((api.n3.BusWrapper) o1).e();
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
                        o1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    o0 = api.s3.CleverSubscriber.$allocate();
                    ((api.s3.CleverSubscriber) o0).$init(lambda);
                case 7:
                    try {
                        o1 = ((api.n3.SimpleButler) self).getBusWrapper();
                        o1 = ((api.n3.BusWrapper) o1).getBus();
                        if (onUiThread == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        oA2 = api.O6.AndroidSchedulers.e();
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
                        oA2 = api.m3.Commons$j.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        oA2 = ((api.P6.Observable) o1).f(oA2);
                        o1 = api.n3.Butler$b.$allocate();
                        ((api.n3.Butler$b) o1).$init(lambda);
                        lambda = ((api.P6.Observable) oA2).h(o0, o1);
                        ((api.s3.Subscriber) o0).setDisposableSubscriberPart(lambda);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    block = 14; continue;
                case 13:
                    oA2 = api.n3.SimpleButler.f();
                    o0 = "Error occurred while subscribing a new consumer inside butler. Perhaps, the subscriber has been disposed too quickly";
                    ((api.C3.Logger) oA2).error(o0, lambda);
                case 14:
                    lambda = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.concurrent.butler.SimpleButler<T of com.adguard.mobile.multikit.common.concurrent.butler.Butler, R of com.adguard.mobile.multikit.common.concurrent.butler.Butler.subscribe>";
                    api.kotlin.jvm.internal.Intrinsics.e(self, lambda);
                    return self;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) lambda;
            }
        }
    }
}
