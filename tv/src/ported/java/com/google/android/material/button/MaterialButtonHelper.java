package com.google.android.material.button;

/** MaterialButtonHelper.java */
class MaterialButtonHelper {
    private static final boolean IS_LOLLIPOP;
    private static final boolean IS_MIN_LOLLIPOP;
    private boolean backgroundOverwritten;
    private android.content.res.ColorStateList backgroundTint;
    private android.graphics.PorterDuff.Mode backgroundTintMode;
    private boolean checkable;
    private int cornerRadius;
    private boolean cornerRadiusSet;
    private int elevation;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private android.graphics.drawable.Drawable maskDrawable;
    private final com.google.android.material.button.MaterialButton materialButton;
    private android.content.res.ColorStateList rippleColor;
    private android.graphics.drawable.LayerDrawable rippleDrawable;
    private com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel;
    private boolean shouldDrawSurfaceColorStroke;
    private android.content.res.ColorStateList strokeColor;
    private int strokeWidth;
    private boolean toggleCheckedStateOnClick;

    static {
        IS_MIN_LOLLIPOP = true;
        IS_LOLLIPOP = false;
    }

    public MaterialButtonHelper(com.google.android.material.button.MaterialButton materialButton, com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        this.shouldDrawSurfaceColorStroke = false;
        this.backgroundOverwritten = false;
        this.cornerRadiusSet = false;
        this.toggleCheckedStateOnClick = true;
        this.materialButton = materialButton;
        this.shapeAppearanceModel = shapeAppearanceModel;
    }

    private android.graphics.drawable.Drawable createBackground() {
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel2);
        com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
        android.content.Context context = ((android.view.View) materialButton2).getContext();
        materialShapeDrawable.initializeElevationOverlay(context);
        android.content.res.ColorStateList colorStateList = this.backgroundTint;
        androidx.core.graphics.drawable.DrawableCompat.setTintList((android.graphics.drawable.Drawable) materialShapeDrawable, colorStateList);
        android.graphics.PorterDuff.Mode mode = this.backgroundTintMode;
        if (mode == null) {
            int value = this.strokeWidth;
            float value2 = (float) value;
            android.content.res.ColorStateList colorStateList2 = this.strokeColor;
            materialShapeDrawable.setStroke(value2, colorStateList2);
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = this.shapeAppearanceModel;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel3);
            materialShapeDrawable2.setTint(0);
            int value3 = this.strokeWidth;
            float value4 = (float) value3;
            boolean flag = this.shouldDrawSurfaceColorStroke;
            if (!flag) {
                materialShapeDrawable2.setStroke(value4, 0);
                boolean flag2 = com.google.android.material.button.MaterialButtonHelper.IS_MIN_LOLLIPOP;
                if (!flag2) {
                    com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel4 = this.shapeAppearanceModel;
                    com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat = new com.google.android.material.ripple.RippleDrawableCompat(shapeAppearanceModel4);
                    this.maskDrawable = rippleDrawableCompat;
                    android.content.res.ColorStateList colorStateList3 = this.rippleColor;
                    android.content.res.ColorStateList colorStateList4 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList3);
                    androidx.core.graphics.drawable.DrawableCompat.setTintList((android.graphics.drawable.Drawable) rippleDrawableCompat, colorStateList4);
                    android.graphics.drawable.Drawable drawable = this.maskDrawable;
                    android.graphics.drawable.Drawable[] array = new android.graphics.drawable.Drawable[3];
                    array[0] = materialShapeDrawable2;
                    array[1] = materialShapeDrawable;
                    array[2] = drawable;
                    android.graphics.drawable.LayerDrawable layerDrawable = new android.graphics.drawable.LayerDrawable(array);
                    this.rippleDrawable = layerDrawable;
                    android.graphics.drawable.InsetDrawable insetDrawable = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable);
                    return insetDrawable;
                }
                com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel5 = this.shapeAppearanceModel;
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable3 = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel5);
                this.maskDrawable = materialShapeDrawable3;
                androidx.core.graphics.drawable.DrawableCompat.setTint((android.graphics.drawable.Drawable) materialShapeDrawable3, -1);
                android.content.res.ColorStateList colorStateList5 = this.rippleColor;
                android.content.res.ColorStateList colorStateList6 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList5);
                android.graphics.drawable.Drawable[] array2 = new android.graphics.drawable.Drawable[2];
                array2[0] = materialShapeDrawable2;
                array2[1] = materialShapeDrawable;
                android.graphics.drawable.LayerDrawable layerDrawable2 = new android.graphics.drawable.LayerDrawable(array2);
                android.graphics.drawable.InsetDrawable insetDrawable2 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable2);
                android.graphics.drawable.Drawable drawable2 = this.maskDrawable;
                android.graphics.drawable.RippleDrawable rippleDrawable = new android.graphics.drawable.RippleDrawable(colorStateList6, (android.graphics.drawable.Drawable) insetDrawable2, drawable2);
                this.rippleDrawable = rippleDrawable;
                return rippleDrawable;
            }
            com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
            int value5 = com.google.android.material.R.attr.colorSurface;
            int value6 = com.google.android.material.color.MaterialColors.getColor((android.view.View) materialButton3, value5);
            materialShapeDrawable2.setStroke(value4, value6);
            boolean flag3 = com.google.android.material.button.MaterialButtonHelper.IS_MIN_LOLLIPOP;
            if (!flag3) {
                com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel6 = this.shapeAppearanceModel;
                com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat2 = new com.google.android.material.ripple.RippleDrawableCompat(shapeAppearanceModel6);
                this.maskDrawable = rippleDrawableCompat2;
                android.content.res.ColorStateList colorStateList7 = this.rippleColor;
                android.content.res.ColorStateList colorStateList8 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList7);
                androidx.core.graphics.drawable.DrawableCompat.setTintList((android.graphics.drawable.Drawable) rippleDrawableCompat2, colorStateList8);
                android.graphics.drawable.Drawable drawable3 = this.maskDrawable;
                android.graphics.drawable.Drawable[] array3 = new android.graphics.drawable.Drawable[3];
                array3[0] = materialShapeDrawable2;
                array3[1] = materialShapeDrawable;
                array3[2] = drawable3;
                android.graphics.drawable.LayerDrawable layerDrawable3 = new android.graphics.drawable.LayerDrawable(array3);
                this.rippleDrawable = layerDrawable3;
                android.graphics.drawable.InsetDrawable insetDrawable3 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable3);
                return insetDrawable3;
            }
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel7 = this.shapeAppearanceModel;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable4 = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel7);
            this.maskDrawable = materialShapeDrawable4;
            androidx.core.graphics.drawable.DrawableCompat.setTint((android.graphics.drawable.Drawable) materialShapeDrawable4, -1);
            android.content.res.ColorStateList colorStateList9 = this.rippleColor;
            android.content.res.ColorStateList colorStateList10 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList9);
            android.graphics.drawable.Drawable[] array4 = new android.graphics.drawable.Drawable[2];
            array4[0] = materialShapeDrawable2;
            array4[1] = materialShapeDrawable;
            android.graphics.drawable.LayerDrawable layerDrawable4 = new android.graphics.drawable.LayerDrawable(array4);
            android.graphics.drawable.InsetDrawable insetDrawable4 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable4);
            android.graphics.drawable.Drawable drawable4 = this.maskDrawable;
            android.graphics.drawable.RippleDrawable rippleDrawable2 = new android.graphics.drawable.RippleDrawable(colorStateList10, (android.graphics.drawable.Drawable) insetDrawable4, drawable4);
            this.rippleDrawable = rippleDrawable2;
            return rippleDrawable2;
        }
        androidx.core.graphics.drawable.DrawableCompat.setTintMode((android.graphics.drawable.Drawable) materialShapeDrawable, mode);
        int value7 = this.strokeWidth;
        float value8 = (float) value7;
        android.content.res.ColorStateList colorStateList11 = this.strokeColor;
        materialShapeDrawable.setStroke(value8, colorStateList11);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel8 = this.shapeAppearanceModel;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable5 = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel8);
        materialShapeDrawable5.setTint(0);
        int value9 = this.strokeWidth;
        float value10 = (float) value9;
        boolean flag4 = this.shouldDrawSurfaceColorStroke;
        if (!flag4) {
            materialShapeDrawable5.setStroke(value10, 0);
            boolean flag5 = com.google.android.material.button.MaterialButtonHelper.IS_MIN_LOLLIPOP;
            if (!flag5) {
                com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel9 = this.shapeAppearanceModel;
                com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat3 = new com.google.android.material.ripple.RippleDrawableCompat(shapeAppearanceModel9);
                this.maskDrawable = rippleDrawableCompat3;
                android.content.res.ColorStateList colorStateList12 = this.rippleColor;
                android.content.res.ColorStateList colorStateList13 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList12);
                androidx.core.graphics.drawable.DrawableCompat.setTintList((android.graphics.drawable.Drawable) rippleDrawableCompat3, colorStateList13);
                android.graphics.drawable.Drawable drawable5 = this.maskDrawable;
                android.graphics.drawable.Drawable[] array5 = new android.graphics.drawable.Drawable[3];
                array5[0] = materialShapeDrawable5;
                array5[1] = materialShapeDrawable;
                array5[2] = drawable5;
                android.graphics.drawable.LayerDrawable layerDrawable5 = new android.graphics.drawable.LayerDrawable(array5);
                this.rippleDrawable = layerDrawable5;
                android.graphics.drawable.InsetDrawable insetDrawable5 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable5);
                return insetDrawable5;
            }
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel10 = this.shapeAppearanceModel;
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable6 = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel10);
            this.maskDrawable = materialShapeDrawable6;
            androidx.core.graphics.drawable.DrawableCompat.setTint((android.graphics.drawable.Drawable) materialShapeDrawable6, -1);
            android.content.res.ColorStateList colorStateList14 = this.rippleColor;
            android.content.res.ColorStateList colorStateList15 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList14);
            android.graphics.drawable.Drawable[] array6 = new android.graphics.drawable.Drawable[2];
            array6[0] = materialShapeDrawable5;
            array6[1] = materialShapeDrawable;
            android.graphics.drawable.LayerDrawable layerDrawable6 = new android.graphics.drawable.LayerDrawable(array6);
            android.graphics.drawable.InsetDrawable insetDrawable6 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable6);
            android.graphics.drawable.Drawable drawable6 = this.maskDrawable;
            android.graphics.drawable.RippleDrawable rippleDrawable3 = new android.graphics.drawable.RippleDrawable(colorStateList15, (android.graphics.drawable.Drawable) insetDrawable6, drawable6);
            this.rippleDrawable = rippleDrawable3;
            return rippleDrawable3;
        }
        com.google.android.material.button.MaterialButton materialButton4 = this.materialButton;
        int value11 = com.google.android.material.R.attr.colorSurface;
        int value12 = com.google.android.material.color.MaterialColors.getColor((android.view.View) materialButton4, value11);
        materialShapeDrawable5.setStroke(value10, value12);
        boolean flag6 = com.google.android.material.button.MaterialButtonHelper.IS_MIN_LOLLIPOP;
        if (!flag6) {
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel11 = this.shapeAppearanceModel;
            com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat4 = new com.google.android.material.ripple.RippleDrawableCompat(shapeAppearanceModel11);
            this.maskDrawable = rippleDrawableCompat4;
            android.content.res.ColorStateList colorStateList16 = this.rippleColor;
            android.content.res.ColorStateList colorStateList17 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList16);
            androidx.core.graphics.drawable.DrawableCompat.setTintList((android.graphics.drawable.Drawable) rippleDrawableCompat4, colorStateList17);
            android.graphics.drawable.Drawable drawable7 = this.maskDrawable;
            android.graphics.drawable.Drawable[] array7 = new android.graphics.drawable.Drawable[3];
            array7[0] = materialShapeDrawable5;
            array7[1] = materialShapeDrawable;
            array7[2] = drawable7;
            android.graphics.drawable.LayerDrawable layerDrawable7 = new android.graphics.drawable.LayerDrawable(array7);
            this.rippleDrawable = layerDrawable7;
            android.graphics.drawable.InsetDrawable insetDrawable7 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable7);
            return insetDrawable7;
        }
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel12 = this.shapeAppearanceModel;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable7 = new com.google.android.material.shape.MaterialShapeDrawable(shapeAppearanceModel12);
        this.maskDrawable = materialShapeDrawable7;
        androidx.core.graphics.drawable.DrawableCompat.setTint((android.graphics.drawable.Drawable) materialShapeDrawable7, -1);
        android.content.res.ColorStateList colorStateList18 = this.rippleColor;
        android.content.res.ColorStateList colorStateList19 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList18);
        android.graphics.drawable.Drawable[] array8 = new android.graphics.drawable.Drawable[2];
        array8[0] = materialShapeDrawable5;
        array8[1] = materialShapeDrawable;
        android.graphics.drawable.LayerDrawable layerDrawable8 = new android.graphics.drawable.LayerDrawable(array8);
        android.graphics.drawable.InsetDrawable insetDrawable8 = this.wrapDrawableWithInset((android.graphics.drawable.Drawable) layerDrawable8);
        android.graphics.drawable.Drawable drawable8 = this.maskDrawable;
        android.graphics.drawable.RippleDrawable rippleDrawable4 = new android.graphics.drawable.RippleDrawable(colorStateList19, (android.graphics.drawable.Drawable) insetDrawable8, drawable8);
        this.rippleDrawable = rippleDrawable4;
        return rippleDrawable4;
    }

    private com.google.android.material.shape.MaterialShapeDrawable getMaterialShapeDrawable(boolean flag) {
        android.graphics.drawable.LayerDrawable layerDrawable = this.rippleDrawable;
        if (layerDrawable == null) {
            return null;
        }
        int value = layerDrawable.getNumberOfLayers();
        if (value <= 0) {
            return null;
        }
        boolean flag2 = com.google.android.material.button.MaterialButtonHelper.IS_MIN_LOLLIPOP;
        if (!flag2) {
            android.graphics.drawable.LayerDrawable layerDrawable2 = this.rippleDrawable;
            boolean flag3 = (flag ^ true);
            android.graphics.drawable.Drawable drawable = layerDrawable2.getDrawable((flag3 ? 1 : 0));
            return (com.google.android.material.shape.MaterialShapeDrawable) drawable;
        }
        android.graphics.drawable.LayerDrawable layerDrawable3 = this.rippleDrawable;
        android.graphics.drawable.Drawable drawable2 = layerDrawable3.getDrawable(0);
        android.graphics.drawable.InsetDrawable insetDrawable = (android.graphics.drawable.InsetDrawable) drawable2;
        android.graphics.drawable.Drawable drawable3 = ((android.graphics.drawable.DrawableWrapper) insetDrawable).getDrawable();
        android.graphics.drawable.LayerDrawable layerDrawable4 = (android.graphics.drawable.LayerDrawable) drawable3;
        boolean flag4 = (flag ^ true);
        android.graphics.drawable.Drawable drawable4 = layerDrawable4.getDrawable((flag4 ? 1 : 0));
        return (com.google.android.material.shape.MaterialShapeDrawable) drawable4;
    }

    private com.google.android.material.shape.MaterialShapeDrawable getSurfaceColorStrokeDrawable() {
        return this.getMaterialShapeDrawable(true);
    }

    private void setVerticalInsets(int value, int value2) {
        com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
        int value3 = androidx.core.view.ViewCompat.getPaddingStart((android.view.View) materialButton2);
        com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
        int value4 = ((android.view.View) materialButton3).getPaddingTop();
        com.google.android.material.button.MaterialButton materialButton4 = this.materialButton;
        int value5 = androidx.core.view.ViewCompat.getPaddingEnd((android.view.View) materialButton4);
        com.google.android.material.button.MaterialButton materialButton5 = this.materialButton;
        int value6 = ((android.view.View) materialButton5).getPaddingBottom();
        int value7 = this.insetTop;
        int value8 = this.insetBottom;
        this.insetBottom = value2;
        this.insetTop = value;
        boolean flag = this.backgroundOverwritten;
        if (flag) {
            com.google.android.material.button.MaterialButton materialButton6 = this.materialButton;
            int value9 = (value4 + value);
            int value10 = (value9 - value7);
            int value11 = (value6 + value2);
            int value12 = (value11 - value8);
            androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton6, value3, value10, value5, value12);
            return;
        }
        this.updateBackground();
        com.google.android.material.button.MaterialButton materialButton7 = this.materialButton;
        int value13 = (value4 + value);
        int value14 = (value13 - value7);
        int value15 = (value6 + value2);
        int value16 = (value15 - value8);
        androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton7, value3, value14, value5, value16);
    }

    private void updateBackground() {
        com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
        android.graphics.drawable.Drawable drawable = this.createBackground();
        materialButton2.setInternalBackground(drawable);
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.getMaterialShapeDrawable();
        if (materialShapeDrawable == null) {
            return;
        }
        int value = this.elevation;
        float value2 = (float) value;
        materialShapeDrawable.setElevation(value2);
        com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
        int[] array = ((android.view.View) materialButton3).getDrawableState();
        ((android.graphics.drawable.Drawable) materialShapeDrawable).setState(array);
    }

    private void updateButtonShape(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        boolean flag = com.google.android.material.button.MaterialButtonHelper.IS_LOLLIPOP;
        if (!flag) {
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.getMaterialShapeDrawable();
            if (materialShapeDrawable == null) {
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.getSurfaceColorStrokeDrawable();
                if (materialShapeDrawable2 == null) {
                    com.google.android.material.shape.Shapeable shapeable = this.getMaskDrawable();
                    if (shapeable == null) {
                        return;
                    }
                    com.google.android.material.shape.Shapeable shapeable2 = this.getMaskDrawable();
                    shapeable2.setShapeAppearanceModel(shapeAppearanceModel);
                    return;
                }
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable3 = this.getSurfaceColorStrokeDrawable();
                materialShapeDrawable3.setShapeAppearanceModel(shapeAppearanceModel);
                com.google.android.material.shape.Shapeable shapeable3 = this.getMaskDrawable();
                if (shapeable3 == null) {
                    return;
                }
                com.google.android.material.shape.Shapeable shapeable4 = this.getMaskDrawable();
                shapeable4.setShapeAppearanceModel(shapeAppearanceModel);
                return;
            }
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable4 = this.getMaterialShapeDrawable();
            materialShapeDrawable4.setShapeAppearanceModel(shapeAppearanceModel);
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable5 = this.getSurfaceColorStrokeDrawable();
            if (materialShapeDrawable5 == null) {
                com.google.android.material.shape.Shapeable shapeable5 = this.getMaskDrawable();
                if (shapeable5 == null) {
                    return;
                }
                com.google.android.material.shape.Shapeable shapeable6 = this.getMaskDrawable();
                shapeable6.setShapeAppearanceModel(shapeAppearanceModel);
                return;
            }
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable6 = this.getSurfaceColorStrokeDrawable();
            materialShapeDrawable6.setShapeAppearanceModel(shapeAppearanceModel);
            com.google.android.material.shape.Shapeable shapeable7 = this.getMaskDrawable();
            if (shapeable7 == null) {
                return;
            }
            com.google.android.material.shape.Shapeable shapeable8 = this.getMaskDrawable();
            shapeable8.setShapeAppearanceModel(shapeAppearanceModel);
            return;
        }
        boolean flag2 = this.backgroundOverwritten;
        if (flag2) {
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable7 = this.getMaterialShapeDrawable();
            if (materialShapeDrawable7 == null) {
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable8 = this.getSurfaceColorStrokeDrawable();
                if (materialShapeDrawable8 == null) {
                    com.google.android.material.shape.Shapeable shapeable9 = this.getMaskDrawable();
                    if (shapeable9 == null) {
                        return;
                    }
                    com.google.android.material.shape.Shapeable shapeable10 = this.getMaskDrawable();
                    shapeable10.setShapeAppearanceModel(shapeAppearanceModel);
                    return;
                }
                com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable9 = this.getSurfaceColorStrokeDrawable();
                materialShapeDrawable9.setShapeAppearanceModel(shapeAppearanceModel);
                com.google.android.material.shape.Shapeable shapeable11 = this.getMaskDrawable();
                if (shapeable11 == null) {
                    return;
                }
                com.google.android.material.shape.Shapeable shapeable12 = this.getMaskDrawable();
                shapeable12.setShapeAppearanceModel(shapeAppearanceModel);
                return;
            }
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable10 = this.getMaterialShapeDrawable();
            materialShapeDrawable10.setShapeAppearanceModel(shapeAppearanceModel);
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable11 = this.getSurfaceColorStrokeDrawable();
            if (materialShapeDrawable11 == null) {
                com.google.android.material.shape.Shapeable shapeable13 = this.getMaskDrawable();
                if (shapeable13 == null) {
                    return;
                }
                com.google.android.material.shape.Shapeable shapeable14 = this.getMaskDrawable();
                shapeable14.setShapeAppearanceModel(shapeAppearanceModel);
                return;
            }
            com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable12 = this.getSurfaceColorStrokeDrawable();
            materialShapeDrawable12.setShapeAppearanceModel(shapeAppearanceModel);
            com.google.android.material.shape.Shapeable shapeable15 = this.getMaskDrawable();
            if (shapeable15 == null) {
                return;
            }
            com.google.android.material.shape.Shapeable shapeable16 = this.getMaskDrawable();
            shapeable16.setShapeAppearanceModel(shapeAppearanceModel);
            return;
        }
        com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
        int value = androidx.core.view.ViewCompat.getPaddingStart((android.view.View) materialButton2);
        com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
        int value2 = ((android.view.View) materialButton3).getPaddingTop();
        com.google.android.material.button.MaterialButton materialButton4 = this.materialButton;
        int value3 = androidx.core.view.ViewCompat.getPaddingEnd((android.view.View) materialButton4);
        com.google.android.material.button.MaterialButton materialButton5 = this.materialButton;
        int value4 = ((android.view.View) materialButton5).getPaddingBottom();
        this.updateBackground();
        com.google.android.material.button.MaterialButton materialButton6 = this.materialButton;
        androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton6, value, value2, value3, value4);
    }

    private void updateStroke() {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.getMaterialShapeDrawable();
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.getSurfaceColorStrokeDrawable();
        if (materialShapeDrawable == null) {
            return;
        }
        int value = this.strokeWidth;
        float value2 = (float) value;
        android.content.res.ColorStateList colorStateList = this.strokeColor;
        materialShapeDrawable.setStroke(value2, colorStateList);
        if (materialShapeDrawable2 == null) {
            return;
        }
        int value3 = this.strokeWidth;
        float value4 = (float) value3;
        boolean flag = this.shouldDrawSurfaceColorStroke;
        if (!flag) {
            materialShapeDrawable2.setStroke(value4, 0);
            return;
        }
        com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
        int value5 = com.google.android.material.R.attr.colorSurface;
        int value6 = com.google.android.material.color.MaterialColors.getColor((android.view.View) materialButton2, value5);
        materialShapeDrawable2.setStroke(value4, value6);
    }

    private android.graphics.drawable.InsetDrawable wrapDrawableWithInset(android.graphics.drawable.Drawable drawable) {
        int value = this.insetLeft;
        int value2 = this.insetTop;
        int value3 = this.insetRight;
        int value4 = this.insetBottom;
        android.graphics.drawable.InsetDrawable insetDrawable = new android.graphics.drawable.InsetDrawable(drawable, value, value2, value3, value4);
        return insetDrawable;
    }

    public int getCornerRadius() {
        return this.cornerRadius;
    }

    public int getInsetBottom() {
        return this.insetBottom;
    }

    public int getInsetTop() {
        return this.insetTop;
    }

    public com.google.android.material.shape.Shapeable getMaskDrawable() {
        android.graphics.drawable.LayerDrawable layerDrawable = this.rippleDrawable;
        if (layerDrawable == null) {
            return null;
        }
        int value = layerDrawable.getNumberOfLayers();
        if (value <= 1) {
            return null;
        }
        android.graphics.drawable.LayerDrawable layerDrawable2 = this.rippleDrawable;
        int value2 = layerDrawable2.getNumberOfLayers();
        if (value2 <= 2) {
            android.graphics.drawable.LayerDrawable layerDrawable3 = this.rippleDrawable;
            android.graphics.drawable.Drawable drawable = layerDrawable3.getDrawable(1);
            return (com.google.android.material.shape.Shapeable) drawable;
        }
        android.graphics.drawable.LayerDrawable layerDrawable4 = this.rippleDrawable;
        android.graphics.drawable.Drawable drawable2 = layerDrawable4.getDrawable(2);
        return (com.google.android.material.shape.Shapeable) drawable2;
    }

    public com.google.android.material.shape.MaterialShapeDrawable getMaterialShapeDrawable() {
        return this.getMaterialShapeDrawable(false);
    }

    public android.content.res.ColorStateList getRippleColor() {
        return this.rippleColor;
    }

    public com.google.android.material.shape.ShapeAppearanceModel getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    public android.content.res.ColorStateList getStrokeColor() {
        return this.strokeColor;
    }

    public int getStrokeWidth() {
        return this.strokeWidth;
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
        return this.backgroundTint;
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.backgroundTintMode;
    }

    public boolean isBackgroundOverwritten() {
        return this.backgroundOverwritten;
    }

    public boolean isCheckable() {
        return this.checkable;
    }

    public boolean isToggleCheckedStateOnClick() {
        return this.toggleCheckedStateOnClick;
    }

    public void loadFromAttributes(android.content.res.TypedArray typedArray) {
        int value = com.google.android.material.R.styleable.MaterialButton_android_insetLeft;
        int value2 = typedArray.getDimensionPixelOffset(value, 0);
        this.insetLeft = value2;
        int value3 = com.google.android.material.R.styleable.MaterialButton_android_insetRight;
        int value4 = typedArray.getDimensionPixelOffset(value3, 0);
        this.insetRight = value4;
        int value5 = com.google.android.material.R.styleable.MaterialButton_android_insetTop;
        int value6 = typedArray.getDimensionPixelOffset(value5, 0);
        this.insetTop = value6;
        int value7 = com.google.android.material.R.styleable.MaterialButton_android_insetBottom;
        int value8 = typedArray.getDimensionPixelOffset(value7, 0);
        this.insetBottom = value8;
        int value9 = com.google.android.material.R.styleable.MaterialButton_cornerRadius;
        boolean flag = typedArray.hasValue(value9);
        if (!flag) {
            int value10 = com.google.android.material.R.styleable.MaterialButton_strokeWidth;
            int value11 = typedArray.getDimensionPixelSize(value10, 0);
            this.strokeWidth = value11;
            int value12 = com.google.android.material.R.styleable.MaterialButton_backgroundTintMode;
            int value13 = typedArray.getInt(value12, -1);
            android.graphics.PorterDuff.Mode mode = android.graphics.PorterDuff.Mode.SRC_IN;
            android.graphics.PorterDuff.Mode mode2 = com.google.android.material.internal.ViewUtils.parseTintMode(value13, mode);
            this.backgroundTintMode = mode2;
            com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
            android.content.Context context = ((android.view.View) materialButton2).getContext();
            int value14 = com.google.android.material.R.styleable.MaterialButton_backgroundTint;
            android.content.res.ColorStateList colorStateList = com.google.android.material.resources.MaterialResources.getColorStateList(context, typedArray, value14);
            this.backgroundTint = colorStateList;
            com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
            android.content.Context context2 = ((android.view.View) materialButton3).getContext();
            int value15 = com.google.android.material.R.styleable.MaterialButton_strokeColor;
            android.content.res.ColorStateList colorStateList2 = com.google.android.material.resources.MaterialResources.getColorStateList(context2, typedArray, value15);
            this.strokeColor = colorStateList2;
            com.google.android.material.button.MaterialButton materialButton4 = this.materialButton;
            android.content.Context context3 = ((android.view.View) materialButton4).getContext();
            int value16 = com.google.android.material.R.styleable.MaterialButton_rippleColor;
            android.content.res.ColorStateList colorStateList3 = com.google.android.material.resources.MaterialResources.getColorStateList(context3, typedArray, value16);
            this.rippleColor = colorStateList3;
            int value17 = com.google.android.material.R.styleable.MaterialButton_android_checkable;
            boolean flag2 = typedArray.getBoolean(value17, false);
            this.checkable = flag2;
            int value18 = com.google.android.material.R.styleable.MaterialButton_elevation;
            int value19 = typedArray.getDimensionPixelSize(value18, 0);
            this.elevation = value19;
            int value20 = com.google.android.material.R.styleable.MaterialButton_toggleCheckedStateOnClick;
            boolean flag3 = typedArray.getBoolean(value20, true);
            this.toggleCheckedStateOnClick = flag3;
            com.google.android.material.button.MaterialButton materialButton5 = this.materialButton;
            int value21 = androidx.core.view.ViewCompat.getPaddingStart((android.view.View) materialButton5);
            com.google.android.material.button.MaterialButton materialButton6 = this.materialButton;
            int value22 = ((android.view.View) materialButton6).getPaddingTop();
            com.google.android.material.button.MaterialButton materialButton7 = this.materialButton;
            int value23 = androidx.core.view.ViewCompat.getPaddingEnd((android.view.View) materialButton7);
            com.google.android.material.button.MaterialButton materialButton8 = this.materialButton;
            int value24 = ((android.view.View) materialButton8).getPaddingBottom();
            int value25 = com.google.android.material.R.styleable.MaterialButton_android_background;
            boolean flag4 = typedArray.hasValue(value25);
            if (!flag4) {
                this.updateBackground();
                com.google.android.material.button.MaterialButton materialButton9 = this.materialButton;
                int value26 = this.insetLeft;
                int value27 = (value21 + value26);
                int value28 = this.insetTop;
                int value29 = (value22 + value28);
                int value30 = this.insetRight;
                int value31 = (value23 + value30);
                int value32 = this.insetBottom;
                int value33 = (value24 + value32);
                androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton9, value27, value29, value31, value33);
                return;
            }
            this.setBackgroundOverwritten();
            com.google.android.material.button.MaterialButton materialButton10 = this.materialButton;
            int value34 = this.insetLeft;
            int value35 = (value21 + value34);
            int value36 = this.insetTop;
            int value37 = (value22 + value36);
            int value38 = this.insetRight;
            int value39 = (value23 + value38);
            int value40 = this.insetBottom;
            int value41 = (value24 + value40);
            androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton10, value35, value37, value39, value41);
            return;
        }
        int value42 = com.google.android.material.R.styleable.MaterialButton_cornerRadius;
        int value43 = typedArray.getDimensionPixelSize(value42, -1);
        this.cornerRadius = value43;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        float value44 = (float) value43;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = shapeAppearanceModel2.withCornerSize(value44);
        this.setShapeAppearanceModel(shapeAppearanceModel3);
        this.cornerRadiusSet = true;
        int value45 = com.google.android.material.R.styleable.MaterialButton_strokeWidth;
        int value46 = typedArray.getDimensionPixelSize(value45, 0);
        this.strokeWidth = value46;
        int value47 = com.google.android.material.R.styleable.MaterialButton_backgroundTintMode;
        int value48 = typedArray.getInt(value47, -1);
        android.graphics.PorterDuff.Mode mode3 = android.graphics.PorterDuff.Mode.SRC_IN;
        android.graphics.PorterDuff.Mode mode4 = com.google.android.material.internal.ViewUtils.parseTintMode(value48, mode3);
        this.backgroundTintMode = mode4;
        com.google.android.material.button.MaterialButton materialButton11 = this.materialButton;
        android.content.Context context4 = ((android.view.View) materialButton11).getContext();
        int value49 = com.google.android.material.R.styleable.MaterialButton_backgroundTint;
        android.content.res.ColorStateList colorStateList4 = com.google.android.material.resources.MaterialResources.getColorStateList(context4, typedArray, value49);
        this.backgroundTint = colorStateList4;
        com.google.android.material.button.MaterialButton materialButton12 = this.materialButton;
        android.content.Context context5 = ((android.view.View) materialButton12).getContext();
        int value50 = com.google.android.material.R.styleable.MaterialButton_strokeColor;
        android.content.res.ColorStateList colorStateList5 = com.google.android.material.resources.MaterialResources.getColorStateList(context5, typedArray, value50);
        this.strokeColor = colorStateList5;
        com.google.android.material.button.MaterialButton materialButton13 = this.materialButton;
        android.content.Context context6 = ((android.view.View) materialButton13).getContext();
        int value51 = com.google.android.material.R.styleable.MaterialButton_rippleColor;
        android.content.res.ColorStateList colorStateList6 = com.google.android.material.resources.MaterialResources.getColorStateList(context6, typedArray, value51);
        this.rippleColor = colorStateList6;
        int value52 = com.google.android.material.R.styleable.MaterialButton_android_checkable;
        boolean flag5 = typedArray.getBoolean(value52, false);
        this.checkable = flag5;
        int value53 = com.google.android.material.R.styleable.MaterialButton_elevation;
        int value54 = typedArray.getDimensionPixelSize(value53, 0);
        this.elevation = value54;
        int value55 = com.google.android.material.R.styleable.MaterialButton_toggleCheckedStateOnClick;
        boolean flag6 = typedArray.getBoolean(value55, true);
        this.toggleCheckedStateOnClick = flag6;
        com.google.android.material.button.MaterialButton materialButton14 = this.materialButton;
        int value56 = androidx.core.view.ViewCompat.getPaddingStart((android.view.View) materialButton14);
        com.google.android.material.button.MaterialButton materialButton15 = this.materialButton;
        int value57 = ((android.view.View) materialButton15).getPaddingTop();
        com.google.android.material.button.MaterialButton materialButton16 = this.materialButton;
        int value58 = androidx.core.view.ViewCompat.getPaddingEnd((android.view.View) materialButton16);
        com.google.android.material.button.MaterialButton materialButton17 = this.materialButton;
        int value59 = ((android.view.View) materialButton17).getPaddingBottom();
        int value60 = com.google.android.material.R.styleable.MaterialButton_android_background;
        boolean flag7 = typedArray.hasValue(value60);
        if (!flag7) {
            this.updateBackground();
            com.google.android.material.button.MaterialButton materialButton18 = this.materialButton;
            int value61 = this.insetLeft;
            int value62 = (value56 + value61);
            int value63 = this.insetTop;
            int value64 = (value57 + value63);
            int value65 = this.insetRight;
            int value66 = (value58 + value65);
            int value67 = this.insetBottom;
            int value68 = (value59 + value67);
            androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton18, value62, value64, value66, value68);
            return;
        }
        this.setBackgroundOverwritten();
        com.google.android.material.button.MaterialButton materialButton19 = this.materialButton;
        int value69 = this.insetLeft;
        int value70 = (value56 + value69);
        int value71 = this.insetTop;
        int value72 = (value57 + value71);
        int value73 = this.insetRight;
        int value74 = (value58 + value73);
        int value75 = this.insetBottom;
        int value76 = (value59 + value75);
        androidx.core.view.ViewCompat.setPaddingRelative((android.view.View) materialButton19, value70, value72, value74, value76);
    }

    public void setBackgroundColor(int value) {
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.getMaterialShapeDrawable();
        if (materialShapeDrawable == null) {
            return;
        }
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.getMaterialShapeDrawable();
        materialShapeDrawable2.setTint(value);
    }

    public void setBackgroundOverwritten() {
        this.backgroundOverwritten = true;
        com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
        android.content.res.ColorStateList colorStateList = this.backgroundTint;
        materialButton2.setSupportBackgroundTintList(colorStateList);
        com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
        android.graphics.PorterDuff.Mode mode = this.backgroundTintMode;
        materialButton3.setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean flag) {
        this.checkable = flag;
    }

    public void setCornerRadius(int value) {
        boolean flag = this.cornerRadiusSet;
        if (!flag) {
            this.cornerRadius = value;
            this.cornerRadiusSet = true;
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
            float value2 = (float) value;
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = shapeAppearanceModel2.withCornerSize(value2);
            this.setShapeAppearanceModel(shapeAppearanceModel3);
            return;
        }
        int value3 = this.cornerRadius;
        if (value3 == value) {
            return;
        }
        this.cornerRadius = value;
        this.cornerRadiusSet = true;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel4 = this.shapeAppearanceModel;
        float value4 = (float) value;
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel5 = shapeAppearanceModel4.withCornerSize(value4);
        this.setShapeAppearanceModel(shapeAppearanceModel5);
    }

    public void setInsetBottom(int value) {
        int value2 = this.insetTop;
        this.setVerticalInsets(value2, value);
    }

    public void setInsetTop(int value) {
        int value2 = this.insetBottom;
        this.setVerticalInsets(value, value2);
    }

    public void setRippleColor(android.content.res.ColorStateList colorStateList) {
        android.content.res.ColorStateList colorStateList2 = this.rippleColor;
        if (colorStateList2 == colorStateList) {
            return;
        }
        this.rippleColor = colorStateList;
        boolean flag = com.google.android.material.button.MaterialButtonHelper.IS_MIN_LOLLIPOP;
        if (!flag) {
            if (flag) {
                return;
            }
            com.google.android.material.button.MaterialButton materialButton2 = this.materialButton;
            android.graphics.drawable.Drawable drawable = ((android.view.View) materialButton2).getBackground();
            boolean flag2 = drawable instanceof com.google.android.material.ripple.RippleDrawableCompat;
            if (!flag2) {
                return;
            }
            com.google.android.material.button.MaterialButton materialButton3 = this.materialButton;
            android.graphics.drawable.Drawable drawable2 = ((android.view.View) materialButton3).getBackground();
            com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat = (com.google.android.material.ripple.RippleDrawableCompat) drawable2;
            android.content.res.ColorStateList colorStateList3 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList);
            rippleDrawableCompat.setTintList(colorStateList3);
            return;
        }
        com.google.android.material.button.MaterialButton materialButton4 = this.materialButton;
        android.graphics.drawable.Drawable drawable3 = ((android.view.View) materialButton4).getBackground();
        boolean flag3 = drawable3 instanceof android.graphics.drawable.RippleDrawable;
        if (!flag3) {
            if (flag) {
                return;
            }
            com.google.android.material.button.MaterialButton materialButton5 = this.materialButton;
            android.graphics.drawable.Drawable drawable4 = ((android.view.View) materialButton5).getBackground();
            boolean flag4 = drawable4 instanceof com.google.android.material.ripple.RippleDrawableCompat;
            if (!flag4) {
                return;
            }
            com.google.android.material.button.MaterialButton materialButton6 = this.materialButton;
            android.graphics.drawable.Drawable drawable5 = ((android.view.View) materialButton6).getBackground();
            com.google.android.material.ripple.RippleDrawableCompat rippleDrawableCompat2 = (com.google.android.material.ripple.RippleDrawableCompat) drawable5;
            android.content.res.ColorStateList colorStateList4 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList);
            rippleDrawableCompat2.setTintList(colorStateList4);
            return;
        }
        com.google.android.material.button.MaterialButton materialButton7 = this.materialButton;
        android.graphics.drawable.Drawable drawable6 = ((android.view.View) materialButton7).getBackground();
        android.graphics.drawable.RippleDrawable rippleDrawable = (android.graphics.drawable.RippleDrawable) drawable6;
        android.content.res.ColorStateList colorStateList5 = com.google.android.material.ripple.RippleUtils.sanitizeRippleDrawableColor(colorStateList);
        rippleDrawable.setColor(colorStateList5);
    }

    public void setShapeAppearanceModel(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        this.shapeAppearanceModel = shapeAppearanceModel;
        this.updateButtonShape(shapeAppearanceModel);
    }

    public void setShouldDrawSurfaceColorStroke(boolean flag) {
        this.shouldDrawSurfaceColorStroke = flag;
        this.updateStroke();
    }

    public void setStrokeColor(android.content.res.ColorStateList colorStateList) {
        android.content.res.ColorStateList colorStateList2 = this.strokeColor;
        if (colorStateList2 == colorStateList) {
            return;
        }
        this.strokeColor = colorStateList;
        this.updateStroke();
    }

    public void setStrokeWidth(int value) {
        int value2 = this.strokeWidth;
        if (value2 == value) {
            return;
        }
        this.strokeWidth = value;
        this.updateStroke();
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList colorStateList) {
        android.content.res.ColorStateList colorStateList2 = this.backgroundTint;
        if (colorStateList2 == colorStateList) {
            return;
        }
        this.backgroundTint = colorStateList;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.getMaterialShapeDrawable();
        if (materialShapeDrawable == null) {
            return;
        }
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.getMaterialShapeDrawable();
        android.content.res.ColorStateList colorStateList3 = this.backgroundTint;
        androidx.core.graphics.drawable.DrawableCompat.setTintList((android.graphics.drawable.Drawable) materialShapeDrawable2, colorStateList3);
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode mode) {
        android.graphics.PorterDuff.Mode mode2 = this.backgroundTintMode;
        if (mode2 == mode) {
            return;
        }
        this.backgroundTintMode = mode;
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable = this.getMaterialShapeDrawable();
        if (materialShapeDrawable == null) {
            return;
        }
        android.graphics.PorterDuff.Mode mode3 = this.backgroundTintMode;
        if (mode3 == null) {
            return;
        }
        com.google.android.material.shape.MaterialShapeDrawable materialShapeDrawable2 = this.getMaterialShapeDrawable();
        android.graphics.PorterDuff.Mode mode4 = this.backgroundTintMode;
        androidx.core.graphics.drawable.DrawableCompat.setTintMode((android.graphics.drawable.Drawable) materialShapeDrawable2, mode4);
    }

    public void setToggleCheckedStateOnClick(boolean flag) {
        this.toggleCheckedStateOnClick = flag;
    }

    public void updateMaskBounds(int value, int value2) {
        android.graphics.drawable.Drawable drawable = this.maskDrawable;
        if (drawable == null) {
            return;
        }
        int value3 = this.insetLeft;
        int value4 = this.insetTop;
        int value5 = this.insetRight;
        int value6 = (value2 - value5);
        int value7 = this.insetBottom;
        int value8 = (value - value7);
        drawable.setBounds(value3, value4, value6, value8);
    }
}
