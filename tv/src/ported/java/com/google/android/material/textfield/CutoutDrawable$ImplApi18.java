package com.google.android.material.textfield;

/** CutoutDrawable.java */
class CutoutDrawable$ImplApi18 extends com.google.android.material.textfield.CutoutDrawable {
    public CutoutDrawable$ImplApi18(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        super(cutoutDrawableState, (com.google.android.material.textfield.CutoutDrawable$1) null);
    }

    public void drawStrokeShape(android.graphics.Canvas canvas) {
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState = this.drawableState;
        android.graphics.RectF rectF = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState);
        boolean flag = rectF.isEmpty();
        if (!flag) {
            canvas.save();
            com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState2 = this.drawableState;
            android.graphics.RectF rectF2 = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState2);
            canvas.clipOutRect(rectF2);
            super.drawStrokeShape(canvas);
            canvas.restore();
            return;
        }
        super.drawStrokeShape(canvas);
    }
}
