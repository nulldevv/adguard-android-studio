package androidx.window.layout;

/** DisplayCompatHelper.kt */
public final class DisplayCompatHelperApi17 {
    public static final androidx.window.layout.DisplayCompatHelperApi17 INSTANCE;

    static {
        androidx.window.layout.DisplayCompatHelperApi17 displayCompatHelperApi17 = new androidx.window.layout.DisplayCompatHelperApi17();
        INSTANCE = displayCompatHelperApi17;
    }

    private DisplayCompatHelperApi17() {}

    public final void getRealSize(android.view.Display display, android.graphics.Point point) {
        kotlin.jvm.internal.p.f((Object) display, "display");
        kotlin.jvm.internal.p.f((Object) point, "point");
        display.getRealSize(point);
    }
}
