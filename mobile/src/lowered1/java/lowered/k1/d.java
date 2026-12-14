package lowered.k1;

/** k1.d */
public final class d {
    /** Lk1/d$b; */
    public static Object d;
    /** LC3/n; */
    public static Object e;
    /** Lm3/N; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k1.d$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k1.d$b) o0).$init(o1);
        api.k1.d.d = o0;
        o0 = api.C3.q.a;
        o1 = api.k1.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.k1.d.e = o0;
        return;
    }

    /** <init>(Lm3/e;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = "bus";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.M3.c) self).$init$2(arg2);
        ((api.k1.d) self).c = arg2;
        o6 = api.k1.d$a.$allocate();
        ((api.k1.d$a) o6).$init(self);
        arg2 = api.f.a.class;
        o2 = api.kotlin.jvm.internal.H.b(arg2);
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 1;
        o1 = arg1;
        ((api.m3.e) o1).b(o2, i3, i4, i5, o6);
        return;
    }

    /** d()LC3/n; */
    public static Object d() throws Throwable {
        Object o0 = null;
        o0 = api.k1.d.e;
        return o0;
    }

    /** e(Lk1/d;Lf/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        ((api.k1.d) arg1).g(arg2);
        return;
    }

    /** f(Lk1/d;Ljava/util/List;)V */
    public static void f(Object arg1, Object arg2) throws Throwable {
        ((api.k1.d) arg1).h(arg2);
        return;
    }

    /** g(Lf/a;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        o0 = ((api.k1.d) self).c;
        o0 = ((api.m3.N) o0).getBackground();
        o1 = api.k1.d$c.$allocate();
        ((api.k1.d$c) o1).$init(self, arg1);
        l2 = 5000L;
        ((api.m3.P) o0).a(l2, o1);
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
                    o1 = api.k1.d$d.$allocate();
                    ((api.k1.d$d) o1).$init(o0);
                    ((api.M3.c) self).c(o0, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
