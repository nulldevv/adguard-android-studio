package lowered.b2;

/** b2.q */
public final class q {
    /** Lb2/q$a; */
    public static Object j;
    /** LF2/n; */
    public static Object k;
    /** LE0/a; */
    public Object a;
    /** Ls1/h; */
    public Object b;
    /** LU0/a; */
    public Object c;
    /** Lp2/M; */
    public Object d;
    /** Lc4/h; */
    public Object e;
    /** Lp2/K; */
    public Object f;
    public int g;
    /** Lp2/G; */
    public Object h;
    public int i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b2.q$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.q$a) o0).$init(o1);
        api.b2.q.j = o0;
        o0 = api.F2.q.a;
        o1 = api.b2.q.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.b2.q.k = o0;
        return;
    }

    /** <init>(LE0/a;Ls1/h;LU0/a;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.q) self).a = arg1;
        ((api.b2.q) self).b = arg2;
        ((api.b2.q) self).c = arg3;
        ((api.b2.q) self).d = arg4;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.q) self).e = arg1;
        arg1 = "tv-dialog-qr-log-in-vm";
        arg1 = ((api.p2.M) arg4).b(arg1);
        ((api.b2.q) self).f = arg1;
        return;
    }

    /** a(Lb2/q;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.b2.q) arg1).i();
        return;
    }

    /** b(Lb2/q;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.b2.q) arg1).i;
        return iA0;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.q.k;
        return o0;
    }

    /** d(Lb2/q;)LE0/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.q) arg1).a;
        return arg1;
    }

    /** e(Lb2/q;)Lp2/K; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.q) arg1).f;
        return arg1;
    }

    /** f(Lb2/q;LH0/i;LP1/b;)V */
    public static void f(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.b2.q) arg1).l(arg2, arg3);
        return;
    }

    /** g(Lb2/q;LP1/b;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.b2.q) arg1).m(arg2);
        return;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.q) self).f;
        o1 = api.b2.q$d.$allocate();
        ((api.b2.q$d) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.b2.q) self).g = i0;
                    i0 = ((api.b2.q) self).i;
                    i0 = i0 + 1;
                    ((api.b2.q) self).i = i0;
                    o0 = ((api.b2.q) self).h;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.b2.q) self).h = o0;
                    return;
            }
        }
    }

    /** j()Lc4/h; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.q) self).e;
        return o0;
    }

    /** k(LP1/b;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.b2.q) self).f;
        o1 = api.b2.q$e.$allocate();
        ((api.b2.q$e) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** l(LH0/i;LP1/b;)V */
    public static void l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.q) self).b;
                    o1 = ((api.b2.q) self).c;
                    o1 = ((api.U0.a) o1).A0();
                    o2 = "tv_qr_login";
                    o0 = ((api.s1.h) o0).r(o1, o2);
                    i1 = (arg1 instanceof api.H0.i$e ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 32; continue;
                case 2:
                    i1 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 32; continue;
                case 4:
                    i1 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 32; continue;
                case 6:
                    i1 = (arg1 instanceof api.H0.i$p ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 32; continue;
                case 8:
                    i1 = (arg1 instanceof api.H0.i$f ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    if (i1 == 0) { block = 16; continue; }
                case 11:
                    arg1 = api.b2.q$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) arg1)[iA2];
                    if (iA1 == i2) { block = 15; continue; }
                case 12:
                    iA2 = 2;
                    if (iA1 != iA2) { block = 14; continue; }
                case 13:
                    block = 32; continue;
                case 14:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 15:
                    i2 = i3;
                    block = 32; continue;
                case 16:
                    iA2 = (arg1 instanceof api.H0.i$a ? 1 : 0);
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    block = 31; continue;
                case 18:
                    iA2 = (arg1 instanceof api.H0.i$b ? 1 : 0);
                    if (iA2 == 0) { block = 20; continue; }
                case 19:
                    block = 31; continue;
                case 20:
                    iA2 = (arg1 instanceof api.H0.i$c ? 1 : 0);
                    if (iA2 == 0) { block = 22; continue; }
                case 21:
                    block = 31; continue;
                case 22:
                    iA2 = (arg1 instanceof api.H0.i$d ? 1 : 0);
                    if (iA2 == 0) { block = 24; continue; }
                case 23:
                    block = 31; continue;
                case 24:
                    iA2 = (arg1 instanceof api.H0.i$i ? 1 : 0);
                    if (iA2 == 0) { block = 26; continue; }
                case 25:
                    block = 31; continue;
                case 26:
                    iA2 = (arg1 instanceof api.H0.i$j ? 1 : 0);
                    if (iA2 == 0) { block = 28; continue; }
                case 27:
                    block = 31; continue;
                case 28:
                    iA2 = (arg1 instanceof api.H0.i$k ? 1 : 0);
                    if (iA2 == 0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    iA1 = (arg1 instanceof api.H0.i$t ? 1 : 0);
                    if (iA1 == 0) { block = 33; continue; }
                case 31:
                    block = 15; continue;
                case 32:
                    arg1 = ((api.b2.q) self).e;
                    arg2 = api.b2.q$b.$allocate();
                    ((api.b2.q$b) arg2).$init(i2, o0);
                    ((api.androidx.lifecycle.MutableLiveData) arg1).postValue(arg2);
                    return;
                case 33:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(LP1/b;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b2.q) self).g;
                    i0 = i0 + 1;
                    ((api.b2.q) self).g = i0;
                    l0 = (long) i0;
                    l2 = 90L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.b2.q.k;
                    o0 = "Too many attempts to check license, break it";
                    ((api.F2.n) arg1).info(o0);
                    return;
                case 2:
                    o0 = ((api.b2.q) self).h;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.p2.G) o0).cancel();
                case 4:
                    i0 = ((api.b2.q) self).i;
                    i0 = i0 + 1;
                    ((api.b2.q) self).i = i0;
                    o1 = ((api.b2.q) self).d;
                    o1 = ((api.p2.M) o1).getBackground();
                    o2 = api.b2.q$f.$allocate();
                    ((api.b2.q$f) o2).$init(self, i0, arg1);
                    l3 = 10000L;
                    arg1 = ((api.p2.O) o1).d(l3, o2);
                    ((api.b2.q) self).h = arg1;
                    return;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        ((api.b2.q) self).h();
        return;
    }
}
