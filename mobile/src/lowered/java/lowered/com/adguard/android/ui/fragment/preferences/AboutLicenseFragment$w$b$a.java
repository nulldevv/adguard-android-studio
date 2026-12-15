package lowered.com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) */
public final class AboutLicenseFragment$w$b$a {
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment; */
    public Object e;
    /** Landroid/widget/ImageView; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment;Landroid/widget/ImageView;Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.N(o0);
                    o1 = api.z.EventName.ManageLicenseClick;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment) o2).t0();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    o3 = api.g5.Navigation.a;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).i;
                    o4 = ((api.android.view.View) o0).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).j;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c) o0).getAccountUrl();
                    if (o5 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o6 = ((api.com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$w$b$a) self).i;
                    i8 = 8;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    api.g5.Navigation.F(o3, o4, o5, o6, i7, i8, o9);
                    return;
            }
        }
    }
}
