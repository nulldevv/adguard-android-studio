package com.google.android.material.carousel;

/** R8$$SyntheticClass */
public final class b implements com.google.android.material.canvas.CanvasCompat$CanvasOperation {
    public final com.google.android.material.carousel.MaskableFrameLayout a;

    public b(com.google.android.material.carousel.MaskableFrameLayout maskableFrameLayout) {
        this.a = maskableFrameLayout;
    }

    public final void run(android.graphics.Canvas canvas) {
        com.google.android.material.carousel.MaskableFrameLayout maskableFrameLayout = this.a;
        com.google.android.material.carousel.MaskableFrameLayout.b(maskableFrameLayout, canvas);
    }
}
