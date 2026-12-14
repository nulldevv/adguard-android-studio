package lowered.A4;

/** A4.x */
public final class x {
    /** LC4/e; */
    public Object c;
    public int d;

    /** <init>(LC4/e;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = "viewPackager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.Message;
        i1 = 2;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        ((api.A4.F) self).$init(o0, i3, i1, o2);
        ((api.A4.x) self).c = arg1;
        ((api.A4.x) self).d = arg2;
        return;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.x) self).d;
        return i0;
    }

    /** e()LC4/e; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.x) self).c;
        return o0;
    }
}
