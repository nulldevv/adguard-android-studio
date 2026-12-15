package com.google.android.material.carousel;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22;

/** MaskableFrameLayout.java */
class MaskableFrameLayout$MaskableDelegateV22$1 extends ViewOutlineProvider {
    final MaskableFrameLayout$MaskableDelegateV22 this$0;

    public MaskableFrameLayout$MaskableDelegateV22$1(MaskableFrameLayout$MaskableDelegateV22 this$0) {
        this.this$0 = this$0;
    }

    public void getOutline(View view, Outline outline) {
        MaskableFrameLayout$MaskableDelegateV22 maskableDelegateV22 = this.this$0;
        if (maskableDelegateV22.shapeAppearanceModel != null && !maskableDelegateV22.maskBounds.isEmpty()) {
            MaskableFrameLayout$MaskableDelegateV22 maskableDelegateV222 = this.this$0;
            RectF rectF = maskableDelegateV222.maskBounds;
            outline.setRoundRect(
                (int)rectF.left, (int)rectF.top, (int)rectF.right, (int)rectF.bottom, MaskableFrameLayout$MaskableDelegateV22.access$200(maskableDelegateV222, maskableDelegateV222.shapeAppearanceModel, rectF)
            );
        }
    }
}
