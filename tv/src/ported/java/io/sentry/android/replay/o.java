package io.sentry.android.replay;

/** R8$$SyntheticClass */
public final class o implements android.view.PixelCopy.OnPixelCopyFinishedListener {
    public final io.sentry.android.replay.q a;
    public final android.graphics.Bitmap b;
    public final android.view.View c;

    public o(io.sentry.android.replay.q item, android.graphics.Bitmap bitmap, android.view.View view) {
        this.a = item;
        this.b = bitmap;
        this.c = view;
    }

    public final void onPixelCopyFinished(int value) {
        io.sentry.android.replay.q item = this.a;
        android.graphics.Bitmap bitmap = this.b;
        android.view.View view = this.c;
        io.sentry.android.replay.q.a(item, bitmap, view, value);
    }
}
