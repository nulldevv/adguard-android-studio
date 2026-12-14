package com.google.android.material.shape;

/** ShapeAppearancePathProvider.java */
final class ShapeAppearancePathProvider$ShapeAppearancePathSpec {
    public final android.graphics.RectF bounds;
    public final float interpolation;
    public final android.graphics.Path path;
    public final com.google.android.material.shape.ShapeAppearancePathProvider$PathListener pathListener;
    public final com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel;

    public ShapeAppearancePathProvider$ShapeAppearancePathSpec(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, float value, android.graphics.RectF rectF, com.google.android.material.shape.ShapeAppearancePathProvider$PathListener pathListener, android.graphics.Path path) {
        this.pathListener = pathListener;
        this.shapeAppearanceModel = shapeAppearanceModel;
        this.interpolation = value;
        this.bounds = rectF;
        this.path = path;
    }
}
