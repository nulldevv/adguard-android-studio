package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1 */
public final class EmojiCompatInitializer$BackgroundDefaultLoader$1 {
    /** Landroidx/emoji2/text/EmojiCompatInitializer$BackgroundDefaultLoader; */
    public Object this$0;
    /** Ljava/util/concurrent/ThreadPoolExecutor; */
    public Object val$executor;
    /** Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback; */
    public Object val$loaderCallback;

    /** <init>(Landroidx/emoji2/text/EmojiCompatInitializer$BackgroundDefaultLoader;Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).this$0 = arg1;
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$loaderCallback = arg2;
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$executor = arg3;
        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) self).$init();
        return;
    }

    /** onFailed(Ljava/lang/Throwable;)V */
    public static void onFailed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$loaderCallback;
                        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) o0).onFailed(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$executor;
                    ((api.java.util.concurrent.ThreadPoolExecutor) arg1).shutdown();
                    return;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$executor;
                    ((api.java.util.concurrent.ThreadPoolExecutor) o0).shutdown();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onLoaded(Landroidx/emoji2/text/MetadataRepo;)V */
    public static void onLoaded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$loaderCallback;
                        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) o0).onLoaded(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$executor;
                    ((api.java.util.concurrent.ThreadPoolExecutor) arg1).shutdown();
                    return;
                case 2:
                    arg1 = caughtError;
                    o0 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) self).val$executor;
                    ((api.java.util.concurrent.ThreadPoolExecutor) o0).shutdown();
                    throw (Throwable) arg1;
            }
        }
    }
}
