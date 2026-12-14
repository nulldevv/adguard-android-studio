package androidx.appcompat.widget;

/** SwitchCompat.java */
class SwitchCompat$EmojiCompatInitCallback extends androidx.emoji2.text.EmojiCompat$InitCallback {
    private final java.lang.ref.Reference mOuterWeakRef;

    public SwitchCompat$EmojiCompatInitCallback(androidx.appcompat.widget.SwitchCompat switchCompat) {
        super();
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) switchCompat);
        this.mOuterWeakRef = weakReference;
    }

    public void onFailed(Throwable throwable) {
        java.lang.ref.Reference reference = this.mOuterWeakRef;
        Object object = reference.get();
        androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) object;
        if (switchCompat == null) {
            return;
        }
        switchCompat.onEmojiCompatInitializedForSwitchText();
    }

    public void onInitialized() {
        java.lang.ref.Reference reference = this.mOuterWeakRef;
        Object object = reference.get();
        androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) object;
        if (switchCompat == null) {
            return;
        }
        switchCompat.onEmojiCompatInitializedForSwitchText();
    }
}
