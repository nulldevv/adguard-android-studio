package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class AutoMigration_19_20 implements androidx.room.migration.AutoMigrationSpec {
    public AutoMigration_19_20() {}

    public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }
}
