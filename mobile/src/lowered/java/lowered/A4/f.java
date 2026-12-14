package lowered.A4;

/** A4.f */
public final class f {
    /** LE4/d; */
    public Object c;

    /** <init>(LE4/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "viewConfiguration";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.Preview;
        ((api.A4.i) self).$init(o0);
        ((api.A4.f) self).c = arg1;
        return;
    }

    /** d()LE4/d; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.f) self).c;
        return o0;
    }
}
