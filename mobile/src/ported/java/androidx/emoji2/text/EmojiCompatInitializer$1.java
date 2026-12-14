package androidx.emoji2.text;

/** EmojiCompatInitializer.java */
class EmojiCompatInitializer$1 implements androidx.lifecycle.DefaultLifecycleObserver {
    final androidx.emoji2.text.EmojiCompatInitializer this$0;
    final androidx.lifecycle.Lifecycle val$lifecycle;

    public EmojiCompatInitializer$1(androidx.emoji2.text.EmojiCompatInitializer emojiCompatInitializer, androidx.lifecycle.Lifecycle lifecycle) {
        this.this$0 = emojiCompatInitializer;
        this.val$lifecycle = lifecycle;
    }

    public void onResume(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        androidx.emoji2.text.EmojiCompatInitializer emojiCompatInitializer = this.this$0;
        emojiCompatInitializer.loadEmojiCompatAfterDelay();
        androidx.lifecycle.Lifecycle lifecycle = this.val$lifecycle;
        lifecycle.removeObserver((androidx.lifecycle.LifecycleObserver) this);
    }
}
