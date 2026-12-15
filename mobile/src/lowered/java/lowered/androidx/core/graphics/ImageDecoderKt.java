package lowered.androidx.core.graphics;

/** ImageDecoder.kt (androidx.core.graphics.ImageDecoderKt) */
public final class ImageDecoderKt {

    /** decodeBitmap(Landroid/graphics/ImageDecoder$Source;Lt7/o;)Landroid/graphics/Bitmap; */
    public static Object decodeBitmap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.ImageDecoderKt$decodeBitmap$1.$allocate();
        ((api.androidx.core.graphics.ImageDecoderKt$decodeBitmap$1) o0).$init(arg2);
        arg1 = api.android.graphics.ImageDecoder.decodeBitmap(arg1, o0);
        return arg1;
    }

    /** decodeDrawable(Landroid/graphics/ImageDecoder$Source;Lt7/o;)Landroid/graphics/drawable/Drawable; */
    public static Object decodeDrawable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.ImageDecoderKt$decodeDrawable$1.$allocate();
        ((api.androidx.core.graphics.ImageDecoderKt$decodeDrawable$1) o0).$init(arg2);
        arg1 = api.android.graphics.ImageDecoder.decodeDrawable(arg1, o0);
        return arg1;
    }
}
