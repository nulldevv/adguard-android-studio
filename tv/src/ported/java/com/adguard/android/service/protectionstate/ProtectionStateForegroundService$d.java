package com.adguard.android.service.protectionstate;
import m6.E;
import e.j;
import K3.b;
import K3.a;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;
    public final com.adguard.android.service.protectionstate.ProtectionStateForegroundService i;

    public ProtectionStateForegroundService$d(android.content.Context context, com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService) {
        super(2);
        this.e = context;
        this.i = protectionStateForegroundService;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$button");
        kotlin.jvm.internal.p.f((Object) it, "it");
        e4.b item2 = item.j();
        android.content.Context context = this.e;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService = this.i;
        v.a item3 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.b(protectionStateForegroundService);
        boolean flag = item3.b();
        if (!flag) {
            int value = j.j0;
            String text = context.getString(value);
            kotlin.jvm.internal.p.e((Object) text, "getString(...)");
            item2.g((CharSequence) text);
            com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item4 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
            com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService2 = this.i;
            android.content.Context context2 = ((android.content.Context) protectionStateForegroundService2).getApplicationContext();
            kotlin.jvm.internal.p.e((Object) context2, "getApplicationContext(...)");
            com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService3 = this.i;
            v.a item5 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.b(protectionStateForegroundService3);
            boolean flag2 = item5.b();
            if (!flag2) {
                android.content.Intent intent = com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.n(item4, context2, "Pause protection with timer");
                ((b) item).h(intent);
                return;
            }
            android.content.Intent intent2 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.n(item4, context2, "Pause protection");
            ((b) item).h(intent2);
            return;
        }
        int value2 = j.h0;
        String text2 = context.getString(value2);
        kotlin.jvm.internal.p.e((Object) text2, "getString(...)");
        item2.g((CharSequence) text2);
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a item6 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService4 = this.i;
        android.content.Context context3 = ((android.content.Context) protectionStateForegroundService4).getApplicationContext();
        kotlin.jvm.internal.p.e((Object) context3, "getApplicationContext(...)");
        com.adguard.android.service.protectionstate.ProtectionStateForegroundService protectionStateForegroundService5 = this.i;
        v.a item7 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService.b(protectionStateForegroundService5);
        boolean flag3 = item7.b();
        if (!flag3) {
            android.content.Intent intent3 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.n(item6, context3, "Pause protection with timer");
            ((b) item).h(intent3);
            return;
        }
        android.content.Intent intent4 = com.adguard.android.service.protectionstate.ProtectionStateForegroundService$a.n(item6, context3, "Pause protection");
        ((b) item).h(intent4);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
