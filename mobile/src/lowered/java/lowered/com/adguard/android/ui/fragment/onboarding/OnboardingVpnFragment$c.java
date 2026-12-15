package lowered.com.adguard.android.ui.fragment.onboarding;

/** OnboardingVpnFragment.kt (com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) */
public final class OnboardingVpnFragment$c {
    /** Lcom/adguard/android/ui/viewmodel/onboarding/a$b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/viewmodel/onboarding/a$b;Lcom/adguard/android/ui/fragment/onboarding/OnboardingVpnFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).e;
                    i0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$b) o0).a();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidROrNewer();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    i1 = api.e.f.b0;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) o3).W();
                    o2 = api.x3.BundleExtensions.i(o2, o3);
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.S(o0, i1, o2);
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getStrategy();
                    o1 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingDisplayStrategy.Base;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    ((api.U1.AnimationOnboardingFragment) o0).D();
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    i1 = api.e.f.c0;
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    o3 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment) o3).W();
                    o2 = api.x3.BundleExtensions.i(o2, o3);
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.S(o0, i1, o2);
                case 6:
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    i1 = 0;
                    o1 = null;
                    api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.T(o0, i1);
                    o0 = ((api.com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment$c) self).i;
                    o0 = ((api.U1.AnimationOnboardingFragment) o0).getSharedVm();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).F();
                    return;
            }
        }
    }
}
