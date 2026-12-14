package lowered.I2;

/** I2.W$o */
public final class W$o {
    /** LI2/W; */
    public Object e;

    /** <init>(LI2/W;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.W$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.W$o) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.I2.W$o) self).e;
        o1 = api.I2.W.g(o0);
        o1 = ((api.H.x) o1).F8();
        i2 = 1;
        api.I2.W.m(o0, o1, i2);
        return;
    }
}
