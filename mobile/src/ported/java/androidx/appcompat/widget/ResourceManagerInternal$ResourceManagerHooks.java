package androidx.appcompat.widget;

/** ResourceManagerInternal.java */
public interface ResourceManagerInternal$ResourceManagerHooks {
    android.graphics.drawable.Drawable createDrawableFor(androidx.appcompat.widget.ResourceManagerInternal resourceManagerInternal, android.content.Context context, int value);

    android.content.res.ColorStateList getTintListForDrawableRes(android.content.Context context, int value);

    android.graphics.PorterDuff.Mode getTintModeForDrawableRes(int value);

    boolean tintDrawable(android.content.Context context, int value, android.graphics.drawable.Drawable drawable);

    boolean tintDrawableUsingColorFilter(android.content.Context context, int value, android.graphics.drawable.Drawable drawable);
}
