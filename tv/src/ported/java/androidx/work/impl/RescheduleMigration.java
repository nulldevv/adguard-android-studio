package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class RescheduleMigration extends androidx.room.migration.Migration {
    private final android.content.Context mContext;

    public RescheduleMigration(android.content.Context mContext, int value, int value2) {
        super(value, value2);
        kotlin.jvm.internal.p.f((Object) mContext, "mContext");
        this.mContext = mContext;
    }

    public final android.content.Context getMContext() {
        return this.mContext;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        int value = this.endVersion;
        if (value < 10) {
            android.content.Context context = this.mContext;
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
            android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
            android.content.SharedPreferences.Editor editor2 = editor.putBoolean("reschedule_needed", true);
            editor2.apply();
            return;
        }
        Integer integer = Integer.valueOf(1);
        Object[] array = new Object[] {"reschedule_needed", integer};
        db.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", array);
    }
}
