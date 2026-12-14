package com.adguard.android.service.vpn;

/** LocalVpnService.kt */
public final class LocalVpnService$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public LocalVpnService$b(Object object) {
        super(1, object, com.adguard.android.service.vpn.LocalVpnService.class, "onActualLocalVpnStateRequestEvent", "onActualLocalVpnStateRequestEvent(Lcom/adguard/android/service/vpn/ActualLocalVpnStateRequestEvent;)V", 0);
    }

    public Object invoke(Object object) {
        n1.a item = (n1.a) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(n1.a p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.vpn.LocalVpnService localVpnService = (com.adguard.android.service.vpn.LocalVpnService) object;
        com.adguard.android.service.vpn.LocalVpnService.k(localVpnService, p0);
    }
}
