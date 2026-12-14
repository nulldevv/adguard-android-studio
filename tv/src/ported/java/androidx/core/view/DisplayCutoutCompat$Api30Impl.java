package androidx.core.view;

/** DisplayCutoutCompat.java */
class DisplayCutoutCompat$Api30Impl {
    private DisplayCutoutCompat$Api30Impl() {}

    public static android.view.DisplayCutout createDisplayCutout(android.graphics.Insets insets, android.graphics.Rect rect, android.graphics.Rect rect2, android.graphics.Rect rect3, android.graphics.Rect rect4, android.graphics.Insets insets2) {
        android.view.DisplayCutout displayCutout = new android.view.DisplayCutout(insets, rect, rect2, rect3, rect4, insets2);
        return displayCutout;
    }

    public static android.graphics.Insets getWaterfallInsets(android.view.DisplayCutout displayCutout) {
        return displayCutout.getWaterfallInsets();
    }
}
