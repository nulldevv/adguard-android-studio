package com.google.android.material.resources;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/** TextAppearance.java */
class TextAppearance$2 extends TextAppearanceFontCallback {
    final TextAppearance this$0;
    final TextAppearanceFontCallback val$callback;
    final Context val$context;
    final TextPaint val$textPaint;

    public TextAppearance$2(TextAppearance this$0, Context val$context, TextPaint val$textPaint, TextAppearanceFontCallback val$callback) {
        this.this$0 = this$0;
        this.val$context = val$context;
        this.val$textPaint = val$textPaint;
        this.val$callback = val$callback;
    }

    public void onFontRetrievalFailed(int number) {
        this.val$callback.onFontRetrievalFailed(number);
    }

    public void onFontRetrieved(Typeface typeface, boolean flag) {
        this.this$0.updateTextPaintMeasureState(this.val$context, this.val$textPaint, typeface);
        this.val$callback.onFontRetrieved(typeface, flag);
    }
}
