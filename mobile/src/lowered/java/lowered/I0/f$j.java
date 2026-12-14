package lowered.I0;

/** I0.f$j */
public final class f$j {
    /** LI0/f; */
    public Object e;
    /** Lh/d$e; */
    public Object i;

    /** <init>(LI0/f;Lh/d$e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I0.f$j) self).e = arg1;
        ((api.I0.f$j) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I0.f$j) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I0.f.O2();
                    o1 = "\'Apps list changed\' event received";
                    ((api.C3.n) o0).debug(o1);
                    o0 = ((api.I0.f$j) self).e;
                    o0 = ((api.I0.f) o0).Cb();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.z1.n.class);
                    o2 = ((api.z1.n) o2).c();
                    api.f7.q.C(o1, o2);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.X0(o1);
                    o1 = ((api.I0.f$j) self).i;
                    o1 = ((api.h.d$e) o1).a();
                    i0 = ((api.java.util.HashSet) o0).contains(o1);
                    o1 = ((api.I0.f$j) self).e;
                    o1 = api.I0.f.S2(o1);
                    o1 = ((api.j3.a) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    o2 = api.I0.d$a.class;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o3 = ((api.I0.f$j) self).i;
                    i3 = ((api.h.d$e) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i1 = ((api.java.util.Map) o1).containsKey(o3);
                    i3 = 1;
                    if (i1 != i3) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.I0.f$j) self).e;
                    o0 = api.I0.f.c2(o0);
                    o1 = api.I0.d$a.a;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) o0).a(o2, o1);
                    return;
                case 8:
                    o0 = ((api.I0.f$j) self).e;
                    o0 = api.I0.f.S2(o0);
                    ((api.j3.a) o0).g();
                    o0 = ((api.I0.f$j) self).e;
                    o0 = api.I0.f.S2(o0);
                    ((api.j3.a) o0).b();
                    o0 = ((api.I0.f$j) self).e;
                    o0 = api.I0.f.c2(o0);
                    o1 = api.I0.d$a.a;
                    o2 = api.kotlin.jvm.internal.H.b(o2);
                    ((api.m3.e) o0).a(o2, o1);
                    return;
            }
        }
    }
}
