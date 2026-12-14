package lowered.O5;

/** O5.a */
public final class a {
    /** Ljava/util/List; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.N5.a) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.O5.a) self).a = o0;
        return;
    }

    /** A(LN5/l$b;)V */
    public static void A(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.d.$allocate();
        ((api.O5.d) o0).$init();
        o1 = api.m8.s.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** B(LN5/l$b;)V */
    public static void B(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$e.$allocate();
        ((api.O5.a$e) o0).$init();
        o1 = api.m8.t.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** C(LN5/l$b;)V */
    public static void C(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$c.$allocate();
        ((api.O5.a$c) o0).$init();
        o1 = api.m8.u.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** D(LN5/l$b;)V */
    public static void D(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$h.$allocate();
        ((api.O5.a$h) o0).$init();
        o1 = api.m8.v.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** F(LN5/l$b;)V */
    public static void F(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$a.$allocate();
        ((api.O5.a$a) o0).$init();
        o1 = api.m8.x.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** G(LN5/l;Ljava/lang/String;Ljava/lang/String;Lm8/r;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        ((api.N5.l) arg1).w(arg4);
        i0 = ((api.N5.l) arg1).length();
        o1 = ((api.N5.l) arg1).builder();
        i2 = 160;
        o1 = ((api.N5.t) o1).a(i2);
        i3 = 10;
        o1 = ((api.N5.t) o1).a(i3);
        o3 = ((api.N5.l) arg1).p();
        o3 = ((api.N5.g) o3).d();
        arg3 = ((api.T5.a) o3).a(arg2, arg3);
        ((api.N5.t) o1).b(arg3);
        ((api.N5.l) arg1).v();
        arg3 = ((api.N5.l) arg1).builder();
        ((api.N5.t) arg3).a(i2);
        arg3 = api.O5.b.g;
        o1 = ((api.N5.l) arg1).D();
        ((api.N5.o) arg3).d(o1, arg2);
        ((api.N5.l) arg1).C(arg4, i0);
        ((api.N5.l) arg1).s(arg4);
        return;
    }

    /** j(LO5/a;)Ljava/util/List; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.O5.a) arg1).a;
        return arg1;
    }

    /** k(Lm8/r;)I */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O5.a.z(arg1);
        return iA0;
    }

    /** l(Lm8/t;)Z */
    public static int l(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.O5.a.w(arg1);
        return iA0;
    }

    /** m(LN5/l$b;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$j.$allocate();
        ((api.O5.a$j) o0).$init();
        o1 = api.m8.b.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** n(LN5/l$b;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.d.$allocate();
        ((api.O5.d) o0).$init();
        o1 = api.m8.c.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** o(LN5/l$b;)V */
    public static void o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$k.$allocate();
        ((api.O5.a$k) o0).$init();
        o1 = api.m8.d.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** p()LO5/a; */
    public static Object p() throws Throwable {
        Object o0 = null;
        o0 = api.O5.a.$allocate();
        ((api.O5.a) o0).$init();
        return o0;
    }

    /** q(LN5/l$b;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$i.$allocate();
        ((api.O5.a$i) o0).$init();
        o1 = api.m8.f.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** r(LN5/l$b;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$l.$allocate();
        ((api.O5.a$l) o0).$init();
        o1 = api.m8.g.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** s(LN5/l$b;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$d.$allocate();
        ((api.O5.a$d) o0).$init();
        o1 = api.m8.h.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** t(LN5/l$b;)V */
    public static void t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$b.$allocate();
        ((api.O5.a$b) o0).$init();
        o1 = api.m8.i.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** u(LN5/l$b;)V */
    public static void u(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$n.$allocate();
        ((api.O5.a$n) o0).$init();
        o1 = api.m8.l.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** v(LN5/l$b;)V */
    public static void v(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$m.$allocate();
        ((api.O5.a$m) o0).$init();
        o1 = api.m8.m.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** w(Lm8/t;)Z */
    public static int w(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m8.a) arg1).m();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.m8.r) arg1).f();
                    i0 = (arg1 instanceof api.m8.p ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.m8.p.class);
                    iA0 = ((api.m8.p) arg1).n();
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** x(LN5/l$b;)V */
    public static void x(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$f.$allocate();
        ((api.O5.a$f) o0).$init();
        o1 = api.m8.n.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** y(LN5/l$b;)V */
    public static void y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$o.$allocate();
        ((api.O5.a$o) o0).$init();
        o1 = api.m8.q.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** z(Lm8/r;)I */
    public static int z(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m8.r) arg1).f();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i1 = (arg1 instanceof api.m8.q ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    arg1 = ((api.m8.r) arg1).f();
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** E(LN5/l$b;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.O5.a$g.$allocate();
        ((api.O5.a$g) o0).$init(self);
        o1 = api.m8.w.class;
        ((api.N5.l$b) arg1).a(o1, o0);
        return;
    }

    /** a(LN5/j$a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.P5.b.$allocate();
        ((api.P5.b) o0).$init();
        o1 = api.P5.h.$allocate();
        ((api.P5.h) o1).$init();
        o2 = api.m8.v.class;
        arg1 = ((api.N5.j$a) arg1).a(o2, o1);
        o1 = api.P5.d.$allocate();
        ((api.P5.d) o1).$init();
        o2 = api.m8.f.class;
        arg1 = ((api.N5.j$a) arg1).a(o2, o1);
        o1 = api.P5.a.$allocate();
        ((api.P5.a) o1).$init();
        o2 = api.m8.b.class;
        arg1 = ((api.N5.j$a) arg1).a(o2, o1);
        o1 = api.P5.c.$allocate();
        ((api.P5.c) o1).$init();
        o2 = api.m8.d.class;
        arg1 = ((api.N5.j$a) arg1).a(o2, o1);
        o1 = api.m8.g.class;
        arg1 = ((api.N5.j$a) arg1).a(o1, o0);
        o1 = api.m8.m.class;
        arg1 = ((api.N5.j$a) arg1).a(o1, o0);
        o0 = api.P5.g.$allocate();
        ((api.P5.g) o0).$init();
        o1 = api.m8.q.class;
        arg1 = ((api.N5.j$a) arg1).a(o1, o0);
        o0 = api.P5.e.$allocate();
        ((api.P5.e) o0).$init();
        o1 = api.m8.i.class;
        arg1 = ((api.N5.j$a) arg1).a(o1, o0);
        o0 = api.P5.f.$allocate();
        ((api.P5.f) o0).$init();
        o1 = api.m8.n.class;
        arg1 = ((api.N5.j$a) arg1).a(o1, o0);
        o0 = api.P5.i.$allocate();
        ((api.P5.i) o0).$init();
        o1 = api.m8.x.class;
        ((api.N5.j$a) arg1).a(o1, o0);
        return;
    }

    /** f(LN5/l$b;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.O5.a) self).E(arg1);
        api.O5.a.D(arg1);
        api.O5.a.q(arg1);
        api.O5.a.m(arg1);
        api.O5.a.o(arg1);
        api.O5.a.r(arg1);
        api.O5.a.v(arg1);
        api.O5.a.u(arg1);
        api.O5.a.n(arg1);
        api.O5.a.A(arg1);
        api.O5.a.y(arg1);
        api.O5.a.F(arg1);
        api.O5.a.t(arg1);
        api.O5.a.C(arg1);
        api.O5.a.s(arg1);
        api.O5.a.B(arg1);
        api.O5.a.x(arg1);
        return;
    }
}
