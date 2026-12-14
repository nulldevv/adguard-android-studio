package com.google.android.material.carousel;

/** MaskableFrameLayout.java */
class MaskableFrameLayout$MaskableDelegateV14 extends com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate {
    private MaskableFrameLayout$MaskableDelegateV14() {
        super((com.google.android.material.carousel.MaskableFrameLayout$1) null);
    }

    public MaskableFrameLayout$MaskableDelegateV14(com.google.android.material.carousel.MaskableFrameLayout$1 item) {
        this();
    }

    public void invalidateClippingMethod(android.view.View view) {
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        if (shapeAppearanceModel2 == null) {
            return;
        }
        android.graphics.RectF rectF = this.maskBounds;
        boolean flag = rectF.isEmpty();
        if (!flag) {
            boolean flag2 = this.shouldUseCompatClipping();
            if (!flag2) {
                return;
            }
            view.invalidate();
            return;
        }
    }

    public boolean shouldUseCompatClipping() {
        return true;
    }
}
