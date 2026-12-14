package androidx.sqlite.db.framework;

/** FrameworkSQLiteDatabase.kt */
final class FrameworkSQLiteDatabase$query$cursorFactory$1 extends kotlin.jvm.internal.r implements t7.p {
    final androidx.sqlite.db.SupportSQLiteQuery $query;

    public FrameworkSQLiteDatabase$query$cursorFactory$1(androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery) {
        super(4);
        this.$query = supportSQLiteQuery;
    }

    public final android.database.sqlite.SQLiteCursor invoke(android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, String text, android.database.sqlite.SQLiteQuery sQLiteQuery) {
        androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery = this.$query;
        kotlin.jvm.internal.p.d((Object) sQLiteQuery);
        androidx.sqlite.db.framework.FrameworkSQLiteProgram frameworkSQLiteProgram = new androidx.sqlite.db.framework.FrameworkSQLiteProgram((android.database.sqlite.SQLiteProgram) sQLiteQuery);
        supportSQLiteQuery.bindTo((androidx.sqlite.db.SupportSQLiteProgram) frameworkSQLiteProgram);
        return new android.database.sqlite.SQLiteCursor(sQLiteCursorDriver, text, sQLiteQuery);
    }

    public Object invoke(Object object, Object object2, Object object3, Object object4) {
        android.database.sqlite.SQLiteDatabase sQLiteDatabase = (android.database.sqlite.SQLiteDatabase) object;
        android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver = (android.database.sqlite.SQLiteCursorDriver) object2;
        String text = (String) object3;
        android.database.sqlite.SQLiteQuery sQLiteQuery = (android.database.sqlite.SQLiteQuery) object4;
        android.database.sqlite.SQLiteCursor sQLiteCursor = this.invoke(sQLiteDatabase, sQLiteCursorDriver, text, sQLiteQuery);
        return sQLiteCursor;
    }
}
