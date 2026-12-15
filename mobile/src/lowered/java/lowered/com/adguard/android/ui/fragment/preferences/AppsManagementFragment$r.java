package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) */
public final class AppsManagementFragment$r {
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object e;
    /** Lt7/a; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) self).e;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.S(o0);
        o1 = api.z.EventName.PurchaseClick;
        o2 = api.z.EventRefererPage.FullVersionRequiredToastNotification;
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r) self).i;
        ((api.t7.Functions$a) o0).invoke();
        return;
    }
}
