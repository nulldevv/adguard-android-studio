package com.adguard.android.ui.fragment.onboarding;
import e7.t;
import e7.n;
import e7.E;
import e.b;
import U1.a;

/** OnboardingPrivacyFragment.kt */
public final class OnboardingPrivacyFragment$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment e;

    public OnboardingPrivacyFragment$e$a$a(com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment) {
        super(2);
        this.e = onboardingPrivacyFragment;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, com.adguard.android.ui.viewmodel.onboarding.a$c level) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) level, "level");
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment = this.e;
        int value = com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.W(onboardingPrivacyFragment, level);
        view.setMiddleTitle(value);
        android.content.Context context = ((android.view.View) view).getContext();
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment2 = this.e;
        int value2 = com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.V(onboardingPrivacyFragment2, level);
        String text = context.getString(value2);
        view.setMiddleSummary(text);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment3 = this.e;
        com.adguard.android.ui.viewmodel.onboarding.a item = ((a) onboardingPrivacyFragment3).H();
        boolean flag = item.q();
        CharSequence charSequence = com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.O(onboardingPrivacyFragment3, level, flag);
        view.setMiddleNote(charSequence);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment4 = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$a$a item2 = new com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$a$a((Object) onboardingPrivacyFragment4);
        n item3 = t.a((Object) "showPromoActivity", (Object) item2);
        n[] array = new n[] {item3};
        j5.b item4 = new j5.b((android.view.View) view, array);
        view.setMiddleNoteMovementMethod((android.text.method.MovementMethod) item4);
        int value3 = b.E;
        view.setMiddleNoteLinkColorByAttr(value3);
        com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment onboardingPrivacyFragment5 = this.e;
        int value4 = com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment.W(onboardingPrivacyFragment5, level);
        view.setCompoundButtonTalkback(value4);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        com.adguard.android.ui.viewmodel.onboarding.a$c item = (com.adguard.android.ui.viewmodel.onboarding.a$c) object2;
        this.a(constructRTI, item);
        E item2 = E.a;
        return item2;
    }
}
