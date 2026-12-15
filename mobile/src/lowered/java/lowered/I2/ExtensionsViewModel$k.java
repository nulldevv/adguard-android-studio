package lowered.I2;

/** ExtensionsViewModel.kt (I2.w$k) */
public final class ExtensionsViewModel$k {
    /** LI2/w; */
    public Object e;
    public boolean i;

    /** <init>(LI2/w;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionsViewModel$k) self).e = arg1;
        ((api.I2.ExtensionsViewModel$k) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ExtensionsViewModel$k) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.ExtensionsViewModel$k) self).e;
        o0 = api.I2.ExtensionsViewModel.h(o0);
        i1 = ((api.I2.ExtensionsViewModel$k) self).i;
        ((api.C.d) o0).M8(i1);
        o0 = ((api.I2.ExtensionsViewModel$k) self).e;
        o0 = ((api.I2.CatalogViewModel) o0).getSupply();
        ((api.o2.CatalogSupply) o0).x();
        return;
    }
}
