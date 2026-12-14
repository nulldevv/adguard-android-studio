package com.google.android.material.carousel;

/** MaskableFrameLayout.java */
abstract class MaskableFrameLayout$MaskableDelegate {
    boolean forceCompatClippingEnabled;
    android.graphics.RectF maskBounds;
    com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel;
    final android.graphics.Path shapePath;

    private MaskableFrameLayout$MaskableDelegate() {
        this.forceCompatClippingEnabled = false;
        android.graphics.RectF rectF = new android.graphics.RectF();
        this.maskBounds = rectF;
        android.graphics.Path path = new android.graphics.Path();
        this.shapePath = path;
    }

    public MaskableFrameLayout$MaskableDelegate(com.google.android.material.carousel.MaskableFrameLayout$1 item) {
        this();
    }

    private void updateShapePath() {
        android.graphics.RectF rectF = this.maskBounds;
        boolean flag = rectF.isEmpty();
        if (flag) {
            return;
        }
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        if (shapeAppearanceModel2 == null) {
            return;
        }
        com.google.android.material.shape.ShapeAppearancePathProvider shapeAppearancePathProvider = com.google.android.material.shape.ShapeAppearancePathProvider.getInstance();
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = this.shapeAppearanceModel;
        android.graphics.RectF rectF2 = this.maskBounds;
        android.graphics.Path path = this.shapePath;
        shapeAppearancePathProvider.calculatePath(shapeAppearanceModel3, 1.0f, rectF2, path);
    }

    public abstract void invalidateClippingMethod(android.view.View view);

    public boolean isForceCompatClippingEnabled() {
        return this.forceCompatClippingEnabled;
    }

    public void maybeClip(android.graphics.Canvas canvas, com.google.android.material.canvas.CanvasCompat$CanvasOperation canvasOperation) {
        boolean flag = this.shouldUseCompatClipping();
        if (!flag) {
            canvasOperation.run(canvas);
            return;
        }
        android.graphics.Path path = this.shapePath;
        boolean flag2 = path.isEmpty();
        if (flag2) {
            canvasOperation.run(canvas);
            return;
        }
        canvas.save();
        android.graphics.Path path2 = this.shapePath;
        canvas.clipPath(path2);
        canvasOperation.run(canvas);
        canvas.restore();
    }

    public void onMaskChanged(android.view.View view, android.graphics.RectF rectF) {
        this.maskBounds = rectF;
        this.updateShapePath();
        this.invalidateClippingMethod(view);
    }

    public void onShapeAppearanceChanged(android.view.View view, com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        this.shapeAppearanceModel = shapeAppearanceModel;
        this.updateShapePath();
        this.invalidateClippingMethod(view);
    }

    public void setForceCompatClippingEnabled(android.view.View view, boolean flag) {
        boolean flag2 = this.forceCompatClippingEnabled;
        if (flag == flag2) {
            return;
        }
        this.forceCompatClippingEnabled = flag;
        this.invalidateClippingMethod(view);
    }

    public abstract boolean shouldUseCompatClipping();
}
