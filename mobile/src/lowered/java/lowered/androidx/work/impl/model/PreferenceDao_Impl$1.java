package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.PreferenceDao_Impl$1 */
public final class PreferenceDao_Impl$1 {
    /** Landroidx/work/impl/model/PreferenceDao_Impl; */
    public Object this$0;

    /** <init>(Landroidx/work/impl/model/PreferenceDao_Impl;Landroidx/room/RoomDatabase;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.PreferenceDao_Impl$1) self).this$0 = arg1;
        ((api.androidx.room.EntityInsertionAdapter) self).$init(arg2);
        return;
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Landroidx/work/impl/model/Preference;)V */
    public static void bind(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.Preference) arg2).getKey();
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.work.impl.model.Preference) arg2).getKey();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindString(i1, o0);
                case 3:
                    o0 = ((api.androidx.work.impl.model.Preference) arg2).getValue();
                    i1 = 2;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindNull(i1);
                    block = 6; continue;
                case 5:
                    arg2 = ((api.androidx.work.impl.model.Preference) arg2).getValue();
                    l2 = ((api.java.lang.Long) arg2).longValue();
                    ((api.androidx.sqlite.db.SupportSQLiteProgram) arg1).bindLong(i1, l2);
                case 6:
                    return;
            }
        }
    }

    /** bind(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V */
    public static void bind$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.androidx.work.impl.model.Preference.class);
        ((api.androidx.work.impl.model.PreferenceDao_Impl$1) self).bind(arg1, arg2);
        return;
    }

    /** createQuery()Ljava/lang/String; */
    public static Object createQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        return o0;
    }
}
