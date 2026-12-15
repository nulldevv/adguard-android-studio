package com.google.android.material.carousel;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33;

/** MaskableFrameLayout.java */
class MaskableFrameLayout$MaskableDelegateV33$1 extends ViewOutlineProvider {
    final MaskableFrameLayout$MaskableDelegateV33 this$0;

    public MaskableFrameLayout$MaskableDelegateV33$1(MaskableFrameLayout$MaskableDelegateV33 this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        if (!this.this$0.shapePath.isEmpty()) {
            c.a(outline, this.this$0.shapePath);
        }
    }
}
