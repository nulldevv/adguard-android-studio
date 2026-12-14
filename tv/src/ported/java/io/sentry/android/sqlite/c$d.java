package io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt */
public final class c$d extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.c e;
    public final String i;

    public c$d(io.sentry.android.sqlite.c item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final android.database.Cursor a() {
        io.sentry.android.sqlite.c item = this.e;
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = io.sentry.android.sqlite.c.f(item);
        String text = this.i;
        return supportSQLiteDatabase.query(text);
    }

    public Object invoke() {
        android.database.Cursor cursor = this.a();
        return cursor;
    }
}
