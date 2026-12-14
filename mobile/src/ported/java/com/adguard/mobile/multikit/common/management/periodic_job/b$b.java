package com.adguard.mobile.multikit.common.management.periodic_job;

/** PeriodicJob.kt */
public final class b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.mobile.multikit.common.management.periodic_job.b$b e;

    static {
        com.adguard.mobile.multikit.common.management.periodic_job.b$b item = new com.adguard.mobile.multikit.common.management.periodic_job.b$b();
        e = item;
    }

    public b$b() {
        super(1);
    }

    public final void a(androidx.work.PeriodicWorkRequest$Builder builder) {
        kotlin.jvm.internal.p.g((Object) builder, "$this$null");
    }

    public Object invoke(Object object) {
        androidx.work.PeriodicWorkRequest$Builder builder = (androidx.work.PeriodicWorkRequest$Builder) object;
        this.a(builder);
        e7.E item = e7.E.a;
        return item;
    }
}
