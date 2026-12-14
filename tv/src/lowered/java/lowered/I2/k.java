package lowered.I2;

/** I2.k */
public final class k {
    /** LI2/k$a; */
    public static Object n;
    /** Ljava/lang/Object; */
    public Object a;
    /** Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public Object b;
    public boolean c;
    /** LI2/i; */
    public Object d;
    /** Lp2/O; */
    public Object e;
    public int f;
    public long g;
    /** LB6/a; */
    public Object h;
    public int i;
    /** Ljava/lang/Object; */
    public Object j;
    /** Lp2/G; */
    public Object k;
    /** Ljava/lang/Object; */
    public Object l;
    /** LI2/j; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.k$a) o0).$init(o1);
        api.I2.k.n = o0;
        return;
    }

    /** <init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, int arg7, long arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "network";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "internetState";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "networkType";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "internetChecker";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "scheduler";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "onStateUpdated";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.k) self).a = arg1;
        ((api.I2.k) self).b = arg3;
        ((api.I2.k) self).c = arg4;
        ((api.I2.k) self).d = arg5;
        ((api.I2.k) self).e = arg6;
        ((api.I2.k) self).f = arg7;
        ((api.I2.k) self).g = arg8;
        ((api.I2.k) self).h = arg9;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.I2.k) self).j = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.I2.k) self).l = arg1;
        ((api.I2.k) self).m = arg2;
        return;
    }

    /** <init>(Ljava/lang/Object;LI2/j;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZLI2/i;Lp2/O;IJLB6/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, int arg7, long arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o12 = null;
        int i0 = 0, i1 = 0, i6 = 0, i9 = 0;
        long l0 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    i9 = i1;
                    block = 3; continue;
                case 2:
                    i9 = arg7;
                case 3:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    l0 = 1000L;
                    l10 = l0;
                    block = 6; continue;
                case 5:
                    l10 = arg8;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    i6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    o12 = arg9;
                    ((api.I2.k) o2).$init(o3, o4, o5, i6, o7, o8, i9, l10, o12);
                    return;
            }
        }
    }

    /** a(LI2/k;)I */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.k) arg1).i;
        return iA0;
    }

    /** b(LI2/k;)LI2/i; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).d;
        return arg1;
    }

    /** c(LI2/k;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.k) arg1).f;
        return iA0;
    }

    /** d(LI2/k;)LB6/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).h;
        return arg1;
    }

    /** e(LI2/k;)J */
    public static long e(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.I2.k) arg1).g;
        return l0;
    }

    /** f(LI2/k;)Ljava/lang/Object; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).j;
        return arg1;
    }

    /** g(LI2/k;)Lp2/G; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.k) arg1).k;
        return arg1;
    }

    /** h(LI2/k;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.I2.k) arg1).i = arg2;
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.k) self).k;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.G) o1).cancel();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.I2.k) self).k = o1;
                        o1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** j()LI2/j; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).l;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.k) self).m;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** k()Ljava/lang/Object; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.k) self).a;
        return o0;
    }

    /** l()Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.k) self).b;
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.k) self).c;
        return i0;
    }

    /** n(LI2/j;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.I2.k) self).l;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.I2.k) self).m = arg1;
                        arg1 = api.m6.E.a;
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

    /** o(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.I2.k) self).b = arg1;
        return;
    }

    /** p(Z)V */
    public static void p(Object self, int arg1) throws Throwable {
        ((api.I2.k) self).c = arg1;
        return;
    }

    /** q(J)V */
    public static void q(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.k) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.I2.k) self).k;
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.p2.G) o1).cancel();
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
                        o1 = ((api.I2.k) self).e;
                        o2 = api.I2.k$b.$allocate();
                        ((api.I2.k$b) o2).$init(self);
                        oA1 = ((api.p2.O) o1).d(arg1, o2);
                        ((api.I2.k) self).k = oA1;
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
