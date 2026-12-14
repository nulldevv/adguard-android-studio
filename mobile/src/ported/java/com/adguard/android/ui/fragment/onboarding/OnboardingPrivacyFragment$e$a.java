package com.adguard.android.ui.fragment.onboarding;

/** OnboardingPrivacyFragment.kt */
public final class OnboardingPrivacyFragment$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment e;

    public OnboardingPrivacyFragment$e$a(com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment) {
        super(1);
        this.e = onboardingPrivacyFragment;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        com.adguard.android.ui.viewmodel.onboarding.a$c[] array = com.adguard.android.ui.viewmodel.onboarding.a$c.values();
        java.util.List list = f7.i.y0((Object[]) array);
        item.f(list);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment = this.e;
        com.adguard.android.ui.viewmodel.onboarding.a$c item2 = com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.P(onboardingPrivacyFragment);
        item.e((Object) item2);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment2 = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$a item3 = new com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$a(onboardingPrivacyFragment2);
        item.c((kotlin.jvm.functions.Function2) item3);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment3 = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$b item4 = new com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$b(onboardingPrivacyFragment3);
        item.d((kotlin.jvm.functions.Function2) item4);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
