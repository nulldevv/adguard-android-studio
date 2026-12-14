package com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.service.protectionstate.ProtectionStateForegroundService e;
    public final android.content.Context i;

    public ProtectionStateForegroundService$i(com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService, android.content.Context context) {
        super(2);
        this.e = protectionStateForegroundService;
        this.i = context;
    }

    public final void a(K4.b item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService = this.e;
        y2.j item2 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.d(protectionStateForegroundService);
        android.content.Context context = this.i;
        android.content.Intent intent = item2.a(context);
        android.content.Intent intent2 = intent.setFlags(0x20000);
        item.h(intent2);
        item.g(0x8000000);
    }

    public Object invoke(Object object, Object object2) {
        K4.b item = (K4.b) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
