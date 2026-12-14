package androidx.sqlite.db.framework;

/** R8$$SyntheticClass */
public final class a implements android.database.sqlite.SQLiteDatabase.CursorFactory {
    public final androidx.sqlite.db.SupportSQLiteQuery a;

    public a(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery) {
        this.a = supportSQLiteQuery;
    }

    public final android.database.Cursor newCursor(android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, String text, android.database.sqlite.SQLiteQuery sQLiteQuery) {
        androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery = this.a;
        return androidx.sqlite.db.framework.FrameworkSQLiteDatabase.f(supportSQLiteQuery, sQLiteDatabase, sQLiteCursorDriver, text, sQLiteQuery);
    }
}
