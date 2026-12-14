package androidx.sqlite.db;

/** SupportSQLiteDatabase.kt */
public interface SupportSQLiteDatabase extends java.io.Closeable {
    void beginTransaction();

    void beginTransactionNonExclusive();

    void beginTransactionWithListener(android.database.sqlite.SQLiteTransactionListener sQLiteTransactionListener);

    void beginTransactionWithListenerNonExclusive(android.database.sqlite.SQLiteTransactionListener sQLiteTransactionListener);

    androidx.sqlite.db.SupportSQLiteStatement compileStatement(String text);

    int delete(String text, String text2, Object[] array);

    void disableWriteAheadLogging();

    boolean enableWriteAheadLogging();

    void endTransaction();

    default void execPerConnectionSQL(String sql, Object[] array) {
        kotlin.jvm.internal.p.g((Object) sql, "sql");
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    void execSQL(String text);

    void execSQL(String text, Object[] array);

    java.util.List getAttachedDbs();

    long getMaximumSize();

    long getPageSize();

    String getPath();

    int getVersion();

    boolean inTransaction();

    long insert(String text, int value, android.content.ContentValues contentValues);

    boolean isDatabaseIntegrityOk();

    boolean isDbLockedByCurrentThread();

    default boolean isExecPerConnectionSQLSupported() {
        return false;
    }

    boolean isOpen();

    boolean isReadOnly();

    boolean isWriteAheadLoggingEnabled();

    boolean needUpgrade(int value);

    android.database.Cursor query(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery);

    android.database.Cursor query(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery, android.os.CancellationSignal cancellationSignal);

    android.database.Cursor query(String text);

    android.database.Cursor query(String text, Object[] array);

    void setForeignKeyConstraintsEnabled(boolean flag);

    void setLocale(java.util.Locale locale);

    void setMaxSqlCacheSize(int value);

    long setMaximumSize(long value);

    void setPageSize(long value);

    void setTransactionSuccessful();

    void setVersion(int value);

    int update(String text, int value, android.content.ContentValues contentValues, String text2, Object[] array);

    boolean yieldIfContendedSafely();

    boolean yieldIfContendedSafely(long value);
}
