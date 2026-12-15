package lowered.I2;

/** FirewallRuleDetailsViewModel.kt (I2.E$j) */
public final class FirewallRuleDetailsViewModel$j {
    /** LI2/E; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;
    public int j;

    /** <init>(LI2/E;Landroid/content/Context;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.FirewallRuleDetailsViewModel$j) self).e = arg1;
        ((api.I2.FirewallRuleDetailsViewModel$j) self).i = arg2;
        ((api.I2.FirewallRuleDetailsViewModel$j) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FirewallRuleDetailsViewModel$j) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.I2.FirewallRuleDetailsViewModel$j) self).e;
        o0 = api.I2.FirewallRuleDetailsViewModel.d(o0);
        i1 = 1;
        ((api.H.FirewallManager) o0).setEnabled(i1);
        o2 = ((api.I2.FirewallRuleDetailsViewModel$j) self).e;
        o3 = ((api.I2.FirewallRuleDetailsViewModel$j) self).i;
        i4 = ((api.I2.FirewallRuleDetailsViewModel$j) self).j;
        i6 = 4;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        api.I2.FirewallRuleDetailsViewModel.l(o2, o3, i4, i5, i6, o7);
        return;
    }
}
