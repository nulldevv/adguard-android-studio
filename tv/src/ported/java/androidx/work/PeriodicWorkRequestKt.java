package androidx.work;

/** PeriodicWorkRequest.kt */
public final class PeriodicWorkRequestKt {
    private PeriodicWorkRequestKt() {}

    public static final androidx.work.PeriodicWorkRequest$Builder PeriodicWorkRequestBuilder(long value, java.util.concurrent.TimeUnit repeatIntervalTimeUnit) {
        kotlin.jvm.internal.p.f((Object) repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        kotlin.jvm.internal.p.l(4, "W");
        Class type = androidx.work.ListenableWorker.class;
        return new androidx.work.PeriodicWorkRequest$Builder(type, value, repeatIntervalTimeUnit);
    }

    public static final androidx.work.PeriodicWorkRequest$Builder PeriodicWorkRequestBuilder(long value, java.util.concurrent.TimeUnit repeatIntervalTimeUnit, long value2, java.util.concurrent.TimeUnit flexTimeIntervalUnit) {
        kotlin.jvm.internal.p.f((Object) repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        kotlin.jvm.internal.p.f((Object) flexTimeIntervalUnit, "flexTimeIntervalUnit");
        kotlin.jvm.internal.p.l(4, "W");
        Class type = androidx.work.ListenableWorker.class;
        androidx.work.PeriodicWorkRequest$Builder builder = new androidx.work.PeriodicWorkRequest$Builder(type, value, repeatIntervalTimeUnit, value2, flexTimeIntervalUnit);
        return builder;
    }

    public static final androidx.work.PeriodicWorkRequest$Builder PeriodicWorkRequestBuilder(java.time.Duration repeatInterval) {
        kotlin.jvm.internal.p.f((Object) repeatInterval, "repeatInterval");
        kotlin.jvm.internal.p.l(4, "W");
        Class type = androidx.work.ListenableWorker.class;
        return new androidx.work.PeriodicWorkRequest$Builder(type, repeatInterval);
    }

    public static final androidx.work.PeriodicWorkRequest$Builder PeriodicWorkRequestBuilder(java.time.Duration repeatInterval, java.time.Duration flexTimeInterval) {
        kotlin.jvm.internal.p.f((Object) repeatInterval, "repeatInterval");
        kotlin.jvm.internal.p.f((Object) flexTimeInterval, "flexTimeInterval");
        kotlin.jvm.internal.p.l(4, "W");
        Class type = androidx.work.ListenableWorker.class;
        return new androidx.work.PeriodicWorkRequest$Builder(type, repeatInterval, flexTimeInterval);
    }
}
