package androidx.sqlite.db.framework;

/** R8$$SyntheticClass */
public final class c implements android.database.DatabaseErrorHandler {
    public final androidx.sqlite.db.SupportSQLiteOpenHelper$Callback a;
    public final androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder b;

    public c(androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback, androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder dBRefHolder) {
        this.a = callback;
        this.b = dBRefHolder;
    }

    public final void onCorruption(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        androidx.sqlite.db.SupportSQLiteOpenHelper$Callback callback = this.a;
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder dBRefHolder = this.b;
        androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$OpenHelper.f(callback, dBRefHolder, sQLiteDatabase);
    }
}
