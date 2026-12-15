package lowered.I2;

/** FirewallNotificationsSettingsViewModel.kt (I2.D$m) */
public final class FirewallNotificationsSettingsViewModel$m {
    /** LI2/D; */
    public Object e;

    /** <init>(LI2/D;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.FirewallNotificationsSettingsViewModel$m) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FirewallNotificationsSettingsViewModel$m) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.I2.FirewallNotificationsSettingsViewModel$m) self).e;
        o0 = api.I2.FirewallNotificationsSettingsViewModel.c(o0);
        i1 = 1;
        ((api.H.FirewallManager) o0).setEnabled(i1);
        o0 = ((api.I2.FirewallNotificationsSettingsViewModel$m) self).e;
        api.I2.FirewallNotificationsSettingsViewModel.d(o0);
        return;
    }
}
