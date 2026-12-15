package com.google.android.material.progressindicator;

import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

/** BaseProgressIndicator.java */
class BaseProgressIndicator$4 extends Animatable2Compat$AnimationCallback {
    final BaseProgressIndicator this$0;

    public BaseProgressIndicator$4(BaseProgressIndicator this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Drawable drawable) {
        super.onAnimationEnd(drawable);
        if (!BaseProgressIndicator.access$500(this.this$0)) {
            BaseProgressIndicator baseProgressIndicator = this.this$0;
            baseProgressIndicator.setVisibility(BaseProgressIndicator.access$600(baseProgressIndicator));
        }
    }
}
