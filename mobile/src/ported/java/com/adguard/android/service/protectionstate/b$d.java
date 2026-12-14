package com.adguard.android.service.protectionstate;

/** ProtectionStateServiceSupporter.kt */
public final class b$d extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public b$d(Object object) {
        super(1, object, com.adguard.android.service.protectionstate.b.class, "onIntegrationEnabledStateSynchronizedEvent", "onIntegrationEnabledStateSynchronizedEvent(Lcom/adguard/android/management/integration/IntegrationManager$IntegrationEnabledStateSynchronizedEvent;)V", 0);
    }

    public final void b(n0.b$a p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.service.protectionstate.b item = (com.adguard.android.service.protectionstate.b) object;
        com.adguard.android.service.protectionstate.b.d(item, p0);
    }

    public Object invoke(Object object) {
        n0.b$a item = (n0.b$a) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
