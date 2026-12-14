package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.SystemIdInfoDao_Impl$1 */
public final class SystemIdInfoDao_Impl$1 {
    /** Landroidx/work/impl/model/SystemIdInfoDao_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/model/SystemIdInfoDao_Impl;Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl$1) self).this$0 = arg1;
        ((api.androidx.room.EntityInsertionAdapter) self).$init(arg2);
        return;
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Landroidx/work/impl/model/SystemIdInfo;)V */
    public static void bind(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.SystemIdInfo) arg2).workSpecId;
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, o0);
                case 3:
                    i0 = ((api.androidx.work.impl.model.SystemIdInfo) arg2).getGeneration();
                    l0 = (long) i0;
                    i2 = 2;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i2, l0);
                    iA2 = ((api.androidx.work.impl.model.SystemIdInfo) arg2).systemId;
                    l0 = (long) iA2;
                    iA2 = 3;
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(iA2, l0);
                    return;
            }
        }
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public static void bind$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.model.SystemIdInfo.class);
        ((api.androidx.work.impl.model.SystemIdInfoDao_Impl$1) self).bind(arg1, arg2);
        return;
    }

    /** createQuery()Ljava/lang/String; */
    public static Object createQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        return o0;
    }
}
