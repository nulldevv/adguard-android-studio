package io.sentry.android.sqlite;

/** SentryCrossProcessCursor.kt */
public final class b$a extends kotlin.jvm.internal.r implements B6.a {
    public final io.sentry.android.sqlite.b e;
    public final int i;
    public final android.database.CursorWindow j;

    public b$a(io.sentry.android.sqlite.b item, int value, android.database.CursorWindow cursorWindow) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = cursorWindow;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        io.sentry.android.sqlite.b item = this.e;
        android.database.CrossProcessCursor crossProcessCursor = io.sentry.android.sqlite.b.f(item);
        int value = this.i;
        android.database.CursorWindow cursorWindow = this.j;
        crossProcessCursor.fillWindow(value, cursorWindow);
    }
}
