package io.sentry.android.replay;

/** R8$$SyntheticClass */
public final class p implements Runnable {
    public final android.graphics.Bitmap e;
    public final io.sentry.android.replay.q i;
    public final io.sentry.android.replay.viewhierarchy.b j;

    public p(android.graphics.Bitmap bitmap, io.sentry.android.replay.q item, io.sentry.android.replay.viewhierarchy.b item2) {
        this.e = bitmap;
        this.i = item;
        this.j = item2;
    }

    public final void run() {
        android.graphics.Bitmap bitmap = this.e;
        io.sentry.android.replay.q item = this.i;
        io.sentry.android.replay.viewhierarchy.b item2 = this.j;
        io.sentry.android.replay.q.b(bitmap, item, item2);
    }
}
