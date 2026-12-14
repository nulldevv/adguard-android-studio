package lowered.androidx.work.impl.utils;

/** androidx.work.impl.utils.IdGeneratorKt */
public final class IdGeneratorKt {
    public static final int INITIAL_ID = 0;
    public static final String NEXT_ALARM_MANAGER_ID_KEY = "next_alarm_manager_id";
    public static final String NEXT_JOB_SCHEDULER_ID_KEY = "next_job_scheduler_id";
    public static final String PREFERENCE_FILE_KEY = "androidx.work.util.id";

    /** access$nextId(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I */
    public static int access$nextId(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.work.impl.utils.IdGeneratorKt.nextId(arg1, arg2);
        return iA0;
    }

    /** access$updatePreference(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;I)V */
    public static void access$updatePreference(Object arg1, Object arg2, int arg3) throws Throwable {
        api.androidx.work.impl.utils.IdGeneratorKt.updatePreference(arg1, arg2, arg3);
        return;
    }

    /** migrateLegacyIdGenerator(Landroid/content/Context;Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void migrateLegacyIdGenerator(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
                    o1 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o1);
                    o1 = "sqLiteDatabase";
                    api.kotlin.jvm.internal.p.f(arg2, o1);
                    o1 = "androidx.work.util.id";
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.content.Context) arg1).getSharedPreferences(o1, i2);
                    o1 = "next_job_scheduler_id";
                    i3 = ((api.android.content.SharedPreferences) arg1).contains(o1);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    i3 = ((api.android.content.SharedPreferences) arg1).contains(o1);
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    i3 = ((api.android.content.SharedPreferences) arg1).getInt(o1, i2);
                    o4 = "next_alarm_manager_id";
                    i2 = ((api.android.content.SharedPreferences) arg1).getInt(o4, i2);
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).beginTransaction();
                case 3:
                    try {
                        o3 = api.java.lang.Integer.valueOf(i3);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o3};
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).execSQL(o0, o1);
                        o1 = api.java.lang.Integer.valueOf(i2);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) o1};
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).execSQL(o0, o1);
                        arg1 = ((api.android.content.SharedPreferences) arg1).edit();
                        arg1 = ((api.android.content.SharedPreferences$Editor) arg1).clear();
                        ((api.android.content.SharedPreferences$Editor) arg1).apply();
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).endTransaction();
                case 5:
                    return;
                case 6:
                    arg1 = caughtError;
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).endTransaction();
                    throw (Throwable) arg1;
            }
        }
    }

    /** nextId(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I */
    public static int nextId(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.WorkDatabase) arg1).preferenceDao();
                    o0 = ((api.androidx.work.impl.model.PreferenceDao) o0).getLongValue(arg2);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.java.lang.Long) o0).longValue();
                    i0 = (int) l2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i2 = 0x7fffffff;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = i0 + 1;
                case 6:
                    api.androidx.work.impl.utils.IdGeneratorKt.updatePreference(arg1, arg2, i1);
                    return i0;
            }
        }
    }

    /** updatePreference(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;I)V */
    public static void updatePreference(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        long l1 = 0L;
        arg1 = ((api.androidx.work.impl.WorkDatabase) arg1).preferenceDao();
        o0 = api.androidx.work.impl.model.Preference.$allocate();
        l1 = (long) arg3;
        oA2 = api.java.lang.Long.valueOf(l1);
        ((api.androidx.work.impl.model.Preference) o0).$init(arg2, oA2);
        ((api.androidx.work.impl.model.PreferenceDao) arg1).insertPreference(o0);
        return;
    }
}
