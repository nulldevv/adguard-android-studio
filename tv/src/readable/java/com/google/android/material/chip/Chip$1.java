package com.google.android.material.chip;

import android.graphics.Typeface;
import com.google.android.material.resources.TextAppearanceFontCallback;

/** Chip.java */
class Chip$1 extends TextAppearanceFontCallback {
    final Chip this$0;

    public Chip$1(Chip this$0) {
        this.this$0 = this$0;
    }

    public void onFontRetrievalFailed(int number) {
    }

    public void onFontRetrieved(Typeface typeface, boolean flag) {
        Chip chip = this.this$0;
        CharSequence text;
        if (Chip.access$000(chip).shouldDrawText()) {
            text = Chip.access$000(this.this$0).getText();
        } else {
            text = this.this$0.getText();
        }

        chip.setText(text);
        this.this$0.requestLayout();
        this.this$0.invalidate();
    }
}
