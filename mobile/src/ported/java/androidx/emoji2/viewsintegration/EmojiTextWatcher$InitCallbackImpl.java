package androidx.emoji2.viewsintegration;

/** EmojiTextWatcher.java */
class EmojiTextWatcher$InitCallbackImpl extends androidx.emoji2.text.EmojiCompat$InitCallback {
    private final java.lang.ref.Reference mViewRef;

    public EmojiTextWatcher$InitCallbackImpl(android.widget.EditText editText) {
        super();
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) editText);
        this.mViewRef = weakReference;
    }

    public void onInitialized() {
        super.onInitialized();
        java.lang.ref.Reference reference = this.mViewRef;
        Object object = reference.get();
        android.widget.EditText editText = (android.widget.EditText) object;
        androidx.emoji2.viewsintegration.EmojiTextWatcher.processTextOnEnablingEvent(editText, 1);
    }
}
