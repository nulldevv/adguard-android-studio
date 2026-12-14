package com.adguard.android.service.vpn;

/** LocalVpnService.kt */
public final class LocalVpnService$b extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public LocalVpnService$b(Object object) {
        super(1, object, com.adguard.android.service.vpn.LocalVpnService.class, "onActualLocalVpnStateRequestEvent", "onActualLocalVpnStateRequestEvent(Lcom/adguard/android/service/vpn/ActualLocalVpnStateRequestEvent;)V", 0);
    }

    public final void b(y1.a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.vpn.LocalVpnService localVpnService = (com.adguard.android.service.vpn.LocalVpnService) object;
        com.adguard.android.service.vpn.LocalVpnService.k(localVpnService, p0);
    }

    public Object invoke(Object object) {
        y1.a item = (y1.a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
