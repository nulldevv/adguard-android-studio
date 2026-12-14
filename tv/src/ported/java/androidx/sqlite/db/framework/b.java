package androidx.sqlite.db.framework;

/** R8$$SyntheticClass */
public final class b implements android.database.sqlite.SQLiteDatabase.CursorFactory {
    public final B6.p a;

    public b(B6.p item) {
        this.a = item;
    }

    public final android.database.Cursor newCursor(android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, String text, android.database.sqlite.SQLiteQuery sQLiteQuery) {
        B6.p item = this.a;
        return androidx.sqlite.db.framework.FrameworkSQLiteDatabase.i(item, sQLiteDatabase, sQLiteCursorDriver, text, sQLiteQuery);
    }
}
