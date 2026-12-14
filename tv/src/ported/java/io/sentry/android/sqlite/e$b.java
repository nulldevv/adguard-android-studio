package io.sentry.android.sqlite;

/** SentrySupportSQLiteStatement.kt */
public final class e$b extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.e e;

    public e$b(io.sentry.android.sqlite.e item) {
        super(0);
        this.e = item;
    }

    public final Long a() {
        io.sentry.android.sqlite.e item = this.e;
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = io.sentry.android.sqlite.e.f(item);
        long value = supportSQLiteStatement.executeInsert();
        return Long.valueOf(value);
    }

    public Object invoke() {
        Long item = this.a();
        return item;
    }
}
