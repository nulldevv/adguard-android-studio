package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class Migration_12_13 extends androidx.room.migration.Migration {
    public static final androidx.work.impl.Migration_12_13 INSTANCE;

    static {
        androidx.work.impl.Migration_12_13 migration_12_13 = new androidx.work.impl.Migration_12_13();
        INSTANCE = migration_12_13;
    }

    private Migration_12_13() {
        super(12, 13);
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        db.execSQL("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db.execSQL("UPDATE workspec SET content_uri_triggers = x\'\' WHERE content_uri_triggers is NULL");
    }
}
