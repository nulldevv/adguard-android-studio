package lowered.androidx.emoji2.text;

/** EmojiCompatInitializer.java (androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader) */
public final class EmojiCompatInitializer$BackgroundDefaultLoader {
    /** Landroid/content/Context; */
    public Object mContext;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader) self).mContext = arg1;
        return;
    }

    /** a(Landroidx/emoji2/text/EmojiCompatInitializer$BackgroundDefaultLoader;Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader) arg1).lambda$load$0(arg2, arg3);
        return;
    }

    /** lambda$load$0(Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void lambda$load$0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader) self).doLoad(arg1, arg2);
        return;
    }

    /** doLoad(Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;Ljava/util/concurrent/ThreadPoolExecutor;)V */
    public static void doLoad(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader) self).mContext;
                        o0 = api.androidx.emoji2.text.DefaultEmojiCompatConfig.create(o0);
                        if (o0 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig) o0).setLoadingExecutor(arg2);
                        o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) o0).getMetadataRepoLoader();
                        o1 = api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1.$allocate();
                        ((api.androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader$1) o1).$init(self, arg1, arg2);
                        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoader) o0).load(o1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        o1 = "EmojiCompat font provider not available on this device.";
                        ((api.java.lang.RuntimeException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) arg1).onFailed(o0);
                    ((api.java.util.concurrent.ThreadPoolExecutor) arg2).shutdown();
                case 5:
                    return;
            }
        }
    }

    /** load(Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;)V */
    public static void load(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "EmojiCompatInitializer";
        o0 = api.androidx.emoji2.text.ConcurrencyHelpers.createBackgroundPriorityExecutor(o0);
        o1 = api.androidx.emoji2.text.c.$allocate();
        ((api.androidx.emoji2.text.c) o1).$init(self, arg1, o0);
        ((api.java.util.concurrent.ThreadPoolExecutor) o0).execute(o1);
        return;
    }
}
