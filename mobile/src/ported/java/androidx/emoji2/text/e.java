package androidx.emoji2.text;

/** R8$$SyntheticClass */
public final class e implements Runnable {
    public final androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader e;

    public e(androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader fontRequestMetadataLoader) {
        this.e = fontRequestMetadataLoader;
    }

    public final void run() {
        androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader fontRequestMetadataLoader = this.e;
        fontRequestMetadataLoader.loadInternal();
    }
}
