package lowered.Z1;

/** Z1.b */
public final class b {
    /** LZ1/b$a; */
    public static Object o;
    /** LF2/n; */
    public static Object p;
    /** LB6/a; */
    public Object a;
    /** LB6/a; */
    public Object b;
    /** Lm1/a; */
    public Object c;
    /** LB6/a; */
    public Object d;
    /** LB6/a; */
    public Object e;
    /** LB6/a; */
    public Object f;
    /** LB6/a; */
    public Object g;
    public boolean h;
    /** Lc4/h; */
    public Object i;
    /** LZ1/a; */
    public volatile Object j;
    public volatile boolean k;
    /** Lp2/K; */
    public Object l;
    public boolean m;
    public boolean n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z1.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z1.b$a) o0).$init(o1);
        api.Z1.b.o = o0;
        o0 = api.F2.q.a;
        o1 = api.Z1.b.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.Z1.b.p = o0;
        return;
    }

    /** <init>(LB6/a;LB6/a;Lm1/a;LB6/a;LB6/a;LB6/a;LB6/a;ZLp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "migrationManager";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "migrationOutcomeKeeper";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "applicationSpawnAwaiter";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "protectionStarter";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg9, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.Z1.b) self).a = arg1;
        ((api.Z1.b) self).b = arg2;
        ((api.Z1.b) self).c = arg3;
        ((api.Z1.b) self).d = arg4;
        ((api.Z1.b) self).e = arg5;
        ((api.Z1.b) self).f = arg6;
        ((api.Z1.b) self).g = arg7;
        ((api.Z1.b) self).h = arg8;
        arg1 = api.c4.h.$allocate();
        ((api.c4.h) arg1).$init();
        ((api.Z1.b) self).i = arg1;
        arg1 = "startup-view-model";
        arg1 = ((api.p2.M) arg9).b(arg1);
        ((api.Z1.b) self).l = arg1;
        return;
    }

    /** a(LZ1/b;Lq3/k$a;)LZ1/a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.Z1.b) arg1).l(arg2);
        return arg1;
    }

    /** b(LZ1/b;)Lm1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.Z1.b) arg1).c;
        return arg1;
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.Z1.b.p;
        return o0;
    }

    /** d(LZ1/b;)LB6/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.Z1.b) arg1).a;
        return arg1;
    }

    /** e(LZ1/b;)LB6/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.Z1.b) arg1).b;
        return arg1;
    }

    /** f(LZ1/b;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.Z1.b) arg1).n;
        return iA0;
    }

    /** g(LZ1/b;LZ1/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.Z1.b) arg1).t(arg2);
        return;
    }

    /** h(LZ1/b;)LZ1/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.Z1.b) arg1).w();
        return arg1;
    }

    /** i(LZ1/b;LZ1/a;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.Z1.b) arg1).j = arg2;
        return;
    }

    /** j(LZ1/b;Z)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.Z1.b) arg1).m = arg2;
        return;
    }

    /** k(LZ1/b;Z)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.Z1.b) arg1).n = arg2;
        return;
    }

    /** l(Lq3/k$a;)LZ1/a; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z1.b.p;
                case 1:
                    try {
                        o1 = ((api.Z1.b) self).b;
                        o1 = ((api.B6.a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.m0.i.class);
                        o0 = ((api.m0.i) o1).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Failed to read the migration receipt";
                    ((api.F2.n) o0).error(o2, o1);
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.Z1.b.p;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Migration outcome owed by the receipt: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).info(o2);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = 1;
                    arg1 = ((api.Z1.b) self).p(iA1, i0);
                    block = 9; continue;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.Z1.b) self).p(iA1, iA1);
                    block = 9; continue;
                case 8:
                    arg1 = ((api.Z1.b) self).w();
                case 9:
                    return arg1;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Z1.b) self).k;
        return i0;
    }

    /** n()LZ1/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z1.b) self).j;
        return o0;
    }

    /** o()Lc4/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z1.b) self).i;
        return o0;
    }

    /** p(ZZ)LZ1/a; */
    public static Object p(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        i0 = 1;
        ((api.Z1.b) self).m = i0;
        ((api.Z1.b) self).n = arg2;
        oA2 = api.Z1.a$c.$allocate();
        ((api.Z1.a$c) oA2).$init(arg1);
        return oA2;
    }

    /** q(LH0/i;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z1.b) self).m;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.Z1.b) self).r(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.Z1.b) self).s(arg1);
                case 3:
                    return iA1;
            }
        }
    }

    /** r(LH0/i;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.H0.i$k ? 1 : 0);
        return iA1;
    }

    /** s(LH0/i;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.H0.i$t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 15; continue;
                case 2:
                    i0 = (arg1 instanceof api.H0.i$k ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 15; continue;
                case 4:
                    i0 = (arg1 instanceof api.H0.i$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    i0 = (arg1 instanceof api.H0.i$i ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    i0 = (arg1 instanceof api.H0.i$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    i0 = (arg1 instanceof api.H0.i$c ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    i0 = (arg1 instanceof api.H0.i$a ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = (arg1 instanceof api.H0.i$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = 1;
                    block = 28; continue;
                case 16:
                    i0 = (arg1 instanceof api.H0.i$s ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i0 = (arg1 instanceof api.H0.i$f ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i0 = (arg1 instanceof api.H0.i$e ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i0 = (arg1 instanceof api.H0.i$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i0 = (arg1 instanceof api.H0.i$o ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    iA1 = (arg1 instanceof api.H0.i$p ? 1 : 0);
                    if (iA1 == 0) { block = 29; continue; }
                case 27:
                    iA1 = 0;
                    arg1 = null;
                case 28:
                    return iA1;
                case 29:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t(LZ1/a;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.Z1.a$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.Z1.b) self).m = i0;
                case 2:
                    ((api.Z1.b) self).j = arg1;
                    o0 = ((api.Z1.b) self).i;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(arg1);
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 1;
        ((api.Z1.b) self).k = i0;
        i0 = 0;
        o0 = null;
        ((api.Z1.b) self).j = o0;
        o0 = ((api.Z1.b) self).l;
        o1 = api.Z1.b$b.$allocate();
        ((api.Z1.b$b) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.Z1.b) self).l;
        o1 = api.Z1.b$c.$allocate();
        ((api.Z1.b$c) o1).$init(self);
        ((api.p2.O) o0).a(o1);
        return;
    }

    /** w()LZ1/a; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z1.b) self).f;
                    o0 = ((api.B6.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.S0.a.class);
                    i0 = ((api.S0.a) o0).r();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.Z1.b.p;
                    o3 = "Trying to start protection on the start-up flow";
                    ((api.F2.n) o0).info(o3);
                    o0 = ((api.Z1.b) self).g;
                    o0 = ((api.B6.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.N0.h.class);
                    api.N0.h$a.a(o0, o2, i1, o2);
                case 2:
                    i0 = ((api.Z1.b) self).h;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.Z1.b) self).e;
                    o0 = ((api.B6.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.E0.a.class);
                    i3 = 3;
                    o0 = api.E0.a$b.a(o0, o2, o2, i3, o2);
                    i0 = ((api.Z1.b) self).q(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o0 = ((api.Z1.b) self).d;
                    o0 = ((api.B6.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.U0.a.class);
                    i0 = ((api.U0.a) o0).s0();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.Z1.a$d.a;
                    block = 11; continue;
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.Z1.a$e.a;
                    block = 11; continue;
                case 10:
                    o0 = api.Z1.a$a.a;
                case 11:
                    return o0;
            }
        }
    }
}
