package androidx.emoji2.text;

/** EmojiCompat.java */
class EmojiCompat$CompatInternal {
    final androidx.emoji2.text.EmojiCompat mEmojiCompat;

    public EmojiCompat$CompatInternal(androidx.emoji2.text.EmojiCompat emojiCompat) {
        this.mEmojiCompat = emojiCompat;
    }

    public String getAssetSignature() {
        return "";
    }

    public int getEmojiEnd(CharSequence charSequence, int value) {
        return -1;
    }

    public int getEmojiMatch(CharSequence charSequence, int value) {
        return 0;
    }

    public int getEmojiStart(CharSequence charSequence, int value) {
        return -1;
    }

    public boolean hasEmojiGlyph(CharSequence charSequence) {
        return false;
    }

    public boolean hasEmojiGlyph(CharSequence charSequence, int value) {
        return false;
    }

    public void loadMetadata() {
        androidx.emoji2.text.EmojiCompat emojiCompat = this.mEmojiCompat;
        emojiCompat.onMetadataLoadSuccess();
    }

    public CharSequence process(CharSequence charSequence, int value, int value2, int value3, boolean flag) {
        return charSequence;
    }

    public void updateEditorInfoAttrs(android.view.inputmethod.EditorInfo editorInfo) {

    }
}
