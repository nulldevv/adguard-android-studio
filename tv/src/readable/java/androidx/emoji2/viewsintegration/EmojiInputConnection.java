package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.emoji2.viewsintegration.EmojiInputConnection$EmojiCompatDeleteHelper;

final class EmojiInputConnection extends InputConnectionWrapper {
    private final EmojiInputConnection$EmojiCompatDeleteHelper mEmojiCompatDeleteHelper;
    private final TextView mTextView;

    public EmojiInputConnection(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new EmojiInputConnection$EmojiCompatDeleteHelper());
    }

    public EmojiInputConnection(TextView mTextView, InputConnection inputConnection, EditorInfo editorInfo, EmojiInputConnection$EmojiCompatDeleteHelper mEmojiCompatDeleteHelper) {
        super(inputConnection, false);
        this.mTextView = mTextView;
        this.mEmojiCompatDeleteHelper = mEmojiCompatDeleteHelper;
        mEmojiCompatDeleteHelper.updateEditorInfoAttrs(editorInfo);
    }

    private Editable getEditable() {
        return this.mTextView.getEditableText();
    }

    public boolean deleteSurroundingText(int number, int number2) {
        boolean flag;
        if (!this.mEmojiCompatDeleteHelper.handleDeleteSurroundingText(this, this.getEditable(), number, number2, false) && !super.deleteSurroundingText(number, number2)
            )
         {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean deleteSurroundingTextInCodePoints(int number, int number2) {
        boolean flag;
        if (!this.mEmojiCompatDeleteHelper.handleDeleteSurroundingText(this, this.getEditable(), number, number2, true)
            && !super.deleteSurroundingTextInCodePoints(number, number2)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }
}
