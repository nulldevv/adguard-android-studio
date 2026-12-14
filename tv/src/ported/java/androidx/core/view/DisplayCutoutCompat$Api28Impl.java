package androidx.core.view;

/** DisplayCutoutCompat.java */
class DisplayCutoutCompat$Api28Impl {
    private DisplayCutoutCompat$Api28Impl() {}

    public static android.view.DisplayCutout createDisplayCutout(android.graphics.Rect rect, java.util.List list) {
        return new android.view.DisplayCutout(rect, list);
    }

    public static java.util.List getBoundingRects(android.view.DisplayCutout displayCutout) {
        return displayCutout.getBoundingRects();
    }

    public static int getSafeInsetBottom(android.view.DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int getSafeInsetLeft(android.view.DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int getSafeInsetRight(android.view.DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int getSafeInsetTop(android.view.DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
