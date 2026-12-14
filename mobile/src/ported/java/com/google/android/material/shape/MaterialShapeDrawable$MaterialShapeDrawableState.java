package com.google.android.material.shape;

/** MaterialShapeDrawable.java */
public class MaterialShapeDrawable$MaterialShapeDrawableState extends android.graphics.drawable.Drawable.ConstantState {
    int alpha;
    android.graphics.ColorFilter colorFilter;
    float elevation;
    com.google.android.material.elevation.ElevationOverlayProvider elevationOverlayProvider;
    android.content.res.ColorStateList fillColor;
    float interpolation;
    android.graphics.Rect padding;
    android.graphics.Paint.Style paintStyle;
    float parentAbsoluteElevation;
    float scale;
    int shadowCompatMode;
    int shadowCompatOffset;
    int shadowCompatRadius;
    int shadowCompatRotation;
    com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel;
    android.content.res.ColorStateList strokeColor;
    android.content.res.ColorStateList strokeTintList;
    float strokeWidth;
    android.content.res.ColorStateList tintList;
    android.graphics.PorterDuff.Mode tintMode;
    float translationZ;
    boolean useTintColorForShadow;

    public MaterialShapeDrawable$MaterialShapeDrawableState(com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState materialShapeDrawableState) {
        super();
        this.fillColor = null;
        this.strokeColor = null;
        this.strokeTintList = null;
        this.tintList = null;
        android.graphics.PorterDuff.Mode mode = android.graphics.PorterDuff.Mode.SRC_IN;
        this.tintMode = mode;
        this.padding = null;
        this.scale = 1.0f;
        this.interpolation = 1.0f;
        this.alpha = 255;
        this.parentAbsoluteElevation = 0.0f;
        this.elevation = 0.0f;
        this.translationZ = 0.0f;
        this.shadowCompatMode = 0;
        this.shadowCompatRadius = 0;
        this.shadowCompatOffset = 0;
        this.shadowCompatRotation = 0;
        this.useTintColorForShadow = false;
        android.graphics.Paint.Style style = android.graphics.Paint.Style.FILL_AND_STROKE;
        this.paintStyle = style;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel = materialShapeDrawableState.shapeAppearanceModel;
        this.shapeAppearanceModel = shapeAppearanceModel;
        com.google.android.material.elevation.ElevationOverlayProvider elevationOverlayProvider = materialShapeDrawableState.elevationOverlayProvider;
        this.elevationOverlayProvider = elevationOverlayProvider;
        float value = materialShapeDrawableState.strokeWidth;
        this.strokeWidth = value;
        android.graphics.ColorFilter colorFilter = materialShapeDrawableState.colorFilter;
        this.colorFilter = colorFilter;
        android.content.res.ColorStateList colorStateList = materialShapeDrawableState.fillColor;
        this.fillColor = colorStateList;
        android.content.res.ColorStateList colorStateList2 = materialShapeDrawableState.strokeColor;
        this.strokeColor = colorStateList2;
        android.graphics.PorterDuff.Mode mode2 = materialShapeDrawableState.tintMode;
        this.tintMode = mode2;
        android.content.res.ColorStateList colorStateList3 = materialShapeDrawableState.tintList;
        this.tintList = colorStateList3;
        int value2 = materialShapeDrawableState.alpha;
        this.alpha = value2;
        float value3 = materialShapeDrawableState.scale;
        this.scale = value3;
        int value4 = materialShapeDrawableState.shadowCompatOffset;
        this.shadowCompatOffset = value4;
        int value5 = materialShapeDrawableState.shadowCompatMode;
        this.shadowCompatMode = value5;
        boolean flag = materialShapeDrawableState.useTintColorForShadow;
        this.useTintColorForShadow = flag;
        float value6 = materialShapeDrawableState.interpolation;
        this.interpolation = value6;
        float value7 = materialShapeDrawableState.parentAbsoluteElevation;
        this.parentAbsoluteElevation = value7;
        float value8 = materialShapeDrawableState.elevation;
        this.elevation = value8;
        float value9 = materialShapeDrawableState.translationZ;
        this.translationZ = value9;
        int value10 = materialShapeDrawableState.shadowCompatRadius;
        this.shadowCompatRadius = value10;
        int value11 = materialShapeDrawableState.shadowCompatRotation;
        this.shadowCompatRotation = value11;
        android.content.res.ColorStateList colorStateList4 = materialShapeDrawableState.strokeTintList;
        this.strokeTintList = colorStateList4;
        android.graphics.Paint.Style style2 = materialShapeDrawableState.paintStyle;
        this.paintStyle = style2;
        android.graphics.Rect rect = materialShapeDrawableState.padding;
        if (rect == null) {
            return;
        }
        android.graphics.Rect rect2 = materialShapeDrawableState.padding;
        android.graphics.Rect rect3 = new android.graphics.Rect(rect2);
        this.padding = rect3;
    }

    public MaterialShapeDrawable$MaterialShapeDrawableState(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel, com.google.android.material.elevation.ElevationOverlayProvider elevationOverlayProvider) {
        super();
        this.fillColor = null;
        this.strokeColor = null;
        this.strokeTintList = null;
        this.tintList = null;
        android.graphics.PorterDuff.Mode mode = android.graphics.PorterDuff.Mode.SRC_IN;
        this.tintMode = mode;
        this.padding = null;
        this.scale = 1.0f;
        this.interpolation = 1.0f;
        this.alpha = 255;
        this.parentAbsoluteElevation = 0.0f;
        this.elevation = 0.0f;
        this.translationZ = 0.0f;
        this.shadowCompatMode = 0;
        this.shadowCompatRadius = 0;
        this.shadowCompatOffset = 0;
        this.shadowCompatRotation = 0;
        this.useTintColorForShadow = false;
        android.graphics.Paint.Style style = android.graphics.Paint.Style.FILL_AND_STROKE;
        this.paintStyle = style;
        this.shapeAppearanceModel = shapeAppearanceModel;
        this.elevationOverlayProvider = elevationOverlayProvider;
    }

    public int getChangingConfigurations() {
        return 0;
    }

    public android.graphics.drawable.Drawable newDrawable() {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = new com.google.android.material.shape.MaterialShapeDrawable(this);
        com.google.android.material.shape.MaterialShapeDrawable.access$302(materialShapeDrawable, true);
        return materialShapeDrawable;
    }
}
