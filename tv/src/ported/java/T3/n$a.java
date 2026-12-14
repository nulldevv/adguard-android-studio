package T3;

/** ShadowExtensions.kt */
public final class n$a implements android.view.View.OnAttachStateChangeListener {
    public final android.view.ViewTreeObserver.OnPreDrawListener e;

    public n$a(android.view.ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        this.e = onPreDrawListener;
    }

    public void onViewAttachedToWindow(android.view.View v) {
        kotlin.jvm.internal.p.f((Object) v, "v");
        android.view.ViewTreeObserver viewTreeObserver = v.getViewTreeObserver();
        android.view.ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e;
        viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
    }

    public void onViewDetachedFromWindow(android.view.View v) {
        kotlin.jvm.internal.p.f((Object) v, "v");
        android.view.ViewTreeObserver viewTreeObserver = v.getViewTreeObserver();
        android.view.ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.e;
        viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
    }
}
