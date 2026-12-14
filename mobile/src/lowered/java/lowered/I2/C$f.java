package lowered.I2;

/** I2.C$f */
public final class C$f {
    /** LI2/C; */
    public Object e;

    /** <init>(LI2/C;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.C$f) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.C$f) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.C$f) self).e;
        o0 = api.I2.C.c(o0);
        i1 = 1;
        ((api.H.x) o0).setEnabled(i1);
        o0 = ((api.I2.C$f) self).e;
        api.I2.C.d(o0);
        return;
    }
}
