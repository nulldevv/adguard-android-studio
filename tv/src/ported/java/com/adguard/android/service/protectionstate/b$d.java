package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$d(Object object) {
        super(1, object, com.adguard.android.service.protectionstate.b.class, "onIntegrationEnabledStateSynchronizedEvent", "onIntegrationEnabledStateSynchronizedEvent(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationEnabledStateSynchronizedEvent;)V", 0);
    }

    public Object invoke(Object object) {
        i0.c$a item = (i0.c$a) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(i0.c$a p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.protectionstate.b item = (com.adguard.android.service.protectionstate.b) object;
        com.adguard.android.service.protectionstate.b.d(item, p0);
    }
}
