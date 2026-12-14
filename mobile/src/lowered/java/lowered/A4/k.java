package lowered.A4;

/** A4.k */
public final class k {
    /** LD4/c; */
    public Object c;

    /** <init>(LD4/c;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "config";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.Button;
        ((api.A4.j) self).$init(o0);
        ((api.A4.k) self).c = arg1;
        return;
    }

    /** d()LD4/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.k) self).c;
        return o0;
    }
}
