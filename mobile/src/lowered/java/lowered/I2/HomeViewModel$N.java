package lowered.I2;

/** HomeViewModel.kt (I2.G$N) */
public final class HomeViewModel$N {
    /** LI2/G; */
    public Object e;
    public boolean i;

    /** <init>(LI2/G;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HomeViewModel$N) self).e = arg1;
        ((api.I2.HomeViewModel$N) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel$N) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.HomeViewModel$N) self).e;
        o1 = api.I2.HomeViewModel$f$b$a$c.$allocate();
        i2 = ((api.I2.HomeViewModel$N) self).i;
        ((api.I2.HomeViewModel$f$b$a$c) o1).$init(i2);
        api.I2.HomeViewModel.D(o0, o1);
        o0 = ((api.I2.HomeViewModel$N) self).e;
        o0 = api.I2.HomeViewModel.f(o0);
        i1 = ((api.I2.HomeViewModel$N) self).i;
        ((api.y.DnsFilteringManager) o0).L6(i1);
        return;
    }
}
