package lowered.A4;

/** A4.c */
public final class c {
    /** LE4/d; */
    public Object c;

    /** <init>(LE4/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "viewConfiguration";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.CustomView;
        ((api.A4.i) self).$init(o0);
        ((api.A4.c) self).c = arg1;
        return;
    }

    /** d()LE4/d; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.c) self).c;
        return o0;
    }
}
