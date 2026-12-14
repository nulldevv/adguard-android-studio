package com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingWelcomeFragment.kt */
public final class TvOnboardingWelcomeFragment$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.widget.Button e;
    public final com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment i;

    public TvOnboardingWelcomeFragment$b(android.widget.Button button, com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment) {
        super(1);
        this.e = button;
        this.i = tvOnboardingWelcomeFragment;
    }

    public final void a(boolean flag) {
        android.widget.Button button = this.e;
        if (button != null) {
            ((android.view.View) button).setEnabled(flag);
            android.widget.Button button2 = this.e;
            if (button2 != null) {
                ((android.view.View) button2).setFocusable(flag);
                com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment = this.i;
                U0.a item = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.o(tvOnboardingWelcomeFragment);
                item.w0(flag);
                return;
            }
            com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment2 = this.i;
            U0.a item2 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.o(tvOnboardingWelcomeFragment2);
            item2.w0(flag);
            return;
        }
        android.widget.Button button3 = this.e;
        if (button3 != null) {
            ((android.view.View) button3).setFocusable(flag);
            com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment3 = this.i;
            U0.a item3 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.o(tvOnboardingWelcomeFragment3);
            item3.w0(flag);
            return;
        }
        com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment4 = this.i;
        U0.a item4 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment.o(tvOnboardingWelcomeFragment4);
        item4.w0(flag);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
