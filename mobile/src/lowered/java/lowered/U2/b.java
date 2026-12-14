package lowered.U2;

/** U2.b */
public final class b {
    /** LU2/b$a; */
    public static Object o;
    /** LC3/n; */
    public static Object p;
    /** Lt7/a; */
    public Object a;
    /** Lt7/a; */
    public Object b;
    /** Lv1/a; */
    public Object c;
    /** Lt7/a; */
    public Object d;
    /** Lt7/a; */
    public Object e;
    /** Lt7/a; */
    public Object f;
    /** Lt7/a; */
    public Object g;
    public boolean h;
    /** Lg5/l; */
    public Object i;
    /** LU2/a; */
    public volatile Object j;
    public volatile boolean k;
    /** Lm3/L; */
    public Object l;
    public boolean m;
    public boolean n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.U2.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.U2.b$a) o0).$init(o1);
        api.U2.b.o = o0;
        o0 = api.C3.q.a;
        o1 = api.U2.b.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.U2.b.p = o0;
        return;
    }

    /** <init>(Lt7/a;Lt7/a;Lv1/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ZLm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "migrationManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "migrationOutcomeKeeper";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "applicationSpawnAwaiter";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "plusManager";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "protectionSettingsManager";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "protectionStarter";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.U2.b) self).a = arg1;
        ((api.U2.b) self).b = arg2;
        ((api.U2.b) self).c = arg3;
        ((api.U2.b) self).d = arg4;
        ((api.U2.b) self).e = arg5;
        ((api.U2.b) self).f = arg6;
        ((api.U2.b) self).g = arg7;
        ((api.U2.b) self).h = arg8;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.U2.b) self).i = arg1;
        arg1 = "startup-view-model";
        arg1 = ((api.m3.N) arg9).b(arg1);
        ((api.U2.b) self).l = arg1;
        return;
    }

    /** a(LU2/b;Ln4/k$a;)LU2/a; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.U2.b) arg1).l(arg2);
        return arg1;
    }

    /** b(LU2/b;)Lv1/a; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.U2.b) arg1).c;
        return arg1;
    }

    /** c()LC3/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.U2.b.p;
        return o0;
    }

    /** d(LU2/b;)Lt7/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.U2.b) arg1).a;
        return arg1;
    }

    /** e(LU2/b;)Lt7/a; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.U2.b) arg1).b;
        return arg1;
    }

    /** f(LU2/b;)Z */
    public static int f(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.U2.b) arg1).n;
        return iA0;
    }

    /** g(LU2/b;LU2/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        ((api.U2.b) arg1).t(arg2);
        return;
    }

    /** h(LU2/b;)LU2/a; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.U2.b) arg1).w();
        return arg1;
    }

    /** i(LU2/b;LU2/a;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.U2.b) arg1).j = arg2;
        return;
    }

    /** j(LU2/b;Z)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.U2.b) arg1).m = arg2;
        return;
    }

    /** k(LU2/b;Z)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.U2.b) arg1).n = arg2;
        return;
    }

    /** l(Ln4/k$a;)LU2/a; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.U2.b.p;
                case 1:
                    try {
                        o1 = ((api.U2.b) self).b;
                        o1 = ((api.t7.a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.r0.i.class);
                        o0 = ((api.r0.i) o1).a();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Failed to read the migration receipt";
                    ((api.C3.n) o0).error(o2, o1);
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.U2.b.p;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Migration outcome owed by the receipt: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.n) o1).info(o2);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = 1;
                    arg1 = ((api.U2.b) self).p(iA1, i0);
                    block = 9; continue;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = ((api.U2.b) self).p(iA1, iA1);
                    block = 9; continue;
                case 8:
                    arg1 = ((api.U2.b) self).w();
                case 9:
                    return arg1;
            }
        }
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U2.b) self).k;
        return i0;
    }

    /** n()LU2/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U2.b) self).j;
        return o0;
    }

    /** o()Lg5/l; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U2.b) self).i;
        return o0;
    }

    /** p(ZZ)LU2/a; */
    public static Object p(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        i0 = 1;
        ((api.U2.b) self).m = i0;
        ((api.U2.b) self).n = arg2;
        oA2 = api.U2.a$c.$allocate();
        ((api.U2.a$c) oA2).$init(arg1);
        return oA2;
    }

    /** q(LN0/k;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U2.b) self).m;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.U2.b) self).r(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.U2.b) self).s(arg1);
                case 3:
                    return iA1;
            }
        }
    }

    /** r(LN0/k;)Z */
    public static int r(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.N0.k$k ? 1 : 0);
        return iA1;
    }

    /** s(LN0/k;)Z */
    public static int s(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.N0.k$t ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 15; continue;
                case 2:
                    i0 = (arg1 instanceof api.N0.k$k ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 15; continue;
                case 4:
                    i0 = (arg1 instanceof api.N0.k$d ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 15; continue;
                case 6:
                    i0 = (arg1 instanceof api.N0.k$i ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    i0 = (arg1 instanceof api.N0.k$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 15; continue;
                case 10:
                    i0 = (arg1 instanceof api.N0.k$c ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    block = 15; continue;
                case 12:
                    i0 = (arg1 instanceof api.N0.k$a ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = (arg1 instanceof api.N0.k$j ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA1 = 1;
                    block = 28; continue;
                case 16:
                    i0 = (arg1 instanceof api.N0.k$s ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    i0 = (arg1 instanceof api.N0.k$f ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    block = 27; continue;
                case 20:
                    i0 = (arg1 instanceof api.N0.k$e ? 1 : 0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 27; continue;
                case 22:
                    i0 = (arg1 instanceof api.N0.k$n ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i0 = (arg1 instanceof api.N0.k$o ? 1 : 0);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    iA1 = (arg1 instanceof api.N0.k$p ? 1 : 0);
                    if (iA1 == 0) { block = 29; continue; }
                case 27:
                    iA1 = 0;
                    arg1 = null;
                case 28:
                    return iA1;
                case 29:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t(LU2/a;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.U2.a$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.U2.b) self).m = i0;
                case 2:
                    ((api.U2.b) self).j = arg1;
                    o0 = ((api.U2.b) self).i;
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
        ((api.U2.b) self).k = i0;
        i0 = 0;
        o0 = null;
        ((api.U2.b) self).j = o0;
        o0 = ((api.U2.b) self).l;
        o1 = api.U2.b$b.$allocate();
        ((api.U2.b$b) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.U2.b) self).l;
        o1 = api.U2.b$c.$allocate();
        ((api.U2.b$c) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** w()LU2/a; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U2.b) self).f;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.Y0.c.class);
                    i0 = ((api.Y0.c) o0).d0();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.U2.b.p;
                    o3 = "Trying to start protection on the start-up flow";
                    ((api.C3.n) o0).info(o3);
                    o0 = ((api.U2.b) self).g;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.T0.h.class);
                    api.T0.h$a.a(o0, o2, i1, o2);
                case 2:
                    i0 = ((api.U2.b) self).h;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.U2.b) self).e;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.K0.a.class);
                    i3 = 3;
                    o0 = api.K0.a$b.a(o0, o2, o2, i3, o2);
                    i0 = ((api.U2.b) self).q(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o0 = ((api.U2.b) self).d;
                    o0 = ((api.t7.a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.a1.a.class);
                    i0 = ((api.a1.a) o0).z3();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = api.U2.a$d.a;
                    block = 11; continue;
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.U2.a$e.a;
                    block = 11; continue;
                case 10:
                    o0 = api.U2.a$a.a;
                case 11:
                    return o0;
            }
        }
    }
}
