package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.internal.ViewOverlayImpl;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.tooltip.TooltipDrawable;
import java.util.Iterator;

/** BaseSlider.java */
class BaseSlider$2 extends AnimatorListenerAdapter {
    final BaseSlider this$0;

    public BaseSlider$2(BaseSlider this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        ViewOverlayImpl contentViewOverlay = ViewUtils.getContentViewOverlay(this.this$0);
        Iterator iterator = BaseSlider.access$000(this.this$0).iterator();

        while (iterator.hasNext()) {
            contentViewOverlay.remove((TooltipDrawable)iterator.next());
        }
    }
}
