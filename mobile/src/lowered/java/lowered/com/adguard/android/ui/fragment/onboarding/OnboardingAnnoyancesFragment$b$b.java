package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingAnnoyancesFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) */
public final class OnboardingAnnoyancesFragment$b$b {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) self).e;
        o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
        o1 = api.z.EventName.EnableAnnoyanceFilterClick;
        o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) self).e;
        o2 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) o2).P();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) self).e;
        o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).i();
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$b$b) self).e;
        o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).C();
        return;
    }
}
