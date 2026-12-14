package lowered.I2;

/** I2.w$d */
public final class w$d {
    /** LI2/w; */
    public Object e;
    public String i;

    /** <init>(LI2/w;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.w$d) self).e = arg1;
        ((api.I2.w$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Boolean; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.I2.w$d) self).e;
        o0 = api.I2.w.h(o0);
        o1 = ((api.I2.w$d) self).i;
        i0 = ((api.C.d) o0).R8(o1);
        o0 = api.java.lang.Boolean.valueOf(i0);
        return o0;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.w$d) self).invoke();
        return o0;
    }
}
