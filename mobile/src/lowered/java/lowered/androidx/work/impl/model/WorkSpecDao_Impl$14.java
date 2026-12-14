package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.WorkSpecDao_Impl$14 */
public final class WorkSpecDao_Impl$14 {
    /** Landroidx/work/impl/model/WorkSpecDao_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/model/WorkSpecDao_Impl;Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDao_Impl$14) self).this$0 = arg1;
        ((api.androidx.room.SharedSQLiteStatement) self).$init(arg2);
        return;
    }

    /** createQuery()Ljava/lang/String; */
    public static Object createQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        return o0;
    }
}
