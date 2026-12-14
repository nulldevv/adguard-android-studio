package io.sentry.android.sqlite;

/** SentrySupportSQLiteStatement.kt */
public final class e$c extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.e e;

    public e$c(io.sentry.android.sqlite.e item) {
        super(0);
        this.e = item;
    }

    public final Integer a() {
        io.sentry.android.sqlite.e item = this.e;
        androidx.sqlite.db.SupportSQLiteStatement supportSQLiteStatement = io.sentry.android.sqlite.e.f(item);
        int value = supportSQLiteStatement.executeUpdateDelete();
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
