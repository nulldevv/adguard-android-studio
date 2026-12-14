package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.WorkProgressDao_Impl$2 */
public final class WorkProgressDao_Impl$2 {
    /** Landroidx/work/impl/model/WorkProgressDao_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/model/WorkProgressDao_Impl;Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.WorkProgressDao_Impl$2) self).this$0 = arg1;
        ((api.androidx.room.SharedSQLiteStatement) self).$init(arg2);
        return;
    }

    /** createQuery()Ljava/lang/String; */
    public static Object createQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = "DELETE from WorkProgress where work_spec_id=?";
        return o0;
    }
}
