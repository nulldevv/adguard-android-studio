package androidx.core.widget;

/** CompoundButtonCompat.java */
public final class CompoundButtonCompat {
    private static final String TAG = "CompoundButtonCompat";
    private static java.lang.reflect.Field sButtonDrawableField;
    private static boolean sButtonDrawableFieldFetched;

    private CompoundButtonCompat() {}

    public static android.graphics.drawable.Drawable getButtonDrawable(android.widget.CompoundButton compoundButton) {
        return androidx.core.widget.CompoundButtonCompat$Api23Impl.getButtonDrawable(compoundButton);
    }

    public static android.content.res.ColorStateList getButtonTintList(android.widget.CompoundButton compoundButton) {
        return androidx.core.widget.CompoundButtonCompat$Api21Impl.getButtonTintList(compoundButton);
    }

    public static android.graphics.PorterDuff.Mode getButtonTintMode(android.widget.CompoundButton compoundButton) {
        return androidx.core.widget.CompoundButtonCompat$Api21Impl.getButtonTintMode(compoundButton);
    }

    public static void setButtonTintList(android.widget.CompoundButton compoundButton, android.content.res.ColorStateList colorStateList) {
        androidx.core.widget.CompoundButtonCompat$Api21Impl.setButtonTintList(compoundButton, colorStateList);
    }

    public static void setButtonTintMode(android.widget.CompoundButton compoundButton, android.graphics.PorterDuff.Mode mode) {
        androidx.core.widget.CompoundButtonCompat$Api21Impl.setButtonTintMode(compoundButton, mode);
    }
}
