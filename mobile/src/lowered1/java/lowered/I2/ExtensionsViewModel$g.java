package lowered.I2;

/** ExtensionsViewModel.kt (I2.w$g) */
public final class ExtensionsViewModel$g {
    /** LI2/w; */
    public Object e;
    public String i;

    /** <init>(LI2/w;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionsViewModel$g) self).e = arg1;
        ((api.I2.ExtensionsViewModel$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionsViewModel$g) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ExtensionsViewModel$g) self).e;
        o0 = api.I2.ExtensionsViewModel.h(o0);
        o1 = ((api.I2.ExtensionsViewModel$g) self).i;
        ((api.C.d) o0).m9(o1);
        return;
    }
}
