package com.adguard.mobile.multikit.common.management.periodic_job;

/** PeriodicJob.kt */
public final class b$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.F e;
    public final java.util.concurrent.CountDownLatch i;

    public b$g(kotlin.jvm.internal.F item, java.util.concurrent.CountDownLatch countDownLatch) {
        super(1);
        this.e = item;
        this.i = countDownLatch;
    }

    public final void a(boolean flag) {
        kotlin.jvm.internal.F item = this.e;
        if (!flag) {
            com.adguard.mobile.multikit.common.management.periodic_job.a$a item2 = com.adguard.mobile.multikit.common.management.periodic_job.a$a.a;
            item.e = item2;
            java.util.concurrent.CountDownLatch countDownLatch = this.i;
            countDownLatch.countDown();
            return;
        }
        com.adguard.mobile.multikit.common.management.periodic_job.a$c item3 = com.adguard.mobile.multikit.common.management.periodic_job.a$c.a;
        item.e = item3;
        java.util.concurrent.CountDownLatch countDownLatch2 = this.i;
        countDownLatch2.countDown();
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
