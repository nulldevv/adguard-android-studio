package com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$l extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.android.service.protectionstate.ProtectionStateForegroundService e;
    public final android.content.Intent i;
    public final int j;

    public ProtectionStateForegroundService$l(com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService, android.content.Intent intent, int value) {
        super(0);
        this.e = protectionStateForegroundService;
        this.i = intent;
        this.j = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        Z2.f item = Z2.f.a;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService = this.e;
        Z2.e item2 = V1.a.a((android.content.Context) protectionStateForegroundService);
        item.g(item2);
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService2 = this.e;
        com.adguard.android.service.protectionstate.b item3 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.e(protectionStateForegroundService2);
        p2.K item4 = item3.m();
        android.content.Intent intent = this.i;
        int value = this.j;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService3 = this.e;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a item5 = new com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a(intent, value, protectionStateForegroundService3);
        ((p2.O) item4).a((B6.a) item5);
    }
}
