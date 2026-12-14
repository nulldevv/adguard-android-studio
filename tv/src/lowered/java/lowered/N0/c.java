package lowered.N0;

/** N0.c */
public final class c {
    /** LN0/c$b; */
    public static Object h;
    /** LF2/n; */
    public static Object i;
    /** LJ2/a; */
    public Object a;
    /** Lp2/M; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;
    /** LN0/e; */
    public Object d;
    /** Lp2/G; */
    public Object e;
    public long f;
    /** LB6/a; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N0.c$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N0.c$b) o0).$init(o1);
        api.N0.c.h = o0;
        o0 = api.F2.q.a;
        o1 = api.N0.c.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.N0.c.i = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LJ2/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "deviceScreenStateAssistant";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N0.c) self).a = arg2;
        ((api.N0.c) self).b = arg4;
        arg2 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg2).$init();
        ((api.N0.c) self).c = arg2;
        arg2 = api.N0.e.$allocate();
        ((api.N0.e) arg2).$init(arg1);
        ((api.N0.c) self).d = arg2;
        arg1 = api.N0.c$d.e;
        ((api.N0.c) self).g = arg1;
        o5 = api.N0.c$a.$allocate();
        ((api.N0.c$a) o5).$init(self);
        arg1 = api.Y2.a$b.class;
        o1 = api.kotlin.jvm.internal.G.b(arg1);
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        o0 = arg3;
        ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        return;
    }

    /** a(LN0/c;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.N0.c) arg1).f();
        return;
    }

    /** b(LN0/c;LY2/a$b;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        ((api.N0.c) arg1).g(arg2);
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        long l1 = 0L;
        o0 = ((api.N0.c) self).d;
        l1 = ((api.N0.c) self).f;
        o3 = api.N0.c$c.$allocate();
        ((api.N0.c$c) o3).$init(self);
        ((api.N0.e) o0).d(l1, o3);
        return;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.c) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.N0.c) self).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return i1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.c) self).e;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i3 = i1;
                case 3:
                    if (i3 == 0) { block = 7; continue; }
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.p2.G) o0).cancel();
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.N0.c) self).e = o0;
                    o0 = api.N0.c.i;
                    o4 = "Cancelled pause auto-resume timer";
                    ((api.F2.n) o0).debug(o4);
                case 7:
                    o0 = ((api.N0.c) self).d;
                    i0 = ((api.N0.e) o0).c();
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.c) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.N0.c) self).e();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.N0.c.i;
                    o1 = "Pause auto-resume triggers are not armed anymore, skipping";
                    ((api.F2.n) o0).info(o1);
                    return;
                case 4:
                    o0 = ((api.N0.c) self).g;
                    ((api.B6.a) o0).invoke();
                    return;
                case 5:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** g(LY2/a$b;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.c) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.N0.c) self).e;
                        if (o1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = ((api.Y2.a$b) arg1).a();
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.N0.c) self).d;
                        ((api.N0.e) arg1).c();
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        ((api.N0.c) self).c();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    bridge.Runtime.unlock(o0);
                    return;
                case 8:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(JLB6/a;)V */
    public static void h(Object self, long arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int iA1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onExpired";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.N0.c) self).c;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.N0.c) self).e();
                        ((api.N0.c) self).f = arg1;
                        ((api.N0.c) self).g = arg2;
                        arg2 = ((api.N0.c) self).b;
                        arg2 = ((api.p2.M) arg2).getBackground();
                        l1 = api.android.os.SystemClock.elapsedRealtime();
                        arg1 = arg1 - l1;
                        o1 = api.N0.c$e.$allocate();
                        ((api.N0.c$e) o1).$init(self);
                        oA1 = ((api.p2.O) arg2).d(arg1, o1);
                        ((api.N0.c) self).e = oA1;
                        oA1 = ((api.N0.c) self).a;
                        iA1 = ((api.J2.a) oA1).b();
                        if (iA1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.N0.c) self).c();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        oA1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }
}
