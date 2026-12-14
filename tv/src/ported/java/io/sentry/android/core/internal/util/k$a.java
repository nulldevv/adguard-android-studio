package io.sentry.android.core.internal.util;

/** FirstDrawDoneListener.java */
public class k$a implements android.view.View.OnAttachStateChangeListener {
    public final io.sentry.android.core.internal.util.k e;

    public k$a(io.sentry.android.core.internal.util.k item) {
        this.e = item;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        io.sentry.android.core.internal.util.k item = this.e;
        viewTreeObserver.addOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) item);
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }

    public void onViewDetachedFromWindow(android.view.View view) {
        view.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }
}
