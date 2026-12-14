package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_4_5 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_4_5 INSTANCE;

    static {
        androidx.work.impl.Migration_4_5 migration_4_5 = new androidx.work.impl.Migration_4_5();
        INSTANCE = migration_4_5;
    }

    private Migration_4_5() {
        super(4, 5);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        db.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
