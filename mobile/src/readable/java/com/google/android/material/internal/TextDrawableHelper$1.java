package com.google.android.material.internal;

import android.graphics.Typeface;
import com.google.android.material.internal.TextDrawableHelper$TextDrawableDelegate;
import com.google.android.material.resources.TextAppearanceFontCallback;

/** TextDrawableHelper.java */
class TextDrawableHelper$1 extends TextAppearanceFontCallback {
    final TextDrawableHelper this$0;

    public TextDrawableHelper$1(TextDrawableHelper this$0) {
        this.this$0 = this$0;
    }

    public void onFontRetrievalFailed(int number) {
        TextDrawableHelper.access$002(this.this$0, true);
        TextDrawableHelper$TextDrawableDelegate textDrawableDelegate = (TextDrawableHelper$TextDrawableDelegate)TextDrawableHelper.access$100(this.this$0).get();
        if (textDrawableDelegate != null) {
            textDrawableDelegate.onTextSizeChange();
        }
    }

    public void onFontRetrieved(Typeface typeface, boolean flag) {
        if (!flag) {
            TextDrawableHelper.access$002(this.this$0, true);
            TextDrawableHelper$TextDrawableDelegate textDrawableDelegate = (TextDrawableHelper$TextDrawableDelegate)TextDrawableHelper.access$100(this.this$0).get();
            if (textDrawableDelegate != null) {
                textDrawableDelegate.onTextSizeChange();
            }
        }
    }
}
