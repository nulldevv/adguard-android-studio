package com.google.android.material.textfield;

/** CutoutDrawable.java */
class CutoutDrawable$ImplApi14 extends com.google.android.material.textfield.CutoutDrawable {
    private android.graphics.Paint cutoutPaint;
    private int savedLayer;

    public CutoutDrawable$ImplApi14(com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState) {
        super(cutoutDrawableState, (com.google.android.material.textfield.CutoutDrawable$1) null);
    }

    private android.graphics.Paint getCutoutPaint() {
        android.graphics.Paint paint = this.cutoutPaint;
        if (paint != null) {
            return this.cutoutPaint;
        }
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        this.cutoutPaint = paint2;
        android.graphics.Paint.Style style = android.graphics.Paint.Style.FILL_AND_STROKE;
        paint2.setStyle(style);
        android.graphics.Paint paint3 = this.cutoutPaint;
        paint3.setColor(-1);
        android.graphics.Paint paint4 = this.cutoutPaint;
        android.graphics.PorterDuff.Mode mode = android.graphics.PorterDuff.Mode.DST_OUT;
        android.graphics.PorterDuffXfermode porterDuffXfermode = new android.graphics.PorterDuffXfermode(mode);
        paint4.setXfermode((android.graphics.Xfermode) porterDuffXfermode);
        return this.cutoutPaint;
    }

    private void postDraw(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable.Callback callback = this.getCallback();
        boolean flag = this.useHardwareLayer(callback);
        if (flag) {
            return;
        }
        int value = this.savedLayer;
        canvas.restoreToCount(value);
    }

    private void preDraw(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable.Callback callback = this.getCallback();
        boolean flag = this.useHardwareLayer(callback);
        if (!flag) {
            this.saveCanvasLayer(canvas);
            return;
        }
        android.view.View view = (android.view.View) callback;
        int value = view.getLayerType();
        if (value == 2) {
            return;
        }
        view.setLayerType(2, (android.graphics.Paint) null);
    }

    private void saveCanvasLayer(android.graphics.Canvas canvas) {
        int value = canvas.getWidth();
        float value2 = (float) value;
        int value3 = canvas.getHeight();
        float value4 = (float) value3;
        int value5 = canvas.saveLayer(0.0f, 0.0f, value2, value4, (android.graphics.Paint) null);
        this.savedLayer = value5;
    }

    private boolean useHardwareLayer(android.graphics.drawable.Drawable.Callback callback) {
        return callback instanceof android.view.View;
    }

    public void draw(android.graphics.Canvas canvas) {
        this.preDraw(canvas);
        super.draw(canvas);
        this.postDraw(canvas);
    }

    public void drawStrokeShape(android.graphics.Canvas canvas) {
        super.drawStrokeShape(canvas);
        com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState cutoutDrawableState = this.drawableState;
        android.graphics.RectF rectF = com.google.android.material.textfield.CutoutDrawable$CutoutDrawableState.access$200(cutoutDrawableState);
        android.graphics.Paint paint = this.getCutoutPaint();
        canvas.drawRect(rectF, paint);
    }
}
