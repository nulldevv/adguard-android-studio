package androidx.room.migration;

/** Migration.kt */
public final class MigrationKt {
    private MigrationKt() {}

    public static final androidx.room.migration.Migration Migration(int value, int value2, kotlin.jvm.functions.Function1 migrate) {
        kotlin.jvm.internal.p.f((Object) migrate, "migrate");
        androidx.room.migration.MigrationImpl migrationImpl = new androidx.room.migration.MigrationImpl(value, value2, migrate);
        return migrationImpl;
    }
}
