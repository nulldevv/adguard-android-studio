package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_8_9 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_8_9 INSTANCE;

    static {
        androidx.work.impl.Migration_8_9 migration_8_9 = new androidx.work.impl.Migration_8_9();
        INSTANCE = migration_8_9;
    }

    private Migration_8_9() {
        super(8, 9);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
