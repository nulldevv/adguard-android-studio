package com.adguard.android.ui.viewmodel.onboarding;

/** OnboardingViewModel.kt */
public final class a$a {
    public final java.util.List a;
    public final String b;

    public a$a(java.util.List list, String filterPolicy) {
        kotlin.jvm.internal.p.g((Object) list, "list");
        kotlin.jvm.internal.p.g((Object) filterPolicy, "filterPolicy");
        this.a = list;
        this.b = filterPolicy;
    }

    public final String a() {
        return this.b;
    }

    public final java.util.List b() {
        return this.a;
    }
}
