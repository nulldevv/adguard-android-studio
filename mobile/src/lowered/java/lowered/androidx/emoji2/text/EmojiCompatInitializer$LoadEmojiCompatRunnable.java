package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiCompatInitializer$LoadEmojiCompatRunnable */
public final class EmojiCompatInitializer$LoadEmojiCompatRunnable {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "EmojiCompat.EmojiCompatInitializer.run";
                        api.androidx.core.os.TraceCompat.beginSection(o0);
                        i0 = api.androidx.emoji2.text.EmojiCompat.isConfigured();
                        if (i0 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o0 = api.androidx.emoji2.text.EmojiCompat.get();
                        ((api.androidx.emoji2.text.EmojiCompat) o0).load();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    api.androidx.core.os.TraceCompat.endSection();
                    return;
                case 5:
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) o0;
            }
        }
    }
}
