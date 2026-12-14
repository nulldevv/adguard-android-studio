package androidx.work;

/** Constraints.kt */
public final class Constraints$Builder {
    private java.util.Set contentUriTriggers;
    private androidx.work.NetworkType requiredNetworkType;
    private boolean requiresBatteryNotLow;
    private boolean requiresCharging;
    private boolean requiresDeviceIdle;
    private boolean requiresStorageNotLow;
    private long triggerContentMaxDelay;
    private long triggerContentUpdateDelay;

    public Constraints$Builder() {
        androidx.work.NetworkType networkType = androidx.work.NetworkType.NOT_REQUIRED;
        this.requiredNetworkType = networkType;
        this.triggerContentUpdateDelay = -1L;
        this.triggerContentMaxDelay = -1L;
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        this.contentUriTriggers = linkedHashSet;
    }

    public Constraints$Builder(androidx.work.Constraints constraints) {
        kotlin.jvm.internal.p.f((Object) constraints, "constraints");
        androidx.work.NetworkType networkType = androidx.work.NetworkType.NOT_REQUIRED;
        this.requiredNetworkType = networkType;
        this.triggerContentUpdateDelay = -1L;
        this.triggerContentMaxDelay = -1L;
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        this.contentUriTriggers = linkedHashSet;
        boolean flag = constraints.requiresCharging();
        this.requiresCharging = flag;
        boolean flag2 = constraints.requiresDeviceIdle();
        this.requiresDeviceIdle = flag2;
        androidx.work.NetworkType networkType2 = constraints.getRequiredNetworkType();
        this.requiredNetworkType = networkType2;
        boolean flag3 = constraints.requiresBatteryNotLow();
        this.requiresBatteryNotLow = flag3;
        boolean flag4 = constraints.requiresStorageNotLow();
        this.requiresStorageNotLow = flag4;
        long value = constraints.getContentTriggerUpdateDelayMillis();
        this.triggerContentUpdateDelay = value;
        long value2 = constraints.getContentTriggerMaxDelayMillis();
        this.triggerContentMaxDelay = value2;
        java.util.Set set = constraints.getContentUriTriggers();
        java.util.Set set2 = n6.q.c1((Iterable) set);
        this.contentUriTriggers = set2;
    }

    public final androidx.work.Constraints$Builder addContentUriTrigger(android.net.Uri uri, boolean flag) {
        kotlin.jvm.internal.p.f((Object) uri, "uri");
        java.util.Set set = this.contentUriTriggers;
        androidx.work.Constraints$ContentUriTrigger contentUriTrigger = new androidx.work.Constraints$ContentUriTrigger(uri, flag);
        set.add((Object) contentUriTrigger);
        return this;
    }

    public final androidx.work.Constraints build() {
        java.util.Set set = this.contentUriTriggers;
        java.util.Set set2 = n6.q.d1((Iterable) set);
        long value = this.triggerContentUpdateDelay;
        long value2 = this.triggerContentMaxDelay;
        boolean flag = this.requiresCharging;
        boolean flag2 = this.requiresDeviceIdle;
        androidx.work.NetworkType networkType = this.requiredNetworkType;
        boolean flag3 = this.requiresBatteryNotLow;
        boolean flag4 = this.requiresStorageNotLow;
        androidx.work.Constraints constraints = new androidx.work.Constraints(networkType, flag, flag2, flag3, flag4, value, value2, set2);
        return constraints;
    }

    public final androidx.work.Constraints$Builder setRequiredNetworkType(androidx.work.NetworkType networkType) {
        kotlin.jvm.internal.p.f((Object) networkType, "networkType");
        this.requiredNetworkType = networkType;
        return this;
    }

    public final androidx.work.Constraints$Builder setRequiresBatteryNotLow(boolean flag) {
        this.requiresBatteryNotLow = flag;
        return this;
    }

    public final androidx.work.Constraints$Builder setRequiresCharging(boolean flag) {
        this.requiresCharging = flag;
        return this;
    }

    public final androidx.work.Constraints$Builder setRequiresDeviceIdle(boolean flag) {
        this.requiresDeviceIdle = flag;
        return this;
    }

    public final androidx.work.Constraints$Builder setRequiresStorageNotLow(boolean flag) {
        this.requiresStorageNotLow = flag;
        return this;
    }

    public final androidx.work.Constraints$Builder setTriggerContentMaxDelay(long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.f((Object) timeUnit, "timeUnit");
        long value2 = timeUnit.toMillis(value);
        this.triggerContentMaxDelay = value2;
        return this;
    }

    public final androidx.work.Constraints$Builder setTriggerContentMaxDelay(java.time.Duration duration) {
        kotlin.jvm.internal.p.f((Object) duration, "duration");
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(duration);
        this.triggerContentMaxDelay = value;
        return this;
    }

    public final androidx.work.Constraints$Builder setTriggerContentUpdateDelay(long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.f((Object) timeUnit, "timeUnit");
        long value2 = timeUnit.toMillis(value);
        this.triggerContentUpdateDelay = value2;
        return this;
    }

    public final androidx.work.Constraints$Builder setTriggerContentUpdateDelay(java.time.Duration duration) {
        kotlin.jvm.internal.p.f((Object) duration, "duration");
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(duration);
        this.triggerContentUpdateDelay = value;
        return this;
    }
}
