package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$c extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$c(Object object) {
        super(1, object, com.adguard.android.service.protectionstate.b.class, "onCurrentSessionDataChanged", "onCurrentSessionDataChanged(Lcom/adguard/android/management/statistics/reduce/strategy/CurrentProtectionSessionStrategy$DataChanged;)V", 0);
    }

    public final void b(g1.a$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.protectionstate.b item = (com.adguard.android.service.protectionstate.b) object;
        com.adguard.android.service.protectionstate.b.c(item, p0);
    }

    public Object invoke(Object object) {
        g1.a$a item = (g1.a$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
