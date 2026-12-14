package lowered.w4;

/** w4.a */
public final class a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 4;
        o0 = new api.w4.d[i0];
        o1 = api.w4.d$l.b;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.w4.d$j.b;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.w4.d$d.b;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o1 = api.w4.d$b.b;
        i2 = 3;
        ((Object[]) o0)[i2] = o1;
        o0 = api.n6.q.p(o0);
        o1 = api.w4.e.Units;
        ((api.w4.a) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/util/List;Lw4/e;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "convertSchemas";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "defaultDataUnit";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.u4.b) self).$init(arg1, arg2);
        return;
    }
}
