package androidx.emoji2.text;

/** DefaultEmojiCompatConfig.java */
public final class DefaultEmojiCompatConfig {
    private DefaultEmojiCompatConfig() {}

    public static androidx.emoji2.text.FontRequestEmojiCompatConfig create(android.content.Context context) {
        androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory defaultEmojiCompatConfigFactory = new androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory((androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigHelper) null);
        androidx.emoji2.text.EmojiCompat$Config config = defaultEmojiCompatConfigFactory.create(context);
        return (androidx.emoji2.text.FontRequestEmojiCompatConfig) config;
    }
}
