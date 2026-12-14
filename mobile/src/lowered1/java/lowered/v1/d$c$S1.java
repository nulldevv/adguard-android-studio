package lowered.v1;

/** v1.d$c$S1 */
public final class d$c$S1 {
    /** Lv3/e; */
    public Object e;

    /** <init>(Lv3/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.v1.d$c$S1) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Lh/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0;
        o7 = api.h.b.$allocate();
        o0 = ((api.v1.d$c$S1) self).e;
        o1 = api.p.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        i2 = 0;
        o2 = null;
        o0 = ((api.v3.e) o0).b(o1, o2);
        o1 = o0;
        o1 = bridge.Runtime.cast(o1, api.p.a.class);
        o0 = ((api.v1.d$c$S1) self).e;
        o3 = api.T0.g.class;
        o3 = api.kotlin.jvm.internal.H.b(o3);
        o0 = ((api.v3.e) o0).b(o3, o2);
        o3 = o0;
        o3 = bridge.Runtime.cast(o3, api.T0.g.class);
        o0 = ((api.v1.d$c$S1) self).e;
        o4 = api.c1.n.class;
        o4 = api.kotlin.jvm.internal.H.b(o4);
        o0 = ((api.v3.e) o0).b(o4, o2);
        o4 = o0;
        o4 = bridge.Runtime.cast(o4, api.c1.n.class);
        o0 = ((api.v1.d$c$S1) self).e;
        o5 = api.G.n.class;
        o5 = api.kotlin.jvm.internal.H.b(o5);
        o0 = ((api.v3.e) o0).b(o5, o2);
        o5 = o0;
        o5 = bridge.Runtime.cast(o5, api.G.n.class);
        o0 = ((api.v1.d$c$S1) self).e;
        o6 = api.G0.c.class;
        o6 = api.kotlin.jvm.internal.H.b(o6);
        o0 = ((api.v3.e) o0).b(o6, o2);
        o6 = o0;
        o6 = bridge.Runtime.cast(o6, api.G0.c.class);
        o0 = ((api.v1.d$c$S1) self).e;
        o8 = api.m3.N.class;
        o8 = api.kotlin.jvm.internal.H.b(o8);
        o0 = ((api.v3.e) o0).b(o8, o2);
        o8 = o0;
        o8 = bridge.Runtime.cast(o8, api.m3.N.class);
        o0 = o7;
        o2 = o3;
        o3 = o4;
        o4 = o5;
        o5 = o6;
        o6 = o8;
        ((api.h.b) o0).$init(o1, o2, o3, o4, o5, o6);
        return o7;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v1.d$c$S1) self).a();
        return o0;
    }
}
