package lowered.G6;

/** G6.a */
public final class a {
    /** Ljava/util/List; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.F6.a) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 0;
        o1 = null;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.G6.a) self).a = o0;
        return;
    }

    /** A(LF6/l$b;)V */
    public static void A(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.d.$allocate();
        ((api.G6.d) o0).$init();
        o1 = api.e9.s.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** B(LF6/l$b;)V */
    public static void B(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$e.$allocate();
        ((api.G6.a$e) o0).$init();
        o1 = api.e9.t.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** C(LF6/l$b;)V */
    public static void C(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$c.$allocate();
        ((api.G6.a$c) o0).$init();
        o1 = api.e9.u.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** D(LF6/l$b;)V */
    public static void D(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$h.$allocate();
        ((api.G6.a$h) o0).$init();
        o1 = api.e9.v.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** F(LF6/l$b;)V */
    public static void F(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$a.$allocate();
        ((api.G6.a$a) o0).$init();
        o1 = api.e9.x.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** G(LF6/l;Ljava/lang/String;Ljava/lang/String;Le9/r;)V */
    public static void G(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        ((api.F6.l) arg1).g(arg4);
        i0 = ((api.F6.l) arg1).length();
        o1 = ((api.F6.l) arg1).builder();
        i2 = 160;
        o1 = ((api.F6.t) o1).a(i2);
        i3 = 10;
        o1 = ((api.F6.t) o1).a(i3);
        o3 = ((api.F6.l) arg1).l();
        o3 = ((api.F6.g) o3).d();
        arg3 = ((api.L6.a) o3).a(arg2, arg3);
        ((api.F6.t) o1).b(arg3);
        ((api.F6.l) arg1).t();
        arg3 = ((api.F6.l) arg1).builder();
        ((api.F6.t) arg3).a(i2);
        arg3 = api.G6.b.g;
        o1 = ((api.F6.l) arg1).A();
        ((api.F6.o) arg3).d(o1, arg2);
        ((api.F6.l) arg1).z(arg4, i0);
        ((api.F6.l) arg1).s(arg4);
        return;
    }

    /** j(LG6/a;)Ljava/util/List; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.G6.a) arg1).a;
        return arg1;
    }

    /** k(Le9/r;)I */
    public static int k(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.G6.a.z(arg1);
        return iA0;
    }

    /** l(Le9/t;)Z */
    public static int l(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.G6.a.w(arg1);
        return iA0;
    }

    /** m(LF6/l$b;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$j.$allocate();
        ((api.G6.a$j) o0).$init();
        o1 = api.e9.b.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** n(LF6/l$b;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.d.$allocate();
        ((api.G6.d) o0).$init();
        o1 = api.e9.c.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** o(LF6/l$b;)V */
    public static void o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$k.$allocate();
        ((api.G6.a$k) o0).$init();
        o1 = api.e9.d.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** p()LG6/a; */
    public static Object p() throws Throwable {
        Object o0 = null;
        o0 = api.G6.a.$allocate();
        ((api.G6.a) o0).$init();
        return o0;
    }

    /** q(LF6/l$b;)V */
    public static void q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$i.$allocate();
        ((api.G6.a$i) o0).$init();
        o1 = api.e9.f.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** r(LF6/l$b;)V */
    public static void r(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$l.$allocate();
        ((api.G6.a$l) o0).$init();
        o1 = api.e9.g.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** s(LF6/l$b;)V */
    public static void s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$d.$allocate();
        ((api.G6.a$d) o0).$init();
        o1 = api.e9.h.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** t(LF6/l$b;)V */
    public static void t(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$b.$allocate();
        ((api.G6.a$b) o0).$init();
        o1 = api.e9.i.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** u(LF6/l$b;)V */
    public static void u(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$n.$allocate();
        ((api.G6.a$n) o0).$init();
        o1 = api.e9.l.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** v(LF6/l$b;)V */
    public static void v(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$m.$allocate();
        ((api.G6.a$m) o0).$init();
        o1 = api.e9.m.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** w(Le9/t;)Z */
    public static int w(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e9.a) arg1).m();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.e9.r) arg1).f();
                    i0 = (arg1 instanceof api.e9.p ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.e9.p.class);
                    iA0 = ((api.e9.p) arg1).n();
                    return iA0;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** x(LF6/l$b;)V */
    public static void x(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$f.$allocate();
        ((api.G6.a$f) o0).$init();
        o1 = api.e9.n.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** y(LF6/l$b;)V */
    public static void y(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$o.$allocate();
        ((api.G6.a$o) o0).$init();
        o1 = api.e9.q.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** z(Le9/r;)I */
    public static int z(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e9.r) arg1).f();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i1 = (arg1 instanceof api.e9.q ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + 1;
                case 4:
                    arg1 = ((api.e9.r) arg1).f();
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** E(LF6/l$b;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.G6.a$g.$allocate();
        ((api.G6.a$g) o0).$init(self);
        o1 = api.e9.w.class;
        ((api.F6.l$b) arg1).a(o1, o0);
        return;
    }

    /** a(LF6/l$b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.G6.a) self).E(arg1);
        api.G6.a.D(arg1);
        api.G6.a.q(arg1);
        api.G6.a.m(arg1);
        api.G6.a.o(arg1);
        api.G6.a.r(arg1);
        api.G6.a.v(arg1);
        api.G6.a.u(arg1);
        api.G6.a.n(arg1);
        api.G6.a.A(arg1);
        api.G6.a.y(arg1);
        api.G6.a.F(arg1);
        api.G6.a.t(arg1);
        api.G6.a.C(arg1);
        api.G6.a.s(arg1);
        api.G6.a.B(arg1);
        api.G6.a.x(arg1);
        return;
    }

    /** f(LF6/j$a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.H6.b.$allocate();
        ((api.H6.b) o0).$init();
        o1 = api.H6.h.$allocate();
        ((api.H6.h) o1).$init();
        o2 = api.e9.v.class;
        arg1 = ((api.F6.j$a) arg1).a(o2, o1);
        o1 = api.H6.d.$allocate();
        ((api.H6.d) o1).$init();
        o2 = api.e9.f.class;
        arg1 = ((api.F6.j$a) arg1).a(o2, o1);
        o1 = api.H6.a.$allocate();
        ((api.H6.a) o1).$init();
        o2 = api.e9.b.class;
        arg1 = ((api.F6.j$a) arg1).a(o2, o1);
        o1 = api.H6.c.$allocate();
        ((api.H6.c) o1).$init();
        o2 = api.e9.d.class;
        arg1 = ((api.F6.j$a) arg1).a(o2, o1);
        o1 = api.e9.g.class;
        arg1 = ((api.F6.j$a) arg1).a(o1, o0);
        o1 = api.e9.m.class;
        arg1 = ((api.F6.j$a) arg1).a(o1, o0);
        o0 = api.H6.g.$allocate();
        ((api.H6.g) o0).$init();
        o1 = api.e9.q.class;
        arg1 = ((api.F6.j$a) arg1).a(o1, o0);
        o0 = api.H6.e.$allocate();
        ((api.H6.e) o0).$init();
        o1 = api.e9.i.class;
        arg1 = ((api.F6.j$a) arg1).a(o1, o0);
        o0 = api.H6.f.$allocate();
        ((api.H6.f) o0).$init();
        o1 = api.e9.n.class;
        arg1 = ((api.F6.j$a) arg1).a(o1, o0);
        o0 = api.H6.i.$allocate();
        ((api.H6.i) o0).$init();
        o1 = api.e9.x.class;
        ((api.F6.j$a) arg1).a(o1, o0);
        return;
    }
}
