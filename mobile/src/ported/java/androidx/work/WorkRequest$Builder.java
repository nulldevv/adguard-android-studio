package androidx.work;

/** WorkRequest.kt */
public abstract class WorkRequest$Builder {
    private boolean backoffCriteriaSet;
    private java.util.UUID id;
    private final java.util.Set tags;
    private androidx.work.impl.model.WorkSpec workSpec;
    private final Class workerClass;

    public WorkRequest$Builder(Class workerClass) {
        kotlin.jvm.internal.p.g((Object) workerClass, "workerClass");
        this.workerClass = workerClass;
        java.util.UUID uUID = java.util.UUID.randomUUID();
        kotlin.jvm.internal.p.f((Object) uUID, "randomUUID()");
        this.id = uUID;
        java.util.UUID uUID2 = this.id;
        String text = uUID2.toString();
        kotlin.jvm.internal.p.f((Object) text, "id.toString()");
        String text2 = workerClass.getName();
        kotlin.jvm.internal.p.f((Object) text2, "workerClass.name");
        androidx.work.impl.model.WorkSpec workSpec = new androidx.work.impl.model.WorkSpec(text, text2);
        this.workSpec = workSpec;
        String text3 = workerClass.getName();
        kotlin.jvm.internal.p.f((Object) text3, "workerClass.name");
        String[] array = new String[] {text3};
        java.util.Set set = f7.V.g((Object[]) array);
        this.tags = set;
    }

    public final androidx.work.WorkRequest$Builder addTag(String tag) {
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        java.util.Set set = this.tags;
        set.add((Object) tag);
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest build() {
        androidx.work.WorkRequest workRequest = this.buildInternal$work_runtime_release();
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        androidx.work.Constraints constraints = workSpec2.constraints;
        boolean flag = constraints.hasContentUriTriggers();
        if (flag) {
            androidx.work.impl.model.WorkSpec workSpec3 = this.workSpec;
            boolean flag2 = workSpec3.expedited;
            if (!flag2) {
                java.util.UUID uUID = java.util.UUID.randomUUID();
                kotlin.jvm.internal.p.f((Object) uUID, "randomUUID()");
                this.setId(uUID);
                return workRequest;
            }
            int value = (1 ^ 1);
            if (value == 0) {
                String text = "Expedited jobs only support network and storage constraints".toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            long value2 = workSpec3.initialDelay;
            int value3 = Long.compare(value2, 0L);
            if (value3 > 0) {
                String text2 = "Expedited jobs cannot be delayed".toString();
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
                throw illegalArgumentException2;
            }
            java.util.UUID uUID2 = java.util.UUID.randomUUID();
            kotlin.jvm.internal.p.f((Object) uUID2, "randomUUID()");
            this.setId(uUID2);
            return workRequest;
        }
        boolean flag3 = constraints.requiresBatteryNotLow();
        if (flag3) {
            androidx.work.impl.model.WorkSpec workSpec4 = this.workSpec;
            boolean flag4 = workSpec4.expedited;
            if (!flag4) {
                java.util.UUID uUID3 = java.util.UUID.randomUUID();
                kotlin.jvm.internal.p.f((Object) uUID3, "randomUUID()");
                this.setId(uUID3);
                return workRequest;
            }
            int value4 = (1 ^ 1);
            if (value4 == 0) {
                String text3 = "Expedited jobs only support network and storage constraints".toString();
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
                throw illegalArgumentException3;
            }
            long value5 = workSpec4.initialDelay;
            int value6 = Long.compare(value5, 0L);
            if (value6 > 0) {
                String text4 = "Expedited jobs cannot be delayed".toString();
                IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text4);
                throw illegalArgumentException4;
            }
            java.util.UUID uUID4 = java.util.UUID.randomUUID();
            kotlin.jvm.internal.p.f((Object) uUID4, "randomUUID()");
            this.setId(uUID4);
            return workRequest;
        }
        boolean flag5 = constraints.requiresCharging();
        if (flag5) {
            androidx.work.impl.model.WorkSpec workSpec5 = this.workSpec;
            boolean flag6 = workSpec5.expedited;
            if (!flag6) {
                java.util.UUID uUID5 = java.util.UUID.randomUUID();
                kotlin.jvm.internal.p.f((Object) uUID5, "randomUUID()");
                this.setId(uUID5);
                return workRequest;
            }
            int value7 = (1 ^ 1);
            if (value7 == 0) {
                String text5 = "Expedited jobs only support network and storage constraints".toString();
                IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text5);
                throw illegalArgumentException5;
            }
            long value8 = workSpec5.initialDelay;
            int value9 = Long.compare(value8, 0L);
            if (value9 > 0) {
                String text6 = "Expedited jobs cannot be delayed".toString();
                IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException(text6);
                throw illegalArgumentException6;
            }
            java.util.UUID uUID6 = java.util.UUID.randomUUID();
            kotlin.jvm.internal.p.f((Object) uUID6, "randomUUID()");
            this.setId(uUID6);
            return workRequest;
        }
        boolean flag7 = constraints.requiresDeviceIdle();
        if (!flag7) {
            androidx.work.impl.model.WorkSpec workSpec6 = this.workSpec;
            boolean flag8 = workSpec6.expedited;
            if (!flag8) {
                java.util.UUID uUID7 = java.util.UUID.randomUUID();
                kotlin.jvm.internal.p.f((Object) uUID7, "randomUUID()");
                this.setId(uUID7);
                return workRequest;
            }
            int value10 = (0 ^ 1);
            if (value10 == 0) {
                String text7 = "Expedited jobs only support network and storage constraints".toString();
                IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException(text7);
                throw illegalArgumentException7;
            }
            long value11 = workSpec6.initialDelay;
            int value12 = Long.compare(value11, 0L);
            if (value12 > 0) {
                String text8 = "Expedited jobs cannot be delayed".toString();
                IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException(text8);
                throw illegalArgumentException8;
            }
            java.util.UUID uUID8 = java.util.UUID.randomUUID();
            kotlin.jvm.internal.p.f((Object) uUID8, "randomUUID()");
            this.setId(uUID8);
            return workRequest;
        }
        androidx.work.impl.model.WorkSpec workSpec7 = this.workSpec;
        boolean flag9 = workSpec7.expedited;
        if (!flag9) {
            java.util.UUID uUID9 = java.util.UUID.randomUUID();
            kotlin.jvm.internal.p.f((Object) uUID9, "randomUUID()");
            this.setId(uUID9);
            return workRequest;
        }
        int value13 = (1 ^ 1);
        if (value13 == 0) {
            String text9 = "Expedited jobs only support network and storage constraints".toString();
            IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException(text9);
            throw illegalArgumentException9;
        }
        long value14 = workSpec7.initialDelay;
        int value15 = Long.compare(value14, 0L);
        if (value15 > 0) {
            String text10 = "Expedited jobs cannot be delayed".toString();
            IllegalArgumentException illegalArgumentException10 = new IllegalArgumentException(text10);
            throw illegalArgumentException10;
        }
        java.util.UUID uUID10 = java.util.UUID.randomUUID();
        kotlin.jvm.internal.p.f((Object) uUID10, "randomUUID()");
        this.setId(uUID10);
        return workRequest;
    }

    public abstract androidx.work.WorkRequest buildInternal$work_runtime_release();

    public final boolean getBackoffCriteriaSet$work_runtime_release() {
        return this.backoffCriteriaSet;
    }

    public final java.util.UUID getId$work_runtime_release() {
        return this.id;
    }

    public final java.util.Set getTags$work_runtime_release() {
        return this.tags;
    }

    public abstract androidx.work.WorkRequest$Builder getThisObject$work_runtime_release();

    public final androidx.work.impl.model.WorkSpec getWorkSpec$work_runtime_release() {
        return this.workSpec;
    }

    public final Class getWorkerClass$work_runtime_release() {
        return this.workerClass;
    }

    public final androidx.work.WorkRequest$Builder keepResultsForAtLeast(long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.g((Object) timeUnit, "timeUnit");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        long value2 = timeUnit.toMillis(value);
        workSpec2.minimumRetentionDuration = value2;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder keepResultsForAtLeast(java.time.Duration duration) {
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(duration);
        workSpec2.minimumRetentionDuration = value;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setBackoffCriteria(androidx.work.BackoffPolicy backoffPolicy, long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.g((Object) backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.p.g((Object) timeUnit, "timeUnit");
        this.backoffCriteriaSet = true;
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.backoffPolicy = backoffPolicy;
        long value2 = timeUnit.toMillis(value);
        workSpec2.setBackoffDelayDuration(value2);
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setBackoffCriteria(androidx.work.BackoffPolicy backoffPolicy, java.time.Duration duration) {
        kotlin.jvm.internal.p.g((Object) backoffPolicy, "backoffPolicy");
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        this.backoffCriteriaSet = true;
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.backoffPolicy = backoffPolicy;
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(duration);
        workSpec2.setBackoffDelayDuration(value);
        return this.getThisObject$work_runtime_release();
    }

    public final void setBackoffCriteriaSet$work_runtime_release(boolean flag) {
        this.backoffCriteriaSet = flag;
    }

    public final androidx.work.WorkRequest$Builder setConstraints(androidx.work.Constraints constraints) {
        kotlin.jvm.internal.p.g((Object) constraints, "constraints");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.constraints = constraints;
        return this.getThisObject$work_runtime_release();
    }

    public androidx.work.WorkRequest$Builder setExpedited(androidx.work.OutOfQuotaPolicy policy) {
        kotlin.jvm.internal.p.g((Object) policy, "policy");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.expedited = true;
        workSpec2.outOfQuotaPolicy = policy;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setId(java.util.UUID id) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        this.id = id;
        String text = id.toString();
        kotlin.jvm.internal.p.f((Object) text, "id.toString()");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        androidx.work.impl.model.WorkSpec workSpec3 = new androidx.work.impl.model.WorkSpec(text, workSpec2);
        this.workSpec = workSpec3;
        return this.getThisObject$work_runtime_release();
    }

    public final void setId$work_runtime_release(java.util.UUID uUID) {
        kotlin.jvm.internal.p.g((Object) uUID, "<set-?>");
        this.id = uUID;
    }

    public androidx.work.WorkRequest$Builder setInitialDelay(long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.g((Object) timeUnit, "timeUnit");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        long value2 = timeUnit.toMillis(value);
        workSpec2.initialDelay = value2;
        long value3 = System.currentTimeMillis();
        long value4 = (9223372036854775807L - value3);
        androidx.work.impl.model.WorkSpec workSpec3 = this.workSpec;
        long value5 = workSpec3.initialDelay;
        int value6 = Long.compare(value4, value5);
        if (value6 <= 0) {
            String text = "The given initial delay is too large and will cause an overflow!".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return this.getThisObject$work_runtime_release();
    }

    public androidx.work.WorkRequest$Builder setInitialDelay(java.time.Duration duration) {
        kotlin.jvm.internal.p.g((Object) duration, "duration");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        long value = androidx.work.impl.utils.DurationApi26Impl.toMillisCompat(duration);
        workSpec2.initialDelay = value;
        long value2 = System.currentTimeMillis();
        long value3 = (9223372036854775807L - value2);
        androidx.work.impl.model.WorkSpec workSpec3 = this.workSpec;
        long value4 = workSpec3.initialDelay;
        int value5 = Long.compare(value3, value4);
        if (value5 <= 0) {
            String text = "The given initial delay is too large and will cause an overflow!".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setInitialRunAttemptCount(int value) {
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.runAttemptCount = value;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setInitialState(androidx.work.WorkInfo$State state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.state = state;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setInputData(androidx.work.Data inputData) {
        kotlin.jvm.internal.p.g((Object) inputData, "inputData");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        workSpec2.input = inputData;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setLastEnqueueTime(long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.g((Object) timeUnit, "timeUnit");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        long value2 = timeUnit.toMillis(value);
        workSpec2.lastEnqueueTime = value2;
        return this.getThisObject$work_runtime_release();
    }

    public final androidx.work.WorkRequest$Builder setScheduleRequestedAt(long value, java.util.concurrent.TimeUnit timeUnit) {
        kotlin.jvm.internal.p.g((Object) timeUnit, "timeUnit");
        androidx.work.impl.model.WorkSpec workSpec2 = this.workSpec;
        long value2 = timeUnit.toMillis(value);
        workSpec2.scheduleRequestedAt = value2;
        return this.getThisObject$work_runtime_release();
    }

    public final void setWorkSpec$work_runtime_release(androidx.work.impl.model.WorkSpec workSpec) {
        kotlin.jvm.internal.p.g((Object) workSpec, "<set-?>");
        this.workSpec = workSpec;
    }
}
