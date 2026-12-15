package com.google.android.material.floatingactionbutton;

import com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl;

/** FloatingActionButtonImpl.java */
class FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation extends FloatingActionButtonImpl$ShadowAnimatorImpl {
    final FloatingActionButtonImpl this$0;

    public FloatingActionButtonImpl$ElevateToHoveredFocusedTranslationZAnimation(FloatingActionButtonImpl this$0) {
        super(this$0, null);
        this.this$0 = this$0;
    }

    public float getTargetShadowSize() {
        FloatingActionButtonImpl floatingActionButtonImpl = this.this$0;
        return floatingActionButtonImpl.elevation + floatingActionButtonImpl.hoveredFocusedTranslationZ;
    }
}
