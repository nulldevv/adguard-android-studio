package androidx.core.graphics.drawable;

/** ColorDrawable.kt */
public final class ColorDrawableKt {
    private ColorDrawableKt() {}

    public static final android.graphics.drawable.ColorDrawable toDrawable(int value) {
        return new android.graphics.drawable.ColorDrawable(value);
    }

    public static final android.graphics.drawable.ColorDrawable toDrawable(android.graphics.Color color) {
        int value = color.toArgb();
        return new android.graphics.drawable.ColorDrawable(value);
    }
}
