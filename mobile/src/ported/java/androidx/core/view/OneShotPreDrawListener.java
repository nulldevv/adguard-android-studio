package androidx.core.view;

/** OneShotPreDrawListener.java */
public final class OneShotPreDrawListener implements android.view.ViewTreeObserver.OnPreDrawListener, android.view.View.OnAttachStateChangeListener {
    private final Runnable mRunnable;
    private final android.view.View mView;
    private android.view.ViewTreeObserver mViewTreeObserver;

    private OneShotPreDrawListener(android.view.View view, Runnable runnable) {
        this.mView = view;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        this.mViewTreeObserver = viewTreeObserver;
        this.mRunnable = runnable;
    }

    public static androidx.core.view.OneShotPreDrawListener add(android.view.View view, Runnable runnable) {
        if (view == null) {
            NullPointerException nullPointerException = new NullPointerException("view == null");
            throw nullPointerException;
        }
        if (runnable == null) {
            NullPointerException nullPointerException2 = new NullPointerException("runnable == null");
            throw nullPointerException2;
        }
        androidx.core.view.OneShotPreDrawListener oneShotPreDrawListener = new androidx.core.view.OneShotPreDrawListener(view, runnable);
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) oneShotPreDrawListener);
        view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) oneShotPreDrawListener);
        return oneShotPreDrawListener;
    }

    public boolean onPreDraw() {
        this.removeListener();
        Runnable runnable = this.mRunnable;
        runnable.run();
        return true;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        this.mViewTreeObserver = viewTreeObserver;
    }

    public void onViewDetachedFromWindow(android.view.View view) {
        this.removeListener();
    }

    public void removeListener() {
        android.view.ViewTreeObserver viewTreeObserver = this.mViewTreeObserver;
        boolean flag = viewTreeObserver.isAlive();
        if (!flag) {
            android.view.View view = this.mView;
            android.view.ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            viewTreeObserver2.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
            android.view.View view2 = this.mView;
            view2.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
            return;
        }
        android.view.ViewTreeObserver viewTreeObserver3 = this.mViewTreeObserver;
        viewTreeObserver3.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
        android.view.View view3 = this.mView;
        view3.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
    }
}
