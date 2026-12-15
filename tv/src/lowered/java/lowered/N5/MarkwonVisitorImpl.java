package lowered.N5;

/** MarkwonVisitorImpl.java (N5.n) */
public final class MarkwonVisitorImpl {
    /** LN5/g; */
    public Object a;
    /** LN5/q; */
    public Object b;
    /** LN5/t; */
    public Object c;
    /** Ljava/util/Map; */
    public Object d;
    /** LN5/l$a; */
    public Object e;

    /** <init>(LN5/g;LN5/q;LN5/t;Ljava/util/Map;LN5/l$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.N5.MarkwonVisitorImpl) self).a = arg1;
        ((api.N5.MarkwonVisitorImpl) self).b = arg2;
        ((api.N5.MarkwonVisitorImpl) self).c = arg3;
        ((api.N5.MarkwonVisitorImpl) self).d = arg4;
        ((api.N5.MarkwonVisitorImpl) self).e = arg5;
        return;
    }

    /** A(Lm8/s;)V */
    public static void A(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** B(Lm8/f;)V */
    public static void B(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** C(Lm8/r;I)V */
    public static void C(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        ((api.N5.MarkwonVisitorImpl) self).F(arg1, arg2);
        return;
    }

    /** D()LN5/q; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.MarkwonVisitorImpl) self).b;
        return o0;
    }

    /** E(Lm8/e;)V */
    public static void E(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** F(Ljava/lang/Class;I)V */
    public static void F(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.MarkwonVisitorImpl) self).a;
                    o0 = ((api.N5.MarkwonConfiguration) o0).c();
                    arg1 = ((api.N5.MarkwonSpansFactory) o0).get(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.N5.MarkwonVisitorImpl) self).a;
                    o1 = ((api.N5.MarkwonVisitorImpl) self).b;
                    arg1 = ((api.N5.SpanFactory) arg1).a(o0, o1);
                    ((api.N5.MarkwonVisitorImpl) self).e(arg2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** G(Lm8/r;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.MarkwonVisitorImpl) self).d;
                    o1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.N5.MarkwonVisitor$c.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.N5.MarkwonVisitor$c) o0).a(self, arg1);
                    block = 3; continue;
                case 2:
                    ((api.N5.MarkwonVisitorImpl) self).g(arg1);
                case 3:
                    return;
            }
        }
    }

    /** a(Lm8/k;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** b(Lm8/c;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** builder()LN5/t; */
    public static Object builder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.MarkwonVisitorImpl) self).c;
        return o0;
    }

    /** c(Lm8/o;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** d(Lm8/l;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** e(ILjava/lang/Object;)V */
    public static void e(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.N5.MarkwonVisitorImpl) self).c;
        i1 = ((api.N5.SpannableBuilder) o0).length();
        api.N5.SpannableBuilder.j(o0, arg2, arg1, i1);
        return;
    }

    /** f(Lm8/v;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** g(Lm8/r;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m8.Node) arg1).c();
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.m8.Node) arg1).e();
                    ((api.m8.Node) arg1).a(self);
                    arg1 = o0;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** h(Lm8/g;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** i(Lm8/x;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** j(Lm8/d;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** k(Lm8/t;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** l(Lm8/j;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** length()I */
    public static int length(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.N5.MarkwonVisitorImpl) self).c;
        i0 = ((api.N5.SpannableBuilder) o0).length();
        return i0;
    }

    /** m(Lm8/r;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.m8.Node) arg1).e();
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

    /** n(Lm8/q;)V */
    public static void n(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** o(Lm8/u;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** p()LN5/g; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.MarkwonVisitorImpl) self).a;
        return o0;
    }

    /** q()V */
    public static void q(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.N5.MarkwonVisitorImpl) self).c;
        i1 = 10;
        ((api.N5.SpannableBuilder) o0).a(i1);
        return;
    }

    /** r(Lm8/h;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** s(Lm8/r;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.MarkwonVisitorImpl) self).e;
        ((api.N5.MarkwonVisitor$a) o0).a(self, arg1);
        return;
    }

    /** t(Lm8/m;)V */
    public static void t(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** u(Lm8/w;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.MarkwonVisitorImpl) self).c;
                    i0 = ((api.N5.SpannableBuilder) o0).length();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.N5.MarkwonVisitorImpl) self).c;
                    i0 = ((api.N5.SpannableBuilder) o0).h();
                    i1 = 10;
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.N5.MarkwonVisitorImpl) self).c;
                    ((api.N5.SpannableBuilder) o0).a(i1);
                case 3:
                    return;
            }
        }
    }

    /** w(Lm8/r;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.MarkwonVisitorImpl) self).e;
        ((api.N5.MarkwonVisitor$a) o0).b(self, arg1);
        return;
    }

    /** x(Lm8/i;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** y(Lm8/b;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }

    /** z(Lm8/n;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        ((api.N5.MarkwonVisitorImpl) self).G(arg1);
        return;
    }
}
