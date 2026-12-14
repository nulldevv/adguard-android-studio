package com.adguard.android.ui.fragment.onboarding;

/** OnboardingWelcomeFragment.kt */
public final class OnboardingWelcomeFragment$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.Button e;
    public final com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment i;

    public OnboardingWelcomeFragment$e(android.widget.Button button, com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment onboardingWelcomeFragment) {
        super(1);
        this.e = button;
        this.i = onboardingWelcomeFragment;
    }

    public final void a(boolean flag) {
        android.widget.Button button = this.e;
        ((android.view.View) button).setEnabled(flag);
        com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment onboardingWelcomeFragment = this.i;
        com.adguard.android.ui.viewmodel.onboarding.a item = com.adguard.android.ui.fragment.onboarding.OnboardingWelcomeFragment.B(onboardingWelcomeFragment);
        item.P(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
