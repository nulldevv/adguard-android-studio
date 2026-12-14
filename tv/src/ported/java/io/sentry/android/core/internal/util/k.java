package io.sentry.android.core.internal.util;

/** FirstDrawDoneListener.java */
public class k implements android.view.ViewTreeObserver.OnDrawListener {
    public final android.os.Handler e;
    public final java.util.concurrent.atomic.AtomicReference i;
    public final Runnable j;

    public k(android.view.View view, Runnable runnable) {
        android.os.Looper looper = android.os.Looper.getMainLooper();
        android.os.Handler handler = new android.os.Handler(looper);
        this.e = handler;
        java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference((Object) view);
        this.i = atomicReference;
        this.j = runnable;
    }

    public static void a(io.sentry.android.core.internal.util.k item, android.view.View view) {
        item.d(view);
    }

    public static void b(android.view.Window window, android.view.Window.Callback callback, Runnable runnable, io.sentry.android.core.T item) {
        io.sentry.android.core.internal.util.k.e(window, callback, runnable, item);
    }

    public static boolean c(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        boolean flag = viewTreeObserver.isAlive();
        if (!flag) {
            return false;
        }
        boolean flag2 = view.isAttachedToWindow();
        if (!flag2) {
            return false;
        }
        return true;
    }

    public static void e(android.view.Window window, android.view.Window.Callback callback, Runnable runnable, io.sentry.android.core.T item) {
        android.view.View view = window.peekDecorView();
        if (view == null) {
            return;
        }
        window.setCallback(callback);
        io.sentry.android.core.internal.util.k.g(view, runnable, item);
    }

    public static void f(android.app.Activity activity, Runnable runnable, io.sentry.android.core.T item) {
        android.view.Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        android.view.View view = window.peekDecorView();
        if (view == null) {
            android.view.Window.Callback callback = window.getCallback();
            if (callback == null) {
                io.sentry.android.core.internal.gestures.b item2 = new io.sentry.android.core.internal.gestures.b();
                io.sentry.android.core.internal.util.i item3 = new io.sentry.android.core.internal.util.i(window, callback, runnable, item);
                io.sentry.android.core.performance.g item4 = new io.sentry.android.core.performance.g((android.view.Window.Callback) item2, (Runnable) item3);
                window.setCallback((android.view.Window.Callback) item4);
                return;
            }
            io.sentry.android.core.internal.util.i item5 = new io.sentry.android.core.internal.util.i(window, callback, runnable, item);
            io.sentry.android.core.performance.g item6 = new io.sentry.android.core.performance.g(callback, (Runnable) item5);
            window.setCallback((android.view.Window.Callback) item6);
            return;
        }
        io.sentry.android.core.internal.util.k.g(view, runnable, item);
    }

    public static void g(android.view.View view, Runnable runnable, io.sentry.android.core.T item) {
        io.sentry.android.core.internal.util.k item2 = new io.sentry.android.core.internal.util.k(view, runnable);
        int value = item.d();
        if (value >= 26) {
            android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.addOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) item2);
            return;
        }
        boolean flag = io.sentry.android.core.internal.util.k.c(view);
        if (flag) {
            android.view.ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            viewTreeObserver2.addOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) item2);
            return;
        }
        io.sentry.android.core.internal.util.k$a item3 = new io.sentry.android.core.internal.util.k$a(item2);
        view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) item3);
    }

    public final void d(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.removeOnDrawListener((android.view.ViewTreeObserver.OnDrawListener) this);
    }

    public void onDraw() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.i;
        Object object = atomicReference.getAndSet((Object) null);
        android.view.View view = (android.view.View) object;
        if (view != null) {
            android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            io.sentry.android.core.internal.util.j item = new io.sentry.android.core.internal.util.j(this, view);
            viewTreeObserver.addOnGlobalLayoutListener((android.view.ViewTreeObserver.OnGlobalLayoutListener) item);
            android.os.Handler handler = this.e;
            Runnable runnable = this.j;
            handler.postAtFrontOfQueue(runnable);
            return;
        }
    }
}
