package androidx.sqlite.db;

/** SupportSQLiteQuery.kt */
public interface SupportSQLiteQuery {
    void bindTo(androidx.sqlite.db.SupportSQLiteProgram supportSQLiteProgram);

    int getArgCount();

    String getSql();
}
