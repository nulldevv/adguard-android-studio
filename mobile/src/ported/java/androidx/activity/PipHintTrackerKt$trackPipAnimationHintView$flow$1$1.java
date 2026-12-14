package androidx.activity;

/** PipHintTracker.kt */
final class PipHintTrackerKt$trackPipAnimationHintView$flow$1$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1 $attachStateChangeListener;
    final android.view.View.OnLayoutChangeListener $layoutChangeListener;
    final android.view.ViewTreeObserver.OnScrollChangedListener $scrollChangeListener;
    final android.view.View $view;

    public PipHintTrackerKt$trackPipAnimationHintView$flow$1$1(android.view.View view, android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, android.view.View.OnLayoutChangeListener onLayoutChangeListener, androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1 item) {
        super(0);
        this.$view = view;
        this.$scrollChangeListener = onScrollChangedListener;
        this.$layoutChangeListener = onLayoutChangeListener;
        this.$attachStateChangeListener = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.view.View view = this.$view;
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.$scrollChangeListener;
        viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
        android.view.View view2 = this.$view;
        android.view.View.OnLayoutChangeListener onLayoutChangeListener = this.$layoutChangeListener;
        view2.removeOnLayoutChangeListener(onLayoutChangeListener);
        android.view.View view3 = this.$view;
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1 item = this.$attachStateChangeListener;
        view3.removeOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) item);
    }
}
