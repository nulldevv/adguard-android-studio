package lowered.K0;

/** K0.b */
public final class b {
    /** LK0/b$b; */
    public static Object n;
    /** LC3/n; */
    public static Object o;
    /** LE1/L; */
    public Object c;
    /** LN0/g; */
    public Object d;
    /** LN0/i; */
    public Object e;
    /** LJ3/t; */
    public Object f;
    /** Lm3/e; */
    public Object g;
    /** Lm3/L; */
    public Object h;
    /** LK0/b$a; */
    public Object i;
    /** Ljava/lang/Object; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** Lj3/a; */
    public Object l;
    /** LN0/k; */
    public Object m;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K0.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K0.b$b) o0).$init(o1);
        api.K0.b.n = o0;
        o0 = api.C3.q.a;
        o1 = api.K0.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.K0.b.o = o0;
        return;
    }

    /** <init>(LE1/L;LN0/g;LN0/i;LJ3/t;Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, iA2 = 0, iA3 = 0;
        long lA2 = 0L;
        o0 = "storage";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "backendSupporter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "notificationAssistant";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K0.b) self).c = arg1;
        ((api.K0.b) self).d = arg2;
        ((api.K0.b) self).e = arg3;
        ((api.K0.b) self).f = arg4;
        ((api.K0.b) self).g = arg5;
        arg1 = "plus-manager";
        arg1 = ((api.m3.N) arg6).b(arg1);
        ((api.K0.b) self).h = arg1;
        arg1 = api.K0.b$a.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.K0.b$a) arg1).$init(arg2, iA3, arg2);
        ((api.K0.b) self).i = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.K0.b) self).j = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.K0.b) self).k = arg1;
        arg1 = api.j3.a.$allocate();
        o1 = api.j3.b$a.$allocate();
        lA2 = 1800000L;
        ((api.j3.b$a) o1).$init(lA2);
        o4 = api.K0.b$h.$allocate();
        ((api.K0.b$h) o4).$init(self);
        i5 = 6;
        i6 = 0;
        o6 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = arg1;
        ((api.j3.a) o0).$init(o1, i2, i3, o4, i5, o6);
        ((api.K0.b) self).l = arg1;
        return;
    }

    /** C7(LK0/b;LK0/a$a;LK0/a$e;ILjava/lang/Object;)LN0/k; */
    public static Object C7(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.K0.a$a$a.a;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.K0.a$e$b.b;
                case 4:
                    arg1 = ((api.K0.b) arg1).o7(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** D(LK0/b;)LN0/g; */
    public static Object D(Object arg1) throws Throwable {
        arg1 = ((api.K0.b) arg1).d;
        return arg1;
    }

    /** K1(LK0/b;)Ljava/lang/Object; */
    public static Object K1(Object arg1) throws Throwable {
        arg1 = ((api.K0.b) arg1).j;
        return arg1;
    }

    /** R0(LK0/b;)Lm3/e; */
    public static Object R0(Object arg1) throws Throwable {
        arg1 = ((api.K0.b) arg1).g;
        return arg1;
    }

    /** U0(LK0/b;)Ljava/util/List; */
    public static Object U0(Object arg1) throws Throwable {
        arg1 = ((api.K0.b) arg1).k;
        return arg1;
    }

    /** c2(LK0/b;LK0/a$a;LK0/a$e;)LN0/k; */
    public static Object c2(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.K0.b) arg1).o7(arg2, arg3);
        return arg1;
    }

    /** z(LK0/b;Ljava/lang/String;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        ((api.K0.b) arg1).O2(arg2);
        return;
    }

    /** A5()LN0/k; */
    public static Object A5(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.b) self).i;
                    o0 = ((api.K0.b$a) o0).a();
                case 2:
                    return o0;
            }
        }
    }

    /** Ha(I)V */
    public static void Ha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.b) self).e;
        ((api.N0.i) o0).b(arg1);
        return;
    }

    /** N6()LN0/k; */
    public static Object N6(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.b) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.b) self).A5();
                    ((api.K0.b) self).m = o0;
                case 2:
                    return o0;
            }
        }
    }

    /** O2(Ljava/lang/String;)V */
    public static void O2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.b) self).d;
                    ((api.N0.g) o0).Y1(arg1);
                    arg1 = ((api.K0.b) self).l;
                    ((api.j3.a) arg1).g();
                case 2:
                    return;
            }
        }
    }

    /** S2()Lc0/a; */
    public static Object S2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.c0.a.$allocate();
        o1 = ((api.K0.b) self).s6();
        ((api.c0.a) o0).$init(o1);
        return o0;
    }

    /** T9(ZLK0/a$e;)LN0/k; */
    public static Object T9(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.K0.b) self).l;
                    ((api.j3.a) oA1).g();
                case 2:
                    oA1 = ((api.K0.b) self).l;
                    arg1 = ((api.j3.a) oA1).d();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    oA1 = ((api.K0.b) self).l;
                    oA1 = ((api.j3.a) oA1).b();
                    o1 = oA1;
                    o1 = bridge.Runtime.cast(o1, api.N0.k.class);
                    o2 = api.N0.k$t.e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = o0;
                case 7:
                    oA1 = bridge.Runtime.cast(oA1, api.N0.k.class);
                    if (oA1 == null) { block = 9; continue; }
                case 8:
                    return oA1;
                case 9:
                    arg1 = (arg2 instanceof api.K0.a$e$b ? 1 : 0);
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    arg1 = (arg2 instanceof api.K0.a$e$c ? 1 : 0);
                    if (arg1 == 0) { block = 21; continue; }
                case 12:
                    arg2 = bridge.Runtime.cast(arg2, api.K0.a$e$c.class);
                    arg1 = ((api.K0.a$e$c) arg2).a();
                case 13:
                    if (arg1 <= 0) { block = 20; continue; }
                case 14:
                    arg2 = api.K0.b.o;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to get state from backend. Remaining retry count: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) arg2).debug(o1);
                    arg2 = ((api.K0.b) self).l;
                    ((api.j3.a) arg2).g();
                    arg2 = ((api.K0.b) self).l;
                    arg2 = ((api.j3.a) arg2).b();
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.N0.k.class);
                    o2 = api.N0.k$t.e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg2 = o0;
                case 17:
                    arg2 = bridge.Runtime.cast(arg2, api.N0.k.class);
                    if (arg2 == null) { block = 19; continue; }
                case 18:
                    return arg2;
                case 19:
                    arg1 = arg1 + -1;
                    block = 13; continue;
                case 20:
                    return o0;
                case 21:
                    oA1 = api.e7.l.$allocate();
                    ((api.e7.l) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** V4()LN0/k; */
    public static Object V4(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.K0.b) self).h;
        o1 = api.K0.b$g.$allocate();
        ((api.K0.b$g) o1).$init(self);
        o0 = ((api.m3.L) o0).b(o1);
        o0 = bridge.Runtime.cast(o0, api.N0.k.class);
        return o0;
    }

    /** Y1(Ljava/lang/String;)LN0/f; */
    public static Object Y1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.K0.b) self).h;
        o1 = api.K0.b$c.$allocate();
        ((api.K0.b$c) o1).$init(self, arg1);
        arg1 = ((api.m3.L) o0).b(o1);
        arg1 = bridge.Runtime.cast(arg1, api.N0.f.class);
        return arg1;
    }

    /** cb()LN0/k; */
    public static Object cb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.b) self).N6();
        return o0;
    }

    /** e2(Lc0/a;)V */
    public static void e2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "params";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.K0.b) self).h;
        o1 = api.K0.b$d.$allocate();
        ((api.K0.b$d) o1).$init(self, arg1);
        ((api.m3.L) o0).b(o1);
        return;
    }

    /** fa(LN0/k;)V */
    public static void fa(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.b) self).c;
        ((api.E1.L) o0).a(arg1);
        return;
    }

    /** l7(LK0/a$a;LK0/a$e;)LN0/k; */
    public static Object l7(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "cacheStrategy";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "retryStrategy";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.K0.b) self).h;
        o1 = api.K0.b$f.$allocate();
        ((api.K0.b$f) o1).$init(self, arg1, arg2);
        arg1 = api.m3.Q.a(o0, o1);
        arg1 = ((api.m3.s) arg1).c();
        arg1 = bridge.Runtime.cast(arg1, api.N0.k.class);
        return arg1;
    }

    /** nb(Ljava/lang/Object;)V */
    public static void nb(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c0.a.class);
        ((api.K0.b) self).e2(arg1);
        return;
    }

    /** o7(LK0/a$a;LK0/a$e;)LN0/k; */
    public static Object o7(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.K0.a$a$b ? 1 : 0);
                    arg2 = ((api.K0.b) self).T9(i0, arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.K0.b) self).xb(arg2);
                case 2:
                    o0 = api.K0.a$a$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.K0.a$a$b$a.a;
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.K0.b) self).N6();
                    block = 9; continue;
                case 6:
                    o0 = api.K0.a$a$b$b.a;
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 7:
                    if (arg2 != null) { block = 9; continue; }
                case 8:
                    arg2 = api.N0.k$t.e;
                case 9:
                    return arg2;
                case 10:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** s6()Ljava/lang/String; */
    public static Object s6(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.b) self).A5();
                    i1 = (o0 instanceof api.N0.k$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.BlockedLicense";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.k$b.class);
                    o0 = ((api.N0.k$b) o0).c();
                    block = 28; continue;
                case 2:
                    i1 = (o0 instanceof api.N0.k$o ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidSubscription";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.k$o.class);
                    o0 = ((api.N0.k$o) o0).c();
                    block = 28; continue;
                case 4:
                    i1 = (o0 instanceof api.N0.k$n ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PaidLicense";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.k$n.class);
                    o0 = ((api.N0.k$n) o0).c();
                    block = 28; continue;
                case 6:
                    i1 = (o0 instanceof api.N0.k$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.CachedPaid";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.k$e.class);
                    o0 = ((api.N0.k$e) o0).a();
                    block = 28; continue;
                case 8:
                    i1 = (o0 instanceof api.N0.k$p ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.PastDueSubscription";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.k$p.class);
                    o0 = ((api.N0.k$p) o0).c();
                    block = 28; continue;
                case 10:
                    i1 = (o0 instanceof api.N0.k$i ? 1 : 0);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.K0.b) self).c;
                    o0 = ((api.E1.L) o0).b();
                    o1 = "null cannot be cast to non-null type com.adguard.android.management.plus.support.PlusState.ExpiredLicense";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.N0.k$i.class);
                    o0 = ((api.N0.k$i) o0).c();
                    block = 28; continue;
                case 12:
                    i1 = (o0 instanceof api.N0.k$t ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 27; continue;
                case 14:
                    i1 = (o0 instanceof api.N0.k$k ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    i1 = (o0 instanceof api.N0.k$a ? 1 : 0);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i1 = (o0 instanceof api.N0.k$s ? 1 : 0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i1 = (o0 instanceof api.N0.k$j ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i1 = (o0 instanceof api.N0.k$c ? 1 : 0);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i1 = (o0 instanceof api.N0.k$d ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i0 = (o0 instanceof api.N0.k$f ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    i0 = 0;
                    o0 = null;
                case 28:
                    return o0;
                case 29:
                    o0 = api.e7.l.$allocate();
                    ((api.e7.l) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** sb()Ljava/lang/Object; */
    public static Object sb(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K0.b) self).S2();
        return o0;
    }

    /** wb(LN0/k;LN0/k;)V */
    public static void wb(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.K0.b) self).g;
                    o1 = api.N0.l.$allocate();
                    ((api.N0.l) o1).$init(arg1, arg2);
                    o2 = api.N0.l.class;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) o0).a(o2, o1);
                    i0 = api.M0.a.c(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = api.M0.a.d(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i3 = api.M0.a.c(arg2);
                    i4 = api.M0.a.d(arg2);
                    i5 = api.M0.a.d(arg1);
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
                    i4 = (arg1 instanceof api.N0.k$s ? 1 : 0);
                    i6 = (arg2 instanceof api.N0.k$j ? 1 : 0);
                    if (i4 == 0) { block = 21; continue; }
                case 19:
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    i4 = i2;
                    block = 22; continue;
                case 21:
                    i4 = i1;
                case 22:
                    i6 = (arg1 instanceof api.N0.k$n ? 1 : 0);
                    if (i6 != 0) { block = 26; continue; }
                case 23:
                    i6 = (arg1 instanceof api.N0.k$o ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i6 = i1;
                    block = 27; continue;
                case 26:
                    i6 = i2;
                case 27:
                    i7 = (arg2 instanceof api.N0.k$i ? 1 : 0);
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
                    o0 = ((api.K0.b) self).f;
                    o1 = api.J3.b.$allocate();
                    o2 = api.z.d.TrialLicenseActivated;
                    o2 = ((api.z.d) o2).getTitle();
                    o3 = api.z.e.Background;
                    o3 = ((api.z.e) o3).getTitle();
                    ((api.J3.b) o1).$init(o2, o3);
                    ((api.J3.t) o0).c(o1);
                    block = 40; continue;
                case 35:
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o0 = ((api.K0.b) self).f;
                    o1 = api.J3.b.$allocate();
                    o2 = api.z.d.TrialLicenseExpired;
                    o2 = ((api.z.d) o2).getTitle();
                    o3 = api.z.e.Background;
                    o3 = ((api.z.e) o3).getTitle();
                    ((api.J3.b) o1).$init(o2, o3);
                    ((api.J3.t) o0).c(o1);
                    block = 40; continue;
                case 37:
                    if (i1 == 0) { block = 40; continue; }
                case 38:
                    o0 = ((api.K0.b) self).f;
                    o1 = api.J3.b.$allocate();
                    o2 = api.z.d.LicenseExpired;
                    o2 = ((api.z.d) o2).getTitle();
                    o3 = api.z.e.Background;
                    o3 = ((api.z.e) o3).getTitle();
                    ((api.J3.b) o1).$init(o2, o3);
                    ((api.J3.t) o0).c(o1);
                    block = 40; continue;
                case 39:
                    o0 = ((api.K0.b) self).f;
                    o1 = api.J3.b.$allocate();
                    o2 = api.z.d.LicenseActivated;
                    o2 = ((api.z.d) o2).getTitle();
                    o3 = api.z.e.Background;
                    o3 = ((api.z.e) o3).getTitle();
                    ((api.J3.b) o1).$init(o2, o3);
                    ((api.J3.t) o0).c(o1);
                case 40:
                    iA1 = api.M0.a.a(arg1);
                    iA2 = api.M0.a.a(arg2);
                    if (iA1 != iA2) { block = 42; continue; }
                case 41:
                    return;
                case 42:
                    o0 = ((api.K0.b) self).g;
                    o1 = api.N0.d.$allocate();
                    ((api.N0.d) o1).$init(iA1, iA2);
                    arg1 = api.N0.d.class;
                    arg1 = api.kotlin.jvm.internal.H.b(arg1);
                    ((api.m3.e) o0).a(arg1, o1);
                    return;
            }
        }
    }

    /** x9(LK0/a$d;)V */
    public static void x9(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.K0.b) self).j;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.K0.b) self).k;
                        ((api.java.util.List) o1).add(arg1);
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

    /** xb(LN0/k;)V */
    public static void xb(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K0.b) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.K0.b) self).A5();
                case 2:
                    ((api.K0.b) self).m = arg1;
                    ((api.K0.b) self).fa(arg1);
                    o1 = ((api.K0.b) self).e;
                    ((api.N0.i) o1).a(arg1);
                    ((api.K0.b) self).wb(o0, arg1);
                    return;
            }
        }
    }

    /** z6(LK0/c;)V */
    public static void z6(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "plusSettings";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.K0.b) self).h;
        o1 = api.K0.b$e.$allocate();
        ((api.K0.b$e) o1).$init(self, arg1);
        ((api.m3.L) o0).b(o1);
        return;
    }
}
