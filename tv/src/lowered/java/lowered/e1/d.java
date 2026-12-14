package lowered.e1;

/** e1.d */
public final class d {
    /** Le1/d$b; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lp2/M; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e1.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e1.d$b) o0).$init(o1);
        api.e1.d.d = o0;
        o0 = api.F2.q.a;
        o1 = api.e1.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.e1.d.e = o0;
        return;
    }

    /** <init>(Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.P2.c) self).$init$2(arg2);
        ((api.e1.d) self).c = arg2;
        o6 = api.e1.d$a.$allocate();
        ((api.e1.d$a) o6).$init(self);
        arg2 = api.f.a.class;
        o2 = api.kotlin.jvm.internal.G.b(arg2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = arg1;
        ((api.p2.e) o1).c(o2, i3, i4, i5, o6);
        return;
    }

    /** d()LF2/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.e1.d.e;
        return o0;
    }

    /** e(Le1/d;Lf/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.e1.d) arg1).g(arg2);
        return;
    }

    /** f(Le1/d;Ljava/util/List;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.e1.d) arg1).h(arg2);
        return;
    }

    /** g(Lf/a;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        o0 = ((api.e1.d) self).c;
        o0 = ((api.p2.M) o0).getBackground();
        o1 = api.e1.d$c.$allocate();
        ((api.e1.d$c) o1).$init(self, arg1);
        l2 = 5000L;
        ((api.p2.O) o0).d(l2, o1);
        return;
    }

    /** h(Ljava/util/List;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.e1.d$d.$allocate();
                    ((api.e1.d$d) o1).$init(o0);
                    ((api.P2.c) self).c(o0, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
