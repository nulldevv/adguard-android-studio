package lowered.I2;

/** DeveloperToolsViewModel.kt (I2.s$j) */
public final class DeveloperToolsViewModel$j {
    /** LI2/s; */
    public Object e;
    public boolean i;

    /** <init>(LI2/s;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.DeveloperToolsViewModel$j) self).e = arg1;
        ((api.I2.DeveloperToolsViewModel$j) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.DeveloperToolsViewModel$j) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.DeveloperToolsViewModel$j) self).e;
        o0 = api.I2.DeveloperToolsViewModel.f(o0);
        i1 = ((api.I2.DeveloperToolsViewModel$j) self).i;
        ((api.H.FirewallManager) o0).setEnabled(i1);
        o0 = ((api.I2.DeveloperToolsViewModel$j) self).e;
        api.I2.DeveloperToolsViewModel.i(o0);
        return;
    }
}
