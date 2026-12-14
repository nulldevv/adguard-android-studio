package com.adguard.android.service.protectionstate;
import i5.c;
import e7.E;
import e.l;
import K4.b;
import K4.a;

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
        kotlin.jvm.internal.p.g((Object) item, "$this$button");
        kotlin.jvm.internal.p.g((Object) it, "it");
        c item2 = item.j();
        android.content.Context context = this.e;
        int value = l.Oa;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        item2.h((CharSequence) text);
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item3 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService = this.i;
        android.content.Context context2 = ((android.content.Context) protectionStateForegroundService).getApplicationContext();
        kotlin.jvm.internal.p.f((Object) context2, "getApplicationContext(...)");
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
