package lowered.O4;

/** Space.kt (O4.d) */
public final class Space {
    /** LO4/d$a; */
    public static Object h;
    /** LC3/a; */
    public static Object i;
    /** LO4/e; */
    public Object a;
    public String name;
    /** Lt7/a; */
    public Object primaryTransformFunction;
    /** Lkotlin/jvm/functions/Function1; */
    public Object beforeStockSaving;
    /** Lkotlin/jvm/functions/Function1; */
    public Object secondaryTransformFunction;
    public boolean resetCacheIfRecyclerStateBecomeInactive;
    /** Lj3/a; */
    public Object entitiesCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.O4.Space$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.O4.Space$a) o0).$init(o1);
        api.O4.Space.h = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.O4.Space.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.O4.Space.i = o0;
        return;
    }

    /** <init>(LO4/e;Ljava/lang/String;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object id, Object name, Object primaryTransformFunction, Object beforeStockSaving, Object secondaryTransformFunction, int resetCacheIfRecyclerStateBecomeInactive) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(name, o0);
        o0 = "primaryTransformFunction";
        api.kotlin.jvm.internal.Intrinsics.g(primaryTransformFunction, o0);
        o0 = "secondaryTransformFunction";
        api.kotlin.jvm.internal.Intrinsics.g(secondaryTransformFunction, o0);
        ((api.java.lang.Object) self).$init();
        ((api.O4.Space) self).a = id;
        ((api.O4.Space) self).name = name;
        ((api.O4.Space) self).primaryTransformFunction = primaryTransformFunction;
        ((api.O4.Space) self).beforeStockSaving = beforeStockSaving;
        ((api.O4.Space) self).secondaryTransformFunction = secondaryTransformFunction;
        ((api.O4.Space) self).resetCacheIfRecyclerStateBecomeInactive = resetCacheIfRecyclerStateBecomeInactive;
        id = api.j3.CacheBox.$allocate();
        o2 = api.j3.CacheExpire$b.b;
        o5 = api.O4.Space$d.$allocate();
        ((api.O4.Space$d) o5).$init(self);
        i6 = 4;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = id;
        ((api.j3.CacheBox) o1).$init(o2, i3, i4, o5, i6, o7);
        ((api.O4.Space) self).entitiesCache = id;
        return;
    }

    /** a(LO4/d;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.O4.Space) arg1).name;
        return arg1;
    }

    /** b(LO4/d;)Lt7/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.O4.Space) arg1).primaryTransformFunction;
        return arg1;
    }

    /** c(Ljava/util/List;LN4/S;)V */
    public static void c(Object self, Object entitiesToAdd, Object entityToResolvePosition) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entitiesToAdd";
                    api.kotlin.jvm.internal.Intrinsics.g(entitiesToAdd, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entitiesToAdd = api.O4.Space.i;
                        entityToResolvePosition = api.O4.Space$b.$allocate();
                        ((api.O4.Space$b) entityToResolvePosition).$init(self);
                        ((api.C3.AsyncLoggerDecorator) entitiesToAdd).k(entityToResolvePosition);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return;
                case 4:
                    entitiesToAdd = caughtError;
                    block = 12; continue;
                case 5:
                    if (entityToResolvePosition == null) { block = 7; continue; }
                case 6:
                    try {
                        iA2 = ((api.java.util.List) o0).indexOf(entityToResolvePosition);
                        iA2 = iA2 + 1;
                        iA2 = ((api.O4.Space) self).j(iA2, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA2 = 0;
                        entityToResolvePosition = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.List) o0).addAll(iA2, entitiesToAdd);
                        entitiesToAdd = ((api.O4.Space) self).beforeStockSaving;
                        if (entitiesToAdd == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) entitiesToAdd).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        entitiesToAdd = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(self);
                    return;
                case 12:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entitiesToAdd;
            }
        }
    }

    /** d(LN4/S;I)Le7/E; */
    public static Object d(Object self, Object entityToAdd, int position) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entityToAdd";
                    api.kotlin.jvm.internal.Intrinsics.g(entityToAdd, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entityToAdd = api.O4.Space.i;
                        oA2 = ((api.O4.Space) self).name;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(oA2);
                        oA2 = ": Can\'t add an entity, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o0).append(oA2);
                        oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.AsyncLoggerDecorator) entityToAdd).n(oA2);
                        entityToAdd = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return entityToAdd;
                case 4:
                    entityToAdd = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        position = ((api.O4.Space) self).j(position, o0);
                        ((api.java.util.List) o0).add(position, entityToAdd);
                        entityToAdd = ((api.O4.Space) self).beforeStockSaving;
                        if (entityToAdd == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.kotlin.jvm.functions.Function1) entityToAdd).invoke(o0);
                        entityToAdd = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    entityToAdd = null;
                case 9:
                    bridge.Runtime.unlock(self);
                    return entityToAdd;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entityToAdd;
            }
        }
    }

    /** e(LN4/S;LN4/S;)Le7/E; */
    public static Object e(Object self, Object entityToAdd, Object entityToResolvePosition) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entityToAdd";
                    api.kotlin.jvm.internal.Intrinsics.g(entityToAdd, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entityToAdd = api.O4.Space.i;
                        entityToResolvePosition = ((api.O4.Space) self).name;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        ((api.java.lang.StringBuilder) o0).append(entityToResolvePosition);
                        entityToResolvePosition = ": Can\'t add an entity, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o0).append(entityToResolvePosition);
                        entityToResolvePosition = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.C3.AsyncLoggerDecorator) entityToAdd).n(entityToResolvePosition);
                        entityToAdd = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return entityToAdd;
                case 4:
                    entityToAdd = caughtError;
                    block = 13; continue;
                case 5:
                    if (entityToResolvePosition == null) { block = 7; continue; }
                case 6:
                    try {
                        iA2 = ((api.java.util.List) o0).indexOf(entityToResolvePosition);
                        iA2 = iA2 + 1;
                        iA2 = ((api.O4.Space) self).j(iA2, o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA2 = 0;
                        entityToResolvePosition = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.java.util.List) o0).add(iA2, entityToAdd);
                        entityToAdd = ((api.O4.Space) self).beforeStockSaving;
                        if (entityToAdd == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) entityToAdd).invoke(o0);
                        entityToAdd = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    block = 12; continue;
                case 11:
                    iA1 = 0;
                    entityToAdd = null;
                case 12:
                    bridge.Runtime.unlock(self);
                    return entityToAdd;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entityToAdd;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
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
                        o0 = api.O4.Space.i;
                        o1 = api.O4.Space$c.$allocate();
                        ((api.O4.Space$c) o1).$init(self);
                        ((api.C3.AsyncLoggerDecorator) o0).o(o1);
                        o0 = ((api.O4.Space) self).entitiesCache;
                        i0 = ((api.j3.CacheBox) o0).d();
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

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.O4.Space.i;
                        o1 = api.O4.Space$e.$allocate();
                        ((api.O4.Space$e) o1).$init(self);
                        ((api.C3.AsyncLoggerDecorator) o0).o(o1);
                        o1 = ((api.O4.Space) self).entitiesCache;
                        o1 = ((api.j3.CacheBox) o1).b();
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.f7.q.m();
                        o2 = ((api.O4.Space) self).name;
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = "Can\'t get entities to show, the cache returned null, name: ";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        ((api.java.lang.StringBuilder) o3).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.C3.AsyncLoggerDecorator) o0).n(o2);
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
                        o0 = ((api.O4.Space) self).secondaryTransformFunction;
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

    /** h()LO4/e; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.Space) self).a;
        return o0;
    }

    /** i(LN4/S;)I */
    public static int i(Object self, Object entity) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.Intrinsics.g(entity, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entity = api.O4.Space.i;
                        o0 = ((api.O4.Space) self).name;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ": Can\'t get an index, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.AsyncLoggerDecorator) entity).n(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = -1;
                    return iA1;
                case 4:
                    entity = caughtError;
                    block = 7; continue;
                case 5:
                    try {
                        iA1 = ((api.java.util.List) o0).indexOf(entity);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 7:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entity;
            }
        }
    }

    /** j(ILjava/util/List;)I */
    public static int j(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.util.List) arg2).size();
                    block = 4; continue;
                case 2:
                    if (arg1 > 0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** k(Z)V */
    public static void k(Object self, int active) throws Throwable {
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
                        o0 = api.O4.Space.i;
                        o1 = api.O4.Space$f.$allocate();
                        ((api.O4.Space$f) o1).$init(active, self);
                        ((api.C3.AsyncLoggerDecorator) o0).o(o1);
                        i0 = ((api.O4.Space) self).resetCacheIfRecyclerStateBecomeInactive;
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
                        oA1 = ((api.O4.Space) self).entitiesCache;
                        ((api.j3.CacheBox) oA1).g();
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
                        oA1 = api.e7.Unit.a;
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

    /** l(Ljava/util/List;)Z */
    public static int l(Object self, Object entitiesToRemove) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entitiesToRemove";
                    api.kotlin.jvm.internal.Intrinsics.g(entitiesToRemove, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        entitiesToRemove = api.O4.Space.i;
                        o0 = ((api.O4.Space) self).name;
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ": Can\'t remove entities, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.C3.AsyncLoggerDecorator) entitiesToRemove).n(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    iA1 = 0;
                    entitiesToRemove = null;
                    return iA1;
                case 4:
                    entitiesToRemove = caughtError;
                    block = 8; continue;
                case 5:
                    try {
                        iA1 = ((api.java.util.List) o0).removeAll(entitiesToRemove);
                        o1 = ((api.O4.Space) self).beforeStockSaving;
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 8:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) entitiesToRemove;
            }
        }
    }

    /** m(LN4/S;)I */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        i1 = -1;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = api.O4.Space.i;
                        o0 = ((api.O4.Space) self).name;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ": Can\'t remove an entity, the entities cache doesn\'t exist";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.AsyncLoggerDecorator) arg1).n(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return i1;
                case 4:
                    arg1 = caughtError;
                    block = 10; continue;
                case 5:
                    try {
                        iA1 = ((api.java.util.List) o0).indexOf(arg1);
                        if (iA1 == i1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        ((api.java.util.List) o0).remove(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.O4.Space) self).beforeStockSaving;
                        if (o1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    bridge.Runtime.unlock(self);
                    return iA1;
                case 10:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n(LN4/S;LN4/S;)Le7/E; */
    public static Object n(Object self, Object newEntity, Object entityToResolvePosition) throws Throwable {
        Object o0 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "newEntity";
                    api.kotlin.jvm.internal.Intrinsics.g(newEntity, o0);
                    o0 = "entityToResolvePosition";
                    api.kotlin.jvm.internal.Intrinsics.g(entityToResolvePosition, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.O4.Space) self).entitiesCache;
                        o0 = ((api.j3.CacheBox) o0).b();
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        newEntity = api.O4.Space.i;
                        entityToResolvePosition = api.O4.Space$g.$allocate();
                        ((api.O4.Space$g) entityToResolvePosition).$init(self);
                        ((api.C3.AsyncLoggerDecorator) newEntity).k(entityToResolvePosition);
                        newEntity = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    return newEntity;
                case 4:
                    newEntity = caughtError;
                    block = 13; continue;
                case 5:
                    try {
                        iA2 = ((api.java.util.List) o0).indexOf(entityToResolvePosition);
                        entityToResolvePosition = api.java.lang.Integer.valueOf(iA2);
                        i1 = ((api.java.lang.Number) entityToResolvePosition).intValue();
                        i2 = -1;
                        i3 = 0;
                        o3 = null;
                        if (i1 != i2) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        entityToResolvePosition = o3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        if (entityToResolvePosition == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        iA2 = ((api.java.lang.Integer) entityToResolvePosition).intValue();
                        ((api.java.util.List) o0).set(iA2, newEntity);
                        newEntity = ((api.O4.Space) self).beforeStockSaving;
                        if (newEntity == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) newEntity).invoke(o0);
                        o3 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    bridge.Runtime.unlock(self);
                    return o3;
                case 11:
                    try {
                        newEntity = api.O4.Space.i;
                        entityToResolvePosition = api.O4.Space$h.$allocate();
                        ((api.O4.Space$h) entityToResolvePosition).$init(self);
                        ((api.C3.AsyncLoggerDecorator) newEntity).e(entityToResolvePosition);
                        newEntity = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(self);
                    return newEntity;
                case 13:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) newEntity;
            }
        }
    }

    /** o()V */
    public static void o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.Space) self).entitiesCache;
        ((api.j3.CacheBox) o0).g();
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.O4.Space) self).name;
        return o0;
    }
}
