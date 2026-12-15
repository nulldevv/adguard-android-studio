package lowered.androidx.core.graphics.drawable;

/** DrawableCompat.java (androidx.core.graphics.drawable.DrawableCompat$Api21Impl) */
public final class DrawableCompat$Api21Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** applyTheme(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object arg1, Object arg2) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).applyTheme(arg2);
        return;
    }

    /** canApplyTheme(Landroid/graphics/drawable/Drawable;)Z */
    public static int canApplyTheme(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.graphics.drawable.Drawable) arg1).canApplyTheme();
        return iA0;
    }

    /** getColorFilter(Landroid/graphics/drawable/Drawable;)Landroid/graphics/ColorFilter; */
    public static Object getColorFilter(Object arg1) throws Throwable {
        arg1 = ((api.android.graphics.drawable.Drawable) arg1).getColorFilter();
        return arg1;
    }

    /** inflate(Landroid/graphics/drawable/Drawable;Landroid/content/res/Resources;Lorg/xmlpull/v1/XmlPullParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)V */
    public static void inflate(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).inflate(arg2, arg3, arg4, arg5);
        return;
    }

    /** setHotspot(Landroid/graphics/drawable/Drawable;FF)V */
    public static void setHotspot(Object arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        ((api.android.graphics.drawable.Drawable) arg1).setHotspot(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** setHotspotBounds(Landroid/graphics/drawable/Drawable;IIII)V */
    public static void setHotspotBounds(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).setHotspotBounds(arg2, arg3, arg4, arg5);
        return;
    }

    /** setTint(Landroid/graphics/drawable/Drawable;I)V */
    public static void setTint(Object arg1, int arg2) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).setTint(arg2);
        return;
    }

    /** setTintList(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object arg1, Object arg2) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).setTintList(arg2);
        return;
    }

    /** setTintMode(Landroid/graphics/drawable/Drawable;Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object arg1, Object arg2) throws Throwable {
        ((api.android.graphics.drawable.Drawable) arg1).setTintMode(arg2);
        return;
    }
}
