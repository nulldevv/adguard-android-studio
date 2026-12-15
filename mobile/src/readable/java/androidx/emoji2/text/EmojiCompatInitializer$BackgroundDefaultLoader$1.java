package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback;
import androidx.emoji2.text.EmojiCompatInitializer$BackgroundDefaultLoader;
import java.util.concurrent.ThreadPoolExecutor;

/** EmojiCompatInitializer.java */
class EmojiCompatInitializer$BackgroundDefaultLoader$1 extends EmojiCompat$MetadataRepoLoaderCallback {
    final EmojiCompatInitializer$BackgroundDefaultLoader this$0;
    final ThreadPoolExecutor val$executor;
    final EmojiCompat$MetadataRepoLoaderCallback val$loaderCallback;

    public EmojiCompatInitializer$BackgroundDefaultLoader$1(EmojiCompatInitializer$BackgroundDefaultLoader this$0, EmojiCompat$MetadataRepoLoaderCallback val$loaderCallback, ThreadPoolExecutor val$executor) {
        this.this$0 = this$0;
        this.val$loaderCallback = val$loaderCallback;
        this.val$executor = val$executor;
    }

    public void onFailed(Throwable error) {
        try {
            this.val$loaderCallback.onFailed(error);
        } finally {
            this.val$executor.shutdown();
        }
    }

    public void onLoaded(MetadataRepo metadataRepo) {
        try {
            this.val$loaderCallback.onLoaded(metadataRepo);
        } finally {
            this.val$executor.shutdown();
        }
    }
}
