package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.EmojiCompat$InitCallback;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/** EmojiInputFilter.java */
class EmojiInputFilter$InitCallbackImpl extends EmojiCompat$InitCallback {
    private final Reference mEmojiInputFilterReference;
    private final Reference mViewRef;

    public EmojiInputFilter$InitCallbackImpl(TextView textView, EmojiInputFilter emojiInputFilter) {
        this.mViewRef = new WeakReference(textView);
        this.mEmojiInputFilterReference = new WeakReference(emojiInputFilter);
    }

    private boolean isInputFilterCurrentlyRegisteredOnTextView(TextView textView, InputFilter inputFilter) {
        if (inputFilter != null && textView != null) {
            InputFilter[] filters = textView.getFilters();
            if (filters == null) {
                return false;
            }

            for (int index = 0; index < filters.length; index++) {
                if (filters[index] == inputFilter) {
                    return true;
                }
            }
        }

        return false;
    }

    public void onInitialized() {
        super.onInitialized();
        TextView textView = (TextView)this.mViewRef.get();
        if (this.isInputFilterCurrentlyRegisteredOnTextView(textView, (InputFilter)this.mEmojiInputFilterReference.get())) {
            if (textView.isAttachedToWindow()) {
                CharSequence text = textView.getText();
                CharSequence charSequence = EmojiCompat.get().process(text);
                if (text == charSequence) {
                    return;
                }

                int selectionStart = Selection.getSelectionStart(charSequence);
                int selectionEnd = Selection.getSelectionEnd(charSequence);
                textView.setText(charSequence);
                if (charSequence instanceof Spannable) {
                    EmojiInputFilter.updateSelection((Spannable)charSequence, selectionStart, selectionEnd);
                }
            }
        }
    }
}
