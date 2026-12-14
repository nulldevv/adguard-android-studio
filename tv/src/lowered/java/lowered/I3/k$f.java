package lowered.I3;

/** I3.k$f */
public final class k$f {
    /** LE3/b; */
    public Object e;
    /** LI3/k; */
    public Object i;
    /** Landroid/content/Context; */
    public Object j;
    public long k;

    /** <init>(LE3/b;LI3/k;Landroid/content/Context;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        int iA1 = 0;
        ((api.I3.k$f) self).e = arg1;
        ((api.I3.k$f) self).i = arg2;
        ((api.I3.k$f) self).j = arg3;
        ((api.I3.k$f) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I3.k$f) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i3 = 0, i4 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.k$f) self).e;
                    o1 = ((api.I3.k$f) self).i;
                    o2 = ((api.I3.k$f) self).j;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.E3.a.class);
                    o4 = api.I3.k.m(o1, o4, o2);
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I3.k$f) self).i;
                    l5 = ((api.I3.k$f) self).k;
                    api.I3.k.t(o0, o3);
                    o1 = api.I3.k.n(o0);
                    o2 = api.I3.i.$allocate();
                    o3 = api.I3.k.p(o0);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = "inflaters";
                    api.kotlin.jvm.internal.p.w(o3);
                    i3 = 0;
                    o3 = null;
                case 5:
                    o7 = o3;
                    o8 = api.I3.k.q(o0);
                    o9 = api.I3.k$f$a.$allocate();
                    ((api.I3.k$f$a) o9).$init(o0);
                    o10 = api.I3.k$f$b.$allocate();
                    ((api.I3.k$f$b) o10).$init(o0);
                    o11 = api.I3.k$f$c.$allocate();
                    ((api.I3.k$f$c) o11).$init(o0);
                    o4 = o2;
                    ((api.I3.i) o4).$init(l5, o7, o8, o9, o10, o11);
                    o0 = api.I3.i.class;
                    o0 = api.kotlin.jvm.internal.G.b(o0);
                    ((api.p2.e) o1).b(o0, o2);
                    return;
            }
        }
    }
}
