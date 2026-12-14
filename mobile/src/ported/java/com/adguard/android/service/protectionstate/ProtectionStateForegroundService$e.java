package com.adguard.android.service.protectionstate;
import i5.c;
import e7.E;
import e.l;
import K4.b;
import K4.a;

/** ProtectionStateForegroundService.kt */
public final class ProtectionStateForegroundService$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;
    public final android.content.Intent i;

    public ProtectionStateForegroundService$e(android.content.Context context, android.content.Intent intent) {
        super(2);
        this.e = context;
        this.i = intent;
    }

    public final void a(a item, android.content.Context it) {
        kotlin.jvm.internal.p.g((Object) item, "$this$button");
        kotlin.jvm.internal.p.g((Object) it, "it");
        c item2 = item.j();
        android.content.Context context = this.e;
        int value = l.Ma;
        String text = context.getString(value);
        kotlin.jvm.internal.p.f((Object) text, "getString(...)");
        item2.h((CharSequence) text);
        android.content.Intent intent = this.i;
        ((b) item).h(intent);
        ((b) item).g(0x10000000);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
