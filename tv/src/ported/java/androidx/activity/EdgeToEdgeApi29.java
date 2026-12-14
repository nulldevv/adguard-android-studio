package androidx.activity;

/** EdgeToEdge.kt */
final class EdgeToEdgeApi29 implements androidx.activity.EdgeToEdgeImpl {
    public EdgeToEdgeApi29() {}

    public void setUp(androidx.activity.SystemBarStyle statusBarStyle, androidx.activity.SystemBarStyle navigationBarStyle, android.view.Window window, android.view.View view, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.f((Object) statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.p.f((Object) navigationBarStyle, "navigationBarStyle");
        kotlin.jvm.internal.p.f((Object) window, "window");
        kotlin.jvm.internal.p.f((Object) view, "view");
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false);
        int value = statusBarStyle.getScrimWithEnforcedContrast$activity_release(flag);
        window.setStatusBarColor(value);
        int value2 = navigationBarStyle.getScrimWithEnforcedContrast$activity_release(flag2);
        window.setNavigationBarColor(value2);
        androidx.activity.h.a(window, false);
        int value3 = navigationBarStyle.getNightMode$activity_release();
        if (value3 != 0) {
            androidx.activity.i.a(window, false);
            androidx.core.view.WindowInsetsControllerCompat windowInsetsControllerCompat = new androidx.core.view.WindowInsetsControllerCompat(window, view);
            boolean flag3 = (flag ^ true);
            windowInsetsControllerCompat.setAppearanceLightStatusBars(flag3);
            int value4 = (1 ^ (flag2 ? 1 : 0));
            windowInsetsControllerCompat.setAppearanceLightNavigationBars((value4 != 0));
            return;
        }
        androidx.activity.i.a(window, true);
        androidx.core.view.WindowInsetsControllerCompat windowInsetsControllerCompat2 = new androidx.core.view.WindowInsetsControllerCompat(window, view);
        boolean flag4 = (flag ^ true);
        windowInsetsControllerCompat2.setAppearanceLightStatusBars(flag4);
        int value5 = (1 ^ (flag2 ? 1 : 0));
        windowInsetsControllerCompat2.setAppearanceLightNavigationBars((value5 != 0));
    }
}
