package k5;

/** CircleLetterDrawable.kt */
public final class e extends android.graphics.drawable.Drawable {
    public final char a;
    public final android.graphics.Paint b;
    public final android.graphics.Paint c;

    public e(char value, int value2, int value3, float value4) {
        super();
        this.a = value;
        android.graphics.Paint paint = new android.graphics.Paint();
        paint.setTextSize(value4);
        paint.setColor(value3);
        paint.setAntiAlias(true);
        this.b = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint();
        paint2.setColor(value2);
        paint2.setAntiAlias(true);
        this.c = paint2;
    }

    public void draw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.p.g((Object) canvas, "canvas");
        android.graphics.Rect rect = this.getBounds();
        int value = rect.height();
        android.graphics.Rect rect2 = this.getBounds();
        int value2 = rect2.width();
        float value3 = (float) value2;
        float value4 = (float) value;
        android.graphics.RectF rectF = new android.graphics.RectF(0.0f, 0.0f, value3, value4);
        float value5 = rectF.bottom;
        float value6 = rectF.right;
        android.graphics.Paint paint = this.c;
        canvas.drawRoundRect(rectF, value5, value6, paint);
        android.graphics.Rect rect3 = new android.graphics.Rect();
        android.graphics.Paint paint2 = this.b;
        char value7 = this.a;
        String text = String.valueOf(value7);
        paint2.getTextBounds(text, 0, 1, rect3);
        float value8 = (value3 / 2.0f);
        int value9 = rect3.width();
        float value10 = (float) value9;
        float value11 = (value10 / 2.0f);
        float value12 = (value8 - value11);
        int value13 = rect3.left;
        float value14 = (float) value13;
        float value15 = (value12 - value14);
        float value16 = (value4 / 2.0f);
        int value17 = rect3.height();
        float value18 = (float) value17;
        float value19 = (value18 / 2.0f);
        float value20 = (value16 + value19);
        int value21 = rect3.bottom;
        float value22 = (float) value21;
        float value23 = (value20 - value22);
        char value24 = this.a;
        String text2 = String.valueOf(value24);
        android.graphics.Paint paint3 = this.b;
        canvas.drawText(text2, value15, value23, paint3);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int value) {
        android.graphics.Paint paint = this.b;
        paint.setAlpha(value);
        android.graphics.Paint paint2 = this.c;
        paint2.setAlpha(value);
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.Paint paint = this.b;
        paint.setColorFilter(colorFilter);
        android.graphics.Paint paint2 = this.c;
        paint2.setColorFilter(colorFilter);
    }
}
