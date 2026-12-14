package androidx.sqlite.db.framework;

/** FrameworkSQLiteDatabase.kt */
public final class FrameworkSQLiteDatabase$Api30Impl {
    public static final androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl INSTANCE;

    static {
        androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl api30Impl = new androidx.sqlite.db.framework.FrameworkSQLiteDatabase$Api30Impl();
        INSTANCE = api30Impl;
    }

    private FrameworkSQLiteDatabase$Api30Impl() {}

    public final void execPerConnectionSQL(android.database.sqlite.SQLiteDatabase sQLiteDatabase, String sql, Object[] array) {
        kotlin.jvm.internal.p.f((Object) sQLiteDatabase, "sQLiteDatabase");
        kotlin.jvm.internal.p.f((Object) sql, "sql");
        sQLiteDatabase.execPerConnectionSQL(sql, array);
    }
}
