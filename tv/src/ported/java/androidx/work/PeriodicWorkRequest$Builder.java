package androidx.work;

/** PeriodicWorkRequest.kt */
public final class PeriodicWorkRequest$Builder extends androidx.work.WorkRequest$Builder {
    public PeriodicWorkRequest$Builder(Class workerClass, long value, java.util.concurrent.TimeUnit repeatIntervalTimeUnit) {
        super(workerClass);
        kotlin.jvm.internal.p.f((Object) workerClass, "workerClass");
        kotlin.jvm.internal.p.f((Object) repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        long value2 = repeatIntervalTimeUnit.toMillis(value);
        workSpec.setPeriodic(value2);
    }

    public PeriodicWorkRequest$Builder(Class workerClass, long value, java.util.concurrent.TimeUnit repeatIntervalTimeUnit, long value2, java.util.concurrent.TimeUnit flexIntervalTimeUnit) {
        super(workerClass);
        kotlin.jvm.internal.p.f((Object) workerClass, "workerClass");
        kotlin.jvm.internal.p.f((Object) repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        kotlin.jvm.internal.p.f((Object) flexIntervalTimeUnit, "flexIntervalTimeUnit");
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        long value3 = repeatIntervalTimeUnit.toMillis(value);
        long value4 = flexIntervalTimeUnit.toMillis(value2);
        workSpec.setPeriodic(value3, value4);
    }

    public PeriodicWorkRequest$Builder(Class workerClass, java.time.Duration repeatInterval) {
        super(workerClass);
        kotlin.jvm.internal.p.f((Object) workerClass, "workerClass");
        kotlin.jvm.internal.p.f((Object) repeatInterval, "repeatInterval");
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(repeatInterval);
        workSpec.setPeriodic(value);
    }

    public PeriodicWorkRequest$Builder(Class workerClass, java.time.Duration repeatInterval, java.time.Duration flexInterval) {
        super(workerClass);
        kotlin.jvm.internal.p.f((Object) workerClass, "workerClass");
        kotlin.jvm.internal.p.f((Object) repeatInterval, "repeatInterval");
        kotlin.jvm.internal.p.f((Object) flexInterval, "flexInterval");
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(repeatInterval);
        long value2 = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(flexInterval);
        workSpec.setPeriodic(value, value2);
    }

    public androidx.work.PeriodicWorkRequest buildInternal$work_runtime_releaseTyped() {
        boolean flag = this.getBackoffCriteriaSet$work_runtime_release();
        if (!flag) {
            androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
            boolean flag2 = workSpec.expedited;
            boolean flag3 = (flag2 ^ true);
            if (!flag3) {
                String text = "PeriodicWorkRequests cannot be expedited".toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            return new androidx.work.PeriodicWorkRequest(this);
        }
        androidx.work.impl.model.WorkSpec workSpec2 = this.getWorkSpec$work_runtime_release();
        androidx.work.Constraints constraints = workSpec2.constraints;
        boolean flag4 = constraints.requiresDeviceIdle();
        if (flag4) {
            String text2 = "Cannot set backoff criteria on an idle mode job".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        androidx.work.impl.model.WorkSpec workSpec3 = this.getWorkSpec$work_runtime_release();
        boolean flag5 = workSpec3.expedited;
        boolean flag6 = (flag5 ^ true);
        if (!flag6) {
            String text3 = "PeriodicWorkRequests cannot be expedited".toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
        return new androidx.work.PeriodicWorkRequest(this);
    }

    public androidx.work.WorkRequest buildInternal$work_runtime_release() {
        androidx.work.PeriodicWorkRequest periodicWorkRequest = this.buildInternal$work_runtime_releaseTyped();
        return periodicWorkRequest;
    }

    public final androidx.work.PeriodicWorkRequest$Builder clearNextScheduleTimeOverride() {
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        workSpec.setNextScheduleTimeOverride(9223372036854775807L);
        androidx.work.impl.model.WorkSpec workSpec2 = this.getWorkSpec$work_runtime_release();
        workSpec2.setNextScheduleTimeOverrideGeneration(1);
        return this;
    }

    public androidx.work.PeriodicWorkRequest$Builder getThisObject$work_runtime_releaseTyped() {
        return this;
    }

    public androidx.work.WorkRequest$Builder getThisObject$work_runtime_release() {
        androidx.work.PeriodicWorkRequest$Builder builder = this.getThisObject$work_runtime_releaseTyped();
        return builder;
    }

    public final androidx.work.PeriodicWorkRequest$Builder setNextScheduleTimeOverride(long value) {
        int value2 = Long.compare(value, 9223372036854775807L);
        if (value2 == 0) {
            String text = "Cannot set Long.MAX_VALUE as the schedule override time".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        workSpec.setNextScheduleTimeOverride(value);
        androidx.work.impl.model.WorkSpec workSpec2 = this.getWorkSpec$work_runtime_release();
        workSpec2.setNextScheduleTimeOverrideGeneration(1);
        return this;
    }
}
