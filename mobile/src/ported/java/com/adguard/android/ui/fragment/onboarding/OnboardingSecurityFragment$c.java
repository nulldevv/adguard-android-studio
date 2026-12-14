package com.adguard.android.ui.fragment.onboarding;

/** OnboardingSecurityFragment.kt */
public final class OnboardingSecurityFragment$c extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment e;

    public OnboardingSecurityFragment$c(com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment) {
        super(0);
        this.e = onboardingSecurityFragment;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment = this.e;
        com.adguard.android.ui.viewmodel.onboarding.a item = ((U1.a) onboardingSecurityFragment).H();
        boolean flag = item.v();
        if (flag) {
            com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment2 = this.e;
            androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) onboardingSecurityFragment2).getActivity();
            if (fragmentActivity == null) {
                return;
            }
            ((android.app.Activity) fragmentActivity).finish();
            return;
        }
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment3 = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity2 = ((androidx.fragment.app.Fragment) onboardingSecurityFragment3).getActivity();
        if (fragmentActivity2 != null) {
            g5.k item2 = g5.k.a;
            android.os.Bundle bundle = new android.os.Bundle();
            com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment4 = this.e;
            ((android.os.BaseBundle) bundle).putBoolean("promo_shown", true);
            z.e item3 = onboardingSecurityFragment4.Q();
            x3.c.i(bundle, (J3.k) item3);
            e7.E item4 = e7.E.a;
            Class type = com.adguard.android.ui.activity.PromoActivity.class;
            g5.k.x(item2, (android.content.Context) fragmentActivity2, type, bundle, (android.content.Intent) null, (android.net.Uri) null, 0, 56, (Object) null);
            com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment5 = this.e;
            androidx.fragment.app.FragmentActivity fragmentActivity3 = ((androidx.fragment.app.Fragment) onboardingSecurityFragment5).getActivity();
            if (fragmentActivity3 == null) {
                return;
            }
            ((android.app.Activity) fragmentActivity3).finish();
            return;
        }
    }
}
