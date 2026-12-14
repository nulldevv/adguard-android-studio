package androidx.appcompat.widget;

/** ViewUtils.java */
class ViewUtils$Api29Impl {
    private ViewUtils$Api29Impl() {}

    public static void computeFitSystemWindows(android.view.View view, android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.view.WindowInsets.Builder builder = new android.view.WindowInsets.Builder();
        android.graphics.Insets insets = android.graphics.Insets.of(rect);
        android.view.WindowInsets.Builder builder2 = builder.setSystemWindowInsets(insets);
        android.view.WindowInsets windowInsets = builder2.build();
        android.view.WindowInsets windowInsets2 = view.computeSystemWindowInsets(windowInsets, rect2);
        android.graphics.Insets insets2 = windowInsets2.getSystemWindowInsets();
        int value = insets2.left;
        int value2 = insets2.top;
        int value3 = insets2.right;
        int value4 = insets2.bottom;
        rect.set(value, value2, value3, value4);
    }
}
