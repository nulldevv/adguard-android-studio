package androidx.activity;

/** PipHintTracker.kt */
public final class PipHintTrackerKt {
    private PipHintTrackerKt() {}

    public static final android.graphics.Rect access$trackPipAnimationHintView$positionInWindow(android.view.View view) {
        return androidx.activity.PipHintTrackerKt.trackPipAnimationHintView$positionInWindow(view);
    }

    public static final Object trackPipAnimationHintView(android.app.Activity activity, android.view.View view, r6.d item) {
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1 item2 = new androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, (r6.d) null);
        a8.e item3 = a8.g.c((kotlin.jvm.functions.Function2) item2);
        androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$2 item4 = new androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$2(activity);
        Object object = item3.collect((a8.f) item4, item);
        Object object2 = s6.b.d();
        if (object != object2) {
            m6.E item5 = m6.E.a;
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
