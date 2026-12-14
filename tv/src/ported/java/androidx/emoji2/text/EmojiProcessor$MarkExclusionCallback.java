package androidx.emoji2.text;

/** EmojiProcessor.java */
class EmojiProcessor$MarkExclusionCallback implements androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback {
    private final String mExclusion;

    public EmojiProcessor$MarkExclusionCallback(String text) {
        this.mExclusion = text;
    }

    public androidx.emoji2.text.EmojiProcessor$MarkExclusionCallback getResultTyped() {
        return this;
    }

    public Object getResult() {
        androidx.emoji2.text.EmojiProcessor$MarkExclusionCallback markExclusionCallback = this.getResultTyped();
        return markExclusionCallback;
    }

    public boolean handleEmoji(CharSequence charSequence, int value, int value2, androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        CharSequence charSequence2 = charSequence.subSequence(value, value2);
        String text = this.mExclusion;
        boolean flag = android.text.TextUtils.equals(charSequence2, (CharSequence) text);
        if (!flag) {
            return true;
        }
        typefaceEmojiRasterizer.setExclusion(true);
        return false;
    }
}
