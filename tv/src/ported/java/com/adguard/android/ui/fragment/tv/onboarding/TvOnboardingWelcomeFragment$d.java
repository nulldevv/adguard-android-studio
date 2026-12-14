package com.adguard.android.ui.fragment.tv.onboarding;

/** DI.kt */
public final class TvOnboardingWelcomeFragment$d extends kotlin.jvm.internal.r implements B6.a {
    public final String e;

    public TvOnboardingWelcomeFragment$d(String text) {
        super(0);
        this.e = text;
    }

    public final Object invoke() {
        y2.d item = y2.d.a;
        Class type = U0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        String text = this.e;
        return item.f((Object) kClass, text);
    }
}
