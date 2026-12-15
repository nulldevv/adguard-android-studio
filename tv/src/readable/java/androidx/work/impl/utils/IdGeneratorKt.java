package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import kotlin.jvm.internal.p;

/** IdGenerator.kt */
@kotlin.Metadata(
    d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000\u00a2\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0010\u001a\u00020\u00038\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0012\u001a\u00020\u00018\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00018\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00018\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\u0015\u0010\u0013\u00a8\u0006\u0016"},
    d2 = {"Landroidx/work/impl/WorkDatabase;", "", "key", "", "nextId", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)I", "value", "Lm6/E;", "updatePreference", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "sqLiteDatabase", "migrateLegacyIdGenerator", "(Landroid/content/Context;Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "INITIAL_ID", "I", "NEXT_JOB_SCHEDULER_ID_KEY", "Ljava/lang/String;", "NEXT_ALARM_MANAGER_ID_KEY", "PREFERENCE_FILE_KEY", "work-runtime_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class IdGeneratorKt {
    private IdGeneratorKt() {}

    public static final int INITIAL_ID = 0;
    public static final String NEXT_ALARM_MANAGER_ID_KEY = "next_alarm_manager_id";
    public static final String NEXT_JOB_SCHEDULER_ID_KEY = "next_job_scheduler_id";
    public static final String PREFERENCE_FILE_KEY = "androidx.work.util.id";

    public static final int access$nextId(WorkDatabase workDatabase, String text) {
        return nextId(workDatabase, text);
    }

    public static final void access$updatePreference(WorkDatabase workDatabase, String text, int number) {
        updatePreference(workDatabase, text, number);
    }

    public static final void migrateLegacyIdGenerator(Context context, SupportSQLiteDatabase sqLiteDatabase) {
        p.f(context, "context");
        p.f(sqLiteDatabase, "sqLiteDatabase");
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int number = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int number2 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.beginTransaction();

            try {
                sqLiteDatabase.execSQL(
                    "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", number}
                );
                sqLiteDatabase.execSQL(
                    "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", number2}
                );
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.setTransactionSuccessful();
            } finally {
                sqLiteDatabase.endTransaction();
            }
        }
    }

    private static final int nextId(WorkDatabase workDatabase, String text) {
        Long value = workDatabase.preferenceDao().getLongValue(text);
        int number = 0;
        int number2;
        if (value != null) {
            number2 = (int)value.longValue();
        } else {
            number2 = 0;
        }

        if (number2 != Integer.MAX_VALUE) {
            number = number2 + 1;
        }

        updatePreference(workDatabase, text, number);
        return number2;
    }

    private static final void updatePreference(WorkDatabase workDatabase, String text, int number) {
        workDatabase.preferenceDao().insertPreference(new Preference(text, (long)number));
    }
}
