package io.sentry.android.core.internal.util;

/** R8$$SyntheticClass */
public final class j implements android.view.ViewTreeObserver.OnGlobalLayoutListener {
    public final io.sentry.android.core.internal.util.k e;
    public final android.view.View i;

    public j(io.sentry.android.core.internal.util.k item, android.view.View view) {
        this.e = item;
        this.i = view;
    }

    public final void onGlobalLayout() {
        io.sentry.android.core.internal.util.k item = this.e;
        android.view.View view = this.i;
        io.sentry.android.core.internal.util.k.a(item, view);
    }
}
