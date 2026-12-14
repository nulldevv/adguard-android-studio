package io.sentry.android.replay;

/** R8$$SyntheticClass */
public final class n implements Runnable {
    public final io.sentry.android.replay.q e;
    public final android.view.Window i;
    public final android.graphics.Bitmap j;
    public final android.view.View k;

    public n(io.sentry.android.replay.q item, android.view.Window window, android.graphics.Bitmap bitmap, android.view.View view) {
        this.e = item;
        this.i = window;
        this.j = bitmap;
        this.k = view;
    }

    public final void run() {
        io.sentry.android.replay.q item = this.e;
        android.view.Window window = this.i;
        android.graphics.Bitmap bitmap = this.j;
        android.view.View view = this.k;
        io.sentry.android.replay.q.c(item, window, bitmap, view);
    }
}
