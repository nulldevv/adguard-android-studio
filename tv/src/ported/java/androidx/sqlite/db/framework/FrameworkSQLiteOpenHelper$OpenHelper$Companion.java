package androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelper.kt */
public final class FrameworkSQLiteOpenHelper$OpenHelper$Companion {
    private FrameworkSQLiteOpenHelper$OpenHelper$Companion() {}

    public FrameworkSQLiteOpenHelper$OpenHelper$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final androidx.sqlite.db.framework.FrameworkSQLiteDatabase getWrappedDb(androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper$DBRefHolder refHolder, android.database.sqlite.SQLiteDatabase sqLiteDatabase) {
        kotlin.jvm.internal.p.f((Object) refHolder, "refHolder");
        kotlin.jvm.internal.p.f((Object) sqLiteDatabase, "sqLiteDatabase");
        androidx.sqlite.db.framework.FrameworkSQLiteDatabase frameworkSQLiteDatabase = refHolder.getDb();
        if (frameworkSQLiteDatabase == null) {
            androidx.sqlite.db.framework.FrameworkSQLiteDatabase frameworkSQLiteDatabase2 = new androidx.sqlite.db.framework.FrameworkSQLiteDatabase(sqLiteDatabase);
            refHolder.setDb(frameworkSQLiteDatabase2);
            return frameworkSQLiteDatabase2;
        }
        boolean flag = frameworkSQLiteDatabase.isDelegate(sqLiteDatabase);
        if (flag) {
            return frameworkSQLiteDatabase;
        }
        androidx.sqlite.db.framework.FrameworkSQLiteDatabase frameworkSQLiteDatabase3 = new androidx.sqlite.db.framework.FrameworkSQLiteDatabase(sqLiteDatabase);
        refHolder.setDb(frameworkSQLiteDatabase3);
        return frameworkSQLiteDatabase3;
    }
}
