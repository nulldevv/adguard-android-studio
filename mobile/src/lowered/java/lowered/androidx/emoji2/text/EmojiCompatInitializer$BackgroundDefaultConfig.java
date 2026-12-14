package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultConfig */
public final class EmojiCompatInitializer$BackgroundDefaultConfig {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader.$allocate();
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader) o0).$init(arg1);
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).$init(o0);
        iA1 = 1;
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).setMetadataLoadStrategy(iA1);
        return;
    }
}
