package lowered.I2;

/** QuickActionsViewModel.kt (I2.W$r) */
public final class QuickActionsViewModel$r {
    /** LI2/W; */
    public Object e;
    public int i;
    public boolean j;

    /** <init>(LI2/W;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.QuickActionsViewModel$r) self).e = arg1;
        ((api.I2.QuickActionsViewModel$r) self).i = arg2;
        ((api.I2.QuickActionsViewModel$r) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.QuickActionsViewModel$r) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.QuickActionsViewModel$r) self).e;
        o0 = api.I2.QuickActionsViewModel.g(o0);
        i1 = ((api.I2.QuickActionsViewModel$r) self).i;
        i2 = ((api.I2.QuickActionsViewModel$r) self).j;
        o0 = ((api.H.FirewallManager) o0).M6(i1, i2);
        ((api.m3.Future) o0).c();
        o0 = ((api.I2.QuickActionsViewModel$r) self).e;
        o0 = api.I2.QuickActionsViewModel.g(o0);
        i1 = ((api.I2.QuickActionsViewModel$r) self).i;
        ((api.H.FirewallManager) o0).P7(i1);
        o0 = ((api.I2.QuickActionsViewModel$r) self).e;
        o1 = api.I2.QuickActionsViewModel.g(o0);
        o1 = ((api.H.FirewallManager) o1).F8();
        i2 = 0;
        o2 = null;
        api.I2.QuickActionsViewModel.m(o0, o1, i2);
        return;
    }
}
