package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

public final class TypefaceEmojiSpan extends EmojiSpan {
    private static Paint sDebugPaint;
    private TextPaint mWorkingPaint;

    public TypefaceEmojiSpan(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        super(typefaceEmojiRasterizer);
    }

    private TextPaint applyCharacterSpanStyles(CharSequence charSequence, int number, int number2, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            return paint instanceof TextPaint ? (TextPaint)paint : null;
        } else {
            CharacterStyle[] values = (CharacterStyle[])((Spanned)charSequence).getSpans(number, number2, CharacterStyle.class);
            if (values.length != 0) {
                number2 = values.length;
                number = 0;
                if (number2 != 1 || values[0] != this) {
                    TextPaint mWorkingPaint = this.mWorkingPaint;
                    TextPaint textPaint = mWorkingPaint;
                    if (mWorkingPaint == null) {
                        textPaint = new TextPaint();
                        this.mWorkingPaint = textPaint;
                    }

                    textPaint.set(paint);

                    while (number < values.length) {
                        values[number].updateDrawState(textPaint);
                        number++;
                    }

                    return textPaint;
                }
            }

            return paint instanceof TextPaint ? (TextPaint)paint : null;
        }
    }

    private static Paint getDebugPaint() {
        if (sDebugPaint == null) {
            TextPaint textPaint = new TextPaint();
            sDebugPaint = textPaint;
            textPaint.setColor(EmojiCompat.get().getEmojiSpanIndicatorColor());
            sDebugPaint.setStyle(Style.FILL);
        }

        return sDebugPaint;
    }

    public void draw(Canvas canvas, CharSequence charSequence, int number, int number2, float amount, int number3, int number4, int number5, Paint paint) {
        TextPaint textPaint = this.applyCharacterSpanStyles(charSequence, number, number2, (Paint)paint);
        if (textPaint != null && textPaint.bgColor != 0) {
            this.drawBackground(canvas, textPaint, amount, amount + this.getWidth(), number3, number5);
        }

        if (EmojiCompat.get().isEmojiSpanIndicatorEnabled()) {
            canvas.drawRect(amount, number3, amount + this.getWidth(), number5, getDebugPaint());
        }

        TypefaceEmojiRasterizer typefaceRasterizer = this.getTypefaceRasterizer();
        float amount2 = number4;
        if (textPaint != null) {
            paint = textPaint;
        }

        typefaceRasterizer.draw(canvas, amount, amount2, (Paint)paint);
    }

    public void drawBackground(Canvas canvas, TextPaint textPaint, float amount, float amount2, float amount3, float amount4) {
        int color = textPaint.getColor();
        Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Style.FILL);
        canvas.drawRect(amount, amount3, amount2, amount4, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }
}
