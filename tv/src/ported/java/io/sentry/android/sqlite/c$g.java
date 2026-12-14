package io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt */
public final class c$g extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.c e;
    public final androidx.sqlite.db.SupportSQLiteQuery i;
    public final android.os.CancellationSignal j;

    public c$g(io.sentry.android.sqlite.c item, androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery, android.os.CancellationSignal cancellationSignal) {
        super(0);
        this.e = item;
        this.i = supportSQLiteQuery;
        this.j = cancellationSignal;
    }

    public final android.database.Cursor a() {
        io.sentry.android.sqlite.c item = this.e;
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = io.sentry.android.sqlite.c.f(item);
        androidx.sqlite.db.SupportSQLiteQuery supportSQLiteQuery = this.i;
        android.os.CancellationSignal cancellationSignal = this.j;
        return supportSQLiteDatabase.query(supportSQLiteQuery, cancellationSignal);
    }

    public Object invoke() {
        android.database.Cursor cursor = this.a();
        return cursor;
    }
}
