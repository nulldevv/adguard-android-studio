package com.google.android.material.floatingactionbutton;

/** BorderDrawable.java */
class BorderDrawable extends android.graphics.drawable.Drawable {
    private static final float DRAW_STROKE_WIDTH_MULTIPLE = 1.3333f;
    private android.content.res.ColorStateList borderTint;
    float borderWidth;
    private int bottomInnerStrokeColor;
    private int bottomOuterStrokeColor;
    private final android.graphics.RectF boundsRectF;
    private int currentBorderTintColor;
    private boolean invalidateShader;
    private final android.graphics.Paint paint;
    private final com.google.android.material.shape.ShapeAppearancePathProvider pathProvider;
    private final android.graphics.Rect rect;
    private final android.graphics.RectF rectF;
    private com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel;
    private final android.graphics.Path shapePath;
    private final com.google.android.material.floatingactionbutton.BorderDrawable$BorderState state;
    private int topInnerStrokeColor;
    private int topOuterStrokeColor;

    public BorderDrawable(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        super();
        com.google.android.material.shape.ShapeAppearancePathProvider shapeAppearancePathProvider = com.google.android.material.shape.ShapeAppearancePathProvider.getInstance();
        this.pathProvider = shapeAppearancePathProvider;
        android.graphics.Path path = new android.graphics.Path();
        this.shapePath = path;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.rect = rect;
        android.graphics.RectF rectF = new android.graphics.RectF();
        this.rectF = rectF;
        android.graphics.RectF rectF2 = new android.graphics.RectF();
        this.boundsRectF = rectF2;
        com.google.android.material.floatingactionbutton.BorderDrawable$BorderState borderState = new com.google.android.material.floatingactionbutton.BorderDrawable$BorderState(this, (com.google.android.material.floatingactionbutton.BorderDrawable$1) null);
        this.state = borderState;
        this.invalidateShader = true;
        this.shapeAppearanceModel = shapeAppearanceModel;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        this.paint = paint;
        android.graphics.Paint.Style style = android.graphics.Paint.Style.STROKE;
        paint.setStyle(style);
    }

    private android.graphics.Shader createGradientShader() {
        android.graphics.Rect rect2 = this.rect;
        this.copyBounds(rect2);
        float value = this.borderWidth;
        int value2 = rect2.height();
        float value3 = (float) value2;
        float value4 = (value / value3);
        int value5 = this.topOuterStrokeColor;
        int value6 = this.currentBorderTintColor;
        int value7 = androidx.core.graphics.ColorUtils.compositeColors(value5, value6);
        int value8 = this.topInnerStrokeColor;
        int value9 = this.currentBorderTintColor;
        int value10 = androidx.core.graphics.ColorUtils.compositeColors(value8, value9);
        int value11 = this.topInnerStrokeColor;
        int value12 = androidx.core.graphics.ColorUtils.setAlphaComponent(value11, 0);
        int value13 = this.currentBorderTintColor;
        int value14 = androidx.core.graphics.ColorUtils.compositeColors(value12, value13);
        int value15 = this.bottomInnerStrokeColor;
        int value16 = androidx.core.graphics.ColorUtils.setAlphaComponent(value15, 0);
        int value17 = this.currentBorderTintColor;
        int value18 = androidx.core.graphics.ColorUtils.compositeColors(value16, value17);
        int value19 = this.bottomInnerStrokeColor;
        int value20 = this.currentBorderTintColor;
        int value21 = androidx.core.graphics.ColorUtils.compositeColors(value19, value20);
        int value22 = this.bottomOuterStrokeColor;
        int value23 = this.currentBorderTintColor;
        int value24 = androidx.core.graphics.ColorUtils.compositeColors(value22, value23);
        int[] array = new int[] {value7, value10, value14, value18, value21, value24};
        float value25 = (1.0f - value4);
        float[] array2 = new float[6];
        array2[0] = 0.0f;
        array2[1] = value4;
        array2[2] = 0.5f;
        array2[3] = 0.5f;
        array2[4] = value25;
        array2[5] = 1.0f;
        int value26 = rect2.top;
        float value27 = (float) value26;
        int value28 = rect2.bottom;
        float value29 = (float) value28;
        android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
        android.graphics.LinearGradient linearGradient = new android.graphics.LinearGradient(0.0f, value27, 0.0f, value29, array, array2, tileMode);
        return linearGradient;
    }

    public void draw(android.graphics.Canvas canvas) {
        boolean flag = this.invalidateShader;
        if (!flag) {
            android.graphics.Paint paint2 = this.paint;
            float value = paint2.getStrokeWidth();
            float value2 = (value / 2.0f);
            android.graphics.Rect rect2 = this.rect;
            this.copyBounds(rect2);
            android.graphics.RectF rectF2 = this.rectF;
            android.graphics.Rect rect3 = this.rect;
            rectF2.set(rect3);
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
            com.google.android.material.shape.CornerSize cornerSize = shapeAppearanceModel2.getTopLeftCornerSize();
            android.graphics.RectF rectF3 = this.getBoundsAsRectF();
            float value3 = cornerSize.getCornerSize(rectF3);
            android.graphics.RectF rectF4 = this.rectF;
            float value4 = rectF4.width();
            float value5 = (value4 / 2.0f);
            float value6 = Math.min(value3, value5);
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = this.shapeAppearanceModel;
            android.graphics.RectF rectF5 = this.getBoundsAsRectF();
            boolean flag2 = shapeAppearanceModel3.isRoundRect(rectF5);
            if (!flag2) {
                return;
            }
            android.graphics.RectF rectF6 = this.rectF;
            rectF6.inset(value2, value2);
            android.graphics.RectF rectF7 = this.rectF;
            android.graphics.Paint paint3 = this.paint;
            canvas.drawRoundRect(rectF7, value6, value6, paint3);
            return;
        }
        android.graphics.Paint paint4 = this.paint;
        android.graphics.Shader shader = this.createGradientShader();
        paint4.setShader(shader);
        this.invalidateShader = false;
        android.graphics.Paint paint5 = this.paint;
        float value7 = paint5.getStrokeWidth();
        float value8 = (value7 / 2.0f);
        android.graphics.Rect rect4 = this.rect;
        this.copyBounds(rect4);
        android.graphics.RectF rectF8 = this.rectF;
        android.graphics.Rect rect5 = this.rect;
        rectF8.set(rect5);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel4 = this.shapeAppearanceModel;
        com.google.android.material.shape.CornerSize cornerSize2 = shapeAppearanceModel4.getTopLeftCornerSize();
        android.graphics.RectF rectF9 = this.getBoundsAsRectF();
        float value9 = cornerSize2.getCornerSize(rectF9);
        android.graphics.RectF rectF10 = this.rectF;
        float value10 = rectF10.width();
        float value11 = (value10 / 2.0f);
        float value12 = Math.min(value9, value11);
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel5 = this.shapeAppearanceModel;
        android.graphics.RectF rectF11 = this.getBoundsAsRectF();
        boolean flag3 = shapeAppearanceModel5.isRoundRect(rectF11);
        if (!flag3) {
            return;
        }
        android.graphics.RectF rectF12 = this.rectF;
        rectF12.inset(value8, value8);
        android.graphics.RectF rectF13 = this.rectF;
        android.graphics.Paint paint6 = this.paint;
        canvas.drawRoundRect(rectF13, value12, value12, paint6);
    }

    public android.graphics.RectF getBoundsAsRectF() {
        android.graphics.RectF rectF = this.boundsRectF;
        android.graphics.Rect rect = this.getBounds();
        rectF.set(rect);
        return this.boundsRectF;
    }

    public android.graphics.drawable.Drawable.ConstantState getConstantState() {
        com.google.android.material.floatingactionbutton.BorderDrawable$BorderState borderState = this.state;
        return borderState;
    }

    public int getOpacity() {
        float value = this.borderWidth;
        int value2 = (value == 0.0f ? 0 : value > 0.0f ? 1 : -1);
        if (value2 <= 0) {
            return -2;
        }
        return -3;
    }

    public void getOutline(android.graphics.Outline outline) {
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        android.graphics.RectF rectF = this.getBoundsAsRectF();
        boolean flag = shapeAppearanceModel2.isRoundRect(rectF);
        if (!flag) {
            android.graphics.Rect rect2 = this.rect;
            this.copyBounds(rect2);
            android.graphics.RectF rectF2 = this.rectF;
            android.graphics.Rect rect3 = this.rect;
            rectF2.set(rect3);
            com.google.android.material.shape.ShapeAppearancePathProvider shapeAppearancePathProvider = this.pathProvider;
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel3 = this.shapeAppearanceModel;
            android.graphics.RectF rectF3 = this.rectF;
            android.graphics.Path path = this.shapePath;
            shapeAppearancePathProvider.calculatePath(shapeAppearanceModel3, 1.0f, rectF3, path);
            android.graphics.Path path2 = this.shapePath;
            com.google.android.material.drawable.DrawableUtils.setOutlineToPath(outline, path2);
            return;
        }
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel4 = this.shapeAppearanceModel;
        com.google.android.material.shape.CornerSize cornerSize = shapeAppearanceModel4.getTopLeftCornerSize();
        android.graphics.RectF rectF4 = this.getBoundsAsRectF();
        float value = cornerSize.getCornerSize(rectF4);
        android.graphics.Rect rect4 = this.getBounds();
        outline.setRoundRect(rect4, value);
    }

    public boolean getPadding(android.graphics.Rect rect) {
        com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = this.shapeAppearanceModel;
        android.graphics.RectF rectF = this.getBoundsAsRectF();
        boolean flag = shapeAppearanceModel2.isRoundRect(rectF);
        if (!flag) {
            return true;
        }
        float value = this.borderWidth;
        int value2 = Math.round(value);
        rect.set(value2, value2, value2, value2);
        return true;
    }

    public com.google.android.material.shape.ShapeAppearanceModel getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    public boolean isStateful() {
        android.content.res.ColorStateList colorStateList = this.borderTint;
        if (colorStateList == null) {
            boolean flag = super.isStateful();
            if (!flag) {
                return false;
            }
            return true;
        }
        boolean flag2 = colorStateList.isStateful();
        if (flag2) {
            return true;
        }
        boolean flag3 = super.isStateful();
        if (!flag3) {
            return false;
        }
        return true;
    }

    public void onBoundsChange(android.graphics.Rect rect) {
        this.invalidateShader = true;
    }

    public boolean onStateChange(int[] array) {
        android.content.res.ColorStateList colorStateList = this.borderTint;
        if (colorStateList == null) {
            boolean flag = this.invalidateShader;
            if (!flag) {
                return this.invalidateShader;
            }
            this.invalidateSelf();
            return this.invalidateShader;
        }
        int value = this.currentBorderTintColor;
        int value2 = colorStateList.getColorForState(array, value);
        int value3 = this.currentBorderTintColor;
        if (value2 == value3) {
            boolean flag2 = this.invalidateShader;
            if (!flag2) {
                return this.invalidateShader;
            }
            this.invalidateSelf();
            return this.invalidateShader;
        }
        this.invalidateShader = true;
        this.currentBorderTintColor = value2;
        boolean flag3 = this.invalidateShader;
        if (!flag3) {
            return this.invalidateShader;
        }
        this.invalidateSelf();
        return this.invalidateShader;
    }

    public void setAlpha(int value) {
        android.graphics.Paint paint2 = this.paint;
        paint2.setAlpha(value);
        this.invalidateSelf();
    }

    public void setBorderTint(android.content.res.ColorStateList colorStateList) {
        if (colorStateList == null) {
            this.borderTint = colorStateList;
            this.invalidateShader = true;
            this.invalidateSelf();
            return;
        }
        int[] array = this.getState();
        int value = this.currentBorderTintColor;
        int value2 = colorStateList.getColorForState(array, value);
        this.currentBorderTintColor = value2;
        this.borderTint = colorStateList;
        this.invalidateShader = true;
        this.invalidateSelf();
    }

    public void setBorderWidth(float value) {
        float value2 = this.borderWidth;
        int value3 = (value2 == value ? 0 : value2 > value ? 1 : -1);
        if (value3 == 0) {
            return;
        }
        this.borderWidth = value;
        android.graphics.Paint paint2 = this.paint;
        float value4 = (value * 1.333299994468689f);
        paint2.setStrokeWidth(value4);
        this.invalidateShader = true;
        this.invalidateSelf();
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.Paint paint2 = this.paint;
        paint2.setColorFilter(colorFilter);
        this.invalidateSelf();
    }

    public void setGradientColors(int value, int value2, int value3, int value4) {
        this.topOuterStrokeColor = value;
        this.topInnerStrokeColor = value2;
        this.bottomOuterStrokeColor = value3;
        this.bottomInnerStrokeColor = value4;
    }

    public void setShapeAppearanceModel(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        this.shapeAppearanceModel = shapeAppearanceModel;
        this.invalidateSelf();
    }
}
