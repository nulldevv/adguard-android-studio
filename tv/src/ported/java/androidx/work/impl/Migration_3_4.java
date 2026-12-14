package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_3_4 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_3_4 INSTANCE;

    static {
        androidx.work.impl.Migration_3_4 migration_3_4 = new androidx.work.impl.Migration_3_4();
        INSTANCE = migration_3_4;
    }

    private Migration_3_4() {
        super(3, 4);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
    }
}
