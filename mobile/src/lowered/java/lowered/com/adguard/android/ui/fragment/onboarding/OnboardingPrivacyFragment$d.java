package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingPrivacyFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d) */
public final class OnboardingPrivacyFragment$d {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d) self).e;
        i1 = api.e.f.Y;
        o2 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o2).$init();
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment) o3).X();
        o2 = api.x3.BundleExtensions.i(o2, o3);
        api.com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.Q(o0, i1, o2);
        return;
    }
}
