package lowered.p2;

/** p2.J */
public final class J {
    /** Lp2/J$a; */
    public static Object e;
    /** Ljava/lang/ThreadLocal; */
    public static Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.p2.J$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.p2.J$a) o0).$init(o1);
        api.p2.J.e = o0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.p2.J.f = o0;
        return;
    }

    /** <init>(Ljava/lang/String;JLkotlin/jvm/functions/Function2;LB6/a;)V */
    public static void initialize(Object self, Object arg1, long arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i3 = 0;
        long l4 = 0L;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "onUncaughtError";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "timer";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        i3 = 1;
        o1 = self;
        o2 = arg1;
        l4 = arg2;
        o6 = arg3;
        o7 = arg4;
        ((api.p2.C) o1).$init(o2, i3, l4, o6, o7);
        return;
    }

    /** k(Lp2/J;Lp2/r;LB6/a;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.p2.J.o(arg1, arg2, arg3);
        return;
    }

    /** l(Lp2/J;LB6/a;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        api.p2.J.n(arg1, arg2);
        return;
    }

    /** m()Ljava/lang/ThreadLocal; */
    public static Object m() throws Throwable {
        Object o0 = null;
        o0 = api.p2.J.f;
        return o0;
    }

    /** n(Lp2/J;LB6/a;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.p2.J.e;
                    o1 = ((api.p2.J$a) o0).a();
                    o1 = ((api.java.lang.ThreadLocal) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.p2.J.class);
                    o2 = ((api.p2.J$a) o0).a();
                    ((api.java.lang.ThreadLocal) o2).set(arg1);
                case 1:
                    try {
                        ((api.p2.C) arg1).i(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.p2.J$a) o0).a();
                    ((api.java.lang.ThreadLocal) arg1).set(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.p2.J.e;
                    arg2 = ((api.p2.J$a) arg2).a();
                    ((api.java.lang.ThreadLocal) arg2).set(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** o(Lp2/J;Lp2/r;LB6/a;)V */
    public static void o(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$future";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "$block";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = api.p2.J.e;
                    o1 = ((api.p2.J$a) o0).a();
                    o1 = ((api.java.lang.ThreadLocal) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.p2.J.class);
                    o2 = ((api.p2.J$a) o0).a();
                    ((api.java.lang.ThreadLocal) o2).set(arg1);
                case 1:
                    try {
                        ((api.p2.r) arg2).a(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.p2.J$a) o0).a();
                    ((api.java.lang.ThreadLocal) arg1).set(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.p2.J.e;
                    arg2 = ((api.p2.J$a) arg2).a();
                    ((api.java.lang.ThreadLocal) arg2).set(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.p2.I.$allocate();
        ((api.p2.I) o0).$init(self, arg1);
        ((api.p2.C) self).f(o0);
        return;
    }

    /** b(LB6/a;)Ljava/lang/Object; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.p2.J) self).c();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B6.a) arg1).invoke();
                    return arg1;
                case 2:
                    o0 = api.p2.r.$allocate();
                    ((api.p2.r) o0).$init();
                    o1 = api.p2.H.$allocate();
                    ((api.p2.H) o1).$init(self, o0, arg1);
                    ((api.p2.C) self).f(o1);
                    arg1 = ((api.p2.r) o0).c();
                    return arg1;
            }
        }
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.p2.J.f;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
