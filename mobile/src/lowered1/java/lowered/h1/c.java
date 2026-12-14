package lowered.h1;

/** h1.c */
public final class c {
    /** Lh1/c$b; */
    public static Object f;
    /** LC3/n; */
    public static Object g;
    /** Lh1/b; */
    public Object a;
    /** Lt7/a; */
    public Object b;
    public volatile boolean c;
    public long d;
    public long e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h1.c$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h1.c$b) o0).$init(o1);
        api.h1.c.f = o0;
        o0 = api.C3.q.a;
        o1 = api.h1.c.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.h1.c.g = o0;
        return;
    }

    /** <init>(Lh1/b;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, lA1 = 0L;
        o0 = "statisticsBundle";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "clock";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.g1.b) self).$init();
        ((api.h1.c) self).a = arg1;
        ((api.h1.c) self).b = arg2;
        lA1 = 3600000L;
        ((api.h1.c) self).d = lA1;
        i0 = 24;
        l0 = (long) i0;
        l0 = l0 * lA1;
        ((api.h1.c) self).e = l0;
        return;
    }

    /** <init>(Lh1/b;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.h1.c$a.e;
                case 2:
                    ((api.h1.c) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.h1.c.g;
                        o1 = "Request \'process data clear\' received";
                        ((api.C3.n) o0).info(o1);
                        o1 = ((api.h1.c) self).a;
                        ((api.h1.b) o1).c();
                        o1 = "Request \'process data clear\' processed";
                        ((api.C3.n) o0).info(o1);
                        o0 = api.e7.E.a;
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

    /** b(Lc1/k;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0;
        long l2 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = "data";
                    o2 = arg1;
                    api.kotlin.jvm.internal.p.g(o2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.c1.k) arg1).i();
                        o3 = "com.adguard.dns";
                        i0 = api.kotlin.jvm.internal.p.b(o0, o3);
                        o3 = ((api.c1.k) arg1).h();
                        o4 = ((api.h1.c) o1).k(o3);
                        if (o4 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        l5 = ((api.c1.k) arg1).b();
                        l7 = ((api.c1.k) arg1).d();
                        l9 = ((api.c1.k) arg1).c();
                        l11 = ((api.c1.k) arg1).f();
                        l13 = ((api.c1.k) arg1).g();
                        l15 = ((api.c1.k) arg1).e();
                        l17 = 0L;
                        if (i0 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        l19 = ((api.c1.k) arg1).g();
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        l19 = l17;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (i0 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        l21 = ((api.c1.k) arg1).e();
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        l21 = l17;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        if (i0 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        l23 = ((api.c1.k) arg1).f();
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        l23 = l17;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        if (i0 == 0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        l25 = ((api.c1.k) arg1).l();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        l25 = l17;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        if (i0 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        l27 = ((api.c1.k) arg1).b();
                        block = 19; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        l27 = l17;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        if (i0 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        l17 = ((api.c1.k) arg1).d();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        l29 = l17;
                        l2 = ((api.c1.k) arg1).l();
                        l17 = l19;
                        l19 = l21;
                        l21 = l23;
                        l23 = l25;
                        l25 = l27;
                        l27 = l29;
                        l29 = l2;
                        ((api.h1.a) o4).q(l5, l7, l9, l11, l13, l15, l17, l19, l21, l23, l25, l27, l29);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    bridge.Runtime.unlock(self);
                    return;
                case 24:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o11 = null;
        long l6 = 0L, l9 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = api.h1.c.g;
                        o1 = "Request \'process data flush\' received";
                        ((api.C3.n) o0).info(o1);
                        o1 = ((api.h1.c) self).b;
                        o1 = ((api.t7.a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                        l9 = ((api.java.lang.Number) o1).longValue();
                        o1 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o1).$init();
                        o2 = ((api.h1.c) self).a;
                        o3 = ((api.h1.b) o2).g();
                        o5 = api.L5.h.a;
                        o8 = api.h1.c$k.$allocate();
                        ((api.h1.c$k) o8).$init(self);
                        o2 = self;
                        o4 = o1;
                        l6 = l9;
                        ((api.h1.c) o2).f(o3, o4, o5, l6, o8);
                        o2 = ((api.h1.c) self).a;
                        o3 = ((api.h1.b) o2).e();
                        o11 = api.L5.g.a;
                        o8 = api.h1.c$l.$allocate();
                        ((api.h1.c$l) o8).$init(self);
                        o2 = self;
                        o4 = o1;
                        o5 = o11;
                        l6 = l9;
                        ((api.h1.c) o2).f(o3, o4, o5, l6, o8);
                        o2 = ((api.h1.c) self).a;
                        o3 = ((api.h1.b) o2).f();
                        o8 = api.h1.c$m.$allocate();
                        ((api.h1.c$m) o8).$init(self);
                        o2 = self;
                        o4 = o1;
                        o5 = o11;
                        l6 = l9;
                        ((api.h1.c) o2).f(o3, o4, o5, l6, o8);
                        ((api.h1.c) self).m(o1, l9);
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).j();
                        o2 = ((api.h1.c) self).a;
                        o2 = ((api.h1.b) o2).k();
                        o3 = ((api.h1.c) self).a;
                        o3 = ((api.h1.b) o3).i();
                        o1 = new api.h1.a[] {(api.h1.a) o1, (api.h1.a) o2, (api.h1.a) o3};
                        o1 = api.f7.q.p(o1);
                        ((api.h1.c) self).g(o1, l9);
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).k();
                        ((api.h1.a) o1).a();
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).j();
                        ((api.h1.a) o1).a();
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).i();
                        ((api.h1.a) o1).a();
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).j();
                        ((api.h1.a) o1).s(l9);
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).k();
                        ((api.h1.a) o1).s(l9);
                        o1 = ((api.h1.c) self).a;
                        o1 = ((api.h1.b) o1).i();
                        ((api.h1.a) o1).s(l9);
                        o1 = "Request \'process data flush\' processed";
                        ((api.C3.n) o0).info(o1);
                        o0 = api.e7.E.a;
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

    /** d(Lc1/k;JJJJJJJ)V */
    public static void d(Object self, Object arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = "data";
                    o2 = arg1;
                    api.kotlin.jvm.internal.p.g(o2, o0);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.c1.k) arg1).i();
                        o3 = "com.adguard.dns";
                        i0 = api.kotlin.jvm.internal.p.b(o0, o3);
                        o2 = ((api.c1.k) arg1).h();
                        o3 = ((api.h1.c) o1).k(o2);
                        if (o3 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 2:
                    try {
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 3:
                    try {
                        l4 = 0L;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 4:
                    try {
                        l16 = arg6;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 5:
                    try {
                        l16 = l4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 6:
                    try {
                        if (i0 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 7:
                    try {
                        l18 = arg7;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 8:
                    try {
                        l18 = l4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 9:
                    try {
                        if (i0 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 10:
                    try {
                        l20 = arg8;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 11:
                    try {
                        l20 = l4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 12:
                    try {
                        if (i0 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 13:
                    try {
                        l22 = arg5;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 14:
                    try {
                        l22 = l4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 15:
                    try {
                        if (i0 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 16:
                    try {
                        l24 = arg2;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 17:
                    try {
                        l24 = l4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 18:
                    try {
                        if (i0 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 19:
                    try {
                        l26 = arg3;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 20:
                    try {
                        l26 = l4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 21:
                    try {
                        l4 = arg2;
                        l6 = arg3;
                        l8 = arg4;
                        l10 = arg8;
                        l12 = arg6;
                        l14 = arg7;
                        l28 = arg5;
                        ((api.h1.a) o3).q(l4, l6, l8, l10, l12, l14, l16, l18, l20, l22, l24, l26, l28);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 22:
                    try {
                        o0 = api.e7.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 23:
                    bridge.Runtime.unlock(self);
                    return;
                case 24:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(JJLh1/b;)Lh1/c$c; */
    public static Object e(Object self, long arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L, l5 = 0L, l9 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    l0 = arg1;
                    l2 = arg2;
                    o8 = arg3;
                    o4 = api.z7.k.$allocate();
                    l5 = ((api.h1.c) o7).e;
                    l5 = l2 - l5;
                    ((api.z7.k) o4).$init(l5, l2);
                    l5 = ((api.z7.i) o4).b();
                    l9 = ((api.z7.i) o4).c();
                    i4 = Long.compare(l0, l9);
                    if (i4 > 0) { block = 3; continue; }
                case 1:
                    i4 = Long.compare(l5, l0);
                    if (i4 > 0) { block = 3; continue; }
                case 2:
                    o12 = api.L5.h.a;
                    l9 = ((api.L5.h) o12).a(l0);
                    o14 = api.h1.c$c.$allocate();
                    o11 = api.z7.k.$allocate();
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    l1 = l9;
                    l0 = api.g1.c.d(o0, l1, i3, i4, i5, o6);
                    ((api.z7.k) o11).$init(l9, l0);
                    o13 = api.h1.c$e.$allocate();
                    ((api.h1.c$e) o13).$init(o8);
                    o8 = o14;
                    ((api.h1.c$c) o8).$init(l9, o11, o12, o13);
                    block = 10; continue;
                case 3:
                    o4 = api.z7.k.$allocate();
                    i5 = 7;
                    l5 = (long) i5;
                    l9 = ((api.h1.c) o7).e;
                    l5 = l5 * l9;
                    l5 = l2 - l5;
                    ((api.z7.k) o4).$init(l5, l2);
                    l5 = ((api.z7.i) o4).b();
                    l9 = ((api.z7.i) o4).c();
                    i4 = Long.compare(l0, l9);
                    if (i4 > 0) { block = 6; continue; }
                case 4:
                    i4 = Long.compare(l5, l0);
                    if (i4 > 0) { block = 6; continue; }
                case 5:
                    o12 = api.L5.j.a;
                    l9 = ((api.L5.j) o12).a(l0);
                    o14 = api.h1.c$c.$allocate();
                    o11 = api.z7.k.$allocate();
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    l1 = l9;
                    l0 = api.g1.c.h(o0, l1, i3, i4, i5, o6);
                    ((api.z7.k) o11).$init(l9, l0);
                    o13 = api.h1.c$f.$allocate();
                    ((api.h1.c$f) o13).$init(o8);
                    o8 = o14;
                    ((api.h1.c$c) o8).$init(l9, o11, o12, o13);
                    block = 10; continue;
                case 6:
                    o4 = api.z7.k.$allocate();
                    i5 = 30;
                    l5 = (long) i5;
                    l9 = ((api.h1.c) o7).e;
                    l5 = l5 * l9;
                    l5 = l2 - l5;
                    ((api.z7.k) o4).$init(l5, l2);
                    l2 = ((api.z7.i) o4).b();
                    l4 = ((api.z7.i) o4).c();
                    i4 = Long.compare(l0, l4);
                    if (i4 > 0) { block = 9; continue; }
                case 7:
                    i2 = Long.compare(l2, l0);
                    if (i2 > 0) { block = 9; continue; }
                case 8:
                    o12 = api.L5.g.a;
                    l9 = ((api.L5.g) o12).a(l0);
                    o14 = api.h1.c$c.$allocate();
                    o11 = api.z7.k.$allocate();
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    l1 = l9;
                    l0 = api.g1.c.b(o0, l1, i3, i4, i5, o6);
                    ((api.z7.k) o11).$init(l9, l0);
                    o13 = api.h1.c$g.$allocate();
                    ((api.h1.c$g) o13).$init(o8);
                    o8 = o14;
                    ((api.h1.c$c) o8).$init(l9, o11, o12, o13);
                    block = 10; continue;
                case 9:
                    o9 = api.L5.i.a;
                    l10 = ((api.L5.i) o9).a(l0);
                    o14 = api.h1.c$c.$allocate();
                    o12 = api.z7.k.$allocate();
                    i5 = 6;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = self;
                    l1 = l10;
                    l0 = api.g1.c.f(o0, l1, i3, i4, i5, o6);
                    ((api.z7.k) o12).$init(l10, l0);
                    o5 = api.h1.c$h.$allocate();
                    ((api.h1.c$h) o5).$init(o8);
                    o0 = o14;
                    l1 = l10;
                    o3 = o12;
                    o4 = o9;
                    ((api.h1.c$c) o0).$init(l1, o3, o4, o5);
                case 10:
                    return o14;
            }
        }
    }

    /** f(Ljava/util/Map;Ljava/util/Map;LL5/n;JLkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, long arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA4 = null;
        int i2 = 0, i3 = 0, iA4 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.java.util.Map) arg1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o3 = bridge.Runtime.cast(o3, api.e7.n.class);
                    o3 = ((api.e7.n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l3 = ((api.java.lang.Number) o3).longValue();
                    o5 = api.java.lang.Long.valueOf(arg4);
                    o5 = ((api.kotlin.jvm.functions.Function1) arg5).invoke(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    l5 = ((api.java.lang.Number) o5).longValue();
                    l5 = ((api.L5.n) arg3).a(l5);
                    i3 = Long.compare(l3, l5);
                    if (i3 >= 0) { block = 1; continue; }
                case 3:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 1; continue;
                case 4:
                    arg3 = ((api.java.util.Map) o0).entrySet();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 5:
                    iA4 = ((api.java.util.Iterator) arg3).hasNext();
                    if (iA4 == 0) { block = 7; continue; }
                case 6:
                    oA4 = ((api.java.util.Iterator) arg3).next();
                    oA4 = bridge.Runtime.cast(oA4, api.java.util.Map$Entry.class);
                    oA4 = ((api.java.util.Map$Entry) oA4).getKey();
                    oA4 = bridge.Runtime.cast(oA4, api.e7.n.class);
                    ((api.java.util.Map) arg1).remove(oA4);
                    block = 5; continue;
                case 7:
                    ((api.java.util.Map) arg2).putAll(o0);
                    return;
            }
        }
    }

    /** g(Ljava/util/List;J)V */
    public static void g(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o12 = null, o40 = null;
        int i1 = 0, i39 = 0, i40 = 0;
        long l3 = 0L, l5 = 0L, l10 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l35 = 0L, l37 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h1.a.class);
                    l3 = ((api.h1.a) o1).o();
                    o8 = self;
                    o7 = ((api.h1.c) o8).a;
                    o2 = self;
                    l5 = arg2;
                    o2 = ((api.h1.c) o2).e(l3, l5, o7);
                    l10 = ((api.h1.c$c) o2).a();
                    o3 = ((api.h1.c$c) o2).b();
                    o2 = ((api.h1.c$c) o2).d();
                    o4 = ((api.t7.a) o2).invoke();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    o5 = api.h1.c$i.$allocate();
                    ((api.h1.c$i) o5).$init(o3, o1);
                    o3 = api.x3.o.a(o4, o5);
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.h1.a.class);
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.h1.a) o3).r(o1);
                    block = 1; continue;
                case 5:
                    o2 = ((api.t7.a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    o3 = api.java.lang.Long.valueOf(l10);
                    o4 = ((api.h1.a) o1).n();
                    o3 = api.e7.t.a(o3, o4);
                    o4 = api.h1.a.$allocate();
                    o9 = o4;
                    o12 = ((api.h1.a) o1).n();
                    i39 = 32764;
                    i40 = 0;
                    o40 = null;
                    l13 = 0L;
                    l15 = 0L;
                    l17 = 0L;
                    l19 = 0L;
                    l21 = 0L;
                    l23 = 0L;
                    l25 = 0L;
                    l27 = 0L;
                    l29 = 0L;
                    l31 = 0L;
                    l33 = 0L;
                    l35 = 0L;
                    l37 = 0L;
                    ((api.h1.a) o9).$init(l10, o12, l13, l15, l17, l19, l21, l23, l25, l27, l29, l31, l33, l35, l37, i39, o40);
                    ((api.h1.a) o4).r(o1);
                    o1 = api.e7.E.a;
                    ((api.java.util.HashMap) o2).put(o3, o4);
                    block = 1; continue;
                case 6:
                    o8 = self;
                    return;
            }
        }
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.h1.c) self).c;
        return i0;
    }

    /** i()Lh1/b; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o0 = ((api.h1.c) self).a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return o0;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** j(ZLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJ)Lh1/a; */
    public static Object j(Object self, int arg1, Object arg2, long arg3, long arg4, long arg5, long arg6, long arg7, long arg8, long arg9, long arg10, long arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o39 = null;
        int i38 = 0, i39 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l9 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l28 = 0L, l30 = 0L, l32 = 0L, l34 = 0L, l36 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o0 = arg2;
                    o1 = "networkType";
                    api.kotlin.jvm.internal.p.g(o0, o1);
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        o6 = ((api.h1.c) o7).a;
                        o1 = self;
                        l2 = arg10;
                        l4 = arg11;
                        o1 = ((api.h1.c) o1).e(l2, l4, o6);
                        l9 = ((api.h1.c$c) o1).a();
                        o2 = ((api.h1.c$c) o1).b();
                        ((api.h1.c$c) o1).c();
                        o1 = ((api.h1.c$c) o1).d();
                        o3 = ((api.t7.a) o1).invoke();
                        o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                        o4 = api.h1.c$j.$allocate();
                        ((api.h1.c$j) o4).$init(o2, o0);
                        o2 = api.x3.o.a(o3, o4);
                        l3 = 0L;
                        if (o2 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 2:
                    try {
                        o2 = ((api.java.util.Map$Entry) o2).getValue();
                        o2 = bridge.Runtime.cast(o2, api.h1.a.class);
                        if (o2 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 3:
                    try {
                        if (arg1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 4:
                    try {
                        l24 = arg3;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 5:
                    try {
                        l24 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 6:
                    try {
                        if (arg1 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 7:
                    try {
                        l26 = arg4;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 8:
                    try {
                        l26 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 9:
                    try {
                        if (arg1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 10:
                    try {
                        l28 = arg5;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 11:
                    try {
                        l28 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 12:
                    try {
                        if (arg1 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 13:
                    try {
                        l30 = arg9;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 14:
                    try {
                        l30 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 15:
                    try {
                        if (arg1 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 16:
                    try {
                        l32 = arg6;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 17:
                    try {
                        l32 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 18:
                    try {
                        if (arg1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 19:
                    try {
                        l34 = arg8;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 20:
                    try {
                        l34 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    try {
                        o11 = o2;
                        l12 = arg6;
                        l14 = arg8;
                        l16 = arg7;
                        l18 = arg5;
                        l20 = arg3;
                        l22 = arg4;
                        l36 = arg9;
                        ((api.h1.a) o11).q(l12, l14, l16, l18, l20, l22, l24, l26, l28, l30, l32, l34, l36);
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o0 = caughtError;
                        block = 43; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 23:
                    try {
                        o1 = ((api.t7.a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.java.util.HashMap.class);
                        o2 = api.java.lang.Long.valueOf(l9);
                        o2 = api.e7.t.a(o2, o0);
                        o5 = api.h1.a.$allocate();
                        i38 = 32764;
                        i39 = 0;
                        o39 = null;
                        l12 = 0L;
                        l14 = 0L;
                        l16 = 0L;
                        l18 = 0L;
                        l20 = 0L;
                        l22 = 0L;
                        l24 = 0L;
                        l26 = 0L;
                        l28 = 0L;
                        l30 = 0L;
                        l32 = 0L;
                        l34 = 0L;
                        l36 = 0L;
                        o8 = o5;
                        o11 = arg2;
                        ((api.h1.a) o8).$init(l9, o11, l12, l14, l16, l18, l20, l22, l24, l26, l28, l30, l32, l34, l36, i38, o39);
                        if (arg1 == 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 24:
                    try {
                        l24 = arg3;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 25:
                    try {
                        l24 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 26:
                    try {
                        if (arg1 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 27:
                    try {
                        l26 = arg4;
                        block = 29; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 28:
                    try {
                        l26 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 29:
                    try {
                        if (arg1 == 0) { block = 31; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 30:
                    try {
                        l28 = arg5;
                        block = 32; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 31:
                    try {
                        l28 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 32:
                    try {
                        if (arg1 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 33:
                    try {
                        l30 = arg9;
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 34:
                    try {
                        l30 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 35:
                    try {
                        if (arg1 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 36:
                    try {
                        l32 = arg6;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 37:
                    try {
                        l32 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 38:
                    try {
                        if (arg1 == 0) { block = 40; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 39:
                    try {
                        l34 = arg8;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 40:
                    try {
                        l34 = l3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 41:
                    try {
                        o11 = o5;
                        l12 = arg6;
                        l14 = arg8;
                        l16 = arg7;
                        l18 = arg5;
                        l20 = arg3;
                        l22 = arg4;
                        l36 = arg9;
                        ((api.h1.a) o11).q(l12, l14, l16, l18, l20, l22, l24, l26, l28, l30, l32, l34, l36);
                        o0 = api.e7.E.a;
                        o0 = ((api.java.util.HashMap) o1).put(o2, o5);
                        o2 = o0;
                        o2 = bridge.Runtime.cast(o2, api.h1.a.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 42:
                    bridge.Runtime.unlock(self);
                    return o2;
                case 43:
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lh1/a; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.h1.c$d.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 5:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 6:
                    arg1 = ((api.h1.c) self).a;
                    arg1 = ((api.h1.b) arg1).i();
                    block = 9; continue;
                case 7:
                    arg1 = ((api.h1.c) self).a;
                    arg1 = ((api.h1.b) arg1).k();
                    block = 9; continue;
                case 8:
                    arg1 = ((api.h1.c) self).a;
                    arg1 = ((api.h1.b) arg1).j();
                case 9:
                    return arg1;
            }
        }
    }

    /** l(Z)V */
    public static void l(Object self, int arg1) throws Throwable {
        ((api.h1.c) self).c = arg1;
        return;
    }

    /** m(Ljava/util/Map;J)V */
    public static void m(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o15 = null, o36 = null, o37 = null;
        int i1 = 0, i35 = 0, i36 = 0;
        long l5 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l16 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.h1.a.class);
                    o3 = ((api.e7.n) o2).c();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    l5 = ((api.java.lang.Number) o3).longValue();
                    o3 = self;
                    o9 = ((api.h1.c) o3).a;
                    o4 = self;
                    l7 = arg2;
                    o4 = ((api.h1.c) o4).e(l5, l7, o9);
                    l6 = ((api.h1.c$c) o4).a();
                    o5 = ((api.h1.c$c) o4).b();
                    o4 = ((api.h1.c$c) o4).d();
                    o8 = ((api.t7.a) o4).invoke();
                    o8 = bridge.Runtime.cast(o8, api.java.util.Map.class);
                    o9 = api.h1.c$n.$allocate();
                    ((api.h1.c$n) o9).$init(o5, o2);
                    o2 = api.x3.o.a(o8, o9);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.h1.a.class);
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    ((api.h1.a) o2).r(o1);
                    block = 1; continue;
                case 5:
                    o2 = ((api.t7.a) o4).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.util.HashMap.class);
                    o4 = api.java.lang.Long.valueOf(l6);
                    o5 = ((api.h1.a) o1).n();
                    o4 = api.e7.t.a(o4, o5);
                    o15 = api.h1.a.$allocate();
                    o5 = o15;
                    o8 = ((api.h1.a) o1).n();
                    i35 = 32764;
                    i36 = 0;
                    o36 = null;
                    l9 = 0L;
                    l11 = 0L;
                    l13 = 0L;
                    l16 = 0L;
                    o37 = o15;
                    l15 = l16;
                    l17 = 0L;
                    l19 = 0L;
                    l21 = 0L;
                    l23 = 0L;
                    l25 = 0L;
                    l27 = 0L;
                    l29 = 0L;
                    l31 = 0L;
                    l33 = 0L;
                    ((api.h1.a) o5).$init(l6, o8, l9, l11, l13, l15, l17, l19, l21, l23, l25, l27, l29, l31, l33, i35, o36);
                    o5 = o37;
                    ((api.h1.a) o5).r(o1);
                    o1 = api.e7.E.a;
                    ((api.java.util.HashMap) o2).put(o4, o5);
                    block = 1; continue;
                case 6:
                    o3 = self;
                    return;
            }
        }
    }
}
