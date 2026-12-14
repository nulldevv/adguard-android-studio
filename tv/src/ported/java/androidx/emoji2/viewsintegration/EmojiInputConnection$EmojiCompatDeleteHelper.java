package androidx.emoji2.viewsintegration;

/** EmojiInputConnection.java */
public class EmojiInputConnection$EmojiCompatDeleteHelper {
    public EmojiInputConnection$EmojiCompatDeleteHelper() {}

    public boolean handleDeleteSurroundingText(android.view.inputmethod.InputConnection inputConnection, android.text.Editable editable, int value, int value2, boolean flag) {
        return androidx.emoji2.text.EmojiCompat.handleDeleteSurroundingText(inputConnection, editable, value, value2, flag);
    }

    public void updateEditorInfoAttrs(android.view.inputmethod.EditorInfo editorInfo) {
        boolean flag = androidx.emoji2.text.EmojiCompat.isConfigured();
        if (!flag) {
            return;
        }
        androidx.emoji2.text.EmojiCompat emojiCompat = androidx.emoji2.text.EmojiCompat.get();
        emojiCompat.updateEditorInfo(editorInfo);
    }
}
