package lowered.b2;

/** b2.y */
public final class y {
    /** Lb2/y$b; */
    public static Object l;
    /** LF2/n; */
    public static Object m;
    /** LE0/a; */
    public Object a;
    /** Ls1/h; */
    public Object b;
    /** LU0/a; */
    public Object c;
    /** Lp2/e; */
    public Object d;
    /** Lp2/M; */
    public Object e;
    /** Lc4/h; */
    public Object f;
    /** Lp2/K; */
    public Object g;
    public int h;
    /** Lp2/G; */
    public Object i;
    public int j;
    /** Ljava/util/ArrayList; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b2.y$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b2.y$b) o0).$init(o1);
        api.b2.y.l = o0;
        o0 = api.F2.q.a;
        o1 = api.b2.y.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.b2.y.m = o0;
        return;
    }

    /** <init>(LE0/a;Ls1/h;LU0/a;Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "links";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.y) self).a = arg1;
        ((api.b2.y) self).b = arg2;
        ((api.b2.y) self).c = arg3;
        ((api.b2.y) self).d = arg4;
        ((api.b2.y) self).e = arg5;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.b2.y) self).f = arg1;
        arg1 = "tv-log-in-vm";
        arg1 = ((api.p2.M) arg5).b(arg1);
        ((api.b2.y) self).g = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.b2.y) self).k = arg1;
        o5 = api.b2.y$a.$allocate();
        ((api.b2.y$a) o5).$init(self);
        arg2 = api.H0.j.class;
        o1 = api.kotlin.jvm.internal.G.b(arg2);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        o0 = arg4;
        arg2 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) arg1).add(arg2);
        return;
    }

    /** a(Lb2/y;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.b2.y) arg1).j();
        return;
    }

    /** b(Lb2/y;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.b2.y) arg1).j;
        return iA0;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.b2.y.m;
        return o0;
    }

    /** d(Lb2/y;)LE0/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.b2.y) arg1).a;
        return arg1;
    }

    /** e(Lb2/y;)Lp2/K; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.b2.y) arg1).g;
        return arg1;
    }

    /** f(Lb2/y;LH0/j;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.b2.y) arg1).l(arg2);
        return;
    }

    /** g(Lb2/y;LH0/i;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.b2.y) arg1).o(arg2);
        return;
    }

    /** h(Lb2/y;LP1/b;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.b2.y) arg1).p(arg2);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.b2.y) self).h = i0;
                    i0 = ((api.b2.y) self).j;
                    i0 = i0 + 1;
                    ((api.b2.y) self).j = i0;
                    o0 = ((api.b2.y) self).i;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.G) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.b2.y) self).i = o0;
                    return;
            }
        }
    }

    /** l(LH0/j;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.y) self).g;
        o1 = api.b2.y$f.$allocate();
        ((api.b2.y$f) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** n(Lb2/y;LP1/b;ILjava/lang/Object;)V */
    public static void n(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.P1.b.All;
                case 2:
                    ((api.b2.y) arg1).m(arg2);
                    return;
            }
        }
    }

    /** p(LP1/b;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.b2.y) self).h;
                    i0 = i0 + 1;
                    ((api.b2.y) self).h = i0;
                    l0 = (long) i0;
                    l2 = 90L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.b2.y.m;
                    o0 = "Too many attempts to check license, break it";
                    ((api.F2.n) arg1).info(o0);
                    return;
                case 2:
                    o0 = ((api.b2.y) self).i;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.p2.G) o0).cancel();
                case 4:
                    i0 = ((api.b2.y) self).j;
                    i0 = i0 + 1;
                    ((api.b2.y) self).j = i0;
                    o1 = ((api.b2.y) self).e;
                    o1 = ((api.p2.M) o1).getBackground();
                    o2 = api.b2.y$h.$allocate();
                    ((api.b2.y$h) o2).$init(self, i0, arg1);
                    l3 = 10000L;
                    arg1 = ((api.p2.O) o1).d(l3, o2);
                    ((api.b2.y) self).i = arg1;
                    return;
            }
        }
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b2.y) self).g;
        o1 = api.b2.y$e.$allocate();
        ((api.b2.y$e) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** k()Lc4/h; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.y) self).f;
        return o0;
    }

    /** m(LP1/b;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "strategy";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.b2.y) self).g;
        o1 = api.b2.y$g.$allocate();
        ((api.b2.y$g) o1).$init(self, arg1);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** o(LH0/i;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b2.y) self).b;
                    o1 = ((api.b2.y) self).c;
                    o1 = ((api.U0.a) o1).A0();
                    o2 = "tv_login";
                    o0 = ((api.s1.h) o0).g(o1, o2);
                    o1 = ((api.b2.y) self).b;
                    o3 = ((api.b2.y) self).c;
                    o3 = ((api.U0.a) o3).A0();
                    o1 = ((api.s1.h) o1).r(o3, o2);
                    o2 = ((api.b2.y) self).b;
                    o3 = ((api.b2.y) self).c;
                    o3 = ((api.U0.a) o3).A0();
                    o4 = ((api.b2.y) self).c;
                    i4 = ((api.U0.a) o4).v0();
                    o5 = "";
                    o2 = ((api.s1.h) o2).t(o5, o3, i4);
                    i3 = (arg1 instanceof api.H0.i$k ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o5 = arg1;
                    o5 = bridge.Runtime.cast(o5, api.H0.i$k.class);
                    block = 3; continue;
                case 2:
                    o5 = o4;
                case 3:
                    if (o5 == null) { block = 10; continue; }
                case 4:
                    o5 = ((api.H0.i$k) o5).a();
                    if (o5 == null) { block = 10; continue; }
                case 5:
                    o5 = ((api.F0.a) o5).b();
                    if (o5 == null) { block = 10; continue; }
                case 6:
                    i6 = ((api.java.lang.Number) o5).intValue();
                    if (i6 <= 0) { block = 8; continue; }
                case 7:
                    o4 = o5;
                case 8:
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    block = 11; continue;
                case 10:
                    i4 = 0;
                    o4 = null;
                case 11:
                    o5 = ((api.b2.y) self).f;
                    i6 = (arg1 instanceof api.H0.i$e ? 1 : 0);
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    i6 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    i6 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i6 = (arg1 instanceof api.H0.i$p ? 1 : 0);
                    if (i6 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.b2.y$c$a.$allocate();
                    o3 = api.P1.a.License;
                    o6 = api.b2.y$d.$allocate();
                    ((api.b2.y$d) o6).$init(o0, o2, o1);
                    ((api.b2.y$c$a) arg1).$init(o3, o6, i4);
                    block = 39; continue;
                case 19:
                    i6 = (arg1 instanceof api.H0.i$f ? 1 : 0);
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i6 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    arg1 = api.b2.y$c$a.$allocate();
                    o3 = api.P1.a.Trial;
                    o6 = api.b2.y$d.$allocate();
                    ((api.b2.y$d) o6).$init(o0, o2, o1);
                    ((api.b2.y$c$a) arg1).$init(o3, o6, i4);
                    block = 39; continue;
                case 23:
                    i6 = (arg1 instanceof api.H0.i$a ? 1 : 0);
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    block = 38; continue;
                case 25:
                    i6 = (arg1 instanceof api.H0.i$b ? 1 : 0);
                    if (i6 == 0) { block = 27; continue; }
                case 26:
                    block = 38; continue;
                case 27:
                    i6 = (arg1 instanceof api.H0.i$c ? 1 : 0);
                    if (i6 == 0) { block = 29; continue; }
                case 28:
                    block = 38; continue;
                case 29:
                    i6 = (arg1 instanceof api.H0.i$d ? 1 : 0);
                    if (i6 == 0) { block = 31; continue; }
                case 30:
                    block = 38; continue;
                case 31:
                    i6 = (arg1 instanceof api.H0.i$i ? 1 : 0);
                    if (i6 == 0) { block = 33; continue; }
                case 32:
                    block = 38; continue;
                case 33:
                    i6 = (arg1 instanceof api.H0.i$j ? 1 : 0);
                    if (i6 == 0) { block = 35; continue; }
                case 34:
                    block = 38; continue;
                case 35:
                    if (i3 == 0) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    iA1 = (arg1 instanceof api.H0.i$t ? 1 : 0);
                    if (iA1 == 0) { block = 40; continue; }
                case 38:
                    arg1 = api.b2.y$c$b.$allocate();
                    o3 = api.b2.y$d.$allocate();
                    ((api.b2.y$d) o3).$init(o0, o2, o1);
                    ((api.b2.y$c$b) arg1).$init(o3, i4);
                case 39:
                    ((api.androidx.lifecycle.MutableLiveData) o5).postValue(arg1);
                    return;
                case 40:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onCleared()V */
    public static void onCleared(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.lifecycle.ViewModel) self).$parent$onCleared();
        o0 = ((api.b2.y) self).d;
        o1 = ((api.b2.y) self).k;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        ((api.b2.y) self).i();
        return;
    }
}
