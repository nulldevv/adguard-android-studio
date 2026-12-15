package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat$FontCallback;

/** TextAppearance.java */
class TextAppearance$1 extends ResourcesCompat$FontCallback {
    final TextAppearance this$0;
    final TextAppearanceFontCallback val$callback;

    public TextAppearance$1(TextAppearance this$0, TextAppearanceFontCallback val$callback) {
        this.this$0 = this$0;
        this.val$callback = val$callback;
    }

    public void onFontRetrievalFailed(int number) {
        TextAppearance.access$102(this.this$0, true);
        this.val$callback.onFontRetrievalFailed(number);
    }

    public void onFontRetrieved(Typeface typeface) {
        TextAppearance textAppearance = this.this$0;
        TextAppearance.access$002(textAppearance, Typeface.create(typeface, textAppearance.textStyle));
        TextAppearance.access$102(this.this$0, true);
        this.val$callback.onFontRetrieved(TextAppearance.access$000(this.this$0), false);
    }
}
