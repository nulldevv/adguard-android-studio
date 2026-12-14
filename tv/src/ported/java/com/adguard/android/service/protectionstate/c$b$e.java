package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.service.protectionstate.c e;

    public c$b$e(com.adguard.android.service.protectionstate.c item) {
        super(1);
        this.e = item;
    }

    public final void a(f3.b o) {
        kotlin.jvm.internal.p.f((Object) o, "o");
        com.adguard.android.service.protectionstate.c item = this.e;
        com.adguard.android.service.protectionstate.c$e item2 = (com.adguard.android.service.protectionstate.c$e) item;
        com.adguard.android.management.protection.PauseDuration pauseDuration = item2.a();
        int value = pauseDuration.getCode();
        Integer integer = Integer.valueOf(value);
        o.g("duration", integer);
    }

    public Object invoke(Object object) {
        f3.b item = (f3.b) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
