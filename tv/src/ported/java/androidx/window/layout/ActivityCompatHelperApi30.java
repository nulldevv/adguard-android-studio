package androidx.window.layout;

/** ActivityCompatHelper.kt */
public final class ActivityCompatHelperApi30 {
    public static final androidx.window.layout.ActivityCompatHelperApi30 INSTANCE;

    static {
        androidx.window.layout.ActivityCompatHelperApi30 activityCompatHelperApi30 = new androidx.window.layout.ActivityCompatHelperApi30();
        INSTANCE = activityCompatHelperApi30;
    }

    private ActivityCompatHelperApi30() {}

    public final android.graphics.Rect currentWindowBounds(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        android.view.WindowManager windowManager = activity.getWindowManager();
        android.view.WindowMetrics windowMetrics = androidx.window.layout.c.a(windowManager);
        android.graphics.Rect rect = androidx.window.layout.b.a(windowMetrics);
        kotlin.jvm.internal.p.e((Object) rect, "activity.windowManager.currentWindowMetrics.bounds");
        return rect;
    }

    public final android.graphics.Rect maximumWindowBounds(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        android.view.WindowManager windowManager = activity.getWindowManager();
        android.view.WindowMetrics windowMetrics = androidx.window.layout.a.a(windowManager);
        android.graphics.Rect rect = androidx.window.layout.b.a(windowMetrics);
        kotlin.jvm.internal.p.e((Object) rect, "activity.windowManager.maximumWindowMetrics.bounds");
        return rect;
    }
}
