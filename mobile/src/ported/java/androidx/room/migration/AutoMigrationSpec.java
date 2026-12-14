package androidx.room.migration;

/** AutoMigrationSpec.java */
public interface AutoMigrationSpec {
    default void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase) {

    }
}
