package androidx.appcompat.graphics.drawable;

/** DrawableContainerCompat.java */
class DrawableContainerCompat$Api21Impl {
    private DrawableContainerCompat$Api21Impl() {}

    public static boolean canApplyTheme(android.graphics.drawable.Drawable.ConstantState constantState) {
        return constantState.canApplyTheme();
    }

    public static void getOutline(android.graphics.drawable.Drawable drawable, android.graphics.Outline outline) {
        drawable.getOutline(outline);
    }

    public static android.content.res.Resources getResources(android.content.res.Resources.Theme theme) {
        return theme.getResources();
    }
}
