package lowered.I2;

/** I2.F$d */
public final class F$d {
    /** LI2/F; */
    public Object e;
    public boolean i;

    /** <init>(LI2/F;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.F$d) self).e = arg1;
        ((api.I2.F$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.F$d) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.F$d) self).e;
        o0 = api.I2.F.c(o0);
        i1 = ((api.I2.F$d) self).i;
        ((api.H.x) o0).ua(i1);
        o0 = ((api.I2.F$d) self).e;
        api.I2.F.d(o0);
        return;
    }
}
