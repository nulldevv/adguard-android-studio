package androidx.core.graphics.drawable;

/** IconCompat.java */
class IconCompat$Api26Impl {
    private IconCompat$Api26Impl() {}

    public static android.graphics.drawable.Drawable createAdaptiveIconDrawable(android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2) {
        android.graphics.drawable.AdaptiveIconDrawable adaptiveIconDrawable = new android.graphics.drawable.AdaptiveIconDrawable(drawable, drawable2);
        return adaptiveIconDrawable;
    }

    public static android.graphics.drawable.Icon createWithAdaptiveBitmap(android.graphics.Bitmap bitmap) {
        return android.graphics.drawable.Icon.createWithAdaptiveBitmap(bitmap);
    }
}
