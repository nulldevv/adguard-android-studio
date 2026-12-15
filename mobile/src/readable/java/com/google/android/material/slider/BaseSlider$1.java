package com.google.android.material.slider;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import androidx.core.view.ViewCompat;
import com.google.android.material.tooltip.TooltipDrawable;
import java.util.Iterator;

/** BaseSlider.java */
class BaseSlider$1 implements AnimatorUpdateListener {
    final BaseSlider this$0;

    public BaseSlider$1(BaseSlider this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float amount = (Float)valueAnimator.getAnimatedValue();
        Iterator iterator = BaseSlider.access$000(this.this$0).iterator();

        while (iterator.hasNext()) {
            ((TooltipDrawable)iterator.next()).setRevealFraction(amount);
        }

        ViewCompat.postInvalidateOnAnimation(this.this$0);
    }
}
