package lowered.I2;

/** ExtensionDetailsViewModel.kt (I2.u$e) */
public final class ExtensionDetailsViewModel$e {
    /** LI2/u; */
    public Object e;
    /** LC/a; */
    public Object i;

    /** <init>(LI2/u;LC/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionDetailsViewModel$e) self).e = arg1;
        ((api.I2.ExtensionDetailsViewModel$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionDetailsViewModel$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        o0 = ((api.I2.ExtensionDetailsViewModel$e) self).e;
        o0 = api.I2.ExtensionDetailsViewModel.b(o0);
        o1 = ((api.I2.ExtensionDetailsViewModel$e) self).i;
        i0 = ((api.C.d) o0).g0(o1);
        o1 = ((api.I2.ExtensionDetailsViewModel$e) self).e;
        o1 = api.I2.ExtensionDetailsViewModel.a(o1);
        o2 = api.I2.ExtensionDetailsViewModel$b.$allocate();
        o3 = ((api.I2.ExtensionDetailsViewModel$e) self).i;
        ((api.I2.ExtensionDetailsViewModel$b) o2).$init(o3, i0);
        o0 = api.I2.ExtensionDetailsViewModel$b.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        ((api.m3.Bus$e) o1).a(o0, o2);
        return;
    }
}
