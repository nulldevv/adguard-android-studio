package lowered.androidx.work.impl.model;

/** WorkSpecDao_Impl.java (androidx.work.impl.model.WorkSpecDao_Impl$2) */
public final class WorkSpecDao_Impl$2 {
    /** Landroidx/work/impl/model/WorkSpecDao_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/model/WorkSpecDao_Impl;Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$2) self).this$0 = arg1;
        ((api.androidx.room.EntityDeletionOrUpdateAdapter) self).$init(arg2);
        return;
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Landroidx/work/impl/model/WorkSpec;)V */
    public static void bind(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).id;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, o0);
                case 3:
                    o0 = api.androidx.work.impl.model.WorkTypeConverters.INSTANCE;
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).state;
                    i0 = api.androidx.work.impl.model.WorkTypeConverters.stateToInt(o0);
                    i1 = 2;
                    l2 = (long) i0;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i1, l2);
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).workerClassName;
                    i1 = 3;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 6; continue;
                case 5:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, o0);
                case 6:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).inputMergerClassName;
                    i1 = 4;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 9; continue;
                case 8:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, o0);
                case 9:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).input;
                    o0 = api.androidx.work.Data.toByteArrayInternal(o0);
                    i1 = 5;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 12; continue;
                case 11:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindBlob(i1, o0);
                case 12:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).output;
                    o0 = api.androidx.work.Data.toByteArrayInternal(o0);
                    i1 = 6;
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 15; continue;
                case 14:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindBlob(i1, o0);
                case 15:
                    i0 = 7;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).initialDelay;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = 8;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).intervalDuration;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = 9;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).flexDuration;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg2).runAttemptCount;
                    l0 = (long) i0;
                    i2 = 10;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l0);
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).backoffPolicy;
                    i0 = api.androidx.work.impl.model.WorkTypeConverters.backoffPolicyToInt(o0);
                    i1 = 11;
                    l2 = (long) i0;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i1, l2);
                    i0 = 12;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).backoffDelayDuration;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = 13;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).lastEnqueueTime;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = 14;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).minimumRetentionDuration;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = 15;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).scheduleRequestedAt;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg2).expedited;
                    i1 = 16;
                    l2 = (long) i0;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i1, l2);
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).outOfQuotaPolicy;
                    i0 = api.androidx.work.impl.model.WorkTypeConverters.outOfQuotaPolicyToInt(o0);
                    i1 = 17;
                    l2 = (long) i0;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i1, l2);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg2).getPeriodCount();
                    l0 = (long) i0;
                    i2 = 18;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l0);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg2).getGeneration();
                    l0 = (long) i0;
                    i2 = 19;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l0);
                    i0 = 20;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) arg2).getNextScheduleTimeOverride();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i0, l1);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg2).getNextScheduleTimeOverrideGeneration();
                    l0 = (long) i0;
                    i2 = 21;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l0);
                    i0 = ((api.androidx.work.impl.model.WorkSpec) arg2).getStopReason();
                    l0 = (long) i0;
                    i2 = 22;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l0);
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg2).constraints;
                    i1 = 29;
                    i2 = 28;
                    i3 = 27;
                    i4 = 26;
                    i5 = 25;
                    i6 = 24;
                    i7 = 23;
                    i8 = 30;
                    if (o0 == null) { block = 19; continue; }
                case 16:
                    o9 = ((api.androidx.work.Constraints) o0).getRequiredNetworkType();
                    i9 = api.androidx.work.impl.model.WorkTypeConverters.networkTypeToInt(o9);
                    l9 = (long) i9;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i7, l9);
                    i7 = ((api.androidx.work.Constraints) o0).requiresCharging();
                    l9 = (long) i7;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i6, l9);
                    i6 = ((api.androidx.work.Constraints) o0).requiresDeviceIdle();
                    l6 = (long) i6;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i5, l6);
                    i5 = ((api.androidx.work.Constraints) o0).requiresBatteryNotLow();
                    l5 = (long) i5;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i4, l5);
                    i4 = ((api.androidx.work.Constraints) o0).requiresStorageNotLow();
                    l4 = (long) i4;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i3, l4);
                    l3 = ((api.androidx.work.Constraints) o0).getContentTriggerUpdateDelayMillis();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l3);
                    l2 = ((api.androidx.work.Constraints) o0).getContentTriggerMaxDelayMillis();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i1, l2);
                    o0 = ((api.androidx.work.Constraints) o0).getContentUriTriggers();
                    o0 = api.androidx.work.impl.model.WorkTypeConverters.setOfTriggersToByteArray(o0);
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i8);
                    block = 20; continue;
                case 18:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindBlob(i8, o0);
                    block = 20; continue;
                case 19:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i7);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i6);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i5);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i4);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i3);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i2);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i8);
                case 20:
                    arg2 = ((api.androidx.work.impl.model.WorkSpec) arg2).id;
                    i0 = 31;
                    if (arg2 != null) { block = 22; continue; }
                case 21:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i0);
                    block = 23; continue;
                case 22:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i0, arg2);
                case 23:
                    return;
            }
        }
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public static void bind$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.model.WorkSpec.class);
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$2) self).bind(arg1, arg2);
        return;
    }

    /** createQuery()Ljava/lang/String; */
    public static Object createQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
        return o0;
    }
}
