package com.adguard.mobile.multikit.common.management.periodic_job;

/** PeriodicJob.kt */
public final class b$f extends kotlin.jvm.internal.r implements B6.a {
    public final Class e;
    public final long i;
    public final long j;

    public b$f(Class type, long value, long value2) {
        super(0);
        this.e = type;
        this.i = value;
        this.j = value2;
    }

    public final androidx.work.PeriodicWorkRequest$Builder a() {
        Class type = this.e;
        long value = this.i;
        java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MILLISECONDS;
        long value2 = this.j;
        androidx.work.PeriodicWorkRequest$Builder builder = new androidx.work.PeriodicWorkRequest$Builder(type, value, timeUnit, value2, timeUnit);
        return builder;
    }

    public Object invoke() {
        androidx.work.PeriodicWorkRequest$Builder builder = this.a();
        return builder;
    }
}
