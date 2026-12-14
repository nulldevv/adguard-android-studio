package io.sentry.android.sqlite;

/** SentrySupportSQLiteStatement.kt */
public final class e$a extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.sqlite.e e;

    public e$a(io.sentry.android.sqlite.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        io.sentry.android.sqlite.e item = this.e;
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = io.sentry.android.sqlite.e.f(item);
        supportSQLiteStatement.execute();
    }
}
