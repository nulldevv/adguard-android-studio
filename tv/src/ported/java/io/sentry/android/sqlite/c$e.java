package io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt */
public final class c$e extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.c e;
    public final String i;
    public final Object[] j;

    public c$e(io.sentry.android.sqlite.c item, String text, Object[] array) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = array;
    }

    public final android.database.Cursor a() {
        io.sentry.android.sqlite.c item = this.e;
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = io.sentry.android.sqlite.c.f(item);
        String text = this.i;
        Object[] array = this.j;
        return supportSQLiteDatabase.query(text, array);
    }

    public Object invoke() {
        android.database.Cursor cursor = this.a();
        return cursor;
    }
}
