package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.service.protectionstate.c e;

    public c$b$e(com.adguard.android.service.protectionstate.c item) {
        super(1);
        this.e = item;
    }

    public final void a(c4.b o) {
        kotlin.jvm.internal.p.g((Object) o, "o");
        com.adguard.android.service.protectionstate.c item = this.e;
        com.adguard.android.service.protectionstate.c$e item2 = (com.adguard.android.service.protectionstate.c$e) item;
        com.adguard.android.management.protection.PauseDuration pauseDuration = item2.a();
        int value = pauseDuration.getCode();
        Integer integer = Integer.valueOf(value);
        o.j("duration", integer);
    }

    public Object invoke(Object object) {
        c4.b item = (c4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
