package com.adguard.android.ui.fragment.onboarding;

/** OnboardingPrivacyFragment.kt */
public final class OnboardingPrivacyFragment$e$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment e;

    public OnboardingPrivacyFragment$e$a$b(com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment) {
        super(2);
        this.e = onboardingPrivacyFragment;
    }

    public final void a(com.adguard.android.ui.viewmodel.onboarding.a$c level, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) level, "level");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.S(onboardingPrivacyFragment, level);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment2 = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.U(onboardingPrivacyFragment2);
        ((y4.d) dialog).dismiss();
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.ui.viewmodel.onboarding.a$c item = (com.adguard.android.ui.viewmodel.onboarding.a$c) object;
        y4.b item2 = (y4.b) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
