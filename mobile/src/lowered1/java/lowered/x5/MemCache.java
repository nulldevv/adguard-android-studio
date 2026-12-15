package lowered.x5;

/** MemCache.kt (x5.n) */
public final class MemCache {
    /** Lx5/n$b; */
    public static Object j;
    /** Lx5/n$c; */
    public Object defaultValueProvider;
    public int capacity;
    /** Lm3/P; */
    public Object loadExecutor;
    /** Lm3/P; */
    public Object provideExecutor;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runOnMain;
    /** Ljava/util/HashMap; */
    public Object cache;
    /** Lf7/h; */
    public Object order;
    /** Ljava/util/HashMap; */
    public Object futures;
    /** Ljava/lang/Object; */
    public Object sync;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.x5.MemCache$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x5.MemCache$b) o0).$init(o1);
        api.x5.MemCache.j = o0;
        return;
    }

    /** <init>(Lx5/n$c;ILm3/N;)V */
    public static void initialize(Object self, Object defaultValueProvider, int capacity, Object threading) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.Intrinsics.g(defaultValueProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "mem-cache-loader";
        i1 = 2;
        o5 = ((api.m3.Threading) threading).c(o0, i1);
        o0 = "mem-cache-provider";
        o6 = ((api.m3.Threading) threading).c(o0, i1);
        o7 = api.x5.MemCache$a.$allocate();
        ((api.x5.MemCache$a) o7).$init(threading);
        o2 = self;
        o3 = defaultValueProvider;
        i4 = capacity;
        ((api.x5.MemCache) o2).$init(o3, i4, o5, o6, o7);
        return;
    }

    /** <init>(Lx5/n$c;ILm3/P;Lm3/P;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object defaultValueProvider, int capacity, Object loadExecutor, Object provideExecutor, Object runOnMain) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.x5.MemCache) self).defaultValueProvider = defaultValueProvider;
        ((api.x5.MemCache) self).capacity = capacity;
        ((api.x5.MemCache) self).loadExecutor = loadExecutor;
        ((api.x5.MemCache) self).provideExecutor = provideExecutor;
        ((api.x5.MemCache) self).runOnMain = runOnMain;
        defaultValueProvider = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) defaultValueProvider).$init(capacity);
        ((api.x5.MemCache) self).cache = defaultValueProvider;
        defaultValueProvider = api.f7.ArrayDeque.$allocate();
        ((api.f7.ArrayDeque) defaultValueProvider).$init(capacity);
        ((api.x5.MemCache) self).order = defaultValueProvider;
        defaultValueProvider = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) defaultValueProvider).$init();
        ((api.x5.MemCache) self).futures = defaultValueProvider;
        defaultValueProvider = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) defaultValueProvider).$init();
        ((api.x5.MemCache) self).sync = defaultValueProvider;
        return;
    }

    /** <init>(Lx5/n$c;Lm3/N;)V */
    public static void initialize$3(Object self, Object defaultValueProvider, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.Intrinsics.g(defaultValueProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        i0 = 300;
        ((api.x5.MemCache) self).$init(defaultValueProvider, i0, threading);
        return;
    }

    /** a(Lx5/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.x5.MemCache) arg1).g(arg2, arg3, arg4);
        return;
    }

    /** b(Lx5/n;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.x5.MemCache) arg1).h(arg2);
        return arg1;
    }

    /** c(Lx5/n;)Ljava/util/HashMap; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.x5.MemCache) arg1).futures;
        return arg1;
    }

    /** d(Lx5/n;Ljava/lang/Object;Lt7/a;)Lm3/s; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.x5.MemCache) arg1).k(arg2, arg3);
        return arg1;
    }

    /** e(Lx5/n;)Ljava/lang/Object; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.x5.MemCache) arg1).sync;
        return arg1;
    }

    /** f(Lx5/n;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.x5.MemCache) arg1).n(arg2, arg3);
        return;
    }

    /** m(Lx5/n;Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;ZILjava/lang/Object;)V */
    public static void m(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA4 = null;
                case 2:
                    ((api.x5.MemCache) arg1).l(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V */
    public static void g(Object self, Object value, Object arg2, int onUiThread) throws Throwable {
        Object o0 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (onUiThread == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.x5.MemCache) self).runOnMain;
                    o0 = api.x5.MemCache$d.$allocate();
                    ((api.x5.MemCache$d) o0).$init(arg2, value);
                    ((api.kotlin.jvm.functions.Function1) oA3).invoke(o0);
                    block = 3; continue;
                case 2:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(value);
                case 3:
                    return;
            }
        }
    }

    /** h(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object h(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.MemCache) self).cache;
                    o0 = ((api.java.util.HashMap) o0).get(key);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.x5.MemCache) self).cache;
                    i1 = ((api.java.util.Map) o1).containsKey(key);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    ((api.x5.MemCache) self).o(key);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** i(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object i(Object self, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        key = ((api.x5.MemCache) self).j(key, o0);
        return key;
    }

    /** j(Ljava/lang/Object;Lx5/n$c;)Ljava/lang/Object; */
    public static Object j(Object self, Object key, Object valueProvider) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (valueProvider != null) { block = 2; continue; }
                case 1:
                    valueProvider = ((api.x5.MemCache) self).defaultValueProvider;
                case 2:
                    o0 = ((api.x5.MemCache) self).sync;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.x5.MemCache) self).h(key);
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.x5.MemCache$c) valueProvider).a(key);
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.x5.MemCache) self).n(key, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    key = caughtError;
                    block = 10; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) key;
            }
        }
    }

    /** k(Ljava/lang/Object;Lt7/a;)Lm3/s; */
    public static Object k(Object self, Object key, Object valueProvider) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.MemCache) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.x5.MemCache) self).futures;
                        o1 = ((api.java.util.HashMap) o1).get(key);
                        o1 = bridge.Runtime.cast(o1, api.m3.Future.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 4:
                    try {
                        o1 = api.x5.MemCache$f.$allocate();
                        ((api.x5.MemCache$f) o1).$init();
                        o2 = ((api.x5.MemCache) self).loadExecutor;
                        o3 = api.x5.MemCache$e.$allocate();
                        ((api.x5.MemCache$e) o3).$init(o1, valueProvider);
                        valueProvider = api.m3.ReportedFailures$F.b(o2, o3);
                        o1 = ((api.x5.MemCache) self).futures;
                        ((api.java.util.Map) o1).put(key, valueProvider);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return valueProvider;
                case 6:
                    key = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) key;
            }
        }
    }

    /** l(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V */
    public static void l(Object self, Object key, Object valueProvider, Object receiver, int onUiThread) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i6 = 0;
        o0 = "valueProvider";
        api.kotlin.jvm.internal.Intrinsics.g(valueProvider, o0);
        o0 = "receiver";
        api.kotlin.jvm.internal.Intrinsics.g(receiver, o0);
        o0 = ((api.x5.MemCache) self).provideExecutor;
        o7 = api.x5.MemCache$g.$allocate();
        o1 = o7;
        o2 = self;
        o3 = key;
        o4 = valueProvider;
        o5 = receiver;
        i6 = onUiThread;
        ((api.x5.MemCache$g) o1).$init(o2, o3, o4, o5, i6);
        ((api.m3.WorkExecutor$P) o0).d(o7);
        return;
    }

    /** n(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void n(Object self, Object key, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.MemCache) self).cache;
                    i0 = ((api.java.util.HashMap) o0).size();
                    i1 = ((api.x5.MemCache) self).capacity;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.x5.MemCache) self).cache;
                    i0 = ((api.java.util.Map) o0).containsKey(key);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.x5.MemCache) self).order;
                    o0 = ((api.f7.ArrayDeque) o0).r();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.x5.MemCache) self).cache;
                    ((api.java.util.HashMap) o1).remove(o0);
                case 4:
                    o0 = ((api.x5.MemCache) self).cache;
                    ((api.java.util.Map) o0).put(key, value);
                    ((api.x5.MemCache) self).o(key);
                    return;
            }
        }
    }

    /** o(Ljava/lang/Object;)V */
    public static void o(Object self, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.MemCache) self).cache;
                    i0 = ((api.java.util.Map) o0).containsKey(key);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.x5.MemCache) self).order;
                    ((api.f7.ArrayDeque) o0).remove(key);
                    o0 = ((api.x5.MemCache) self).order;
                    ((api.f7.ArrayDeque) o0).addLast(key);
                case 2:
                    return;
            }
        }
    }
}
