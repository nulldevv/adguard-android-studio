package io.sentry.android.core.performance;

/** WindowContentChangedCallback.java */
public class g extends io.sentry.android.core.internal.gestures.j {
    public final Runnable i;

    public g(android.view.Window.Callback callback, Runnable runnable) {
        super(callback);
        this.i = runnable;
    }

    public void onContentChanged() {
        super.onContentChanged();
        Runnable runnable = this.i;
        runnable.run();
    }
}
