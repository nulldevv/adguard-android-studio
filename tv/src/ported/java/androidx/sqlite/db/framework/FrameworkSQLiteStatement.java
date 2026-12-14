package androidx.sqlite.db.framework;

/** FrameworkSQLiteStatement.kt */
public final class FrameworkSQLiteStatement extends androidx.sqlite.db.framework.FrameworkSQLiteProgram implements androidx.sqlite.db.SupportSQLiteStatement {
    private final android.database.sqlite.SQLiteStatement delegate;

    public FrameworkSQLiteStatement(android.database.sqlite.SQLiteStatement delegate) {
        super((android.database.sqlite.SQLiteProgram) delegate);
        kotlin.jvm.internal.p.f((Object) delegate, "delegate");
        this.delegate = delegate;
    }

    public void execute() {
        android.database.sqlite.SQLiteStatement sQLiteStatement = this.delegate;
        sQLiteStatement.execute();
    }

    public long executeInsert() {
        android.database.sqlite.SQLiteStatement sQLiteStatement = this.delegate;
        return sQLiteStatement.executeInsert();
    }

    public int executeUpdateDelete() {
        android.database.sqlite.SQLiteStatement sQLiteStatement = this.delegate;
        return sQLiteStatement.executeUpdateDelete();
    }

    public long simpleQueryForLong() {
        android.database.sqlite.SQLiteStatement sQLiteStatement = this.delegate;
        return sQLiteStatement.simpleQueryForLong();
    }

    public String simpleQueryForString() {
        android.database.sqlite.SQLiteStatement sQLiteStatement = this.delegate;
        return sQLiteStatement.simpleQueryForString();
    }
}
