package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingHttpsFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) */
public final class OnboardingHttpsFragment$b {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingHttpsFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) self).e;
                    o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getStrategy();
                    o1 = api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) self).e;
                    i1 = api.e.f.X;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.Z4.NavigationFragment.p(o0, i1, o3, i2, o3);
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingHttpsFragment$b) self).e;
                    ((api.U1.AnimationOnboardingFragment) o0).D();
                case 3:
                    return;
            }
        }
    }
}
