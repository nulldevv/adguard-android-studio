package lowered.x5;

/** x5.n */
public final class n {
    /** Lx5/n$b; */
    public static Object j;
    /** Lx5/n$c; */
    public Object a;
    public int b;
    /** Lm3/P; */
    public Object c;
    /** Lm3/P; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Ljava/util/HashMap; */
    public Object f;
    /** Lf7/h; */
    public Object g;
    /** Ljava/util/HashMap; */
    public Object h;
    /** Ljava/lang/Object; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.x5.n$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.x5.n$b) o0).$init(o1);
        api.x5.n.j = o0;
        return;
    }

    /** <init>(Lx5/n$c;ILm3/N;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "mem-cache-loader";
        i1 = 2;
        o5 = ((api.m3.N) arg3).c(o0, i1);
        o0 = "mem-cache-provider";
        o6 = ((api.m3.N) arg3).c(o0, i1);
        o7 = api.x5.n$a.$allocate();
        ((api.x5.n$a) o7).$init(arg3);
        o2 = self;
        o3 = arg1;
        i4 = arg2;
        ((api.x5.n) o2).$init(o3, i4, o5, o6, o7);
        return;
    }

    /** <init>(Lx5/n$c;ILm3/P;Lm3/P;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.x5.n) self).a = arg1;
        ((api.x5.n) self).b = arg2;
        ((api.x5.n) self).c = arg3;
        ((api.x5.n) self).d = arg4;
        ((api.x5.n) self).e = arg5;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init(arg2);
        ((api.x5.n) self).f = arg1;
        arg1 = api.f7.h.$allocate();
        ((api.f7.h) arg1).$init(arg2);
        ((api.x5.n) self).g = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.x5.n) self).h = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.x5.n) self).i = arg1;
        return;
    }

    /** <init>(Lx5/n$c;Lm3/N;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "defaultValueProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        i0 = 300;
        ((api.x5.n) self).$init(arg1, i0, arg2);
        return;
    }

    /** a(Lx5/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.x5.n) arg1).g(arg2, arg3, arg4);
        return;
    }

    /** b(Lx5/n;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.x5.n) arg1).h(arg2);
        return arg1;
    }

    /** c(Lx5/n;)Ljava/util/HashMap; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.x5.n) arg1).h;
        return arg1;
    }

    /** d(Lx5/n;Ljava/lang/Object;Lt7/a;)Lm3/s; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.x5.n) arg1).k(arg2, arg3);
        return arg1;
    }

    /** e(Lx5/n;)Ljava/lang/Object; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.x5.n) arg1).i;
        return arg1;
    }

    /** f(Lx5/n;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.x5.n) arg1).n(arg2, arg3);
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
                    ((api.x5.n) arg1).l(arg2, arg3, arg4, arg5);
                    return;
            }
        }
    }

    /** g(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V */
    public static void g(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.x5.n) self).e;
                    o0 = api.x5.n$d.$allocate();
                    ((api.x5.n$d) o0).$init(arg2, arg1);
                    ((api.kotlin.jvm.functions.Function1) oA3).invoke(o0);
                    block = 3; continue;
                case 2:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                case 3:
                    return;
            }
        }
    }

    /** h(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.n) self).f;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.x5.n) self).f;
                    i1 = ((api.java.util.Map) o1).containsKey(arg1);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    ((api.x5.n) self).o(arg1);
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
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.x5.n) self).j(arg1, o0);
        return arg1;
    }

    /** j(Ljava/lang/Object;Lx5/n$c;)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.x5.n) self).a;
                case 2:
                    o0 = ((api.x5.n) self).i;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.x5.n) self).h(arg1);
                        if (o1 != null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.x5.n$c) arg2).a(arg1);
                        if (o1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        ((api.x5.n) self).n(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    block = 10; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 10:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** k(Ljava/lang/Object;Lt7/a;)Lm3/s; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.n) self).i;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.x5.n) self).h;
                        o1 = ((api.java.util.HashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.m3.s.class);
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
                        o1 = api.x5.n$f.$allocate();
                        ((api.x5.n$f) o1).$init();
                        o2 = ((api.x5.n) self).c;
                        o3 = api.x5.n$e.$allocate();
                        ((api.x5.n$e) o3).$init(o1, arg2);
                        arg2 = api.m3.F.b(o2, o3);
                        o1 = ((api.x5.n) self).h;
                        ((api.java.util.Map) o1).put(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return arg2;
                case 6:
                    arg1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** l(Ljava/lang/Object;Lt7/a;Lkotlin/jvm/functions/Function1;Z)V */
    public static void l(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i6 = 0;
        o0 = "valueProvider";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "receiver";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = ((api.x5.n) self).d;
        o7 = api.x5.n$g.$allocate();
        o1 = o7;
        o2 = self;
        o3 = arg1;
        o4 = arg2;
        o5 = arg3;
        i6 = arg4;
        ((api.x5.n$g) o1).$init(o2, o3, o4, o5, i6);
        ((api.m3.P) o0).d(o7);
        return;
    }

    /** n(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.n) self).f;
                    i0 = ((api.java.util.HashMap) o0).size();
                    i1 = ((api.x5.n) self).b;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.x5.n) self).f;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.x5.n) self).g;
                    o0 = ((api.f7.h) o0).r();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.x5.n) self).f;
                    ((api.java.util.HashMap) o1).remove(o0);
                case 4:
                    o0 = ((api.x5.n) self).f;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    ((api.x5.n) self).o(arg1);
                    return;
            }
        }
    }

    /** o(Ljava/lang/Object;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.x5.n) self).f;
                    i0 = ((api.java.util.Map) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.x5.n) self).g;
                    ((api.f7.h) o0).remove(arg1);
                    o0 = ((api.x5.n) self).g;
                    ((api.f7.h) o0).addLast(arg1);
                case 2:
                    return;
            }
        }
    }
}
