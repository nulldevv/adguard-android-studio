package com.google.android.material.textfield;

/** CutoutDrawable.java */
final class CutoutDrawable$CutoutDrawableState extends com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState {
    private final android.graphics.RectF cutoutBounds;

    private CutoutDrawable$CutoutDrawableState(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, android.graphics.RectF rectF) {
        super(shapeAppearanceModel, (com.google.android.material.elevation.ElevationOverlayProvider) null);
        this.cutoutBounds = rectF;
    }

    public CutoutDrawable$CutoutDrawableState(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, android.graphics.RectF rectF, com.google.android.material.textfield.CutoutDrawable$1 item) {
        this(shapeAppearanceModel, rectF);
    }

    private CutoutDrawable$CutoutDrawableState(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        super((com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) cutoutDrawableState);
        android.graphics.RectF rectF = cutoutDrawableState.cutoutBounds;
        this.cutoutBounds = rectF;
    }

    public CutoutDrawable$CutoutDrawableState(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState, com.google.android.material.textfield.CutoutDrawable$1 item) {
        this(cutoutDrawableState);
    }

    public static android.graphics.RectF access$200(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        return cutoutDrawableState.cutoutBounds;
    }

    public android.graphics.drawable.Drawable newDrawable() {
        com.google.android.material.textfield.CutoutDrawable cutoutDrawable = com.google.android.material.textfield.CutoutDrawable.access$400(this);
        ((com.google.android.material.shape.MaterialShapeDrawable) cutoutDrawable).invalidateSelf();
        return cutoutDrawable;
    }
}
