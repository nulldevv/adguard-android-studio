package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.emoji2.viewsintegration.EmojiKeyListener$EmojiCompatHandleKeyDownHelper;

final class EmojiKeyListener implements KeyListener {
    private final EmojiKeyListener$EmojiCompatHandleKeyDownHelper mEmojiCompatHandleKeyDownHelper;
    private final KeyListener mKeyListener;

    public EmojiKeyListener(KeyListener keyListener) {
        this(keyListener, new EmojiKeyListener$EmojiCompatHandleKeyDownHelper());
    }

    public EmojiKeyListener(KeyListener mKeyListener, EmojiKeyListener$EmojiCompatHandleKeyDownHelper mEmojiCompatHandleKeyDownHelper) {
        this.mKeyListener = mKeyListener;
        this.mEmojiCompatHandleKeyDownHelper = mEmojiCompatHandleKeyDownHelper;
    }

    public void clearMetaKeyState(View view, Editable editable, int number) {
        this.mKeyListener.clearMetaKeyState(view, editable, number);
    }

    public int getInputType() {
        return this.mKeyListener.getInputType();
    }

    public boolean onKeyDown(View view, Editable editable, int number, KeyEvent keyEvent) {
        boolean flag;
        if (!this.mEmojiCompatHandleKeyDownHelper.handleKeyDown(editable, number, keyEvent) && !this.mKeyListener.onKeyDown(view, editable, number, keyEvent)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.mKeyListener.onKeyOther(view, editable, keyEvent);
    }

    public boolean onKeyUp(View view, Editable editable, int number, KeyEvent keyEvent) {
        return this.mKeyListener.onKeyUp(view, editable, number, keyEvent);
    }
}
