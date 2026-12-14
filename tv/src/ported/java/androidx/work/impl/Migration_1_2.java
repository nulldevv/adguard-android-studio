package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_1_2 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_1_2 INSTANCE;

    static {
        androidx.work.impl.Migration_1_2 migration_1_2 = new androidx.work.impl.Migration_1_2();
        INSTANCE = migration_1_2;
    }

    private Migration_1_2() {
        super(1, 2);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        db.execSQL("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        db.execSQL("DROP TABLE IF EXISTS alarmInfo");
        db.execSQL("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
