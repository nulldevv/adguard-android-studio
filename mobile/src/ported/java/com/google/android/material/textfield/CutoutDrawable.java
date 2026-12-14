package com.google.android.material.textfield;

/** CutoutDrawable.java */
class CutoutDrawable extends com.google.android.material.shape.MaterialShapeDrawable {
    com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState drawableState;

    private CutoutDrawable(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        super((com.google.android.material.shape.MaterialShapeDrawable$MaterialShapeDrawableState) cutoutDrawableState);
        this.drawableState = cutoutDrawableState;
    }

    public CutoutDrawable(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState, com.google.android.material.textfield.CutoutDrawable$1 item) {
        this(cutoutDrawableState);
    }

    public static com.google.android.material.textfield.CutoutDrawable access$400(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        return com.google.android.material.textfield.CutoutDrawable.create(cutoutDrawableState);
    }

    public static com.google.android.material.textfield.CutoutDrawable create(com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel) {
        if (shapeAppearanceModel == null) {
            com.google.android.material.shape.ShapeAppearanceModel shapeAppearanceModel2 = new com.google.android.material.shape.ShapeAppearanceModel();
            android.graphics.RectF rectF = new android.graphics.RectF();
            com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState = new com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState(shapeAppearanceModel2, rectF, (com.google.android.material.textfield.CutoutDrawable$1) null);
            return com.google.android.material.textfield.CutoutDrawable.create(cutoutDrawableState);
        }
        android.graphics.RectF rectF2 = new android.graphics.RectF();
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState2 = new com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState(shapeAppearanceModel, rectF2, (com.google.android.material.textfield.CutoutDrawable$1) null);
        return com.google.android.material.textfield.CutoutDrawable.create(cutoutDrawableState2);
    }

    private static com.google.android.material.textfield.CutoutDrawable create(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        com.google.android.material.textfield.CutoutDrawable$ImplApi18 implApi18 = new com.google.android.material.textfield.CutoutDrawable$ImplApi18(cutoutDrawableState);
        return implApi18;
    }

    public boolean hasCutout() {
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState = this.drawableState;
        android.graphics.RectF rectF = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState);
        boolean flag = rectF.isEmpty();
        return (flag ^ true);
    }

    public android.graphics.drawable.Drawable mutate() {
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState = this.drawableState;
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState2 = new com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState(cutoutDrawableState, (com.google.android.material.textfield.CutoutDrawable$1) null);
        this.drawableState = cutoutDrawableState2;
        return this;
    }

    public void removeCutout() {
        this.setCutout(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void setCutout(float value, float value2, float value3, float value4) {
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState = this.drawableState;
        android.graphics.RectF rectF = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState);
        float value5 = rectF.left;
        int value6 = (value == value5 ? 0 : value > value5 ? 1 : -1);
        if (value6 != 0) {
            com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState2 = this.drawableState;
            android.graphics.RectF rectF2 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState2);
            rectF2.set(value, value2, value3, value4);
            this.invalidateSelf();
            return;
        }
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState3 = this.drawableState;
        android.graphics.RectF rectF3 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState3);
        float value7 = rectF3.top;
        int value8 = (value2 == value7 ? 0 : value2 > value7 ? 1 : -1);
        if (value8 != 0) {
            com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState4 = this.drawableState;
            android.graphics.RectF rectF4 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState4);
            rectF4.set(value, value2, value3, value4);
            this.invalidateSelf();
            return;
        }
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState5 = this.drawableState;
        android.graphics.RectF rectF5 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState5);
        float value9 = rectF5.right;
        int value10 = (value3 == value9 ? 0 : value3 > value9 ? 1 : -1);
        if (value10 != 0) {
            com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState6 = this.drawableState;
            android.graphics.RectF rectF6 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState6);
            rectF6.set(value, value2, value3, value4);
            this.invalidateSelf();
            return;
        }
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState7 = this.drawableState;
        android.graphics.RectF rectF7 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState7);
        float value11 = rectF7.bottom;
        int value12 = (value4 == value11 ? 0 : value4 > value11 ? 1 : -1);
        if (value12 == 0) {
            return;
        }
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState8 = this.drawableState;
        android.graphics.RectF rectF8 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState8);
        rectF8.set(value, value2, value3, value4);
        this.invalidateSelf();
    }

    public void setCutout(android.graphics.RectF rectF) {
        float value = rectF.left;
        float value2 = rectF.top;
        float value3 = rectF.right;
        float value4 = rectF.bottom;
        this.setCutout(value, value2, value3, value4);
    }
}
