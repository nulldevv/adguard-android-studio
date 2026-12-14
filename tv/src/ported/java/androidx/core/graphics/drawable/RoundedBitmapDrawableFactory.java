package androidx.core.graphics.drawable;

/** RoundedBitmapDrawableFactory.java */
public final class RoundedBitmapDrawableFactory {
    private static final String TAG = "RoundedBitmapDrawableFa";

    private RoundedBitmapDrawableFactory() {}

    public static androidx.core.graphics.drawable.RoundedBitmapDrawable create(android.content.res.Resources resources, android.graphics.Bitmap bitmap) {
        androidx.core.graphics.drawable.RoundedBitmapDrawable21 roundedBitmapDrawable21 = new androidx.core.graphics.drawable.RoundedBitmapDrawable21(resources, bitmap);
        return roundedBitmapDrawable21;
    }

    public static androidx.core.graphics.drawable.RoundedBitmapDrawable create(android.content.res.Resources resources, java.io.InputStream inputStream) {
        android.graphics.Bitmap bitmap = android.graphics.BitmapFactory.decodeStream(inputStream);
        androidx.core.graphics.drawable.RoundedBitmapDrawable roundedBitmapDrawable = androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create(resources, bitmap);
        android.graphics.Bitmap bitmap2 = roundedBitmapDrawable.getBitmap();
        if (bitmap2 != null) {
            return roundedBitmapDrawable;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoundedBitmapDrawable cannot decode ");
        stringBuilder.append((Object) inputStream);
        String text = stringBuilder.toString();
        io.sentry.android.core.w0.f("RoundedBitmapDrawableFa", text);
        return roundedBitmapDrawable;
    }

    public static androidx.core.graphics.drawable.RoundedBitmapDrawable create(android.content.res.Resources resources, String text) {
        android.graphics.Bitmap bitmap = android.graphics.BitmapFactory.decodeFile(text);
        androidx.core.graphics.drawable.RoundedBitmapDrawable roundedBitmapDrawable = androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create(resources, bitmap);
        android.graphics.Bitmap bitmap2 = roundedBitmapDrawable.getBitmap();
        if (bitmap2 != null) {
            return roundedBitmapDrawable;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RoundedBitmapDrawable cannot decode ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        io.sentry.android.core.w0.f("RoundedBitmapDrawableFa", text2);
        return roundedBitmapDrawable;
    }
}
