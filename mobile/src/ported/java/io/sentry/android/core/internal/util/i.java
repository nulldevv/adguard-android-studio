package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class i implements Runnable {
    public final android.view.Window e;
    public final android.view.Window.Callback i;
    public final Runnable j;
    public final io.sentry.android.core.T k;

    public i(android.view.Window window, android.view.Window.Callback callback, Runnable runnable, io.sentry.android.core.T item) {
        this.e = window;
        this.i = callback;
        this.j = runnable;
        this.k = item;
    }

    public final void run() {
        android.view.Window window = this.e;
        android.view.Window.Callback callback = this.i;
        Runnable runnable = this.j;
        io.sentry.android.core.T item = this.k;
        io.sentry.android.core.internal.util.k.b(window, callback, runnable, item);
    }
}
