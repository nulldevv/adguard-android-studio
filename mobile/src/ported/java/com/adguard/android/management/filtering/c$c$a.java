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

    public final void a(M3.d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        com.adguard.android.management.filtering.c item = this.e;
        java.util.concurrent.CountDownLatch countDownLatch = this.i;
        com.adguard.android.management.filtering.c.f(item, it, countDownLatch);
    }

    public Object invoke(Object object) {
        M3.d item = (M3.d) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
