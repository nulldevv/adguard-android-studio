package androidx.activity;

/** PipHintTracker.kt */
public final class PipHintTrackerKt {
    private PipHintTrackerKt() {}

    public static final android.graphics.Rect access$trackPipAnimationHintView$positionInWindow(android.view.View view) {
        return androidx.activity.PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view);
    }

    public static final Object trackPipAnimationHintView(android.app.Activity activity, android.view.View view, j7.d item) {
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1 item2 = new androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, (j7.d) null);
        S8.e item3 = S8.g.c((kotlin.jvm.functions.Function2) item2);
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$2 item4 = new androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$2(activity);
        Object object = item3.collect((S8.f) item4, item);
        Object object2 = k7.b.d();
        if (object != object2) {
            e7.E item5 = e7.E.a;
            return item5;
        }
        return object;
    }

    private static final android.graphics.Rect trackPipAnimationHintView$positionInWindow(android.view.View view) {
        android.graphics.Rect rect = new android.graphics.Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
