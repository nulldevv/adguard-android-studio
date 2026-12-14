package com.adguard.android.service.protectionstate;

/** State.kt */
public final class c$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.service.protectionstate.c$a$a e;

    static {
        com.adguard.android.service.protectionstate.c$a$a item = new com.adguard.android.service.protectionstate.c$a$a();
        e = item;
    }

    public c$a$a() {
        super(1);
    }

    public final com.adguard.android.service.protectionstate.c$e a(f3.a o) {
        kotlin.jvm.internal.p.f((Object) o, "o");
        com.adguard.android.management.protection.PauseDuration.Companion companion = com.adguard.android.management.protection.PauseDuration.Companion;
        Integer integer = o.b("duration");
        if (integer == null) {
            t4.e item = t4.e$a.ofOrNull$default((t4.e$a) companion, 0, (String) null, 2, (Object) null);
            com.adguard.android.management.protection.PauseDuration pauseDuration = (com.adguard.android.management.protection.PauseDuration) item;
            if (pauseDuration == null) {
                return null;
            }
            return new com.adguard.android.service.protectionstate.c$e(pauseDuration);
        }
        int value = integer.intValue();
        t4.e item2 = t4.e$a.ofOrNull$default((t4.e$a) companion, value, (String) null, 2, (Object) null);
        com.adguard.android.management.protection.PauseDuration pauseDuration2 = (com.adguard.android.management.protection.PauseDuration) item2;
        if (pauseDuration2 == null) {
            return null;
        }
        return new com.adguard.android.service.protectionstate.c$e(pauseDuration2);
    }

    public Object invoke(Object object) {
        f3.a item = (f3.a) object;
        com.adguard.android.service.protectionstate.c$e item2 = this.a(item);
        return item2;
    }
}
