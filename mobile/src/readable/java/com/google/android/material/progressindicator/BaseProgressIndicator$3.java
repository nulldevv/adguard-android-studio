package com.google.android.material.progressindicator;

import android.graphics.drawable.Drawable;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;

/** BaseProgressIndicator.java */
class BaseProgressIndicator$3 extends Animatable2Compat$AnimationCallback {
    final BaseProgressIndicator this$0;

    public BaseProgressIndicator$3(BaseProgressIndicator this$0) {
        this.this$0 = this$0;
    }

    public void onAnimationEnd(Drawable drawable) {
        this.this$0.setIndeterminate(false);
        BaseProgressIndicator baseProgressIndicator = this.this$0;
        baseProgressIndicator.setProgressCompat(BaseProgressIndicator.access$300(baseProgressIndicator), BaseProgressIndicator.access$400(this.this$0));
    }
}
