package lowered.I2;

/** FirewallNotificationsSettingsViewModel.kt (I2.D$n) */
public final class FirewallNotificationsSettingsViewModel$n {
    /** LI2/D; */
    public Object e;
    public int i;
    public boolean j;

    /** <init>(LI2/D;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.FirewallNotificationsSettingsViewModel$n) self).e = arg1;
        ((api.I2.FirewallNotificationsSettingsViewModel$n) self).i = arg2;
        ((api.I2.FirewallNotificationsSettingsViewModel$n) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FirewallNotificationsSettingsViewModel$n) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.FirewallNotificationsSettingsViewModel$n) self).e;
        o0 = api.I2.FirewallNotificationsSettingsViewModel.c(o0);
        i1 = ((api.I2.FirewallNotificationsSettingsViewModel$n) self).i;
        i2 = ((api.I2.FirewallNotificationsSettingsViewModel$n) self).j;
        o0 = ((api.H.FirewallManager) o0).M6(i1, i2);
        ((api.m3.Future) o0).c();
        o0 = ((api.I2.FirewallNotificationsSettingsViewModel$n) self).e;
        o0 = api.I2.FirewallNotificationsSettingsViewModel.c(o0);
        i1 = ((api.I2.FirewallNotificationsSettingsViewModel$n) self).i;
        ((api.H.FirewallManager) o0).P7(i1);
        o0 = ((api.I2.FirewallNotificationsSettingsViewModel$n) self).e;
        api.I2.FirewallNotificationsSettingsViewModel.d(o0);
        return;
    }
}
