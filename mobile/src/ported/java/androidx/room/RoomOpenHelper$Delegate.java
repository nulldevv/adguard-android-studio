package androidx.room;

/** RoomOpenHelper.kt */
public abstract class RoomOpenHelper$Delegate {
    public final int version;

    public RoomOpenHelper$Delegate(int value) {
        this.version = value;
    }

    public abstract void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void onCreate(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void onOpen(androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase);

    public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase database) {
        kotlin.jvm.internal.p.g((Object) database, "database");
    }

    public void onPreMigrate(androidx.sqlite.db.SupportSQLiteDatabase database) {
        kotlin.jvm.internal.p.g((Object) database, "database");
    }

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        this.validateMigration(db);
        return new androidx.room.RoomOpenHelper$ValidationResult(true, (String) null);
    }

    public void validateMigration(androidx.sqlite.db.SupportSQLiteDatabase db) {
        kotlin.jvm.internal.p.g((Object) db, "db");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("validateMigration is deprecated");
        throw unsupportedOperationException;
    }
}
