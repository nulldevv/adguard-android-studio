package androidx.activity;

/** PipHintTracker.kt */
public final class PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1 implements android.view.View.OnAttachStateChangeListener {
    final R8.r $$this$callbackFlow;
    final android.view.View.OnLayoutChangeListener $layoutChangeListener;
    final android.view.ViewTreeObserver.OnScrollChangedListener $scrollChangeListener;
    final android.view.View $view;

    public PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1(R8.r item, android.view.View view, android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, android.view.View.OnLayoutChangeListener onLayoutChangeListener) {
        this.$$this$callbackFlow = item;
        this.$view = view;
        this.$scrollChangeListener = onScrollChangedListener;
        this.$layoutChangeListener = onLayoutChangeListener;
    }

    public void onViewAttachedToWindow(android.view.View view) {
        R8.r item = this.$$this$callbackFlow;
        android.view.View view2 = this.$view;
        android.graphics.Rect rect = androidx.activity.PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(view2);
        ((R8.u) item).l((Object) rect);
        android.view.View view3 = this.$view;
        android.view.ViewTreeObserver viewTreeObserver = view3.getViewTreeObserver();
        android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.$scrollChangeListener;
        viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
        android.view.View view4 = this.$view;
        android.view.View.OnLayoutChangeListener onLayoutChangeListener = this.$layoutChangeListener;
        view4.addOnLayoutChangeListener(onLayoutChangeListener);
    }

    public void onViewDetachedFromWindow(android.view.View view) {
        android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        android.view.ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.$scrollChangeListener;
        viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
        android.view.View.OnLayoutChangeListener onLayoutChangeListener = this.$layoutChangeListener;
        view.removeOnLayoutChangeListener(onLayoutChangeListener);
    }
}
