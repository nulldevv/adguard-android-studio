package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.core.graphics.PaintCompat;
import androidx.emoji2.text.EmojiCompat$GlyphChecker;

class DefaultGlyphChecker implements EmojiCompat$GlyphChecker {
    private static final int PAINT_TEXT_SIZE = 10;
    private static final ThreadLocal sStringBuilder = new ThreadLocal();
    private final TextPaint mTextPaint;

    public DefaultGlyphChecker() {
        TextPaint textPaint = new TextPaint();
        this.mTextPaint = textPaint;
        textPaint.setTextSize(10.0F);
    }

    private static StringBuilder getStringBuilder() {
        ThreadLocal sStringBuilder2 = sStringBuilder;
        if (sStringBuilder2.get() == null) {
            sStringBuilder2.set(new StringBuilder());
        }

        return (StringBuilder)sStringBuilder2.get();
    }

    public boolean hasGlyph(CharSequence charSequence, int number, int number2, int number3) {
        StringBuilder builder = getStringBuilder();
        builder.setLength(0);

        while (number < number2) {
            builder.append(charSequence.charAt(number));
            number++;
        }

        return PaintCompat.hasGlyph(this.mTextPaint, builder.toString());
    }
}
