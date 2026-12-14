package androidx.work.impl.utils;

/** IdGenerator.kt */
public final class IdGenerator {
    private final androidx.work.impl.WorkDatabase workDatabase;

    public IdGenerator(androidx.work.impl.WorkDatabase workDatabase) {
        kotlin.jvm.internal.p.g((Object) workDatabase, "workDatabase");
        this.workDatabase = workDatabase;
    }

    public static Integer a(androidx.work.impl.utils.IdGenerator idGenerator, int value, int value2) {
        return androidx.work.impl.utils.IdGenerator.nextJobSchedulerIdWithRange$lambda$0(idGenerator, value, value2);
    }

    public static Integer b(androidx.work.impl.utils.IdGenerator idGenerator) {
        return androidx.work.impl.utils.IdGenerator.nextAlarmManagerId$lambda$1(idGenerator);
    }

    private static final Integer nextAlarmManagerId$lambda$1(androidx.work.impl.utils.IdGenerator idGenerator) {
        kotlin.jvm.internal.p.g((Object) idGenerator, "this$0");
        androidx.work.impl.WorkDatabase workDatabase = idGenerator.workDatabase;
        int value = androidx.work.impl.utils.IdGeneratorKt.access$nextId(workDatabase, "next_alarm_manager_id");
        return Integer.valueOf(value);
    }

    private static final Integer nextJobSchedulerIdWithRange$lambda$0(androidx.work.impl.utils.IdGenerator idGenerator, int value, int value2) {
        kotlin.jvm.internal.p.g((Object) idGenerator, "this$0");
        androidx.work.impl.WorkDatabase workDatabase = idGenerator.workDatabase;
        int value3 = androidx.work.impl.utils.IdGeneratorKt.access$nextId(workDatabase, "next_job_scheduler_id");
        if (value > value3) {
            androidx.work.impl.WorkDatabase workDatabase2 = idGenerator.workDatabase;
            int value4 = (value + 1);
            androidx.work.impl.utils.IdGeneratorKt.access$updatePreference(workDatabase2, "next_job_scheduler_id", value4);
            return Integer.valueOf(value);
        }
        if (value3 > value2) {
            androidx.work.impl.WorkDatabase workDatabase3 = idGenerator.workDatabase;
            int value5 = (value + 1);
            androidx.work.impl.utils.IdGeneratorKt.access$updatePreference(workDatabase3, "next_job_scheduler_id", value5);
            return Integer.valueOf(value);
        }
        return Integer.valueOf(value3);
    }

    public final int nextAlarmManagerId() {
        androidx.work.impl.WorkDatabase workDatabase2 = this.workDatabase;
        androidx.work.impl.utils.e item = new androidx.work.impl.utils.e(this);
        Object object = ((androidx.room.RoomDatabase) workDatabase2).runInTransaction((java.util.concurrent.Callable) item);
        kotlin.jvm.internal.p.f(object, "workDatabase.runInTransa\u2026ANAGER_ID_KEY)\n        })");
        Number number = (Number) object;
        return number.intValue();
    }

    public final int nextJobSchedulerIdWithRange(int value, int value2) {
        androidx.work.impl.WorkDatabase workDatabase2 = this.workDatabase;
        androidx.work.impl.utils.f item = new androidx.work.impl.utils.f(this, value, value2);
        Object object = ((androidx.room.RoomDatabase) workDatabase2).runInTransaction((java.util.concurrent.Callable) item);
        kotlin.jvm.internal.p.f(object, "workDatabase.runInTransa\u2026            id\n        })");
        Number number = (Number) object;
        return number.intValue();
    }
}
