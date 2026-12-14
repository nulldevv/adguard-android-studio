package lowered.E0;

/** E0.b */
public final class b {
    /** LE0/b$b; */
    public static Object n;
    /** LF2/n; */
    public static Object o;
    /** Lt1/L; */
    public Object c;
    /** LH0/e; */
    public Object d;
    /** LH0/g; */
    public Object e;
    /** LM2/s; */
    public Object f;
    /** Lp2/e; */
    public Object g;
    /** Lp2/K; */
    public Object h;
    /** LE0/b$a; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** Lm2/a; */
    public Object l;
    /** LH0/i; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E0.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E0.b$b) o0).$init(o1);
        api.E0.b.n = o0;
        o0 = api.F2.q.a;
        o1 = api.E0.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.E0.b.o = o0;
        return;
    }

    /** <init>(Lt1/L;LH0/e;LH0/g;LM2/s;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0, iA3 = 0;
        long lA2 = 0L;
        o0 = "storage";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "backendSupporter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "notificationAssistant";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E0.b) self).c = arg1;
        ((api.E0.b) self).d = arg2;
        ((api.E0.b) self).e = arg3;
        ((api.E0.b) self).f = arg4;
        ((api.E0.b) self).g = arg5;
        arg1 = "plus-manager";
        arg1 = ((api.p2.M) arg6).b(arg1);
        ((api.E0.b) self).h = arg1;
        arg1 = api.E0.b$a.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.E0.b$a) arg1).$init(arg2, iA3, arg2);
        ((api.E0.b) self).i = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.E0.b) self).j = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.E0.b) self).k = arg1;
        arg1 = api.m2.a.$allocate();
        o1 = api.m2.b$a.$allocate();
        lA2 = 1800000L;
        ((api.m2.b$a) o1).$init(lA2);
        o4 = api.E0.b$f.$allocate();
        ((api.E0.b$f) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg1;
        ((api.m2.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.E0.b) self).l = arg1;
        return;
    }

    /** O0(LE0/b;)Lp2/e; */
    public static Object O0(Object arg1) throws Throwable {
        arg1 = ((api.E0.b) arg1).g;
        return arg1;
    }

    /** R1(LE0/b;)Ljava/util/List; */
    public static Object R1(Object arg1) throws Throwable {
        arg1 = ((api.E0.b) arg1).k;
        return arg1;
    }

    /** S1(LE0/b;)Ljava/lang/Object; */
    public static Object S1(Object arg1) throws Throwable {
        arg1 = ((api.E0.b) arg1).j;
        return arg1;
    }

    /** T1(LE0/b;LE0/a$a;LE0/a$e;)LH0/i; */
    public static Object T1(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.E0.b) arg1).Y1(arg2, arg3);
        return arg1;
    }

    /** Z1(LE0/b;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i; */
    public static Object Z1(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.E0.a$a$a.a;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.E0.a$e$b.b;
                case 4:
                    arg1 = ((api.E0.b) arg1).Y1(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** z0(LE0/b;)LH0/e; */
    public static Object z0(Object arg1) throws Throwable {
        arg1 = ((api.E0.b) arg1).d;
        return arg1;
    }

    /** B0()LH0/i; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.E0.b) self).h;
        o1 = api.E0.b$e.$allocate();
        ((api.E0.b$e) o1).$init(self);
        o0 = ((api.p2.K) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.H0.i.class);
        return o0;
    }

    /** H1(I)V */
    public static void H1(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.b) self).e;
        ((api.H0.g) o0).a(arg1);
        return;
    }

    /** L1()LH0/i; */
    public static Object L1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.b) self).X1();
        return o0;
    }

    /** O(Ljava/lang/String;)LH0/d; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.E0.b) self).h;
        o1 = api.E0.b$c.$allocate();
        ((api.E0.b$c) o1).$init(self, arg1);
        arg1 = ((api.p2.K) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.H0.d.class);
        return arg1;
    }

    /** P1()Ljava/lang/Object; */
    public static Object P1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.b) self).U1();
        return o0;
    }

    /** U1()LY/a; */
    public static Object U1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Y.a.$allocate();
        o1 = ((api.E0.b) self).W1();
        ((api.Y.a) o0).$init(o1);
        return o0;
    }

    /** V1()LH0/i; */
    public static Object V1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.b) self).i;
                    o0 = ((api.E0.b$a) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** W1()Ljava/lang/String; */
    public static Object W1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.b) self).V1();
                    i1 = (o0 instanceof api.H0.i$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.BlockedLicense";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.i$b.class);
                    o0 = ((api.H0.i$b) o0).a();
                    block = 28; continue;
                case 2:
                    i1 = (o0 instanceof api.H0.i$o ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidSubscription";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.i$o.class);
                    o0 = ((api.H0.i$o) o0).c();
                    block = 28; continue;
                case 4:
                    i1 = (o0 instanceof api.H0.i$n ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidLicense";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.i$n.class);
                    o0 = ((api.H0.i$n) o0).c();
                    block = 28; continue;
                case 6:
                    i1 = (o0 instanceof api.H0.i$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.CachedPaid";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.i$e.class);
                    o0 = ((api.H0.i$e) o0).a();
                    block = 28; continue;
                case 8:
                    i1 = (o0 instanceof api.H0.i$p ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PastDueSubscription";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.i$p.class);
                    o0 = ((api.H0.i$p) o0).b();
                    block = 28; continue;
                case 10:
                    i1 = (o0 instanceof api.H0.i$i ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.E0.b) self).c;
                    o0 = ((api.t1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.ExpiredLicense";
                    api.kotlin.jvm.internal.p.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.H0.i$i.class);
                    o0 = ((api.H0.i$i) o0).a();
                    block = 28; continue;
                case 12:
                    i1 = (o0 instanceof api.H0.i$t ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 27; continue;
                case 14:
                    i1 = (o0 instanceof api.H0.i$k ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    i1 = (o0 instanceof api.H0.i$a ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i1 = (o0 instanceof api.H0.i$s ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i1 = (o0 instanceof api.H0.i$j ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i1 = (o0 instanceof api.H0.i$c ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i1 = (o0 instanceof api.H0.i$d ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = (o0 instanceof api.H0.i$f ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    i0 = 0;
                    o0 = null;
                case 28:
                    return o0;
                case 29:
                    o0 = api.m6.l.$allocate();
                    ((api.m6.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** X1()LH0/i; */
    public static Object X1(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.b) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.b) self).V1();
                    ((api.E0.b) self).m = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** Y0(LE0/a$a;LE0/a$e;)LH0/i; */
    public static Object Y0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "cacheStrategy";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "retryStrategy";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = ((api.E0.b) self).h;
        o1 = api.E0.b$d.$allocate();
        ((api.E0.b$d) o1).$init(self, arg1, arg2);
        arg1 = api.p2.P.a(o0, o1);
        arg1 = ((api.p2.r) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.H0.i.class);
        return arg1;
    }

    /** Y1(LE0/a$a;LE0/a$e;)LH0/i; */
    public static Object Y1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.E0.a$a$b ? 1 : 0);
                    arg2 = ((api.E0.b) self).a2(i0, arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.E0.b) self).d2(arg2);
                case 2:
                    o0 = api.E0.a$a$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.E0.a$a$b$a.a;
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.E0.b) self).X1();
                    block = 9; continue;
                case 6:
                    o0 = api.E0.a$a$b$b.a;
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    arg2 = api.H0.i$t.e;
                case 9:
                    return arg2;
                case 10:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** Z0(LE0/a$d;)V */
    public static void Z0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.E0.b) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E0.b) self).k;
                        ((api.java.util.List) o1).add(arg1);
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

    /** a2(ZLE0/a$e;)LH0/i; */
    public static Object a2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.E0.b) self).l;
                    ((api.m2.a) oA1).g();
                case 2:
                    oA1 = ((api.E0.b) self).l;
                    arg1 = ((api.m2.a) oA1).d();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    oA1 = ((api.E0.b) self).l;
                    oA1 = ((api.m2.a) oA1).b();
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.H0.i.class);
                    o2 = api.H0.i$t.e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = o0;
                case 7:
                    oA1 = bridge.Runtime.cast(oA1, api.H0.i.class);
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    return oA1;
                case 9:
                    arg1 = (arg2 instanceof api.E0.a$e$b ? 1 : 0);
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    arg1 = (arg2 instanceof api.E0.a$e$c ? 1 : 0);
                    if (arg1 == 0) { block = 21; continue; }
                case 12:
                    arg2 = bridge.Runtime.cast(arg2, api.E0.a$e$c.class);
                    arg1 = ((api.E0.a$e$c) arg2).a();
                case 13:
                    if (arg1 <= 0) { block = 20; continue; }
                case 14:
                    arg2 = api.E0.b.o;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to get state from backend. Remaining retry count: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) arg2).debug(o1);
                    arg2 = ((api.E0.b) self).l;
                    ((api.m2.a) arg2).g();
                    arg2 = ((api.E0.b) self).l;
                    arg2 = ((api.m2.a) arg2).b();
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.H0.i.class);
                    o2 = api.H0.i$t.e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg2 = o0;
                case 17:
                    arg2 = bridge.Runtime.cast(arg2, api.H0.i.class);
                    if (arg2 == null) { block = 19; continue; }
                case 18:
                    return arg2;
                case 19:
                    arg1 = arg1 + -1;
                    block = 13; continue;
                case 20:
                    return o0;
                case 21:
                    oA1 = api.m6.l.$allocate();
                    ((api.m6.l) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** b2(LH0/i;)V */
    public static void b2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.E0.b) self).c;
        ((api.t1.L) o0).a(arg1);
        return;
    }

    /** c2(LH0/i;LH0/i;)V */
    public static void c2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.p.a(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.E0.b) self).g;
                    o1 = api.H0.j.$allocate();
                    ((api.H0.j) o1).$init(arg1, arg2);
                    o2 = api.H0.j.class;
                    o2 = api.kotlin.jvm.internal.G.b(o2);
                    ((api.p2.e) o0).b(o2, o1);
                    i0 = api.G0.a.c(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = api.G0.a.d(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i3 = api.G0.a.c(arg2);
                    i4 = api.G0.a.d(arg2);
                    i5 = api.G0.a.d(arg1);
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i5 = i2;
                    block = 10; continue;
                case 9:
                    i5 = i1;
                case 10:
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i3 = i2;
                    block = 14; continue;
                case 13:
                    i3 = i1;
                case 14:
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    i0 = i2;
                    block = 18; continue;
                case 17:
                    i0 = i1;
                case 18:
                    i4 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    i6 = (arg2 instanceof api.H0.i$j ? 1 : 0);
                    if (i4 == 0) { block = 21; continue; }
                case 19:
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    i4 = i2;
                    block = 22; continue;
                case 21:
                    i4 = i1;
                case 22:
                    i6 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i6 != 0) { block = 26; continue; }
                case 23:
                    i6 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i6 = i1;
                    block = 27; continue;
                case 26:
                    i6 = i2;
                case 27:
                    i7 = (arg2 instanceof api.H0.i$i ? 1 : 0);
                    if (i6 == 0) { block = 30; continue; }
                case 28:
                    if (i7 == 0) { block = 30; continue; }
                case 29:
                    i1 = i2;
                case 30:
                    if (i5 != 0) { block = 39; continue; }
                case 31:
                    if (i3 == 0) { block = 33; continue; }
                case 32:
                    block = 39; continue;
                case 33:
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = ((api.E0.b) self).f;
                    o1 = api.M2.b.$allocate();
                    o2 = api.x.d.TrialLicenseActivated;
                    o2 = ((api.x.d) o2).getTitle();
                    o3 = api.x.e.Background;
                    o3 = ((api.x.e) o3).getTitle();
                    ((api.M2.b) o1).$init(o2, o3);
                    ((api.M2.s) o0).b(o1);
                    block = 40; continue;
                case 35:
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o0 = ((api.E0.b) self).f;
                    o1 = api.M2.b.$allocate();
                    o2 = api.x.d.TrialLicenseExpired;
                    o2 = ((api.x.d) o2).getTitle();
                    o3 = api.x.e.Background;
                    o3 = ((api.x.e) o3).getTitle();
                    ((api.M2.b) o1).$init(o2, o3);
                    ((api.M2.s) o0).b(o1);
                    block = 40; continue;
                case 37:
                    if (i1 == 0) { block = 40; continue; }
                case 38:
                    o0 = ((api.E0.b) self).f;
                    o1 = api.M2.b.$allocate();
                    o2 = api.x.d.LicenseExpired;
                    o2 = ((api.x.d) o2).getTitle();
                    o3 = api.x.e.Background;
                    o3 = ((api.x.e) o3).getTitle();
                    ((api.M2.b) o1).$init(o2, o3);
                    ((api.M2.s) o0).b(o1);
                    block = 40; continue;
                case 39:
                    o0 = ((api.E0.b) self).f;
                    o1 = api.M2.b.$allocate();
                    o2 = api.x.d.LicenseActivated;
                    o2 = ((api.x.d) o2).getTitle();
                    o3 = api.x.e.Background;
                    o3 = ((api.x.e) o3).getTitle();
                    ((api.M2.b) o1).$init(o2, o3);
                    ((api.M2.s) o0).b(o1);
                case 40:
                    iA1 = api.G0.a.a(arg1);
                    iA2 = api.G0.a.a(arg2);
                    if (iA1 != iA2) { block = 42; continue; }
                case 41:
                    return;
                case 42:
                    o0 = ((api.E0.b) self).g;
                    o1 = api.H0.c.$allocate();
                    ((api.H0.c) o1).$init(iA1, iA2);
                    arg1 = api.H0.c.class;
                    arg1 = api.kotlin.jvm.internal.G.b(arg1);
                    ((api.p2.e) o0).b(arg1, o1);
                    return;
            }
        }
    }

    /** d2(LH0/i;)V */
    public static void d2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E0.b) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.E0.b) self).V1();
                case 2:
                    ((api.E0.b) self).m = arg1;
                    ((api.E0.b) self).b2(arg1);
                    o1 = ((api.E0.b) self).e;
                    ((api.H0.g) o1).b(arg1);
                    ((api.E0.b) self).c2(o0, arg1);
                    return;
            }
        }
    }
}
