package lowered.I2;

/** I2.I$g */
public final class I$g {
    /** LI2/I; */
    public Object e;
    public boolean i;

    /** <init>(LI2/I;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.I$g) self).e = arg1;
        ((api.I2.I$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.I$g) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.I$g) self).e;
        o0 = api.I2.I.e(o0);
        i1 = ((api.I2.I$g) self).i;
        ((api.J.i) o0).R7(i1);
        return;
    }
}
