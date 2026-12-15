package lowered.com.adguard.android.ui.fragment.preferences;

/** PreferencesFragment.kt (com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d$a) */
public final class PreferencesFragment$x$d$a {
    /** Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d$a) self).e;
        o0 = api.com.adguard.android.ui.fragment.preferences.PreferencesFragment.E(o0);
        o1 = api.z.EventName.OpenWizard;
        o2 = api.z.EventRefererPage.SettingsScreen;
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o3 = api.g5.Navigation.a;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d$a) self).e;
        o4 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
        o6 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o6).$init();
        o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Full;
        i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy) o0).getCode();
        o1 = "display_strategy_code";
        ((api.android.os.BaseBundle) o6).putInt(o1, i0);
        o0 = "navigated_from_preferences";
        i1 = 1;
        ((api.android.os.BaseBundle) o6).putBoolean(o0, i1);
        o0 = api.e7.Unit.a;
        i10 = 56;
        i11 = 0;
        o11 = null;
        o5 = api.com.adguard.android.ui.activity.OnboardingActivity.class;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        api.g5.Navigation.x(o3, o4, o5, o6, o7, o8, i9, i10, o11);
        return;
    }
}
