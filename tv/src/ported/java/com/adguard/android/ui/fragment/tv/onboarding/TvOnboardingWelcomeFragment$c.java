package com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingWelcomeFragment.kt */
public final class TvOnboardingWelcomeFragment$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment e;

    public TvOnboardingWelcomeFragment$c(com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment) {
        super(1);
        this.e = tvOnboardingWelcomeFragment;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment = this.e;
        U0.a item = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.o(tvOnboardingWelcomeFragment);
        item.Q0(flag);
        if (!flag) {
            return;
        }
        com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment2 = this.e;
        M2.s item2 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.n(tvOnboardingWelcomeFragment2);
        item2.a();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
