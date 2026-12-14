package com.adguard.android.ui.fragment.onboarding;
import y3.c;
import e7.t;
import e7.n;
import e7.E;
import e.b;

/** OnboardingSecurityFragment.kt */
public final class OnboardingSecurityFragment$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment e;
    public final android.widget.TextView i;

    public OnboardingSecurityFragment$a(com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment, android.widget.TextView textView) {
        super(1);
        this.e = onboardingSecurityFragment;
        this.i = textView;
    }

    public final void a(boolean flag) {
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment.O(onboardingSecurityFragment, flag);
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment2 = this.e;
        android.widget.TextView textView = this.i;
        kotlin.jvm.internal.p.f((Object) textView, "$note");
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment.P(onboardingSecurityFragment2, textView, flag);
        android.widget.TextView textView2 = this.i;
        android.widget.TextView textView3 = this.i;
        kotlin.jvm.internal.p.f((Object) textView3, "$note");
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment onboardingSecurityFragment3 = this.e;
        com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a$a item = new com.adguard.android.ui.fragment.onboarding.OnboardingSecurityFragment$a$a((Object) onboardingSecurityFragment3);
        n item2 = t.a((Object) "showPromoActivity", (Object) item);
        n[] array = new n[] {item2};
        j5.b item3 = new j5.b((android.view.View) textView3, array);
        textView2.setMovementMethod((android.text.method.MovementMethod) item3);
        android.widget.TextView textView4 = this.i;
        android.content.Context context = ((android.view.View) textView4).getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value = b.E;
        int value2 = c.a(context, value);
        textView4.setLinkTextColor(value2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        E item2 = E.a;
        return item2;
    }
}
