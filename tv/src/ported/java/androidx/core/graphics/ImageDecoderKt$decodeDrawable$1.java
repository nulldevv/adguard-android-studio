package androidx.core.graphics;

/** ImageDecoder.kt */
public final class ImageDecoderKt$decodeDrawable$1 implements android.graphics.ImageDecoder.OnHeaderDecodedListener {
    final B6.o $action;

    public ImageDecoderKt$decodeDrawable$1(B6.o item) {
        this.$action = item;
    }

    public final void onHeaderDecoded(android.graphics.ImageDecoder imageDecoder, android.graphics.ImageDecoder.ImageInfo imageInfo, android.graphics.ImageDecoder.Source source) {
        B6.o item = this.$action;
        item.invoke((Object) imageDecoder, (Object) imageInfo, (Object) source);
    }
}
