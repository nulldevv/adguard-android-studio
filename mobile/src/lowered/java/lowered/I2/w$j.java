package lowered.I2;

/** I2.w$j */
public final class w$j {
    /** LI2/w; */
    public Object e;
    /** LC/a; */
    public Object i;
    public int j;

    /** <init>(LI2/w;LC/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.w$j) self).e = arg1;
        ((api.I2.w$j) self).i = arg2;
        ((api.I2.w$j) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.w$j) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.I2.w$j) self).e;
        o0 = api.I2.w.h(o0);
        o1 = ((api.I2.w$j) self).i;
        i2 = ((api.I2.w$j) self).j;
        ((api.C.d) o0).O3(o1, i2);
        return;
    }
}
