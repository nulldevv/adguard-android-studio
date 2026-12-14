package io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt */
public final class c$b extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.c e;
    public final String i;

    public c$b(io.sentry.android.sqlite.c item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        io.sentry.android.sqlite.c item = this.e;
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = io.sentry.android.sqlite.c.f(item);
        String text = this.i;
        supportSQLiteDatabase.execSQL(text);
    }
}
