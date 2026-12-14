package androidx.core.graphics.drawable;

/** BitmapDrawable.kt */
public final class BitmapDrawableKt {
    private BitmapDrawableKt() {}

    public static final android.graphics.drawable.BitmapDrawable toDrawable(android.graphics.Bitmap bitmap, android.content.res.Resources resources) {
        return new android.graphics.drawable.BitmapDrawable(resources, bitmap);
    }
}
