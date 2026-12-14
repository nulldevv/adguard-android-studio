package B6;

/** DrawableExtension.kt */
public final class b {
    private b() {}

    public static final int a(android.graphics.drawable.Drawable drawable) {
        if (drawable == null) {
            return 0;
        }
        int value = drawable.getIntrinsicHeight();
        return value;
    }

    public static final int b(android.graphics.drawable.Drawable[] array) {
        kotlin.jvm.internal.p.g((Object) array, "$this$getIntrinsicHeight");
        android.graphics.drawable.Drawable drawable = array[0];
        int value = B6.b.a(drawable);
        android.graphics.drawable.Drawable drawable2 = array[2];
        int value2 = B6.b.a(drawable2);
        return z7.l.c(value, value2);
    }

    public static final boolean c(android.graphics.drawable.Drawable[] array) {
        kotlin.jvm.internal.p.g((Object) array, "$this$isExistHorizontalDrawable");
        android.graphics.drawable.Drawable drawable = array[0];
        if (drawable != null) {
            return true;
        }
        android.graphics.drawable.Drawable drawable2 = array[2];
        if (drawable2 == null) {
            return false;
        }
        return true;
    }

    public static final android.graphics.drawable.Drawable d(android.graphics.drawable.Drawable drawable, android.content.Context context, Integer integer, Integer integer2) {
        kotlin.jvm.internal.p.g((Object) drawable, "$this$resize");
        kotlin.jvm.internal.p.g((Object) context, "context");
        if (integer == null) {
            return drawable;
        }
        if (integer2 == null) {
            return drawable;
        }
        int value = integer.intValue();
        int value2 = integer2.intValue();
        android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(value, value2, config);
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
        int value3 = integer.intValue();
        int value4 = integer2.intValue();
        drawable.setBounds(0, 0, value3, value4);
        drawable.draw(canvas);
        android.content.res.Resources resources = context.getResources();
        android.graphics.drawable.BitmapDrawable bitmapDrawable = new android.graphics.drawable.BitmapDrawable(resources, bitmap);
        return bitmapDrawable;
    }

    public static final android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable drawable, Integer integer) {
        kotlin.jvm.internal.p.g((Object) drawable, "$this$tint");
        if (integer == null) {
            return drawable;
        }
        int value = ((Number) integer).intValue();
        android.graphics.drawable.Drawable drawable2 = androidx.core.graphics.drawable.DrawableCompat.wrap(drawable);
        android.content.res.ColorStateList colorStateList = android.content.res.ColorStateList.valueOf(value);
        androidx.core.graphics.drawable.DrawableCompat.setTintList(drawable2, colorStateList);
        return drawable;
    }
}
