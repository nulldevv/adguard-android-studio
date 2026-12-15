package lowered.k0;

/** TimelineTerminal_N88.kt (k0.f$f) */
public final class TimelineTerminal_N88$f {
    /** Lk0/f; */
    public Object e;
    /** Lo4/b; */
    public Object i;
    /** Ln4/g; */
    public Object j;
    /** Ll4/c; */
    public Object k;

    /** <init>(Lk0/f;Lo4/b;Ln4/g;Ll4/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.k0.TimelineTerminal_N88$f) self).e = arg1;
        ((api.k0.TimelineTerminal_N88$f) self).i = arg2;
        ((api.k0.TimelineTerminal_N88$f) self).j = arg3;
        ((api.k0.TimelineTerminal_N88$f) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lc4/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.c4.DeserializedJsonView) arg1).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.A(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 5:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.u(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 6:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.m(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 7:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.n(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 8:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.r(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 9:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.s(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 10:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.t(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 11:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).j;
                    i2 = api.k0.TimelineTerminal_N88.v(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 12:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.w(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 13:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.y(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 14:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.z(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 15:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).k;
                    o4 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.C(o2, o3, o4, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 16:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).k;
                    o4 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.q(o2, o3, o4, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 17:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).k;
                    o4 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.o(o2, o3, o4, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 18:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.B(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 19:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.D(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 20:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    i2 = api.k0.TimelineTerminal_N88.p(o2, o3, o1, arg1);
                    if (i2 != 0) { block = 3; continue; }
                case 21:
                    o2 = ((api.k0.TimelineTerminal_N88$f) self).e;
                    o3 = ((api.k0.TimelineTerminal_N88$f) self).i;
                    api.k0.TimelineTerminal_N88.x(o2, o3, o1, arg1);
                    block = 3; continue;
                case 22:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.c4.DeserializedJsonView.class);
        ((api.k0.TimelineTerminal_N88$f) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
