package com.google.android.material.carousel;

/** MaskableFrameLayout.java */
class MaskableFrameLayout$MaskableDelegateV22 extends com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate {
    private boolean isShapeRoundRect;

    public MaskableFrameLayout$MaskableDelegateV22(android.view.View view) {
        super((com.google.android.material.carousel.MaskableFrameLayout$1) null);
        this.isShapeRoundRect = false;
        this.initMaskOutlineProvider(view);
    }

    public static float access$200(com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22 maskableDelegateV22, com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, android.graphics.RectF rectF) {
        return maskableDelegateV22.getCornerRadiusFromShapeAppearance(shapeAppearanceModel, rectF);
    }

    private float getCornerRadiusFromShapeAppearance(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, android.graphics.RectF rectF) {
        com.google.android.material.shape.CornerSize cornerSize = shapeAppearanceModel.getTopRightCornerSize();
        return cornerSize.getCornerSize(rectF);
    }

    private void initMaskOutlineProvider(android.view.View view) {
        com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22$1 item = new com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV22$1(this);
        view.setOutlineProvider((android.view.ViewOutlineProvider) item);
    }

    private void updateIsShapeRoundRect() {
        android.graphics.RectF rectF = this.maskBounds;
        boolean flag = rectF.isEmpty();
        if (flag) {
            return;
        }
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        if (shapeAppearanceModel2 == null) {
            return;
        }
        android.graphics.RectF rectF2 = this.maskBounds;
        boolean flag2 = shapeAppearanceModel2.isRoundRect(rectF2);
        this.isShapeRoundRect = flag2;
    }

    public void invalidateClippingMethod(android.view.View view) {
        this.updateIsShapeRoundRect();
        boolean flag = this.shouldUseCompatClipping();
        boolean flag2 = (flag ^ true);
        view.setClipToOutline(flag2);
        boolean flag3 = this.shouldUseCompatClipping();
        if (!flag3) {
            view.invalidateOutline();
            return;
        }
        view.invalidate();
    }

    public boolean shouldUseCompatClipping() {
        boolean flag = this.isShapeRoundRect;
        if (!flag) {
            return true;
        }
        boolean flag2 = this.forceCompatClippingEnabled;
        if (!flag2) {
            return false;
        }
        return true;
    }
}
