package io.sentry.android.sqlite;

/** SentrySupportSQLiteOpenHelper.kt */
public final class d$c extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.sqlite.d e;

    public d$c(io.sentry.android.sqlite.d item) {
        super(0);
        this.e = item;
    }

    public final io.sentry.android.sqlite.c a() {
        io.sentry.android.sqlite.d item = this.e;
        androidx.sqlite.db.SupportSQLiteOpenHelper supportSQLiteOpenHelper = io.sentry.android.sqlite.d.f(item);
        androidx.sqlite.db.SupportSQLiteDatabase supportSQLiteDatabase = supportSQLiteOpenHelper.getWritableDatabase();
        io.sentry.android.sqlite.d item2 = this.e;
        io.sentry.android.sqlite.a item3 = io.sentry.android.sqlite.d.i(item2);
        return new io.sentry.android.sqlite.c(supportSQLiteDatabase, item3);
    }

    public Object invoke() {
        io.sentry.android.sqlite.c item = this.a();
        return item;
    }
}
