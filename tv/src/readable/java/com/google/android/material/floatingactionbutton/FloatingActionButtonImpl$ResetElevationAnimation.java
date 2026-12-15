package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$ResetElevationAnimation extends FloatingActionButtonImpl$ShadowAnimatorImpl {
    final FloatingActionButtonImpl this$0;

    public FloatingActionButtonImpl$ResetElevationAnimation(FloatingActionButtonImpl this$0) {
        super(this$0, null);
        this.this$0 = this$0;
    }

    public float getTargetShadowSize() {
        return this.this$0.elevation;
    }
}
