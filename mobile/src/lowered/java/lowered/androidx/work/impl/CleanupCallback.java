package lowered.androidx.work.impl;

/** androidx.work.impl.CleanupCallback */
public final class CleanupCallback {
    /** Landroidx/work/Clock; */
    public Object clock;

    /** <init>(Landroidx/work/Clock;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "clock";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.room.RoomDatabase$Callback) self).$init();
        ((api.androidx.work.impl.CleanupCallback) self).clock = arg1;
        return;
    }

    /** getPruneDate()J */
    public static long getPruneDate(Object self) throws Throwable {
        Object o0 = null;
        long l0 = 0L, l2 = 0L;
        o0 = ((api.androidx.work.impl.CleanupCallback) self).clock;
        l0 = ((api.androidx.work.Clock) o0).currentTimeMillis();
        l2 = api.androidx.work.impl.WorkDatabaseKt.PRUNE_THRESHOLD_MILLIS;
        l0 = l0 - l2;
        return l0;
    }

    /** getPruneSQL()Ljava/lang/String; */
    public static Object getPruneSQL(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.CleanupCallback) self).getPruneDate();
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** getClock()Landroidx/work/Clock; */
    public static Object getClock(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.CleanupCallback) self).clock;
        return o0;
    }

    /** onOpen(Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void onOpen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "db";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.room.RoomDatabase$Callback) self).$parent$onOpen(arg1);
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).beginTransaction();
                case 1:
                    try {
                        o0 = ((api.androidx.work.impl.CleanupCallback) self).getPruneSQL();
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).execSQL(o0);
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).endTransaction();
                    return;
                case 3:
                    o0 = caughtError;
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg1).endTransaction();
                    throw (Throwable) o0;
            }
        }
    }
}
