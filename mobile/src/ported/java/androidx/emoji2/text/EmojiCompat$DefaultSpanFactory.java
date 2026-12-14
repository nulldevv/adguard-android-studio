package androidx.emoji2.text;

/** EmojiCompat.java */
public class EmojiCompat$DefaultSpanFactory implements androidx.emoji2.text.EmojiCompat$SpanFactory {
    public EmojiCompat$DefaultSpanFactory() {}

    public androidx.emoji2.text.EmojiSpan createSpan(androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        androidx.emoji2.text.TypefaceEmojiSpan typefaceEmojiSpan = new androidx.emoji2.text.TypefaceEmojiSpan(typefaceEmojiRasterizer);
        return typefaceEmojiSpan;
    }
}
