package com.adguard.android.management.filtering;

/** InitialSafeBrowsingUpdateAssistantImpl.kt */
public final class c$a extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public c$a(Object object) {
        super(1, object, com.adguard.android.management.filtering.c.class, "onInternetStateChanged", "onInternetStateChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
    }

    public final void b(F3.g p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        com.adguard.android.management.filtering.c item = (com.adguard.android.management.filtering.c) object;
        com.adguard.android.management.filtering.c.g(item, p0);
    }

    public Object invoke(Object object) {
        F3.g item = (F3.g) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
