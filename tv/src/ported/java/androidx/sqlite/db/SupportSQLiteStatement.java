package androidx.sqlite.db;

/** SupportSQLiteStatement.kt */
public interface SupportSQLiteStatement extends androidx.sqlite.db.SupportSQLiteProgram {
    void execute();

    long executeInsert();

    int executeUpdateDelete();

    long simpleQueryForLong();

    String simpleQueryForString();
}
