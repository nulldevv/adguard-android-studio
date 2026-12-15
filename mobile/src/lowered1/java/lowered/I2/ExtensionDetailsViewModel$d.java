package lowered.I2;

/** ExtensionDetailsViewModel.kt (I2.u$d) */
public final class ExtensionDetailsViewModel$d {
    /** LI2/u; */
    public Object e;
    /** LC/a; */
    public Object i;

    /** <init>(LI2/u;LC/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionDetailsViewModel$d) self).e = arg1;
        ((api.I2.ExtensionDetailsViewModel$d) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionDetailsViewModel$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ExtensionDetailsViewModel$d) self).e;
        o0 = api.I2.ExtensionDetailsViewModel.b(o0);
        o1 = ((api.I2.ExtensionDetailsViewModel$d) self).i;
        ((api.C.d) o0).i4(o1);
        return;
    }
}
