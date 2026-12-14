package io.sentry.android.sqlite;

/** SentryCrossProcessCursor.kt */
public final class b$b extends kotlin.jvm.internal.r implements t7.a {
    public final io.sentry.android.sqlite.b e;

    public b$b(io.sentry.android.sqlite.b item) {
        super(0);
        this.e = item;
    }

    public final Integer a() {
        io.sentry.android.sqlite.b item = this.e;
        android.database.CrossProcessCursor crossProcessCursor = io.sentry.android.sqlite.b.f(item);
        int value = ((android.database.Cursor) crossProcessCursor).getCount();
        return Integer.valueOf(value);
    }

    public Object invoke() {
        Integer integer = this.a();
        return integer;
    }
}
