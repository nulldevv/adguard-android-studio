package androidx.activity;

/** PipHintTracker.kt */
final class PipHintTrackerKt$trackPipAnimationHintView$2 implements S8.f {
    final android.app.Activity $this_trackPipAnimationHintView;

    public PipHintTrackerKt$trackPipAnimationHintView$2(android.app.Activity activity) {
        this.$this_trackPipAnimationHintView = activity;
    }

    public final Object emit(android.graphics.Rect rect, j7.d item) {
        androidx.activity.Api26Impl api26Impl = androidx.activity.Api26Impl.INSTANCE;
        android.app.Activity activity = this.$this_trackPipAnimationHintView;
        api26Impl.setPipParamsSourceRectHint(activity, rect);
        e7.E item2 = e7.E.a;
        return item2;
    }

    public Object emit(Object object, j7.d item) {
        android.graphics.Rect rect = (android.graphics.Rect) object;
        return this.emit(rect, item);
    }
}
