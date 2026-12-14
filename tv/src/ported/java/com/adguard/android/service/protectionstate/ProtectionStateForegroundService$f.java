package com.adguard.android.service.protectionstate;
import m6.E;
import e.j;
import K3.b;
import K3.a;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;
    public final com.adguard.android.service.protectionstate.ProtectionStateForegroundService i;

    public ProtectionStateForegroundService$f(android.content.Context context, com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService) {
        super(2);
        this.e = context;
        this.i = protectionStateForegroundService;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$button");
        kotlin.jvm.internal.p.f((Object) it, "it");
        e4.b item2 = item.j();
        android.content.Context context = this.e;
        int value = j.i0;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        item2.g((CharSequence) text);
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item3 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService = this.i;
        android.content.Context context2 = ((android.content.Context) protectionStateForegroundService).getApplicationContext();
        kotlin.jvm.internal.p.e((Object) context2, "getApplicationContext(...)");
        android.content.Intent intent = com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.n(item3, context2, "Enable protection now from pause");
        ((b) item).h(intent);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
