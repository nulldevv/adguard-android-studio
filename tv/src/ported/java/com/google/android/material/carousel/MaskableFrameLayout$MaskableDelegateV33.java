package com.google.android.material.carousel;

/** MaskableFrameLayout.java */
class MaskableFrameLayout$MaskableDelegateV33 extends com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegate {
    public MaskableFrameLayout$MaskableDelegateV33(android.view.View view) {
        super((com.google.android.material.carousel.MaskableFrameLayout$1) null);
        this.initMaskOutlineProvider(view);
    }

    private void initMaskOutlineProvider(android.view.View view) {
        com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33$1 item = new com.google.android.material.carousel.MaskableFrameLayout$MaskableDelegateV33$1(this);
        view.setOutlineProvider((android.view.ViewOutlineProvider) item);
    }

    public void invalidateClippingMethod(android.view.View view) {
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
        return this.forceCompatClippingEnabled;
    }
}
