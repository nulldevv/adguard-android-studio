package androidx.cardview.widget;

/** CardViewApi17Impl.java */
class CardViewApi17Impl$1 implements androidx.cardview.widget.RoundRectDrawableWithShadow$RoundRectHelper {
    final androidx.cardview.widget.CardViewApi17Impl this$0;

    public CardViewApi17Impl$1(androidx.cardview.widget.CardViewApi17Impl cardViewApi17Impl) {
        this.this$0 = cardViewApi17Impl;
    }

    public void drawRoundRect(android.graphics.Canvas canvas, android.graphics.RectF rectF, float value, android.graphics.Paint paint) {
        canvas.drawRoundRect(rectF, value, value, paint);
    }
}
