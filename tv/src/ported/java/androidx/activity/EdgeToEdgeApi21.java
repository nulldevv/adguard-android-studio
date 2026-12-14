package androidx.activity;

/** EdgeToEdge.kt */
final class EdgeToEdgeApi21 implements androidx.activity.EdgeToEdgeImpl {
    public EdgeToEdgeApi21() {}

    public void setUp(androidx.activity.SystemBarStyle statusBarStyle, androidx.activity.SystemBarStyle navigationBarStyle, android.view.Window window, android.view.View view, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.f((Object) statusBarStyle, "statusBarStyle");
        kotlin.jvm.internal.p.f((Object) navigationBarStyle, "navigationBarStyle");
        kotlin.jvm.internal.p.f((Object) window, "window");
        kotlin.jvm.internal.p.f((Object) view, "view");
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false);
        window.addFlags(0x4000000);
        window.addFlags(0x8000000);
    }
}
