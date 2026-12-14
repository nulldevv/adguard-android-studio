package lowered.A4;

/** A4.e */
public final class e {
    /** LC4/e; */
    public Object c;
    public int d;

    /** <init>(LC4/e;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "viewPackager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.Message;
        ((api.A4.i) self).$init(o0);
        ((api.A4.e) self).c = arg1;
        ((api.A4.e) self).d = arg2;
        return;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.e) self).d;
        return i0;
    }

    /** e()LC4/e; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.e) self).c;
        return o0;
    }
}
