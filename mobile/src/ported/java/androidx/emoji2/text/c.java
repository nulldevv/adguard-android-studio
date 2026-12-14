package androidx.emoji2.text;

/** R8$$SyntheticClass */
public final class c implements Runnable {
    public final androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader e;
    public final androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback i;
    public final java.util.concurrent.ThreadPoolExecutor j;

    public c(androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader backgroundDefaultLoader, androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback metadataRepoLoaderCallback, java.util.concurrent.ThreadPoolExecutor threadPoolExecutor) {
        this.e = backgroundDefaultLoader;
        this.i = metadataRepoLoaderCallback;
        this.j = threadPoolExecutor;
    }

    public final void run() {
        androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader backgroundDefaultLoader = this.e;
        androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback metadataRepoLoaderCallback = this.i;
        java.util.concurrent.ThreadPoolExecutor threadPoolExecutor = this.j;
        androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader.a(backgroundDefaultLoader, metadataRepoLoaderCallback, threadPoolExecutor);
    }
}
