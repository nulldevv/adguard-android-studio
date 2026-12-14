package androidx.emoji2.text;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader e;

    public d(androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader fontRequestMetadataLoader) {
        this.e = fontRequestMetadataLoader;
    }

    public final void run() {
        androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader fontRequestMetadataLoader = this.e;
        fontRequestMetadataLoader.createMetadata();
    }
}
