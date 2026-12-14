package lowered.A5;

/** A5.b */
public final class b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 6;
        o0 = new api.A5.d[i0];
        o1 = api.A5.d$l.b;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.d$k.b;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.d$e.b;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.d$i.b;
        i2 = 3;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.d$h.b;
        i2 = 4;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.d$b.b;
        i2 = 5;
        ((Object[]) o0)[i2] = o1;
        o0 = api.f7.q.p(o0);
        o1 = api.A5.e.Units;
        ((api.A5.b) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/util/List;LA5/e;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "convertSchemas";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "defaultDataUnit";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.y5.b) self).$init(arg1, arg2);
        return;
    }
}
