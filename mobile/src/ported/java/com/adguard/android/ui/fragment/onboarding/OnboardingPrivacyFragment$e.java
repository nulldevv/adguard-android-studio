package com.adguard.android.ui.fragment.onboarding;
import i5.d;
import e7.E;
import e.l;
import C4.k;
import C4.a;

/** OnboardingPrivacyFragment.kt */
public final class OnboardingPrivacyFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment e;

    public OnboardingPrivacyFragment$e(com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment) {
        super(1);
        this.e = onboardingPrivacyFragment;
    }

    public final void a(k item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$singleChoiceDialog");
        d item2 = ((a) item).v();
        int value = l.rg;
        item2.h(value);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a item3 = new com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a(onboardingPrivacyFragment);
        item.A((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        k item = (k) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
