package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) */
public final class AboutLicenseFragment$w$d$a {
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment; */
    public Object e;
    /** Landroid/widget/ImageView; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/ImageView;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).e;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(o0);
        o1 = api.z.EventName.ResetLicenseClick;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) o2).t0();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$d$a) self).i;
        api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.e0(o0, o1);
        return;
    }
}
