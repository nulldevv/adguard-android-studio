package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1 */
public final class FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1 {
    /** Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader; */
    public Object this$0;

    /** <init>(Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontRequestMetadataLoader;Landroid/os/Handler;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1) self).this$0 = arg1;
        ((api.android.database.ContentObserver) self).$init(arg2);
        return;
    }

    /** onChange(ZLandroid/net/Uri;)V */
    public static void onChange(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1) self).this$0;
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) oA1).loadInternal();
        return;
    }
}
