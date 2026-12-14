package com.adguard.android.service.protectionstate;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;

    public ProtectionStateForegroundService$k(android.content.Context context) {
        super(2);
        this.e = context;
    }

    public final void a(K4.b item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item2 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        android.content.Context context = this.e;
        android.content.Intent intent = com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.n(item2, context, "Start protection");
        item.h(intent);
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
