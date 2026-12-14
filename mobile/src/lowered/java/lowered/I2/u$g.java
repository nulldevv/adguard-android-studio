package lowered.I2;

/** I2.u$g */
public final class u$g {
    /** LI2/u; */
    public Object e;
    /** LC/a; */
    public Object i;

    /** <init>(LI2/u;LC/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.u$g) self).e = arg1;
        ((api.I2.u$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.u$g) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.I2.u$g) self).e;
        o0 = api.I2.u.b(o0);
        i1 = 1;
        ((api.C.d) o0).M8(i1);
        o0 = ((api.I2.u$g) self).e;
        o1 = ((api.I2.u$g) self).i;
        api.I2.u.c(o0, o1);
        return;
    }
}
