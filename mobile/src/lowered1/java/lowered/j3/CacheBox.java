package lowered.j3;

/** CacheBox.kt (j3.a) */
public final class CacheBox {
    /** Lj3/a$b; */
    public static Object g;
    /** Le7/g; */
    public static Object h;
    /** Lj3/b$d; */
    public static Object i;
    /** Lj3/b; */
    public Object cacheExpire;
    public boolean resetCacheIfResultIsNull;
    public boolean atomic;
    /** Lt7/a; */
    public Object task;
    /** Ljava/lang/Object; */
    public Object result;
    public long resultTimestamp;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.j3.CacheBox$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.j3.CacheBox$b) o0).$init(o1);
        api.j3.CacheBox.g = o0;
        o0 = api.j3.CacheBox$a.e;
        o0 = api.e7.h.b(o0);
        api.j3.CacheBox.h = o0;
        o0 = api.j3.CacheExpire$d.b;
        api.j3.CacheBox.i = o0;
        return;
    }

    /** <init>(Lj3/b;ZZLt7/a;)V */
    public static void initialize(Object self, Object cacheExpire, int resetCacheIfResultIsNull, int atomic, Object task) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "cacheExpire";
        api.kotlin.jvm.internal.Intrinsics.g(cacheExpire, o0);
        o0 = "task";
        api.kotlin.jvm.internal.Intrinsics.g(task, o0);
        ((api.java.lang.Object) self).$init();
        ((api.j3.CacheBox) self).cacheExpire = cacheExpire;
        ((api.j3.CacheBox) self).resetCacheIfResultIsNull = resetCacheIfResultIsNull;
        ((api.j3.CacheBox) self).atomic = atomic;
        ((api.j3.CacheBox) self).task = task;
        lA1 = -1L;
        ((api.j3.CacheBox) self).resultTimestamp = lA1;
        return;
    }

    /** <init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.j3.CacheBox.i;
                case 2:
                    iA6 = arg5 & 2;
                    i0 = 1;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = i0;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg3 = i0;
                case 6:
                    ((api.j3.CacheBox) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Le7/g; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.j3.CacheBox.h;
        return o0;
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.j3.CacheBox) self).atomic;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.j3.CacheBox) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    bridge.Runtime.unlock(self);
                    block = 6; continue;
                case 4:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
                case 5:
                    o0 = ((api.j3.CacheBox) self).c();
                case 6:
                    return o0;
            }
        }
    }

    /** c()Ljava/lang/Object; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        i0 = ((api.j3.CacheBox) self).d();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.j3.CacheBox) self).result;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 14; continue;
                case 4:
                    o0 = caughtError;
                    block = 15; continue;
                case 5:
                    try {
                        o0 = ((api.j3.CacheBox) self).task;
                        o0 = ((api.t7.Functions$a) o0).invoke();
                        ((api.j3.CacheBox) self).result = o0;
                        if (o0 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.j3.CacheBox) self).resetCacheIfResultIsNull;
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        l0 = -1L;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        l0 = api.x5.DateTime.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        ((api.j3.CacheBox) self).resultTimestamp = l0;
                        o0 = ((api.j3.CacheBox) self).result;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    try {
                        o1 = api.j3.CacheBox.g;
                        o1 = api.j3.CacheBox$b.a(o1);
                        o2 = "Error occurred while getting result inside the cache box";
                        ((api.C3.Logger) o1).error(o2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 15:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        l0 = api.x5.DateTime.a();
                        o2 = ((api.j3.CacheBox) self).result;
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.j3.CacheBox) self).resetCacheIfResultIsNull;
                        if (i2 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        l2 = ((api.j3.CacheBox) self).resultTimestamp;
                        l4 = -1L;
                        i2 = Long.compare(l2, l4);
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.j3.CacheBox) self).cacheExpire;
                        o3 = api.j3.CacheExpire$c.b;
                        i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                        if (i2 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        l2 = ((api.j3.CacheBox) self).resultTimestamp;
                        i4 = Long.compare(l0, l2);
                        if (i4 < 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.j3.CacheBox) self).cacheExpire;
                        l4 = ((api.j3.CacheExpire) o4).a();
                        l2 = l2 + l4;
                        i0 = Long.compare(l0, l2);
                        if (i0 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.j3.CacheBox) self).cacheExpire;
                        o1 = api.j3.CacheExpire$b.b;
                        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                    block = 14; continue;
                case 13:
                    i0 = 1;
                case 14:
                    bridge.Runtime.unlock(self);
                    return i0;
                case 15:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function1;)Lt7/a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.j3.CacheBox$c.$allocate();
        ((api.j3.CacheBox$c) o0).$init(arg1, self);
        return o0;
    }

    /** f(Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.j3.CacheBox) self).e(arg1);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    l0 = -1L;
                case 1:
                    try {
                        ((api.j3.CacheBox) self).resultTimestamp = l0;
                        i0 = 0;
                        o0 = null;
                        ((api.j3.CacheBox) self).result = o0;
                        o0 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }
}
