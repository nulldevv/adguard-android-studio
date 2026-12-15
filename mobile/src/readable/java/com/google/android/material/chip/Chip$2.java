package com.google.android.material.chip;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/** Chip.java */
class Chip$2 extends ViewOutlineProvider {
    final Chip this$0;

    public Chip$2(Chip this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        if (Chip.access$000(this.this$0) != null) {
            Chip.access$000(this.this$0).getOutline(outline);
        } else {
            outline.setAlpha(0.0F);
        }
    }
}
