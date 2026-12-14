package com.adguard.android.management.filtering;

/** InitialSafeBrowsingUpdateAssistantImpl.kt */
public final class c$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.management.filtering.c e;
    public final java.util.concurrent.CountDownLatch i;

    public c$c$a(com.adguard.android.management.filtering.c item, java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = item;
        this.i = countDownLatch;
    }

    public final void a(P2.d it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        com.adguard.android.management.filtering.c item = this.e;
        java.util.concurrent.CountDownLatch countDownLatch = this.i;
        com.adguard.android.management.filtering.c.f(item, it, countDownLatch);
    }

    public Object invoke(Object object) {
        P2.d item = (P2.d) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
