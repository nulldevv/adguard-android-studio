package com.adguard.android.ui.viewmodel.onboarding;

/** OnboardingViewModel.kt */
public final class a$f extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.onboarding.a e;

    public a$f(com.adguard.android.ui.viewmodel.onboarding.a item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.viewmodel.onboarding.a item = this.e;
        K0.a item2 = com.adguard.android.ui.viewmodel.onboarding.a.f(item);
        N0.k item3 = K0.a$b.a(item2, (K0.a$a) null, (K0.a$e) null, 3, (Object) null);
        boolean flag = M0.a.a(item3);
        com.adguard.android.ui.viewmodel.onboarding.a.h(item, flag);
        com.adguard.android.ui.viewmodel.onboarding.a item4 = this.e;
        g5.l item5 = item4.r();
        com.adguard.android.ui.viewmodel.onboarding.a item6 = this.e;
        boolean flag2 = item6.q();
        Boolean item7 = Boolean.valueOf(flag2);
        ((androidx.lifecycle.MutableLiveData) item5).postValue((Object) item7);
    }
}
