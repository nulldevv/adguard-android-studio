package androidx.room.migration;

/** Migration.kt */
final class MigrationImpl extends androidx.room.migration.Migration {
    private final kotlin.jvm.functions.Function1 migrateCallback;

    public MigrationImpl(int value, int value2, kotlin.jvm.functions.Function1 migrateCallback) {
        super(value, value2);
        kotlin.jvm.internal.p.g((Object) migrateCallback, "migrateCallback");
        this.migrateCallback = migrateCallback;
    }

    public final kotlin.jvm.functions.Function1 getMigrateCallback() {
        return this.migrateCallback;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase database) {
        kotlin.jvm.internal.p.g((Object) database, "database");
        kotlin.jvm.functions.Function1 function1 = this.migrateCallback;
        function1.invoke((Object) database);
    }
}
