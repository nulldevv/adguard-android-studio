package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiCompat$CompatInternal19$1 */
public final class EmojiCompat$CompatInternal19$1 {
    /** Landroidx/emoji2/text/EmojiCompat$CompatInternal19; */
    public Object this$0;

    /** <init>(Landroidx/emoji2/text/EmojiCompat$CompatInternal19;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19$1) self).this$0 = arg1;
        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) self).$init();
        return;
    }

    /** onFailed(Ljava/lang/Throwable;)V */
    public static void onFailed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19$1) self).this$0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).mEmojiCompat;
        ((api.androidx.emoji2.text.EmojiCompat) o0).onMetadataLoadFailed(arg1);
        return;
    }

    /** onLoaded(Landroidx/emoji2/text/MetadataRepo;)V */
    public static void onLoaded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19$1) self).this$0;
        ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) o0).onMetadataLoadSuccess(arg1);
        return;
    }
}
