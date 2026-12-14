package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_7_8 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_7_8 INSTANCE;

    static {
        androidx.work.impl.Migration_7_8 migration_7_8 = new androidx.work.impl.Migration_7_8();
        INSTANCE = migration_7_8;
    }

    private Migration_7_8() {
        super(7, 8);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
