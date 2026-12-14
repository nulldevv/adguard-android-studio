package androidx.emoji2.text;

/** EmojiProcessor.java */
class EmojiProcessor$EmojiProcessLookupCallback implements androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback {
    public int end;
    private final int mOffset;
    public int start;

    public EmojiProcessor$EmojiProcessLookupCallback(int value) {
        this.start = -1;
        this.end = -1;
        this.mOffset = value;
    }

    public androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback getResultTyped() {
        return this;
    }

    public Object getResult() {
        androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback emojiProcessLookupCallback = this.getResultTyped();
        return emojiProcessLookupCallback;
    }

    public boolean handleEmoji(CharSequence charSequence, int value, int value2, androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        int value3 = this.mOffset;
        if (value > value3) {
            if (value2 > value3) {
                return false;
            }
            return true;
        }
        if (value3 >= value2) {
            if (value2 > value3) {
                return false;
            }
            return true;
        }
        this.start = value;
        this.end = value2;
        return false;
    }
}
