package io.sentry.android.sqlite;

/** SentrySupportSQLiteStatement.kt */
public final class e$d extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.e e;

    public e$d(io.sentry.android.sqlite.e item) {
        super(0);
        this.e = item;
    }

    public final Long a() {
        io.sentry.android.sqlite.e item = this.e;
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = io.sentry.android.sqlite.e.f(item);
        long value = supportSQLiteStatement.simpleQueryForLong();
        return Long.valueOf(value);
    }

    public Object invoke() {
        Long item = this.a();
        return item;
    }
}
