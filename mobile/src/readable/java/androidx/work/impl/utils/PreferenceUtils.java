package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;

public class PreferenceUtils {
    public static final String CREATE_PREFERENCE = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
    public static final String INSERT_PREFERENCE = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    public static final String KEY_LAST_CANCEL_ALL_TIME_MS = "last_cancel_all_time_ms";
    private static final String KEY_LAST_FORCE_STOP_MS = "last_force_stop_ms";
    public static final String KEY_RESCHEDULE_NEEDED = "reschedule_needed";
    public static final String PREFERENCES_FILE_NAME = "androidx.work.util.preferences";
    private final WorkDatabase mWorkDatabase;

    public PreferenceUtils(WorkDatabase mWorkDatabase) {
        this.mWorkDatabase = mWorkDatabase;
    }

    public static Long a(Long value) {
        return lambda$getLastCancelAllTimeMillisLiveData$0(value);
    }

    private static Long lambda$getLastCancelAllTimeMillisLiveData$0(Long value) {
        long number;
        if (value != null) {
            number = value;
        } else {
            number = 0L;
        }

        return number;
    }

    public static void migrateLegacyPreferences(Context context, SupportSQLiteDatabase supportSQLiteDatabase) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long number = 0L;
            long number2 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                number = 1L;
            }

            supportSQLiteDatabase.beginTransaction();

            try {
                supportSQLiteDatabase.execSQL(
                    "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", number2}
                );
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", number});
                sharedPreferences.edit().clear().apply();
                supportSQLiteDatabase.setTransactionSuccessful();
            } finally {
                supportSQLiteDatabase.endTransaction();
            }
        }
    }

    public long getLastCancelAllTimeMillis() {
        Long value = this.mWorkDatabase.preferenceDao().getLongValue("last_cancel_all_time_ms");
        long number;
        if (value != null) {
            number = value;
        } else {
            number = 0L;
        }

        return number;
    }

    public LiveData getLastCancelAllTimeMillisLiveData() {
        return Transformations.map(this.mWorkDatabase.preferenceDao().getObservableLongValue("last_cancel_all_time_ms"), new g());
    }

    public long getLastForceStopEventMillis() {
        Long value = this.mWorkDatabase.preferenceDao().getLongValue("last_force_stop_ms");
        return value != null ? value : 0L;
    }

    public boolean getNeedsReschedule() {
        Long value = this.mWorkDatabase.preferenceDao().getLongValue("reschedule_needed");
        boolean flag = value != null && value == 1L;

        return flag;
    }

    public void setLastCancelAllTimeMillis(long number) {
        Preference preference = new Preference("last_cancel_all_time_ms", number);
        this.mWorkDatabase.preferenceDao().insertPreference(preference);
    }

    public void setLastForceStopEventMillis(long number) {
        Preference preference = new Preference("last_force_stop_ms", number);
        this.mWorkDatabase.preferenceDao().insertPreference(preference);
    }

    public void setNeedsReschedule(boolean flag) {
        Preference preference = new Preference("reschedule_needed", flag);
        this.mWorkDatabase.preferenceDao().insertPreference(preference);
    }
}
