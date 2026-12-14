package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class AutoMigration_14_15 implements androidx.room.migration.AutoMigrationSpec {
    public AutoMigration_14_15() {}

    public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        db.execSQL("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        android.content.ContentValues contentValues = new android.content.ContentValues(1);
        long value = System.currentTimeMillis();
        Long item = Long.valueOf(value);
        contentValues.put("last_enqueue_time", item);
        Object[] array = new Object[0];
        db.update("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", array);
    }
}
