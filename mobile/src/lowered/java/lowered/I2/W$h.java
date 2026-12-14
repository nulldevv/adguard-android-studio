package lowered.I2;

/** I2.W$h */
public final class W$h {
    /** LI2/W; */
    public Object e;
    public String i;
    public int j;

    /** <init>(LI2/W;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.W$h) self).e = arg1;
        ((api.I2.W$h) self).i = arg2;
        ((api.I2.W$h) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.W$h) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.I2.W$h) self).e;
        o0 = api.I2.W.g(o0);
        o1 = ((api.I2.W$h) self).i;
        i2 = ((api.I2.W$h) self).j;
        ((api.H.x) o0).D5(o1, i2);
        o0 = ((api.I2.W$h) self).e;
        o1 = api.I2.W.g(o0);
        o1 = ((api.H.x) o1).F8();
        i2 = 0;
        o2 = null;
        api.I2.W.m(o0, o1, i2);
        return;
    }
}
