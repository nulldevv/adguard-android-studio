package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$DisabledElevationAnimation extends FloatingActionButtonImpl$ShadowAnimatorImpl {
    final FloatingActionButtonImpl this$0;

    public FloatingActionButtonImpl$DisabledElevationAnimation(FloatingActionButtonImpl this$0) {
        super(this$0, null);
        this.this$0 = this$0;
    }

    public float getTargetShadowSize() {
        return 0.0F;
    }
}
