package androidx.core.widget;

/** ImageViewCompat.java */
public class ImageViewCompat {
    private ImageViewCompat() {}

    public static android.content.res.ColorStateList getImageTintList(android.widget.ImageView imageView) {
        return androidx.core.widget.ImageViewCompat$Api21Impl.getImageTintList(imageView);
    }

    public static android.graphics.PorterDuff.Mode getImageTintMode(android.widget.ImageView imageView) {
        return androidx.core.widget.ImageViewCompat$Api21Impl.getImageTintMode(imageView);
    }

    public static void setImageTintList(android.widget.ImageView imageView, android.content.res.ColorStateList colorStateList) {
        androidx.core.widget.ImageViewCompat$Api21Impl.setImageTintList(imageView, colorStateList);
    }

    public static void setImageTintMode(android.widget.ImageView imageView, android.graphics.PorterDuff.Mode mode) {
        androidx.core.widget.ImageViewCompat$Api21Impl.setImageTintMode(imageView, mode);
    }
}
