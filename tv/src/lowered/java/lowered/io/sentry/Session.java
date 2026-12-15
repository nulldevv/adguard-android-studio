package lowered.io.sentry;

/** Session.java (io.sentry.F2) */
public final class Session {
    /** Ljava/util/Date; */
    public Object e;
    /** Ljava/util/Date; */
    public Object i;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object j;
    public String k;
    /** Ljava/util/UUID; */
    public Object l;
    /** Ljava/lang/Boolean; */
    public Object m;
    /** Lio/sentry/F2$b; */
    public Object n;
    /** Ljava/lang/Long; */
    public Object o;
    /** Ljava/lang/Double; */
    public Object p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    /** Ljava/lang/Object; */
    public Object v;
    /** Ljava/util/Map; */
    public Object w;

    /** <init>(Lio/sentry/F2$b;Ljava/util/Date;Ljava/util/Date;ILjava/lang/String;Ljava/util/UUID;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.io.sentry.Session) self).v = o0;
        ((api.io.sentry.Session) self).n = arg1;
        ((api.io.sentry.Session) self).e = arg2;
        ((api.io.sentry.Session) self).i = arg3;
        arg1 = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        ((api.java.util.concurrent.atomic.AtomicInteger) arg1).$init(arg4);
        ((api.io.sentry.Session) self).j = arg1;
        ((api.io.sentry.Session) self).k = arg5;
        ((api.io.sentry.Session) self).l = arg6;
        ((api.io.sentry.Session) self).m = arg7;
        ((api.io.sentry.Session) self).o = arg8;
        ((api.io.sentry.Session) self).p = arg9;
        ((api.io.sentry.Session) self).q = arg10;
        ((api.io.sentry.Session) self).r = arg11;
        ((api.io.sentry.Session) self).s = arg12;
        ((api.io.sentry.Session) self).t = arg13;
        ((api.io.sentry.Session) self).u = arg14;
        return;
    }

    /** <init>(Ljava/lang/String;Lio/sentry/protocol/B;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i4 = 0, i8 = 0, i9 = 0, i11 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = api.io.sentry.Session$b.Ok;
                    o2 = api.io.sentry.DateUtils.c();
                    o3 = api.io.sentry.DateUtils.c();
                    o6 = api.java.util.UUID.randomUUID();
                    o7 = api.java.lang.Boolean.TRUE;
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.io.sentry.protocol.User) arg2).l();
                case 2:
                    o10 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    i11 = 0;
                    o11 = null;
                    i14 = 0;
                    o14 = null;
                    i4 = 0;
                    o4 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = self;
                    o5 = arg1;
                    o12 = arg3;
                    o13 = arg4;
                    ((api.io.sentry.Session) o0).$init(o1, o2, o3, i4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14);
                    return;
            }
        }
    }

    /** a(Ljava/util/Date;)D */
    public static double a(Object self, Object arg1) throws Throwable {
        long l0 = 0L, l2 = 0L;
        l0 = ((api.java.util.Date) arg1).getTime();
        arg1 = ((api.io.sentry.Session) self).e;
        l2 = ((api.java.util.Date) arg1).getTime();
        l0 = l0 - l2;
        l0 = api.java.lang.Math.abs(l0);
        l0 = Double.doubleToRawLongBits((double) l0);
        l2 = 4652007308841189376L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** b()Lio/sentry/F2; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i5 = 0;
        o0 = self;
        o16 = api.io.sentry.Session.$allocate();
        o2 = ((api.io.sentry.Session) o0).n;
        o3 = ((api.io.sentry.Session) o0).e;
        o4 = ((api.io.sentry.Session) o0).i;
        o1 = ((api.io.sentry.Session) o0).j;
        i5 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).get();
        o6 = ((api.io.sentry.Session) o0).k;
        o7 = ((api.io.sentry.Session) o0).l;
        o8 = ((api.io.sentry.Session) o0).m;
        o9 = ((api.io.sentry.Session) o0).o;
        o10 = ((api.io.sentry.Session) o0).p;
        o11 = ((api.io.sentry.Session) o0).q;
        o12 = ((api.io.sentry.Session) o0).r;
        o13 = ((api.io.sentry.Session) o0).s;
        o14 = ((api.io.sentry.Session) o0).t;
        o15 = ((api.io.sentry.Session) o0).u;
        o1 = o16;
        ((api.io.sentry.Session) o1).$init(o2, o3, o4, i5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
        return o16;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.DateUtils.c();
        ((api.io.sentry.Session) self).d(o0);
        return;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Session) self).b();
        return o0;
    }

    /** d(Ljava/util/Date;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Session) self).v;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.io.sentry.Session) self).m = o1;
                        o1 = ((api.io.sentry.Session) self).n;
                        o2 = api.io.sentry.Session$b.Ok;
                        if (o1 != o2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.io.sentry.Session$b.Exited;
                        ((api.io.sentry.Session) self).n = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (arg1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        ((api.io.sentry.Session) self).i = arg1;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        arg1 = api.io.sentry.DateUtils.c();
                        ((api.io.sentry.Session) self).i = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.io.sentry.Session) self).i;
                        if (arg1 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        l1 = Double.doubleToRawLongBits(((api.io.sentry.Session) self).a(arg1));
                        arg1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l1));
                        ((api.io.sentry.Session) self).p = arg1;
                        arg1 = ((api.io.sentry.Session) self).i;
                        l1 = ((api.io.sentry.Session) self).i(arg1);
                        arg1 = api.java.lang.Long.valueOf(l1);
                        ((api.io.sentry.Session) self).o = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.Session) self).j;
        i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).get();
        return i0;
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Session) self).u;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Session) self).m;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Session) self).t;
        return o0;
    }

    /** i(Ljava/util/Date;)J */
    public static long i(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.java.util.Date) arg1).getTime();
                    l2 = 0L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    l0 = api.java.lang.Math.abs(l0);
                case 2:
                    return l0;
            }
        }
    }

    /** j()Ljava/util/UUID; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Session) self).l;
        return o0;
    }

    /** k()Ljava/util/Date; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Session) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.java.util.Date) o0).$clone();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Date.class);
                    return o0;
            }
        }
    }

    /** l()Lio/sentry/F2$b; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Session) self).n;
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Session) self).n;
                    o1 = api.io.sentry.Session$b.Ok;
                    if (o0 == o1) { block = 2; continue; }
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

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Boolean.TRUE;
        ((api.io.sentry.Session) self).m = o0;
        return;
    }

    /** o(Ljava/util/Map;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.Session) self).w = arg1;
        return;
    }

    /** p(Lio/sentry/F2$b;Ljava/lang/String;Z)Z */
    public static int p(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.io.sentry.Session) self).q(arg1, arg2, arg3, o0);
        return iA1;
    }

    /** q(Lio/sentry/F2$b;Ljava/lang/String;ZLjava/lang/String;)Z */
    public static int q(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        long lA1 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.Session) self).v;
                    bridge.Runtime.lock(o0);
                    i1 = 1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    try {
                        ((api.io.sentry.Session) self).n = arg1;
                        iA1 = i1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        iA1 = 0;
                        arg1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        if (arg2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        ((api.io.sentry.Session) self).r = arg2;
                        iA1 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        if (arg3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.io.sentry.Session) self).j;
                        ((api.java.util.concurrent.atomic.AtomicInteger) arg1).addAndGet(i1);
                        iA1 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        if (arg4 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        ((api.io.sentry.Session) self).u = arg4;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        i1 = iA1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        if (i1 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        iA1 = 0;
                        arg1 = null;
                        ((api.io.sentry.Session) self).m = arg1;
                        arg1 = api.io.sentry.DateUtils.c();
                        ((api.io.sentry.Session) self).i = arg1;
                        if (arg1 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        lA1 = ((api.io.sentry.Session) self).i(arg1);
                        arg1 = api.java.lang.Long.valueOf(lA1);
                        ((api.io.sentry.Session) self).o = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    try {
                        bridge.Runtime.unlock(o0);
                        return i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 15:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 16:
                    throw (Throwable) arg1;
            }
        }
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = ((api.io.sentry.Session) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "sid";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).l;
                    o1 = ((api.java.util.UUID) o1).$toString();
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.Session) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "did";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).k;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.Session) self).m;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "init";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).m;
                    ((api.io.sentry.ObjectWriter) o0).i(o1);
                case 6:
                    o0 = "started";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).e;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = "status";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).n;
                    o1 = ((api.java.lang.Enum) o1).name();
                    o2 = api.java.util.Locale.ROOT;
                    o1 = ((api.java.lang.String) o1).toLowerCase(o2);
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.Session) self).o;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "seq";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).o;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 8:
                    o0 = "errors";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).j;
                    i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).intValue();
                    l1 = (long) i1;
                    ((api.io.sentry.ObjectWriter) o0).a(l1);
                    o0 = ((api.io.sentry.Session) self).p;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "duration";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).p;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 10:
                    o0 = ((api.io.sentry.Session) self).i;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "timestamp";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).i;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 12:
                    o0 = ((api.io.sentry.Session) self).u;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "abnormal_mechanism";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).u;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 14:
                    o0 = "attrs";
                    ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    ((api.io.sentry.ObjectWriter) arg1).l();
                    o0 = "release";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).t;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                    o0 = ((api.io.sentry.Session) self).s;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "environment";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).s;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 16:
                    o0 = ((api.io.sentry.Session) self).q;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = "ip_address";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).q;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 18:
                    o0 = ((api.io.sentry.Session) self).r;
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    o0 = "user_agent";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.Session) self).r;
                    ((api.io.sentry.ObjectWriter) o0).g(arg2, o1);
                case 20:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    o0 = ((api.io.sentry.Session) self).w;
                    if (o0 == null) { block = 24; continue; }
                case 21:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 22:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.Session) self).w;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) arg1).g(arg2, o2);
                    block = 22; continue;
                case 24:
                    ((api.io.sentry.ObjectWriter) arg1).j();
                    return;
            }
        }
    }
}
