package lowered.I2;

/** QuickActionsViewModel.kt (I2.W$o) */
public final class QuickActionsViewModel$o {
    /** LI2/W; */
    public Object e;

    /** <init>(LI2/W;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.QuickActionsViewModel$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.QuickActionsViewModel$o) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.I2.QuickActionsViewModel$o) self).e;
        o1 = api.I2.QuickActionsViewModel.g(o0);
        o1 = ((api.H.FirewallManager) o1).F8();
        i2 = 1;
        api.I2.QuickActionsViewModel.m(o0, o1, i2);
        return;
    }
}
