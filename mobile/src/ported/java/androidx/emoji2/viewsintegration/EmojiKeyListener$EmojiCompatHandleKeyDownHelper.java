package androidx.emoji2.viewsintegration;

/** EmojiKeyListener.java */
public class EmojiKeyListener$EmojiCompatHandleKeyDownHelper {
    public EmojiKeyListener$EmojiCompatHandleKeyDownHelper() {}

    public boolean handleKeyDown(android.text.Editable editable, int value, android.view.KeyEvent keyEvent) {
        return androidx.emoji2.text.EmojiCompat.handleOnKeyDown(editable, value, keyEvent);
    }
}
