package com.adguard.mobile.multikit.common.management.periodic_job;

/** PeriodicJob.kt */
public final class b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.mobile.multikit.common.management.periodic_job.b$a e;

    static {
        com.adguard.mobile.multikit.common.management.periodic_job.b$a item = new com.adguard.mobile.multikit.common.management.periodic_job.b$a();
        e = item;
    }

    public b$a() {
        super(1);
    }

    public final androidx.work.Constraints$Builder a(androidx.work.Constraints$Builder builder) {
        kotlin.jvm.internal.p.f((Object) builder, "$this$null");
        return builder;
    }

    public Object invoke(Object object) {
        androidx.work.Constraints$Builder builder = (androidx.work.Constraints$Builder) object;
        androidx.work.Constraints$Builder builder2 = this.a(builder);
        return builder2;
    }
}
