package lowered.I2;

/** ExtensionDetailsViewModel.kt (I2.u$f) */
public final class ExtensionDetailsViewModel$f {
    /** LI2/u; */
    public Object e;
    /** LC/a; */
    public Object i;
    public boolean j;

    /** <init>(LI2/u;LC/a;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionDetailsViewModel$f) self).e = arg1;
        ((api.I2.ExtensionDetailsViewModel$f) self).i = arg2;
        ((api.I2.ExtensionDetailsViewModel$f) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionDetailsViewModel$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.I2.ExtensionDetailsViewModel$f) self).e;
        o0 = api.I2.ExtensionDetailsViewModel.b(o0);
        o1 = ((api.I2.ExtensionDetailsViewModel$f) self).i;
        i2 = ((api.I2.ExtensionDetailsViewModel$f) self).j;
        ((api.C.d) o0).M0(o1, i2);
        o0 = ((api.I2.ExtensionDetailsViewModel$f) self).e;
        o1 = ((api.I2.ExtensionDetailsViewModel$f) self).i;
        api.I2.ExtensionDetailsViewModel.c(o0, o1);
        return;
    }
}
