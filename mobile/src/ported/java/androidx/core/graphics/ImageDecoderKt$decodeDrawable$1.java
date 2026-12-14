package androidx.core.graphics;

/** ImageDecoder.kt */
public final class ImageDecoderKt$decodeDrawable$1 implements android.graphics.ImageDecoder.OnHeaderDecodedListener {
    final t7.o $action;

    public ImageDecoderKt$decodeDrawable$1(t7.o item) {
        this.$action = item;
    }

    public final void onHeaderDecoded(android.graphics.ImageDecoder imageDecoder, android.graphics.ImageDecoder.ImageInfo imageInfo, android.graphics.ImageDecoder.Source source) {
        t7.o item = this.$action;
        item.invoke((Object) imageDecoder, (Object) imageInfo, (Object) source);
    }
}
