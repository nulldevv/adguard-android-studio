package lowered.I2;

/** ExtensionsViewModel.kt (I2.w$e) */
public final class ExtensionsViewModel$e {
    /** LI2/w; */
    public Object e;
    /** LC/d$b; */
    public Object i;

    /** <init>(LI2/w;LC/d$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionsViewModel$e) self).e = arg1;
        ((api.I2.ExtensionsViewModel$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionsViewModel$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.ExtensionsViewModel$e) self).e;
        o1 = api.java.lang.Boolean.TRUE;
        api.I2.ExtensionsViewModel.j(o0, o1);
        o0 = ((api.I2.ExtensionsViewModel$e) self).e;
        o0 = ((api.I2.CatalogViewModel) o0).getSupply();
        ((api.o2.CatalogSupply) o0).x();
        o0 = ((api.I2.ExtensionsViewModel$e) self).e;
        o0 = api.I2.ExtensionsViewModel.g(o0);
        o1 = ((api.I2.ExtensionsViewModel$e) self).i;
        o1 = ((api.java.lang.Object) o1).$getClass();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        ((api.m3.Bus$e) o0).d(o1);
        return;
    }
}
