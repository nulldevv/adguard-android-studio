package lowered.m3;

/** m3.f */
public final class f {
    /** Lm3/f$a; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Lm3/d; */
    public static Object h;
    /** Lq3/b; */
    public Object a;
    /** Lq3/b; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;
    /** Lr3/b; */
    public Object d;
    /** Ljava/util/HashMap; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.m3.f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m3.f$a) o0).$init(o1);
        api.m3.f.f = o0;
        o0 = api.C3.q.a;
        o1 = api.m3.f.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.m3.f.g = o0;
        o0 = api.m3.d.$allocate();
        l1 = 0L;
        ((api.m3.d) o0).$init(l1);
        api.m3.f.h = o0;
        return;
    }

    /** <init>(Lm3/N;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.q3.a.$allocate();
        o1 = api.m3.f.f;
        o1 = ((api.m3.f$a) o1).b();
        o1 = ((api.m3.N) arg1).b(o1);
        ((api.q3.a) o0).$init(o1);
        o1 = api.q3.a.$allocate();
        arg1 = ((api.m3.N) arg1).a();
        ((api.q3.a) o1).$init(arg1);
        ((api.m3.f) self).$init(o0, o1);
        return;
    }

    /** <init>(Lq3/b;Lq3/b;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m3.f) self).a = arg1;
        ((api.m3.f) self).b = arg2;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.m3.f) self).c = arg1;
        arg1 = api.r3.b.$allocate();
        ((api.r3.b) arg1).$init();
        ((api.m3.f) self).d = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.m3.f) self).e = arg1;
        return;
    }

    /** f()Lm3/d; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.m3.f.h;
        return o0;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "data";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.m3.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.m3.f) self).d;
                        ((api.r3.b) o1).a(arg1, arg2);
                        i1 = api.x5.x.a(arg1);
                        o2 = ((api.m3.f) self).e;
                        o1 = ((api.m3.f) self).g(o2, i1);
                        ((api.r3.a) o1).a(arg1, arg2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a; */
    public static Object b(Object self, Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, oA2 = null, oA3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    o0 = ((api.m3.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = api.x5.x.a(arg1);
                        o2 = api.m3.f$b.$allocate();
                        ((api.m3.f$b) o2).$init(i1, arg5);
                        if (arg3 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        oA3 = ((api.m3.f) self).e;
                        oA3 = ((api.m3.f) self).g(oA3, i1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA3 = ((api.m3.f) self).d;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        if (arg2 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        oA2 = ((api.m3.f) self).b;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        oA2 = ((api.m3.f) self).a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        oA2 = ((api.r3.b) oA3).c(oA2, arg1, o2);
                        oA3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA3).$init();
                        arg5 = "Payload has been subscribed, parameterType=[";
                        ((api.java.lang.StringBuilder) oA3).append(arg5);
                        ((api.java.lang.StringBuilder) oA3).append$2(arg1);
                        arg1 = "]";
                        ((api.java.lang.StringBuilder) oA3).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                        if (arg4 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        oA3 = api.m3.f.g;
                        ((api.C3.n) oA3).debug(arg1);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        oA3 = api.m3.f.g;
                        ((api.C3.n) oA3).info(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return oA2;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/util/List;Z)V */
    public static void c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "subscriptions";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.m3.f) self).h(arg1, arg2);
        ((api.java.util.List) arg1).clear();
        return;
    }

    /** d(Ljava/lang/Object;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.m3.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.m3.f) self).e;
                        iA1 = api.x5.x.a(arg1);
                        arg1 = api.java.lang.Integer.valueOf(iA1);
                        arg1 = ((api.java.util.HashMap) o1).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.r3.a.class);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.r3.a) arg1).e();
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** e(Lp3/a;Z)V */
    public static void e(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.m3.f) self).c;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        ((api.m3.f) self).i(arg1, arg2);
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    bridge.Runtime.unlock(o0);
                    return;
                case 5:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(Ljava/util/Map;I)Lr3/a; */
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
                    o0 = api.r3.a.$allocate();
                    i1 = 1;
                    ((api.r3.a) o0).$init(i1);
                    ((api.java.util.Map) arg1).put(oA2, o0);
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.r3.a.class);
                    return o0;
            }
        }
    }

    /** h(Ljava/util/List;Z)V */
    public static void h(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "subscriptions";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.m3.f) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.java.util.Iterator) arg1).next();
                        o1 = bridge.Runtime.cast(o1, api.p3.a.class);
                        ((api.m3.f) self).i(o1, arg2);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        arg1 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    bridge.Runtime.unlock(o0);
                    return;
                case 7:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** i(Lp3/a;Z)V */
    public static void i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m3.f) self).d;
                    ((api.r3.b) o0).d(arg1);
                    o0 = ((api.m3.f) self).e;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.r3.a.class);
                    ((api.r3.b) o1).d(arg1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.p3.a) arg1).a();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Subscription has been unsubscribed, type=[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    oA2 = api.m3.f.g;
                    ((api.C3.n) oA2).debug(arg1);
                    block = 6; continue;
                case 5:
                    oA2 = api.m3.f.g;
                    ((api.C3.n) oA2).info(arg1);
                case 6:
                    return;
            }
        }
    }
}
