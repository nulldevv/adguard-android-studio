package androidx.core.graphics.drawable;

/** Icon.kt */
public final class IconKt {
    private IconKt() {}

    public static final android.graphics.drawable.Icon toAdaptiveIcon(android.graphics.Bitmap bitmap) {
        return android.graphics.drawable.Icon.createWithAdaptiveBitmap(bitmap);
    }

    public static final android.graphics.drawable.Icon toIcon(android.graphics.Bitmap bitmap) {
        return android.graphics.drawable.Icon.createWithBitmap(bitmap);
    }

    public static final android.graphics.drawable.Icon toIcon(android.net.Uri uri) {
        return android.graphics.drawable.Icon.createWithContentUri(uri);
    }

    public static final android.graphics.drawable.Icon toIcon(byte[] array) {
        int length = array.length;
        return android.graphics.drawable.Icon.createWithData(array, 0, length);
    }
}
