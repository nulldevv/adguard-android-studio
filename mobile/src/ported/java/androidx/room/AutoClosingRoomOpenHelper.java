package androidx.room;

/** AutoClosingRoomOpenHelper.kt */
public final class AutoClosingRoomOpenHelper implements androidx.sqlite.db.SupportSQLiteOpenHelper, androidx.room.DelegatingOpenHelper {
    public final androidx.room.AutoCloser autoCloser;
    private final androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingDb;
    private final androidx.sqlite.db.SupportSQLiteOpenHelper delegate;

    public AutoClosingRoomOpenHelper(androidx.sqlite.db.SupportSQLiteOpenHelper delegate, androidx.room.AutoCloser autoCloser) {
        kotlin.jvm.internal.p.g((Object) delegate, "delegate");
        kotlin.jvm.internal.p.g((Object) autoCloser, "autoCloser");
        this.delegate = delegate;
        this.autoCloser = autoCloser;
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.getDelegate();
        autoCloser.init(supportSQLiteOpenHelper);
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingSupportSQLiteDatabase = new androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase(autoCloser);
        this.autoClosingDb = autoClosingSupportSQLiteDatabase;
    }

    public void close() {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingSupportSQLiteDatabase = this.autoClosingDb;
        autoClosingSupportSQLiteDatabase.close();
    }

    public String getDatabaseName() {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.delegate;
        return supportSQLiteOpenHelper.getDatabaseName();
    }

    public androidx.sqlite.db.SupportSQLiteOpenHelper getDelegate() {
        return this.delegate;
    }

    public androidx.sqlite.db.SupportSQLiteDatabase getReadableDatabase() {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingSupportSQLiteDatabase = this.autoClosingDb;
        autoClosingSupportSQLiteDatabase.pokeOpen();
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingSupportSQLiteDatabase2 = this.autoClosingDb;
        return autoClosingSupportSQLiteDatabase2;
    }

    public androidx.sqlite.db.SupportSQLiteDatabase getWritableDatabase() {
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingSupportSQLiteDatabase = this.autoClosingDb;
        autoClosingSupportSQLiteDatabase.pokeOpen();
        androidx.room.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase autoClosingSupportSQLiteDatabase2 = this.autoClosingDb;
        return autoClosingSupportSQLiteDatabase2;
    }

    public void setWriteAheadLoggingEnabled(boolean flag) {
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.delegate;
        supportSQLiteOpenHelper.setWriteAheadLoggingEnabled(flag);
    }
}
