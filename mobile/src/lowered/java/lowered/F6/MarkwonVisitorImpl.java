package lowered.F6;

/** MarkwonVisitorImpl.java (F6.n) */
public final class MarkwonVisitorImpl {
    /** LF6/g; */
    public Object a;
    /** LF6/q; */
    public Object b;
    /** LF6/t; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;
    /** LF6/l$a; */
    public Object e;

    /** <init>(LF6/g;LF6/q;LF6/t;Ljava/util/Map;LF6/l$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.F6.MarkwonVisitorImpl) self).a = arg1;
        ((api.F6.MarkwonVisitorImpl) self).b = arg2;
        ((api.F6.MarkwonVisitorImpl) self).c = arg3;
        ((api.F6.MarkwonVisitorImpl) self).d = arg4;
        ((api.F6.MarkwonVisitorImpl) self).e = arg5;
        return;
    }

    /** A()LF6/q; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F6.MarkwonVisitorImpl) self).b;
        return o0;
    }

    /** B(Le9/e;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** C(Le9/f;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** D(Le9/k;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** E(Le9/r;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e9.Node) arg1).c();
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.e9.Node) arg1).e();
                    ((api.e9.Node) arg1).a(self);
                    arg1 = o0;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** F(Ljava/lang/Class;I)V */
    public static void F(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F6.MarkwonVisitorImpl) self).a;
                    o0 = ((api.F6.MarkwonConfiguration) o0).c();
                    arg1 = ((api.F6.MarkwonSpansFactory) o0).get(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.F6.MarkwonVisitorImpl) self).a;
                    o1 = ((api.F6.MarkwonVisitorImpl) self).b;
                    arg1 = ((api.F6.SpanFactory) arg1).a(o0, o1);
                    ((api.F6.MarkwonVisitorImpl) self).d(arg2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** G(Le9/r;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F6.MarkwonVisitorImpl) self).d;
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.F6.MarkwonVisitor$c.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.F6.MarkwonVisitor$c) o0).a(self, arg1);
                    block = 3; continue;
                case 2:
                    ((api.F6.MarkwonVisitorImpl) self).E(arg1);
                case 3:
                    return;
            }
        }
    }

    /** a(Le9/v;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** b(Le9/o;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** builder()LF6/t; */
    public static Object builder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F6.MarkwonVisitorImpl) self).c;
        return o0;
    }

    /** c(Le9/w;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** d(ILjava/lang/Object;)V */
    public static void d(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.F6.MarkwonVisitorImpl) self).c;
        i1 = ((api.F6.SpannableBuilder) o0).length();
        api.F6.SpannableBuilder.j(o0, arg2, arg1, i1);
        return;
    }

    /** e(Le9/g;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** f(Le9/i;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** g(Le9/r;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.F6.MarkwonVisitorImpl) self).e;
        ((api.F6.MarkwonVisitor$a) o0).a(self, arg1);
        return;
    }

    /** h(Le9/q;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** i(Le9/c;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** j(Le9/l;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** k(Le9/n;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** l()LF6/g; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F6.MarkwonVisitorImpl) self).a;
        return o0;
    }

    /** length()I */
    public static int length(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.F6.MarkwonVisitorImpl) self).c;
        i0 = ((api.F6.SpannableBuilder) o0).length();
        return i0;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.F6.MarkwonVisitorImpl) self).c;
        i1 = 10;
        ((api.F6.SpannableBuilder) o0).a(i1);
        return;
    }

    /** n(Le9/d;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** o(Le9/x;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** p(Le9/t;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** q(Le9/h;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** r(Le9/j;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** s(Le9/r;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.F6.MarkwonVisitorImpl) self).e;
        ((api.F6.MarkwonVisitor$a) o0).b(self, arg1);
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F6.MarkwonVisitorImpl) self).c;
                    i0 = ((api.F6.SpannableBuilder) o0).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.F6.MarkwonVisitorImpl) self).c;
                    i0 = ((api.F6.SpannableBuilder) o0).h();
                    i1 = 10;
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.F6.MarkwonVisitorImpl) self).c;
                    ((api.F6.SpannableBuilder) o0).a(i1);
                case 3:
                    return;
            }
        }
    }

    /** u(Le9/b;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** v(Le9/u;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** w(Le9/s;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** x(Le9/r;)Z */
    public static int x(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.e9.Node) arg1).e();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** y(Le9/m;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        ((api.F6.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** z(Le9/r;I)V */
    public static void z(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        ((api.F6.MarkwonVisitorImpl) self).F(arg1, arg2);
        return;
    }
}
