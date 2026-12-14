package lowered.I2;

/** I2.L */
public final class L {
    /** Lm0/b; */
    public Object a;
    /** Lp0/a; */
    public Object b;
    /** LJ/i; */
    public Object c;
    /** Lg5/l; */
    public Object d;
    /** Lm3/L; */
    public Object e;
    /** LC5/b; */
    public Object f;

    /** <init>(Lm0/b;Lp0/a;LJ/i;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0, iA3 = 0;
        o0 = "importSettingsManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "localizationManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.I2.L) self).a = arg1;
        ((api.I2.L) self).b = arg2;
        ((api.I2.L) self).c = arg3;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.L) self).d = arg1;
        arg1 = "import-settings-by-link-vm";
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.I2.L) self).e = arg1;
        arg1 = api.C5.b.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.C5.b) arg1).$init(arg2, iA3, arg2);
        ((api.I2.L) self).f = arg1;
        return;
    }

    /** a(LI2/L;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.L) arg1).g();
        return iA0;
    }

    /** b(LI2/L;)LC5/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.I2.L) arg1).f;
        return arg1;
    }

    /** c(LI2/L;)Lm0/b; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.I2.L) arg1).a;
        return arg1;
    }

    /** d(LI2/L;LI2/L$f;Lm0/a;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.I2.L) arg1).k(arg2, arg3);
        return;
    }

    /** i(Ljava/util/Collection;)Ljava/util/List; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.p1.d.class);
                    o2 = ((api.I2.L) self).b;
                    i3 = ((api.p1.d) o1).b();
                    o2 = ((api.p0.a) o2).P0(i3);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.q1.a) o2).b();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.p1.d) o1).a();
                    o2 = ((api.p1.a) o1).h();
                case 6:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** e(Lm0/a;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "dataToImport";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.I2.L) self).e;
        o1 = api.I2.L$g.$allocate();
        ((api.I2.L$g) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.L) self).e;
        o1 = api.I2.L$h.$allocate();
        ((api.I2.L$h) o1).$init(self);
        o0 = api.m3.Q.a(o0, o1);
        o0 = ((api.m3.s) o0).c();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I2.L) self).c;
        o0 = ((api.J.i) o0).B4();
        i0 = ((api.J.l) o0).d();
        return i0;
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.L) self).e;
        o1 = api.I2.L$i.$allocate();
        ((api.I2.L$i) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** j()Lg5/l; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.L) self).d;
        return o0;
    }

    /** k(LI2/L$f;Lm0/a;)V */
    public static void k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).l();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.I2.L$d$g.$allocate();
                    o3 = ((api.I2.L) self).i(o0);
                    ((api.I2.L$d$g) o2).$init(o0, o3);
                    block = 3; continue;
                case 2:
                    o2 = o1;
                case 3:
                    ((api.I2.L$f) arg1).E(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).f();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = api.I2.L$d$e.$allocate();
                    ((api.I2.L$d$e) o2).$init(o0);
                    block = 6; continue;
                case 5:
                    o2 = o1;
                case 6:
                    ((api.I2.L$f) arg1).C(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).w();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$z.$allocate();
                    ((api.I2.L$d$z) o2).$init(i0);
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    ((api.I2.L$f) arg1).X(o2);
                    o0 = ((api.m0.a) arg2).a();
                    o0 = ((api.y.g) o0).d();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o2 = api.I2.L$d$n.$allocate();
                    ((api.I2.L$d$n) o2).$init(o0);
                    block = 12; continue;
                case 11:
                    o2 = o1;
                case 12:
                    ((api.I2.L$f) arg1).L(o2);
                    o0 = ((api.m0.a) arg2).a();
                    o0 = ((api.y.g) o0).b();
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o2 = api.I2.L$d$k.$allocate();
                    ((api.I2.L$d$k) o2).$init(o0);
                    block = 15; continue;
                case 14:
                    o2 = o1;
                case 15:
                    ((api.I2.L$f) arg1).I(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).e();
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$d.$allocate();
                    ((api.I2.L$d$d) o2).$init(i0);
                    block = 18; continue;
                case 17:
                    o2 = o1;
                case 18:
                    ((api.I2.L$f) arg1).B(o2);
                    o0 = ((api.m0.a) arg2).a();
                    o0 = ((api.y.g) o0).e();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    l2 = ((api.java.lang.Number) o0).longValue();
                    o0 = api.I2.L$d$m.$allocate();
                    ((api.I2.L$d$m) o0).$init(l2);
                    block = 21; continue;
                case 20:
                    o0 = o1;
                case 21:
                    ((api.I2.L$f) arg1).K(o0);
                    o0 = ((api.m0.a) arg2).a();
                    o0 = ((api.y.g) o0).f();
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o2 = api.I2.L$d$j.$allocate();
                    ((api.I2.L$d$j) o2).$init(o0);
                    block = 24; continue;
                case 23:
                    o2 = o1;
                case 24:
                    ((api.I2.L$f) arg1).H(o2);
                    o0 = ((api.m0.a) arg2).a();
                    o0 = ((api.y.g) o0).c();
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$l.$allocate();
                    ((api.I2.L$d$l) o2).$init(i0);
                    block = 27; continue;
                case 26:
                    o2 = o1;
                case 27:
                    ((api.I2.L$f) arg1).J(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).r();
                    if (o0 == null) { block = 29; continue; }
                case 28:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$v.$allocate();
                    ((api.I2.L$d$v) o2).$init(i0);
                    block = 30; continue;
                case 29:
                    o2 = o1;
                case 30:
                    ((api.I2.L$f) arg1).T(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).p();
                    if (o0 == null) { block = 32; continue; }
                case 31:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$s.$allocate();
                    ((api.I2.L$d$s) o2).$init(i0);
                    block = 33; continue;
                case 32:
                    o2 = o1;
                case 33:
                    ((api.I2.L$f) arg1).Q(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).v();
                    if (o0 == null) { block = 35; continue; }
                case 34:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$y.$allocate();
                    ((api.I2.L$d$y) o2).$init(i0);
                    block = 36; continue;
                case 35:
                    o2 = o1;
                case 36:
                    ((api.I2.L$f) arg1).W(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).s();
                    if (o0 == null) { block = 38; continue; }
                case 37:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$w.$allocate();
                    ((api.I2.L$d$w) o2).$init(i0);
                    block = 39; continue;
                case 38:
                    o2 = o1;
                case 39:
                    ((api.I2.L$f) arg1).U(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).k();
                    if (o0 == null) { block = 41; continue; }
                case 40:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$i.$allocate();
                    ((api.I2.L$d$i) o2).$init(i0);
                    block = 42; continue;
                case 41:
                    o2 = o1;
                case 42:
                    ((api.I2.L$f) arg1).G(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).m();
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.I2.L$d$p.$allocate();
                    ((api.I2.L$d$p) o2).$init(i0);
                    block = 45; continue;
                case 44:
                    o2 = o1;
                case 45:
                    ((api.I2.L$f) arg1).N(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).j();
                    if (o0 == null) { block = 47; continue; }
                case 46:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$h.$allocate();
                    ((api.I2.L$d$h) o2).$init(i0);
                    block = 48; continue;
                case 47:
                    o2 = o1;
                case 48:
                    ((api.I2.L$f) arg1).F(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).y();
                    if (o0 == null) { block = 50; continue; }
                case 49:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.I2.L$d$A.$allocate();
                    ((api.I2.L$d$A) o2).$init(i0);
                    block = 51; continue;
                case 50:
                    o2 = o1;
                case 51:
                    ((api.I2.L$f) arg1).Y(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).d();
                    if (o0 == null) { block = 53; continue; }
                case 52:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$c.$allocate();
                    ((api.I2.L$d$c) o2).$init(i0);
                    block = 54; continue;
                case 53:
                    o2 = o1;
                case 54:
                    ((api.I2.L$f) arg1).A(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).b();
                    if (o0 == null) { block = 56; continue; }
                case 55:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$b.$allocate();
                    ((api.I2.L$d$b) o2).$init(i0);
                    block = 57; continue;
                case 56:
                    o2 = o1;
                case 57:
                    ((api.I2.L$f) arg1).z(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).a();
                    if (o0 == null) { block = 59; continue; }
                case 58:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$a.$allocate();
                    ((api.I2.L$d$a) o2).$init(i0);
                    block = 60; continue;
                case 59:
                    o2 = o1;
                case 60:
                    ((api.I2.L$f) arg1).y(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).o();
                    if (o0 == null) { block = 62; continue; }
                case 61:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$r.$allocate();
                    ((api.I2.L$d$r) o2).$init(i0);
                    block = 63; continue;
                case 62:
                    o2 = o1;
                case 63:
                    ((api.I2.L$f) arg1).P(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).h();
                    if (o0 == null) { block = 65; continue; }
                case 64:
                    o2 = api.I2.L$d$f.$allocate();
                    ((api.I2.L$d$f) o2).$init(o0);
                    block = 66; continue;
                case 65:
                    o2 = o1;
                case 66:
                    ((api.I2.L$f) arg1).D(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).q();
                    if (o0 == null) { block = 68; continue; }
                case 67:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$t.$allocate();
                    ((api.I2.L$d$t) o2).$init(i0);
                    block = 69; continue;
                case 68:
                    o2 = o1;
                case 69:
                    ((api.I2.L$f) arg1).R(o2);
                    o0 = ((api.m0.a) arg2).c();
                    o0 = ((api.D.h) o0).n();
                    if (o0 == null) { block = 71; continue; }
                case 70:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$q.$allocate();
                    ((api.I2.L$d$q) o2).$init(i0);
                    block = 72; continue;
                case 71:
                    o2 = o1;
                case 72:
                    ((api.I2.L$f) arg1).O(o2);
                    o0 = ((api.m0.a) arg2).b();
                    o0 = ((api.C.i) o0).b();
                    if (o0 == null) { block = 74; continue; }
                case 73:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o2 = api.I2.L$d$o.$allocate();
                    o3 = ((api.m0.a) arg2).b();
                    o3 = ((api.C.i) o3).a();
                    ((api.I2.L$d$o) o2).$init(i0, o3);
                    block = 75; continue;
                case 74:
                    o2 = o1;
                case 75:
                    ((api.I2.L$f) arg1).M(o2);
                    o0 = ((api.m0.a) arg2).e();
                    o0 = ((api.Y0.b) o0).b();
                    if (o0 == null) { block = 77; continue; }
                case 76:
                    o2 = api.I2.L$d$x.$allocate();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.I2.L$d$x) o2).$init(o0);
                    block = 78; continue;
                case 77:
                    o2 = o1;
                case 78:
                    ((api.I2.L$f) arg1).V(o2);
                    arg2 = ((api.m0.a) arg2).d();
                    arg2 = ((api.J.k) arg2).a();
                    if (arg2 == null) { block = 80; continue; }
                case 79:
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    o1 = api.I2.L$d$u.$allocate();
                    ((api.I2.L$d$u) o1).$init(iA2);
                case 80:
                    ((api.I2.L$f) arg1).S(o1);
                    return;
            }
        }
    }

    /** l(Ljava/util/Map;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.L) self).e;
        o1 = api.I2.L$j.$allocate();
        ((api.I2.L$j) o1).$init(arg1, self);
        ((api.m3.P) o0).d(o1);
        return;
    }
}
