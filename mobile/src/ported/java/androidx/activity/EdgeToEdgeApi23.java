package androidx.activity;

/** EdgeToEdge.kt */
final class EdgeToEdgeApi23 implements androidx.activity.EdgeToEdgeImpl {
    public EdgeToEdgeApi23() {}

    public void setUp(androidx.activity.SystemBarStyle statusBarStyle, androidx.activity.SystemBarStyle navigationBarStyle, android.view.Window window, android.view.View view, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.p.g((Object) navigationBarStyle, "navigationBarStyle");
        kotlin.jvm.internal.p.g((Object) window, "window");
        kotlin.jvm.internal.p.g((Object) view, "view");
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false);
        int value = statusBarStyle.getScrim$activity_release(flag);
        window.setStatusBarColor(value);
        int value2 = navigationBarStyle.getDarkScrim$activity_release();
        window.setNavigationBarColor(value2);
        androidx.core.view.WindowInsetsControllerCompat windowInsetsControllerCompat = new androidx.core.view.WindowInsetsControllerCompat(window, view);
        boolean flag3 = (flag ^ true);
        windowInsetsControllerCompat.setAppearanceLightStatusBars(flag3);
    }
}
