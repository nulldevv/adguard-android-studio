package io.sentry.android.sqlite;

/** SentrySupportSQLiteDatabase.kt */
public final class c$a extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.sqlite.c e;
    public final String i;
    public final Object[] j;

    public c$a(io.sentry.android.sqlite.c item, String text, Object[] array) {
        super(0);
        this.e = item;
        this.i = text;
        this.j = array;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        io.sentry.android.sqlite.c item = this.e;
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = io.sentry.android.sqlite.c.f(item);
        String text = this.i;
        Object[] array = this.j;
        supportSQLiteDatabase.execPerConnectionSQL(text, array);
    }
}
