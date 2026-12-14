package io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt */
public final class c$f extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.c e;
    public final androidx.sqlite.db.SupportSQLiteQuery i;

    public c$f(io.sentry.android.sqlite.c item, androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery) {
        super(0);
        this.e = item;
        this.i = supportSQLiteQuery;
    }

    public final android.database.Cursor a() {
        io.sentry.android.sqlite.c item = this.e;
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = io.sentry.android.sqlite.c.f(item);
        androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery = this.i;
        return supportSQLiteDatabase.query(supportSQLiteQuery);
    }

    public Object invoke() {
        android.database.Cursor cursor = this.a();
        return cursor;
    }
}
