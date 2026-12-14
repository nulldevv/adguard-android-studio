package lowered.Z4;

/** Z4.e */
public final class e {

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.Z4.e$a.$allocate();
        ((api.Z4.e$a) o0).$init(arg1);
        ((api.Z4.e) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "navGraphIdLambda";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.Z4.l) self).$init(arg1, i2, i0, o1);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.T4.d) self).$parent$r(arg1);
        iA1 = api.i3.g.x;
        ((api.T4.d) self).setContentView(iA1);
        return;
    }
}
