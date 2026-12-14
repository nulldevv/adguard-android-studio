package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.FontRequestEmojiCompatConfig */
public final class FontRequestEmojiCompatConfig {
    /** Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontProviderHelper; */
    public static Object DEFAULT_FONTS_CONTRACT;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper.$allocate();
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper) o0).$init();
        api.androidx.emoji2.text.FontRequestEmojiCompatConfig.DEFAULT_FONTS_CONTRACT = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/core/provider/FontRequest;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader.$allocate();
        o1 = api.androidx.emoji2.text.FontRequestEmojiCompatConfig.DEFAULT_FONTS_CONTRACT;
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) o0).$init(arg1, arg2, o1);
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).$init(o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/core/provider/FontRequest;Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontProviderHelper;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader.$allocate();
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) o0).$init(arg1, arg2, arg3);
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).$init(o0);
        return;
    }

    /** setHandler(Landroid/os/Handler;)Landroidx/emoji2/text/FontRequestEmojiCompatConfig; */
    public static Object setHandler(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = api.androidx.emoji2.text.ConcurrencyHelpers.convertHandlerToExecutor(arg1);
                    ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig) self).setLoadingExecutor(arg1);
                    return self;
            }
        }
    }

    /** setLoadingExecutor(Ljava/util/concurrent/Executor;)Landroidx/emoji2/text/FontRequestEmojiCompatConfig; */
    public static Object setLoadingExecutor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).getMetadataRepoLoader();
        o0 = bridge.Runtime.cast(o0, api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader.class);
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) o0).setExecutor(arg1);
        return self;
    }

    /** setRetryPolicy(Landroidx/emoji2/text/FontRequestEmojiCompatConfig$RetryPolicy;)Landroidx/emoji2/text/FontRequestEmojiCompatConfig; */
    public static Object setRetryPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).getMetadataRepoLoader();
        o0 = bridge.Runtime.cast(o0, api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader.class);
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) o0).setRetryPolicy(arg1);
        return self;
    }
}
