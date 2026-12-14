package androidx.core.graphics.drawable;

/** DrawableCompat.java */
public final class DrawableCompat {
    private static final String TAG = "DrawableCompat";
    private static java.lang.reflect.Method sGetLayoutDirectionMethod;
    private static boolean sGetLayoutDirectionMethodFetched;
    private static java.lang.reflect.Method sSetLayoutDirectionMethod;
    private static boolean sSetLayoutDirectionMethodFetched;

    private DrawableCompat() {}

    public static void applyTheme(android.graphics.drawable.Drawable drawable, android.content.res.Resources.Theme theme) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.applyTheme(drawable, theme);
    }

    public static boolean canApplyTheme(android.graphics.drawable.Drawable drawable) {
        return androidx.core.graphics.drawable.DrawableCompat$Api21Impl.canApplyTheme(drawable);
    }

    public static void clearColorFilter(android.graphics.drawable.Drawable drawable) {
        drawable.clearColorFilter();
    }

    public static int getAlpha(android.graphics.drawable.Drawable drawable) {
        return drawable.getAlpha();
    }

    public static android.graphics.ColorFilter getColorFilter(android.graphics.drawable.Drawable drawable) {
        return androidx.core.graphics.drawable.DrawableCompat$Api21Impl.getColorFilter(drawable);
    }

    public static int getLayoutDirection(android.graphics.drawable.Drawable drawable) {
        return androidx.core.graphics.drawable.DrawableCompat$Api23Impl.getLayoutDirection(drawable);
    }

    public static void inflate(android.graphics.drawable.Drawable drawable, android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.inflate(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    public static boolean isAutoMirrored(android.graphics.drawable.Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void jumpToCurrentState(android.graphics.drawable.Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void setAutoMirrored(android.graphics.drawable.Drawable drawable, boolean flag) {
        drawable.setAutoMirrored(flag);
    }

    public static void setHotspot(android.graphics.drawable.Drawable drawable, float value, float value2) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.setHotspot(drawable, value, value2);
    }

    public static void setHotspotBounds(android.graphics.drawable.Drawable drawable, int value, int value2, int value3, int value4) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.setHotspotBounds(drawable, value, value2, value3, value4);
    }

    public static boolean setLayoutDirection(android.graphics.drawable.Drawable drawable, int value) {
        return androidx.core.graphics.drawable.DrawableCompat$Api23Impl.setLayoutDirection(drawable, value);
    }

    public static void setTint(android.graphics.drawable.Drawable drawable, int value) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.setTint(drawable, value);
    }

    public static void setTintList(android.graphics.drawable.Drawable drawable, android.content.res.ColorStateList colorStateList) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.setTintList(drawable, colorStateList);
    }

    public static void setTintMode(android.graphics.drawable.Drawable drawable, android.graphics.PorterDuff.Mode mode) {
        androidx.core.graphics.drawable.DrawableCompat$Api21Impl.setTintMode(drawable, mode);
    }

    public static android.graphics.drawable.Drawable unwrap(android.graphics.drawable.Drawable drawable) {
        boolean flag = drawable instanceof androidx.core.graphics.drawable.WrappedDrawable;
        if (!flag) {
            return drawable;
        }
        androidx.core.graphics.drawable.WrappedDrawable wrappedDrawable = (androidx.core.graphics.drawable.WrappedDrawable) drawable;
        return wrappedDrawable.getWrappedDrawable();
    }

    public static android.graphics.drawable.Drawable wrap(android.graphics.drawable.Drawable drawable) {
        return drawable;
    }
}
