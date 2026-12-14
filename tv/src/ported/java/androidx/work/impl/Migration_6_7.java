package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_6_7 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_6_7 INSTANCE;

    static {
        androidx.work.impl.Migration_6_7 migration_6_7 = new androidx.work.impl.Migration_6_7();
        INSTANCE = migration_6_7;
    }

    private Migration_6_7() {
        super(6, 7);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
