package androidx.work.impl;

/** WorkDatabaseMigrations.kt */
public final class WorkMigration9To10 extends androidx.room.migration.Migration {
    private final android.content.Context context;

    public WorkMigration9To10(android.content.Context context) {
        super(9, 10);
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.context = context;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.f((Object) db, "db");
        db.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        android.content.Context context2 = this.context;
        androidx.work.impl.utils.PreferenceUtils.migrateLegacyPreferences(context2, db);
        android.content.Context context3 = this.context;
        androidx.work.impl.utils.IdGeneratorKt.migrateLegacyIdGenerator(context3, db);
    }
}
