package androidx.window.layout;

/** DisplayCompatHelper.kt */
public final class DisplayCompatHelperApi28 {
    public static final androidx.window.layout.DisplayCompatHelperApi28 INSTANCE;

    static {
        androidx.window.layout.DisplayCompatHelperApi28 displayCompatHelperApi28 = new androidx.window.layout.DisplayCompatHelperApi28();
        INSTANCE = displayCompatHelperApi28;
    }

    private DisplayCompatHelperApi28() {}

    public final int safeInsetBottom(android.view.DisplayCutout displayCutout) {
        kotlin.jvm.internal.p.g((Object) displayCutout, "displayCutout");
        return displayCutout.getSafeInsetBottom();
    }

    public final int safeInsetLeft(android.view.DisplayCutout displayCutout) {
        kotlin.jvm.internal.p.g((Object) displayCutout, "displayCutout");
        return displayCutout.getSafeInsetLeft();
    }

    public final int safeInsetRight(android.view.DisplayCutout displayCutout) {
        kotlin.jvm.internal.p.g((Object) displayCutout, "displayCutout");
        return displayCutout.getSafeInsetRight();
    }

    public final int safeInsetTop(android.view.DisplayCutout displayCutout) {
        kotlin.jvm.internal.p.g((Object) displayCutout, "displayCutout");
        return displayCutout.getSafeInsetTop();
    }
}
