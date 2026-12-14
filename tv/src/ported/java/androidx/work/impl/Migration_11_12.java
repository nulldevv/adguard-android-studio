package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_11_12 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_11_12 INSTANCE;

    static {
        androidx.work.impl.Migration_11_12 migration_11_12 = new androidx.work.impl.Migration_11_12();
        INSTANCE = migration_11_12;
    }

    private Migration_11_12() {
        super(11, 12);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
