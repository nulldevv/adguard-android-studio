package androidx.appcompat.content.res;

/** AppCompatResources.java */
public final class AppCompatResources {
    private AppCompatResources() {}

    public static android.content.res.ColorStateList getColorStateList(android.content.Context context, int value) {
        return androidx.core.content.ContextCompat.getColorStateList(context, value);
    }

    public static android.graphics.drawable.Drawable getDrawable(android.content.Context context, int value) {
        androidx.appcompat.widget.ResourceManagerInternal resourceManagerInternal = androidx.appcompat.widget.ResourceManagerInternal.get();
        return resourceManagerInternal.getDrawable(context, value);
    }
}
