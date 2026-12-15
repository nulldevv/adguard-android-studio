package lowered.I2;

/** HomeViewModel.kt (I2.G$P) */
public final class HomeViewModel$P {
    /** LI2/G; */
    public Object e;
    public boolean i;

    /** <init>(LI2/G;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HomeViewModel$P) self).e = arg1;
        ((api.I2.HomeViewModel$P) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel$P) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        long l3 = 0L;
        o0 = ((api.I2.HomeViewModel$P) self).e;
        o0 = api.I2.HomeViewModel.j(o0);
        i1 = ((api.I2.HomeViewModel$P) self).i;
        ((api.J.HttpsFilteringManager) o0).R7(i1);
        o0 = ((api.I2.HomeViewModel$P) self).e;
        i1 = 1;
        i2 = 0;
        o2 = null;
        l3 = 0L;
        api.I2.HomeViewModel.p0(o0, l3, i1, o2);
        return;
    }
}
