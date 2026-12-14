package com.adguard.android.management.filtering;

/** InitialSafeBrowsingUpdateAssistantImpl.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, com.adguard.android.management.filtering.c.class, "onInternetStateChanged", "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
    }

    public Object invoke(Object object) {
        I2.g item = (I2.g) object;
        this.t(item);
        m6.E item2 = m6.E.a;
        return item2;
    }

    public final void t(I2.g p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.management.filtering.c item = (com.adguard.android.management.filtering.c) object;
        com.adguard.android.management.filtering.c.g(item, p0);
    }
}
