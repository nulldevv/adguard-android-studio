package io.sentry.android.sqlite;

/** SentryCrossProcessCursor.kt */
public final class b$c extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.b e;
    public final int i;
    public final int j;

    public b$c(io.sentry.android.sqlite.b item, int value, int value2) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = value2;
    }

    public final Boolean invokeTyped() {
        io.sentry.android.sqlite.b item = this.e;
        android.database.CrossProcessCursor crossProcessCursor = io.sentry.android.sqlite.b.f(item);
        int value = this.i;
        int value2 = this.j;
        boolean flag = crossProcessCursor.onMove(value, value2);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
