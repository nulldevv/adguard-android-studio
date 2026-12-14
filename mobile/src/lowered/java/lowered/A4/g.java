package lowered.A4;

/** A4.g */
public final class g {
    /** Li5/d; */
    public Object c;
    public int d;

    /** <init>(Li5/d;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "textLambda";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.A4.F$a.Title;
        ((api.A4.i) self).$init(o0);
        ((api.A4.g) self).c = arg1;
        ((api.A4.g) self).d = arg2;
        return;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A4.g) self).d;
        return i0;
    }

    /** e()Li5/d; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A4.g) self).c;
        return o0;
    }
}
