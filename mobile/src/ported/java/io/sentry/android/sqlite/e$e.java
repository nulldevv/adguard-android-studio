package io.sentry.android.sqlite;

/** SentrySupportSQLiteStatement.kt */
public final class e$e extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.sqlite.e e;

    public e$e(io.sentry.android.sqlite.e item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        io.sentry.android.sqlite.e item = this.e;
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = io.sentry.android.sqlite.e.f(item);
        return supportSQLiteStatement.simpleQueryForString();
    }
}
