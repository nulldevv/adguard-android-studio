package lowered.M3;

/** Space.kt (M3.d) */
public final class Space {
    /** LM3/d$a; */
    public static Object h;
    /** LF2/a; */
    public static Object i;
    /** LM3/e; */
    public Object a;
    public String name;
    /** LB6/a; */
    public Object primaryTransformFunction;
    /** Lkotlin/jvm/functions/Function1; */
    public Object beforeStockSaving;
    /** Lkotlin/jvm/functions/Function1; */
    public Object secondaryTransformFunction;
    public boolean resetCacheIfRecyclerStateBecomeInactive;
    /** Lm2/a; */
    public Object entitiesCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.M3.Space$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M3.Space$a) o0).$init(o1);
        api.M3.Space.h = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.M3.Space.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.M3.Space.i = o0;
        return;
    }

    /** <init>(LM3/e;Ljava/lang/String;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object id, Object name, Object primaryTransformFunction, Object beforeStockSaving, Object secondaryTransformFunction, int resetCacheIfRecyclerStateBecomeInactive) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.f(id, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = "primaryTransformFunction";
        api.kotlin.jvm.internal.Intrinsics.f(primaryTransformFunction, o0);
        o0 = "secondaryTransformFunction";
        api.kotlin.jvm.internal.Intrinsics.f(secondaryTransformFunction, o0);
        ((api.java.lang.Object) self).$init();
        ((api.M3.Space) self).a = id;
        ((api.M3.Space) self).name = name;
        ((api.M3.Space) self).primaryTransformFunction = primaryTransformFunction;
        ((api.M3.Space) self).beforeStockSaving = beforeStockSaving;
        ((api.M3.Space) self).secondaryTransformFunction = secondaryTransformFunction;
        ((api.M3.Space) self).resetCacheIfRecyclerStateBecomeInactive = resetCacheIfRecyclerStateBecomeInactive;
        id = api.m2.CacheBox.$allocate();
        o2 = api.m2.CacheExpire$b.b;
        o5 = api.M3.Space$c.$allocate();
        ((api.M3.Space$c) o5).$init(self);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = id;
        ((api.m2.CacheBox) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.M3.Space) self).entitiesCache = id;
        return;
    }

    /** a(LM3/d;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.M3.Space) arg1).name;
        return arg1;
    }

    /** b(LM3/d;)LB6/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.M3.Space) arg1).primaryTransformFunction;
        return arg1;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.M3.Space.i;
                        o1 = api.M3.Space$b.$allocate();
                        ((api.M3.Space$b) o1).$init(self);
                        ((api.F2.AsyncLoggerDecorator) o0).v(o1);
                        o0 = ((api.M3.Space) self).entitiesCache;
                        i0 = ((api.m2.CacheBox) o0).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i0 = i0 ^ 1;
                    bridge.Runtime.unlock(self);
                    return i0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** d()Ljava/util/List; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.M3.Space.i;
                        o1 = api.M3.Space$d.$allocate();
                        ((api.M3.Space$d) o1).$init(self);
                        ((api.F2.AsyncLoggerDecorator) o0).v(o1);
                        o1 = ((api.M3.Space) self).entitiesCache;
                        o1 = ((api.m2.CacheBox) o1).b();
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.n6.q.m();
                        o2 = ((api.M3.Space) self).name;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Can\'t get entities to show, the cache returned null, name: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.F2.AsyncLoggerDecorator) o0).l(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return o1;
                case 4:
                    o0 = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        o0 = ((api.M3.Space) self).secondaryTransformFunction;
                        o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e()LM3/e; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M3.Space) self).a;
        return o0;
    }

    /** f(Z)V */
    public static void f(Object self, int active) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.M3.Space.i;
                        o1 = api.M3.Space$e.$allocate();
                        ((api.M3.Space$e) o1).$init(active, self);
                        ((api.F2.AsyncLoggerDecorator) o0).v(o1);
                        i0 = ((api.M3.Space) self).resetCacheIfRecyclerStateBecomeInactive;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        if (active != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        oA1 = ((api.M3.Space) self).entitiesCache;
                        ((api.m2.CacheBox) oA1).g();
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        oA1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        oA1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) oA1;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M3.Space) self).entitiesCache;
        ((api.m2.CacheBox) o0).g();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M3.Space) self).name;
        return o0;
    }
}
