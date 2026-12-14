package com.adguard.android.ui.fragment.tv.onboarding;

/** TvOnboardingPrivacyPolicyFragment.kt */
public final class TvOnboardingPrivacyPolicyFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView i;

    public TvOnboardingPrivacyPolicyFragment$a(com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment tvOnboardingPrivacyPolicyFragment, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        super(1);
        this.e = tvOnboardingPrivacyPolicyFragment;
        this.i = animationView;
    }

    public final void a(String text) {
        com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment tvOnboardingPrivacyPolicyFragment = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) tvOnboardingPrivacyPolicyFragment).getActivity();
        if (fragmentActivity != null) {
            N5.e$a item = N5.e.a((android.content.Context) fragmentActivity);
            com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$a$a item2 = new com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment$a$a();
            N5.e$a item3 = item.a((N5.i) item2);
            N5.e item4 = item3.build();
            com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment tvOnboardingPrivacyPolicyFragment2 = this.e;
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.i;
            if (text == null) {
                android.widget.TextView textView = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment.m(tvOnboardingPrivacyPolicyFragment2);
                if (textView == null) {
                    return;
                }
                d4.a item5 = d4.a.a;
                d4.a.o(item5, (android.view.View) animationView, (android.view.View) textView, (B6.a) null, 4, (Object) null);
                return;
            }
            android.widget.TextView textView2 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment.m(tvOnboardingPrivacyPolicyFragment2);
            if (textView2 != null) {
                m8.r item6 = item4.b(text);
                android.text.Spanned spanned = item4.c(item6);
                textView2.setText((CharSequence) spanned);
                android.widget.TextView textView3 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment.m(tvOnboardingPrivacyPolicyFragment2);
                if (textView3 == null) {
                    return;
                }
                d4.a item7 = d4.a.a;
                d4.a.o(item7, (android.view.View) animationView, (android.view.View) textView3, (B6.a) null, 4, (Object) null);
                return;
            }
            android.widget.TextView textView4 = com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingPrivacyPolicyFragment.m(tvOnboardingPrivacyPolicyFragment2);
            if (textView4 == null) {
                return;
            }
            d4.a item8 = d4.a.a;
            d4.a.o(item8, (android.view.View) animationView, (android.view.View) textView4, (B6.a) null, 4, (Object) null);
            return;
        }
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
