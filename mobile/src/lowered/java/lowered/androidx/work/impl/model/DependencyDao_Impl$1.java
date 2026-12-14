package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.DependencyDao_Impl$1 */
public final class DependencyDao_Impl$1 {
    /** Landroidx/work/impl/model/DependencyDao_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/model/DependencyDao_Impl;Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.DependencyDao_Impl$1) self).this$0 = arg1;
        ((api.androidx.room.EntityInsertionAdapter) self).$init(arg2);
        return;
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Landroidx/work/impl/model/Dependency;)V */
    public static void bind(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.Dependency) arg2).getWorkSpecId();
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.work.impl.model.Dependency) arg2).getWorkSpecId();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, o0);
                case 3:
                    o0 = ((api.androidx.work.impl.model.Dependency) arg2).getPrerequisiteId();
                    i1 = 2;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 6; continue;
                case 5:
                    arg2 = ((api.androidx.work.impl.model.Dependency) arg2).getPrerequisiteId();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public static void bind$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.model.Dependency.class);
        ((api.androidx.work.impl.model.DependencyDao_Impl$1) self).bind(arg1, arg2);
        return;
    }

    /** createQuery()Ljava/lang/String; */
    public static Object createQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        return o0;
    }
}
