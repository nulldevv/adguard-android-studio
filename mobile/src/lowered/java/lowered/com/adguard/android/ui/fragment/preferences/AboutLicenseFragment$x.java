package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) */
public final class AboutLicenseFragment$x {
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment; */
    public Object e;
    /** LI2/b$d$d; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;LI2/b$d$d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).e;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(o0);
        o1 = api.z.EventName.GetTrialClick;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) o2).t0();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).e;
        o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(o0);
        ((api.I2.AboutLicenseViewModel) o0).v();
        o1 = api.g5.Navigation.a;
        o2 = ((api.android.view.View) arg1).getContext();
        arg1 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o2, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).i;
        arg1 = bridge.Runtime.cast(arg1, api.I2.AboutLicenseViewModel$d$d$g.class);
        o3 = ((api.I2.AboutLicenseViewModel$d$d$g) arg1).c();
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).e;
        o4 = ((api.androidx.fragment.app.Fragment) arg1).getView();
        i6 = 8;
        i7 = 0;
        o7 = null;
        i5 = 0;
        o5 = null;
        api.g5.Navigation.F(o1, o2, o3, o4, i5, i6, o7);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$x) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
