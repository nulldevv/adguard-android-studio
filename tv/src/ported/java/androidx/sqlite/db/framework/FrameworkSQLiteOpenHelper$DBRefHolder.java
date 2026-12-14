package androidx.sqlite.db.framework;

/** FrameworkSQLiteOpenHelper.kt */
final class FrameworkSQLiteOpenHelper$DBRefHolder {
    private androidx.sqlite.db.framework.FrameworkSQLiteDatabase db;

    public FrameworkSQLiteOpenHelper$DBRefHolder(androidx.sqlite.db.framework.FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        this.db = frameworkSQLiteDatabase;
    }

    public final androidx.sqlite.db.framework.FrameworkSQLiteDatabase getDb() {
        return this.db;
    }

    public final void setDb(androidx.sqlite.db.framework.FrameworkSQLiteDatabase frameworkSQLiteDatabase) {
        this.db = frameworkSQLiteDatabase;
    }
}
