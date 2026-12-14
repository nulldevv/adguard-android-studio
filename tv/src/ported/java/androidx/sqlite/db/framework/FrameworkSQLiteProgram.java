package androidx.sqlite.db.framework;

/** FrameworkSQLiteProgram.kt */
public class FrameworkSQLiteProgram implements androidx.sqlite.db.SupportSQLiteProgram {
    private final android.database.sqlite.SQLiteProgram delegate;

    public FrameworkSQLiteProgram(android.database.sqlite.SQLiteProgram delegate) {
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        this.delegate = delegate;
    }

    public void bindBlob(int value, byte[] value2) {
        kotlin.jvm.internal.p.f((Object) value2, "value");
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        sQLiteProgram.bindBlob(value, value2);
    }

    public void bindDouble(int value, double value2) {
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        sQLiteProgram.bindDouble(value, value2);
    }

    public void bindLong(int value, long value2) {
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        sQLiteProgram.bindLong(value, value2);
    }

    public void bindNull(int value) {
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        sQLiteProgram.bindNull(value);
    }

    public void bindString(int value, String value2) {
        kotlin.jvm.internal.p.f((Object) value2, "value");
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        sQLiteProgram.bindString(value, value2);
    }

    public void clearBindings() {
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        sQLiteProgram.clearBindings();
    }

    public void close() {
        android.database.sqlite.SQLiteProgram sQLiteProgram = this.delegate;
        ((android.database.sqlite.SQLiteClosable) sQLiteProgram).close();
    }
}
