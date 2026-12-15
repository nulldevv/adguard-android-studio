package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingAnnoyancesFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) */
public final class OnboardingAnnoyancesFragment$d {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingAnnoyancesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) self).e;
                    o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getDisableYoutubePlayer();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = api.e.f.W;
                    block = 3; continue;
                case 2:
                    i0 = api.e.f.V;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) self).e;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment$d) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment) o3).P();
                    o2 = api.x3.BundleExtensions.i(o2, o3);
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingAnnoyancesFragment.N(o1, i0, o2);
                    return;
            }
        }
    }
}
