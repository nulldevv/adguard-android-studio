package androidx.emoji2.text;

import androidx.emoji2.text.EmojiCompat$CompatInternal19;
import androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback;

/** EmojiCompat.java */
class EmojiCompat$CompatInternal19$1 extends EmojiCompat$MetadataRepoLoaderCallback {
    final EmojiCompat$CompatInternal19 this$0;

    public EmojiCompat$CompatInternal19$1(EmojiCompat$CompatInternal19 this$0) {
        this.this$0 = this$0;
    }

    public void onFailed(Throwable error) {
        this.this$0.mEmojiCompat.onMetadataLoadFailed(error);
    }

    public void onLoaded(MetadataRepo metadataRepo) {
        this.this$0.onMetadataLoadSuccess(metadataRepo);
    }
}
