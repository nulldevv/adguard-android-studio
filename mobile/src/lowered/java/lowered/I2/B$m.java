package lowered.I2;

/** I2.B$m */
public final class B$m {
    /** LI2/B; */
    public Object e;

    /** <init>(LI2/B;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.B$m) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.B$m) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.B$m) self).e;
        o0 = api.I2.B.d(o0);
        i1 = 1;
        ((api.H.x) o0).setEnabled(i1);
        o0 = ((api.I2.B$m) self).e;
        i2 = 0;
        o2 = null;
        api.I2.B.t(o0, o2, i1, o2);
        return;
    }
}
