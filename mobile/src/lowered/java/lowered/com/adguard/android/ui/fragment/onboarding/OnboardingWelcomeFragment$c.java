package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingWelcomeFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c) */
public final class OnboardingWelcomeFragment$c {
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/onboarding/OnboardingWelcomeFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment$c) self).e;
                    o0 = api.com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.A(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "progress";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) o0).d();
                    return;
            }
        }
    }
}
