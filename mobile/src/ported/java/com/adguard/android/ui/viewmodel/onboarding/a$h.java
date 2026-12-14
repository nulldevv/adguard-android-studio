package com.adguard.android.ui.viewmodel.onboarding;

/** OnboardingViewModel.kt */
public final class a$h extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.ui.viewmodel.onboarding.a e;
    public final android.content.Context i;

    public a$h(com.adguard.android.ui.viewmodel.onboarding.a item, android.content.Context context) {
        super(0);
        this.e = item;
        this.i = context;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.android.ui.viewmodel.onboarding.a item = this.e;
        g5.l item2 = item.z();
        com.adguard.android.ui.viewmodel.onboarding.a item3 = this.e;
        J.i item4 = com.adguard.android.ui.viewmodel.onboarding.a.d(item3);
        J.l item5 = item4.B4();
        boolean flag = item5.d();
        com.adguard.android.service.vpn.LocalVpnService$a item6 = com.adguard.android.service.vpn.LocalVpnService.G;
        android.content.Context context = this.i;
        boolean flag2 = item6.o(context);
        com.adguard.android.ui.viewmodel.onboarding.a item7 = this.e;
        Y0.c item8 = com.adguard.android.ui.viewmodel.onboarding.a.g(item7);
        com.adguard.android.storage.RoutingMode routingMode = item8.w3();
        com.adguard.android.storage.RoutingMode routingMode2 = com.adguard.android.storage.RoutingMode.LocalVpn;
        if (routingMode != routingMode2) {
            com.adguard.android.ui.viewmodel.onboarding.a$b item9 = new com.adguard.android.ui.viewmodel.onboarding.a$b(flag, flag2, false);
            ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item9);
            return;
        }
        com.adguard.android.ui.viewmodel.onboarding.a$b item10 = new com.adguard.android.ui.viewmodel.onboarding.a$b(flag, flag2, true);
        ((androidx.lifecycle.MutableLiveData) item2).postValue((Object) item10);
    }
}
