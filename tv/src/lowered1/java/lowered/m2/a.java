package lowered.m2;

/** m2.a */
public final class a {
    /** Lm2/a$b; */
    public static Object g;
    /** Lm6/g; */
    public static Object h;
    /** Lm2/b$d; */
    public static Object i;
    /** Lm2/b; */
    public Object a;
    public boolean b;
    public boolean c;
    /** LB6/a; */
    public Object d;
    /** Ljava/lang/Object; */
    public Object e;
    public long f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m2.a$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m2.a$b) o0).$init(o1);
        api.m2.a.g = o0;
        o0 = api.m2.a$a.e;
        o0 = api.m6.h.a(o0);
        api.m2.a.h = o0;
        o0 = api.m2.b$d.b;
        api.m2.a.i = o0;
        return;
    }

    /** <init>(Lm2/b;ZZLB6/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        long lA1 = 0L;
        o0 = "cacheExpire";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "task";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.m2.a) self).a = arg1;
        ((api.m2.a) self).b = arg2;
        ((api.m2.a) self).c = arg3;
        ((api.m2.a) self).d = arg4;
        lA1 = -1L;
        ((api.m2.a) self).f = lA1;
        return;
    }

    /** <init>(Lm2/b;ZZLB6/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m2.a.i;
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
                    ((api.m2.a) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a()Lm6/g; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.m2.a.h;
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
                    i0 = ((api.m2.a) self).c;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    bridge.Runtime.lock(self);
                case 2:
                    try {
                        o0 = ((api.m2.a) self).c();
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
                    o0 = ((api.m2.a) self).c();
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
                        i0 = ((api.m2.a) self).d();
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.m2.a) self).e;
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
                        o0 = ((api.m2.a) self).d;
                        o0 = ((api.B6.a) o0).invoke();
                        ((api.m2.a) self).e = o0;
                        if (o0 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        i0 = ((api.m2.a) self).b;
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
                        l0 = api.t4.i.a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        ((api.m2.a) self).f = l0;
                        o0 = ((api.m2.a) self).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    block = 14; continue;
                case 12:
                    try {
                        o1 = api.m2.a.g;
                        o1 = api.m2.a$b.a(o1);
                        o2 = "Error occurred while getting result inside the cache box";
                        ((api.F2.n) o1).error(o2, o0);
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
                        l0 = api.t4.i.a();
                        o2 = ((api.m2.a) self).e;
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.m2.a) self).b;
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
                        l2 = ((api.m2.a) self).f;
                        l4 = -1L;
                        i2 = Long.compare(l2, l4);
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.m2.a) self).a;
                        o3 = api.m2.b$c.b;
                        i2 = api.kotlin.jvm.internal.p.a(o2, o3);
                        if (i2 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        l2 = ((api.m2.a) self).f;
                        i4 = Long.compare(l0, l2);
                        if (i4 < 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.m2.a) self).a;
                        l4 = ((api.m2.b) o4).a();
                        l2 = l2 + l4;
                        i0 = Long.compare(l0, l2);
                        if (i0 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.m2.a) self).a;
                        o1 = api.m2.b$b.b;
                        i0 = api.kotlin.jvm.internal.p.a(o0, o1);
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

    /** e(Lkotlin/jvm/functions/Function1;)LB6/a; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.m2.a$c.$allocate();
        ((api.m2.a$c) o0).$init(arg1, self);
        return o0;
    }

    /** f(Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.m2.a) self).e(arg1);
        ((api.B6.a) arg1).invoke();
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
                        ((api.m2.a) self).f = l0;
                        i0 = 0;
                        o0 = null;
                        ((api.m2.a) self).e = o0;
                        o0 = api.m6.E.a;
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
