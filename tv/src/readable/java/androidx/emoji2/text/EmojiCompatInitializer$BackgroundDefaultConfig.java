package androidx.emoji2.text;

import android.content.Context;
import androidx.emoji2.text.EmojiCompat$Config;
import androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader;

/** EmojiCompatInitializer.java */
class EmojiCompatInitializer$BackgroundDefaultConfig extends EmojiCompat$Config {
    public EmojiCompatInitializer$BackgroundDefaultConfig(Context context) {
        super(new EmojiCompatInitializer$BackgroundDefaultLoader(context));
        this.setMetadataLoadStrategy(1);
    }
}
