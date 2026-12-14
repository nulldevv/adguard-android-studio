package androidx.sqlite.db;

/** SupportSQLiteOpenHelper.kt */
public interface SupportSQLiteOpenHelper extends java.io.Closeable {
    void close();

    String getDatabaseName();

    androidx.sqlite.db.SupportSQLiteDatabase getReadableDatabase();

    androidx.sqlite.db.SupportSQLiteDatabase getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean flag);
}
