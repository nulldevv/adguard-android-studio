package androidx.work.impl;

/** WorkDatabase_AutoMigration_18_19_Impl.java */
class WorkDatabase_AutoMigration_18_19_Impl extends androidx.room.migration.Migration {
    public WorkDatabase_AutoMigration_18_19_Impl() {
        super(18, 19);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.execSQL("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
