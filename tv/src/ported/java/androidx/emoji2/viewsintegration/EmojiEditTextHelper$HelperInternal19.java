package androidx.emoji2.viewsintegration;

/** EmojiEditTextHelper.java */
class EmojiEditTextHelper$HelperInternal19 extends androidx.emoji2.viewsintegration.EmojiEditTextHelper$HelperInternal {
    private final android.widget.EditText mEditText;
    private final androidx.emoji2.viewsintegration.EmojiTextWatcher mTextWatcher;

    public EmojiEditTextHelper$HelperInternal19(android.widget.EditText editText, boolean flag) {
        super();
        this.mEditText = editText;
        androidx.emoji2.viewsintegration.EmojiTextWatcher emojiTextWatcher = new androidx.emoji2.viewsintegration.EmojiTextWatcher(editText, flag);
        this.mTextWatcher = emojiTextWatcher;
        ((android.widget.TextView) editText).addTextChangedListener((android.text.TextWatcher) emojiTextWatcher);
        android.text.Editable.Factory factory = androidx.emoji2.viewsintegration.EmojiEditableFactory.getInstance();
        ((android.widget.TextView) editText).setEditableFactory(factory);
    }

    public android.text.method.KeyListener getKeyListener(android.text.method.KeyListener keyListener) {
        boolean flag = keyListener instanceof androidx.emoji2.viewsintegration.EmojiKeyListener;
        if (!flag) {
            if (keyListener != null) {
                boolean flag2 = keyListener instanceof android.text.method.NumberKeyListener;
                if (!flag2) {
                    androidx.emoji2.viewsintegration.EmojiKeyListener emojiKeyListener = new androidx.emoji2.viewsintegration.EmojiKeyListener(keyListener);
                    return emojiKeyListener;
                }
                return keyListener;
            }
            return null;
        }
        return keyListener;
    }

    public boolean isEnabled() {
        androidx.emoji2.viewsintegration.EmojiTextWatcher emojiTextWatcher = this.mTextWatcher;
        return emojiTextWatcher.isEnabled();
    }

    public android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.InputConnection inputConnection, android.view.inputmethod.EditorInfo editorInfo) {
        boolean flag = inputConnection instanceof androidx.emoji2.viewsintegration.EmojiInputConnection;
        if (!flag) {
            android.widget.EditText editText = this.mEditText;
            androidx.emoji2.viewsintegration.EmojiInputConnection emojiInputConnection = new androidx.emoji2.viewsintegration.EmojiInputConnection((android.widget.TextView) editText, inputConnection, editorInfo);
            return emojiInputConnection;
        }
        return inputConnection;
    }

    public void setEmojiReplaceStrategy(int value) {
        androidx.emoji2.viewsintegration.EmojiTextWatcher emojiTextWatcher = this.mTextWatcher;
        emojiTextWatcher.setEmojiReplaceStrategy(value);
    }

    public void setEnabled(boolean flag) {
        androidx.emoji2.viewsintegration.EmojiTextWatcher emojiTextWatcher = this.mTextWatcher;
        emojiTextWatcher.setEnabled(flag);
    }

    public void setMaxEmojiCount(int value) {
        androidx.emoji2.viewsintegration.EmojiTextWatcher emojiTextWatcher = this.mTextWatcher;
        emojiTextWatcher.setMaxEmojiCount(value);
    }
}
