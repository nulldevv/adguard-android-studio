package lowered.A4;

/** A4.z */
public final class z {
    /** LD4/p; */
    public Object c;

    /** <init>(LD4/p;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "recyclerConfig";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.Recycler;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.A4.F) self).$init(o0, i3, i1, o2);
        ((api.A4.z) self).c = arg1;
        return;
    }

    /** d()LD4/p; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.z) self).c;
        return o0;
    }
}
