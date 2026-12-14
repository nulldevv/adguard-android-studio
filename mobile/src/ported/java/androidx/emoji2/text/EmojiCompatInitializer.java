package androidx.emoji2.text;

/** EmojiCompatInitializer.java */
public class EmojiCompatInitializer implements androidx.startup.Initializer {
    private static final long STARTUP_THREAD_CREATION_DELAY_MS = 500L;
    private static final String S_INITIALIZER_THREAD_NAME = "EmojiCompatInitializer";

    public EmojiCompatInitializer() {}

    public Boolean createTyped(android.content.Context context) {
        androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultConfig backgroundDefaultConfig = new androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultConfig(context);
        androidx.emoji2.text.EmojiCompat.init((androidx.emoji2.text.EmojiCompat$Config) backgroundDefaultConfig);
        this.delayUntilFirstResume(context);
        return Boolean.TRUE;
    }

    public Object create(android.content.Context context) {
        Boolean item = this.createTyped(context);
        return item;
    }

    public void delayUntilFirstResume(android.content.Context context) {
        androidx.startup.AppInitializer appInitializer = androidx.startup.AppInitializer.getInstance(context);
        Class type = androidx.lifecycle.ProcessLifecycleInitializer.class;
        Object object = appInitializer.initializeComponent(type);
        androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) object;
        androidx.lifecycle.Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        androidx.emoji2.text.EmojiCompatInitializer$1 item = new androidx.emoji2.text.EmojiCompatInitializer$1(this, lifecycle);
        lifecycle.addObserver((androidx.lifecycle.LifecycleObserver) item);
    }

    public java.util.List dependencies() {
        Class type = androidx.lifecycle.ProcessLifecycleInitializer.class;
        return java.util.Collections.singletonList((Object) type);
    }

    public void loadEmojiCompatAfterDelay() {
        android.os.Handler handler = androidx.emoji2.text.ConcurrencyHelpers.mainHandlerAsync();
        androidx.emoji2.text.EmojiCompatInitializer$LoadEmojiCompatRunnable loadEmojiCompatRunnable = new androidx.emoji2.text.EmojiCompatInitializer$LoadEmojiCompatRunnable();
        handler.postDelayed((Runnable) loadEmojiCompatRunnable, 500L);
    }
}
