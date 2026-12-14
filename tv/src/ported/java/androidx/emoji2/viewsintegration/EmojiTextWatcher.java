package androidx.emoji2.viewsintegration;

/** EmojiTextWatcher.java */
final class EmojiTextWatcher implements android.text.TextWatcher {
    private final android.widget.EditText mEditText;
    private int mEmojiReplaceStrategy;
    private boolean mEnabled;
    private final boolean mExpectInitializedEmojiCompat;
    private androidx.emoji2.text.EmojiCompat$InitCallback mInitCallback;
    private int mMaxEmojiCount;

    public EmojiTextWatcher(android.widget.EditText editText, boolean flag) {
        this.mMaxEmojiCount = 0x7fffffff;
        this.mEmojiReplaceStrategy = 0;
        this.mEditText = editText;
        this.mExpectInitializedEmojiCompat = flag;
        this.mEnabled = true;
    }

    private androidx.emoji2.text.EmojiCompat$InitCallback getInitCallback() {
        androidx.emoji2.text.EmojiCompat$InitCallback initCallback = this.mInitCallback;
        if (initCallback != null) {
            return this.mInitCallback;
        }
        android.widget.EditText editText = this.mEditText;
        androidx.emoji2.viewsintegration.EmojiTextWatcher$InitCallbackImpl initCallbackImpl = new androidx.emoji2.viewsintegration.EmojiTextWatcher$InitCallbackImpl(editText);
        this.mInitCallback = initCallbackImpl;
        return this.mInitCallback;
    }

    public static void processTextOnEnablingEvent(android.widget.EditText editText, int value) {
        if (value != 1) {
            return;
        }
        if (editText == null) {
            return;
        }
        boolean flag = ((android.view.View) editText).isAttachedToWindow();
        if (!flag) {
            return;
        }
        android.text.Editable editable = ((android.widget.TextView) editText).getEditableText();
        int value2 = android.text.Selection.getSelectionStart((CharSequence) editable);
        int value3 = android.text.Selection.getSelectionEnd((CharSequence) editable);
        androidx.emoji2.text.EmojiCompat emojiCompat = androidx.emoji2.text.EmojiCompat.get();
        emojiCompat.process((CharSequence) editable);
        androidx.emoji2.viewsintegration.EmojiInputFilter.updateSelection((android.text.Spannable) editable, value2, value3);
    }

    private boolean shouldSkipForDisabledOrNotConfigured() {
        boolean flag = this.mEnabled;
        if (!flag) {
            return true;
        }
        boolean flag2 = this.mExpectInitializedEmojiCompat;
        if (flag2) {
            return false;
        }
        boolean flag3 = androidx.emoji2.text.EmojiCompat.isConfigured();
        if (flag3) {
            return false;
        }
        return true;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public int getEmojiReplaceStrategy() {
        return this.mEmojiReplaceStrategy;
    }

    public int getMaxEmojiCount() {
        return this.mMaxEmojiCount;
    }

    public boolean isEnabled() {
        return this.mEnabled;
    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        android.widget.EditText editText = this.mEditText;
        boolean flag = ((android.view.View) editText).isInEditMode();
        if (flag) {
            return;
        }
        boolean flag2 = this.shouldSkipForDisabledOrNotConfigured();
        if (!flag2) {
            if (value2 > value3) {
                return;
            }
            boolean flag3 = charSequence instanceof android.text.Spannable;
            if (!flag3) {
                return;
            }
            androidx.emoji2.text.EmojiCompat emojiCompat = androidx.emoji2.text.EmojiCompat.get();
            int value4 = emojiCompat.getLoadState();
            if (value4 == 0) {
                androidx.emoji2.text.EmojiCompat emojiCompat2 = androidx.emoji2.text.EmojiCompat.get();
                androidx.emoji2.text.EmojiCompat$InitCallback initCallback = this.getInitCallback();
                emojiCompat2.registerInitCallback(initCallback);
                return;
            }
            if (value4 == 1) {
                android.text.Spannable spannable = (android.text.Spannable) charSequence;
                androidx.emoji2.text.EmojiCompat emojiCompat3 = androidx.emoji2.text.EmojiCompat.get();
                int value5 = (value + value3);
                int value6 = this.mMaxEmojiCount;
                int value7 = this.mEmojiReplaceStrategy;
                emojiCompat3.process((CharSequence) spannable, value, value5, value6, value7);
                return;
            }
            if (value4 == 3) {
                androidx.emoji2.text.EmojiCompat emojiCompat4 = androidx.emoji2.text.EmojiCompat.get();
                androidx.emoji2.text.EmojiCompat$InitCallback initCallback2 = this.getInitCallback();
                emojiCompat4.registerInitCallback(initCallback2);
                return;
            }
            return;
        }
    }

    public void setEmojiReplaceStrategy(int value) {
        this.mEmojiReplaceStrategy = value;
    }

    public void setEnabled(boolean flag) {
        boolean flag2 = this.mEnabled;
        if (flag2 == flag) {
            return;
        }
        androidx.emoji2.text.EmojiCompat$InitCallback initCallback = this.mInitCallback;
        if (initCallback == null) {
            this.mEnabled = flag;
            if (!flag) {
                return;
            }
            android.widget.EditText editText = this.mEditText;
            androidx.emoji2.text.EmojiCompat emojiCompat = androidx.emoji2.text.EmojiCompat.get();
            int value = emojiCompat.getLoadState();
            androidx.emoji2.viewsintegration.EmojiTextWatcher.processTextOnEnablingEvent(editText, value);
            return;
        }
        androidx.emoji2.text.EmojiCompat emojiCompat2 = androidx.emoji2.text.EmojiCompat.get();
        androidx.emoji2.text.EmojiCompat$InitCallback initCallback2 = this.mInitCallback;
        emojiCompat2.unregisterInitCallback(initCallback2);
        this.mEnabled = flag;
        if (!flag) {
            return;
        }
        android.widget.EditText editText2 = this.mEditText;
        androidx.emoji2.text.EmojiCompat emojiCompat3 = androidx.emoji2.text.EmojiCompat.get();
        int value2 = emojiCompat3.getLoadState();
        androidx.emoji2.viewsintegration.EmojiTextWatcher.processTextOnEnablingEvent(editText2, value2);
    }

    public void setMaxEmojiCount(int value) {
        this.mMaxEmojiCount = value;
    }
}
