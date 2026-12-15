package lowered.I2;

/** FirewallRuleDetailsViewModel.kt (I2.E$m) */
public final class FirewallRuleDetailsViewModel$m {
    /** LI2/E; */
    public Object e;
    public int i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Landroid/content/Context; */
    public Object k;

    /** <init>(LI2/E;ILjava/lang/Boolean;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.I2.FirewallRuleDetailsViewModel$m) self).e = arg1;
        ((api.I2.FirewallRuleDetailsViewModel$m) self).i = arg2;
        ((api.I2.FirewallRuleDetailsViewModel$m) self).j = arg3;
        ((api.I2.FirewallRuleDetailsViewModel$m) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FirewallRuleDetailsViewModel$m) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.I2.FirewallRuleDetailsViewModel$m) self).e;
        o0 = api.I2.FirewallRuleDetailsViewModel.d(o0);
        i1 = ((api.I2.FirewallRuleDetailsViewModel$m) self).i;
        o2 = ((api.I2.FirewallRuleDetailsViewModel$m) self).j;
        o0 = ((api.H.FirewallManager) o0).T7(i1, o2);
        ((api.m3.Future) o0).c();
        o1 = ((api.I2.FirewallRuleDetailsViewModel$m) self).e;
        o2 = ((api.I2.FirewallRuleDetailsViewModel$m) self).k;
        i3 = ((api.I2.FirewallRuleDetailsViewModel$m) self).i;
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        api.I2.FirewallRuleDetailsViewModel.l(o1, o2, i3, i4, i5, o6);
        return;
    }
}
