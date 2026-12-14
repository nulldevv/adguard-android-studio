package com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$l extends kotlin.jvm.internal.r implements t7.a {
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
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        W3.f item = W3.f.a;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService = this.e;
        W3.e item2 = G2.c.a((android.content.Context) protectionStateForegroundService);
        item.g(item2);
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService2 = this.e;
        com.adguard.android.service.protectionstate.b item3 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.e(protectionStateForegroundService2);
        m3.L item4 = item3.m();
        android.content.Intent intent = this.i;
        int value = this.j;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService3 = this.e;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a item5 = new com.adguard.android.service.protectionstate.ProtectionStateForegroundService$l$a(intent, value, protectionStateForegroundService3);
        ((m3.P) item4).d((t7.a) item5);
    }
}
