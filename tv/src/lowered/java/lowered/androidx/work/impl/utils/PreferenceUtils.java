package lowered.androidx.work.impl.utils;

/** androidx.work.impl.utils.PreferenceUtils */
public final class PreferenceUtils {
    public static final String CREATE_PREFERENCE = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
    public static final String INSERT_PREFERENCE = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    public static final String KEY_LAST_CANCEL_ALL_TIME_MS = "last_cancel_all_time_ms";
    public static final String KEY_LAST_FORCE_STOP_MS = "last_force_stop_ms";
    public static final String KEY_RESCHEDULE_NEEDED = "reschedule_needed";
    public static final String PREFERENCES_FILE_NAME = "androidx.work.util.preferences";
    /** Landroidx/work/impl/WorkDatabase; */
    public Object mWorkDatabase;

    /** <init>(Landroidx/work/impl/WorkDatabase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase = arg1;
        return;
    }

    /** a(Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.androidx.work.impl.utils.PreferenceUtils.lambda$getLastCancelAllTimeMillisLiveData$0(arg1);
        return arg1;
    }

    /** lambda$getLastCancelAllTimeMillisLiveData$0(Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object lambda$getLastCancelAllTimeMillisLiveData$0(Object arg1) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) arg1).longValue();
                    block = 3; continue;
                case 2:
                    l0 = 0L;
                case 3:
                    arg1 = api.java.lang.Long.valueOf(l0);
                    return arg1;
            }
        }
    }

    /** migrateLegacyPreferences(Landroid/content/Context;Landroidx/sqlite/db/SupportSQLiteDatabase;)V */
    public static void migrateLegacyPreferences(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i2 = 0, i3 = 0;
        long l5 = 0L, l7 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
                    o1 = "androidx.work.util.preferences";
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.content.Context) arg1).getSharedPreferences(o1, i2);
                    o1 = "reschedule_needed";
                    i3 = ((api.android.content.SharedPreferences) arg1).contains(o1);
                    o4 = "last_cancel_all_time_ms";
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    i3 = ((api.android.content.SharedPreferences) arg1).contains(o4);
                    if (i3 == 0) { block = 7; continue; }
                case 2:
                    l5 = 0L;
                    l7 = ((api.android.content.SharedPreferences) arg1).getLong(o4, l5);
                    i2 = ((api.android.content.SharedPreferences) arg1).getBoolean(o1, i2);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    l5 = 1L;
                case 4:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).beginTransaction();
                case 5:
                    try {
                        o2 = api.java.lang.Long.valueOf(l7);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o4, (api.java.lang.Object) o2};
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).execSQL(o0, o2);
                        o2 = api.java.lang.Long.valueOf(l5);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).execSQL(o0, o1);
                        arg1 = ((api.android.content.SharedPreferences) arg1).edit();
                        arg1 = ((api.android.content.SharedPreferences$Editor) arg1).clear();
                        ((api.android.content.SharedPreferences$Editor) arg1).apply();
                        ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).endTransaction();
                case 7:
                    return;
                case 8:
                    arg1 = caughtError;
                    ((api.androidx.sqlite.db.SupportSQLiteDatabase) arg2).endTransaction();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getLastCancelAllTimeMillis()J */
    public static long getLastCancelAllTimeMillis(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
                    o0 = ((api.androidx.work.impl.WorkDatabase) o0).preferenceDao();
                    o1 = "last_cancel_all_time_ms";
                    o0 = ((api.androidx.work.impl.model.PreferenceDao) o0).getLongValue(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    block = 3; continue;
                case 2:
                    l0 = 0L;
                case 3:
                    return l0;
            }
        }
    }

    /** getLastCancelAllTimeMillisLiveData()Landroidx/lifecycle/LiveData; */
    public static Object getLastCancelAllTimeMillisLiveData(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
        o0 = ((api.androidx.work.impl.WorkDatabase) o0).preferenceDao();
        o1 = "last_cancel_all_time_ms";
        o0 = ((api.androidx.work.impl.model.PreferenceDao) o0).getObservableLongValue(o1);
        o1 = api.androidx.work.impl.utils.g.$allocate();
        ((api.androidx.work.impl.utils.g) o1).$init();
        o0 = api.androidx.lifecycle.Transformations.map(o0, o1);
        return o0;
    }

    /** getLastForceStopEventMillis()J */
    public static long getLastForceStopEventMillis(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
                    o0 = ((api.androidx.work.impl.WorkDatabase) o0).preferenceDao();
                    o1 = "last_force_stop_ms";
                    o0 = ((api.androidx.work.impl.model.PreferenceDao) o0).getLongValue(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    return l0;
                case 2:
                    l0 = 0L;
                    return l0;
            }
        }
    }

    /** getNeedsReschedule()Z */
    public static int getNeedsReschedule(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
                    o0 = ((api.androidx.work.impl.WorkDatabase) o0).preferenceDao();
                    o1 = "reschedule_needed";
                    o0 = ((api.androidx.work.impl.model.PreferenceDao) o0).getLongValue(o1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    l0 = ((api.java.lang.Long) o0).longValue();
                    l2 = 1L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** setLastCancelAllTimeMillis(J)V */
    public static void setLastCancelAllTimeMillis(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = api.androidx.work.impl.model.Preference.$allocate();
        oA1 = api.java.lang.Long.valueOf(arg1);
        oA2 = "last_cancel_all_time_ms";
        ((api.androidx.work.impl.model.Preference) o0).$init(oA2, oA1);
        oA1 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
        oA1 = ((api.androidx.work.impl.WorkDatabase) oA1).preferenceDao();
        ((api.androidx.work.impl.model.PreferenceDao) oA1).insertPreference(o0);
        return;
    }

    /** setLastForceStopEventMillis(J)V */
    public static void setLastForceStopEventMillis(Object self, long arg1) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        o0 = api.androidx.work.impl.model.Preference.$allocate();
        oA1 = api.java.lang.Long.valueOf(arg1);
        oA2 = "last_force_stop_ms";
        ((api.androidx.work.impl.model.Preference) o0).$init(oA2, oA1);
        oA1 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
        oA1 = ((api.androidx.work.impl.WorkDatabase) oA1).preferenceDao();
        ((api.androidx.work.impl.model.PreferenceDao) oA1).insertPreference(o0);
        return;
    }

    /** setNeedsReschedule(Z)V */
    public static void setNeedsReschedule(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = api.androidx.work.impl.model.Preference.$allocate();
        o1 = "reschedule_needed";
        ((api.androidx.work.impl.model.Preference) o0).$init(o1, arg1);
        oA1 = ((api.androidx.work.impl.utils.PreferenceUtils) self).mWorkDatabase;
        oA1 = ((api.androidx.work.impl.WorkDatabase) oA1).preferenceDao();
        ((api.androidx.work.impl.model.PreferenceDao) oA1).insertPreference(o0);
        return;
    }
}
