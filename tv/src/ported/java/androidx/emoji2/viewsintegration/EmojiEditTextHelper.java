package androidx.emoji2.viewsintegration;

/** EmojiEditTextHelper.java */
public final class EmojiEditTextHelper {
    private int mEmojiReplaceStrategy;
    private final androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal mHelper;
    private int mMaxEmojiCount;

    public EmojiEditTextHelper(android.widget.EditText editText) {
        this(editText, true);
    }

    public EmojiEditTextHelper(android.widget.EditText editText, boolean flag) {
        this.mMaxEmojiCount = 0x7fffffff;
        this.mEmojiReplaceStrategy = 0;
        androidx.core.util.Preconditions.checkNotNull((Object) editText, (Object) "editText cannot be null");
        androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal19 helperInternal19 = new androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal19(editText, flag);
        this.mHelper = helperInternal19;
    }

    public int getEmojiReplaceStrategy() {
        return this.mEmojiReplaceStrategy;
    }

    public android.text.method.KeyListener getKeyListener(android.text.method.KeyListener keyListener) {
        androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal helperInternal = this.mHelper;
        return helperInternal.getKeyListener(keyListener);
    }

    public int getMaxEmojiCount() {
        return this.mMaxEmojiCount;
    }

    public boolean isEnabled() {
        androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal helperInternal = this.mHelper;
        return helperInternal.isEnabled();
    }

    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
        if (inputConnection != null) {
            androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal helperInternal = this.mHelper;
            return helperInternal.onCreateInputConnection(inputConnection, editorInfo);
        }
        return null;
    }

    public void setEmojiReplaceStrategy(int value) {
        this.mEmojiReplaceStrategy = value;
        androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal helperInternal = this.mHelper;
        helperInternal.setEmojiReplaceStrategy(value);
    }

    public void setEnabled(boolean flag) {
        androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal helperInternal = this.mHelper;
        helperInternal.setEnabled(flag);
    }

    public void setMaxEmojiCount(int value) {
        androidx.core.util.Preconditions.checkArgumentNonnegative(value, "maxEmojiCount should be greater than 0");
        this.mMaxEmojiCount = value;
        androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal helperInternal = this.mHelper;
        helperInternal.setMaxEmojiCount(value);
    }
}
