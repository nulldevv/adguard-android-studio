package lowered.t4;

/** MemCache.kt (t4.n) */
public final class MemCache {
    /** Lt4/n$b; */
    public static Object j;
    /** Lt4/n$c; */
    public Object defaultValueProvider;
    public int capacity;
    /** Lp2/O; */
    public Object loadExecutor;
    /** Lp2/O; */
    public Object provideExecutor;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runOnMain;
    /** Ljava/util/HashMap; */
    public Object cache;
    /** Ln6/h; */
    public Object order;
    /** Ljava/util/HashMap; */
    public Object futures;
    /** Ljava/lang/Object; */
    public Object sync;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.t4.MemCache$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t4.MemCache$b) o0).$init(o1);
        api.t4.MemCache.j = o0;
        return;
    }

    /** <init>(Lt4/n$c;ILp2/M;)V */
    public static void initialize(Object self, Object defaultValueProvider, int capacity, Object threading) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.Intrinsics.f(defaultValueProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "mem-cache-loader";
        i1 = 2;
        o5 = ((api.p2.Threading) threading).c(o0, i1);
        o0 = "mem-cache-provider";
        o6 = ((api.p2.Threading) threading).c(o0, i1);
        o7 = api.t4.MemCache$a.$allocate();
        ((api.t4.MemCache$a) o7).$init(threading);
        o2 = self;
        o3 = defaultValueProvider;
        i4 = capacity;
        ((api.t4.MemCache) o2).$init(o3, i4, o5, o6, o7);
        return;
    }

    /** <init>(Lt4/n$c;ILp2/O;Lp2/O;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object defaultValueProvider, int capacity, Object loadExecutor, Object provideExecutor, Object runOnMain) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.t4.MemCache) self).defaultValueProvider = defaultValueProvider;
        ((api.t4.MemCache) self).capacity = capacity;
        ((api.t4.MemCache) self).loadExecutor = loadExecutor;
        ((api.t4.MemCache) self).provideExecutor = provideExecutor;
        ((api.t4.MemCache) self).runOnMain = runOnMain;
        defaultValueProvider = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) defaultValueProvider).$init(capacity);
        ((api.t4.MemCache) self).cache = defaultValueProvider;
        defaultValueProvider = api.n6.ArrayDeque.$allocate();
        ((api.n6.ArrayDeque) defaultValueProvider).$init(capacity);
        ((api.t4.MemCache) self).order = defaultValueProvider;
        defaultValueProvider = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) defaultValueProvider).$init();
        ((api.t4.MemCache) self).futures = defaultValueProvider;
        defaultValueProvider = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) defaultValueProvider).$init();
        ((api.t4.MemCache) self).sync = defaultValueProvider;
        return;
    }

    /** <init>(Lt4/n$c;Lp2/M;)V */
    public static void initialize$3(Object self, Object defaultValueProvider, Object threading) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.Intrinsics.f(defaultValueProvider, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        i0 = 300;
        ((api.t4.MemCache) self).$init(defaultValueProvider, i0, threading);
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object key) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t4.MemCache) self).cache;
                    o0 = ((api.java.util.HashMap) o0).get(key);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.t4.MemCache) self).cache;
                    i1 = ((api.java.util.Map) o1).containsKey(key);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    ((api.t4.MemCache) self).e(key);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** b(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object self, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        key = ((api.t4.MemCache) self).c(key, o0);
        return key;
    }

    /** c(Ljava/lang/Object;Lt4/n$c;)Ljava/lang/Object; */
    public static Object c(Object self, Object key, Object valueProvider) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (valueProvider != null) { block = 2; continue; }
                case 1:
                    valueProvider = ((api.t4.MemCache) self).defaultValueProvider;
                case 2:
                    o0 = ((api.t4.MemCache) self).sync;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.t4.MemCache) self).a(key);
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.t4.MemCache$c) valueProvider).a(key);
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.t4.MemCache) self).d(key, o1);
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

    /** d(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void d(Object self, Object key, Object value) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t4.MemCache) self).cache;
                    i0 = ((api.java.util.HashMap) o0).size();
                    i1 = ((api.t4.MemCache) self).capacity;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.t4.MemCache) self).cache;
                    i0 = ((api.java.util.Map) o0).containsKey(key);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.t4.MemCache) self).order;
                    o0 = ((api.n6.ArrayDeque) o0).s();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.t4.MemCache) self).cache;
                    ((api.java.util.HashMap) o1).remove(o0);
                case 4:
                    o0 = ((api.t4.MemCache) self).cache;
                    ((api.java.util.Map) o0).put(key, value);
                    ((api.t4.MemCache) self).e(key);
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t4.MemCache) self).cache;
                    i0 = ((api.java.util.Map) o0).containsKey(key);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.t4.MemCache) self).order;
                    ((api.n6.ArrayDeque) o0).remove(key);
                    o0 = ((api.t4.MemCache) self).order;
                    ((api.n6.ArrayDeque) o0).addLast(key);
                case 2:
                    return;
            }
        }
    }
}
