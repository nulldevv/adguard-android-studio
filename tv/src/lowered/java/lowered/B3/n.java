package lowered.B3;

/** B3.n */
public abstract class n {
    /** LB3/n$a; */
    public static Object h;
    /** LF2/a; */
    public static Object i;
    /** Lz3/e; */
    public Object a;
    /** Landroid/content/Context; */
    public Object b;
    public boolean c;
    /** Ljava/util/ArrayList; */
    public Object d;
    public boolean e;
    public boolean f;
    public volatile boolean g;

    /** f()I */
    public abstract int f();

    /** o(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V */
    public abstract void o(Object arg1, Object arg2, Object arg3, Object arg4);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.B3.n$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B3.n$a) o0).$init(o1);
        api.B3.n.h = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.B3.n.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.B3.n.i = o0;
        return;
    }

    /** <init>(Lz3/e;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.B3.n) self).a = arg1;
        ((api.B3.n) self).b = arg2;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.B3.n) self).d = arg1;
        return;
    }

    /** a()LF2/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.B3.n.i;
        return o0;
    }

    /** e()LF2/a; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.B3.n.h;
        o0 = ((api.B3.n$a) o0).a();
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.n) self).f;
        return i0;
    }

    /** c()Ljava/util/ArrayList; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B3.n) self).d;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.n) self).c;
        return i0;
    }

    /** g()Lz3/c$a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** h()Lz3/c$b; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** i()Lz3/c$c; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** j()Lz3/c$d; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** k()Lz3/c$e; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.n) self).e;
        return i0;
    }

    /** m(LB3/q;Landroid/view/ViewGroup;ILz3/b;)V */
    public static void m(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        oA3 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, oA3);
        oA3 = "rootView";
        api.kotlin.jvm.internal.p.f(arg2, oA3);
        arg2 = "dialogInterface";
        api.kotlin.jvm.internal.p.f(arg4, arg2);
        ((api.B3.q) arg1).c();
        ((api.B3.q) arg1).d();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** n(LB3/v;Landroid/view/ViewGroup;I)V */
    public static void n(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "rootView";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i3 = ((api.B3.v) arg1).c();
                    o0 = ((api.B3.v) arg1).d();
                    o4 = ((api.e4.c) o0).f();
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg2;
                    i2 = arg3;
                    arg2 = api.z3.h.e(o1, i2, i3, o4, i5, i6, o7);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.B3.x) arg1).a();
                    api.z3.h.g(arg2, arg3);
                    iA1 = ((api.B3.v) arg1).c();
                    api.T3.a.c(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.n) self).g;
        return i0;
    }
}
