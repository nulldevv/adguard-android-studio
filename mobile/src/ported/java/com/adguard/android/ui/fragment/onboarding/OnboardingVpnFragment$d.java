package com.adguard.android.ui.fragment.onboarding;

/** OnboardingVpnFragment.kt */
public final class OnboardingVpnFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment e;

    public OnboardingVpnFragment$d(com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment onboardingVpnFragment) {
        super(1);
        this.e = onboardingVpnFragment;
    }

    public final void a(com.adguard.android.ui.viewmodel.onboarding.a$b item) {
        if (item != null) {
            com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment onboardingVpnFragment = this.e;
            com.adguard.android.ui.fragment.onboarding.OnboardingVpnFragment.R(onboardingVpnFragment, item);
            return;
        }
    }

    public Object invoke(Object object) {
        com.adguard.android.ui.viewmodel.onboarding.a$b item = (com.adguard.android.ui.viewmodel.onboarding.a$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
