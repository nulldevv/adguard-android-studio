package lowered.I2;

/** I2.s$o */
public final class s$o {
    /** LI2/s; */
    public Object e;
    public boolean i;

    /** <init>(LI2/s;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.s$o) self).e = arg1;
        ((api.I2.s$o) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.s$o) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.s$o) self).e;
        o0 = api.I2.s.d(o0);
        i1 = ((api.I2.s$o) self).i;
        ((api.C.d) o0).M8(i1);
        o0 = ((api.I2.s$o) self).e;
        api.I2.s.i(o0);
        return;
    }
}
