package androidx.sqlite.db;

/** SupportSQLiteProgram.kt */
public interface SupportSQLiteProgram extends java.io.Closeable {
    void bindBlob(int value, byte[] array);

    void bindDouble(int value, double value2);

    void bindLong(int value, long value2);

    void bindNull(int value);

    void bindString(int value, String text);

    void clearBindings();
}
