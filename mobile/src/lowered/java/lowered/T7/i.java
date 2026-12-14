package lowered.T7;

/** T7.i */
public final class i {
    /** [LA7/k; */
    public static Object[] h;
    /** Lz8/i; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.B.$allocate();
        o1 = api.T7.i.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o2 = "allValueArguments";
        o3 = "getAllValueArguments()Ljava/util/Map;";
        ((api.kotlin.jvm.internal.B) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.H.h(o0);
        i1 = 1;
        o1 = new api.A7.k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.T7.i.h = o1;
        return;
    }

    /** <init>(LZ7/a;LV7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "annotation";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "c";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.G7.k$a.H;
        ((api.T7.b) self).$init(arg2, arg1, o0);
        arg1 = ((api.V7.g) arg2).e();
        arg2 = api.T7.i$a.$allocate();
        ((api.T7.i$a) arg2).$init(self);
        arg1 = ((api.z8.n) arg1).f(arg2);
        ((api.T7.i) self).g = arg1;
        return;
    }

    /** a()Ljava/util/Map; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.T7.i) self).g;
        o1 = api.T7.i.h;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = api.z8.m.a(o0, self, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
        return o0;
    }
}
