package androidx.emoji2.text;

/** EmojiSpan.java */
public abstract class EmojiSpan extends android.text.style.ReplacementSpan {
    private short mHeight;
    private final androidx.emoji2.text.TypefaceEmojiRasterizer mRasterizer;
    private float mRatio;
    private final android.graphics.Paint.FontMetricsInt mTmpFontMetrics;
    private short mWidth;

    public EmojiSpan(androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        super();
        android.graphics.Paint.FontMetricsInt fontMetricsInt = new android.graphics.Paint.FontMetricsInt();
        this.mTmpFontMetrics = fontMetricsInt;
        this.mWidth = (short) -1;
        this.mHeight = (short) -1;
        this.mRatio = 1.0f;
        androidx.core.util.Preconditions.checkNotNull((Object) typefaceEmojiRasterizer, (Object) "rasterizer cannot be null");
        this.mRasterizer = typefaceEmojiRasterizer;
    }

    public final int getHeight() {
        short value = this.mHeight;
        return (int) value;
    }

    public final int getId() {
        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer = this.getTypefaceRasterizer();
        return typefaceEmojiRasterizer.getId();
    }

    public final float getRatio() {
        return this.mRatio;
    }

    public int getSize(android.graphics.Paint paint, CharSequence charSequence, int value, int value2, android.graphics.Paint.FontMetricsInt fontMetricsInt) {
        android.graphics.Paint.FontMetricsInt fontMetricsInt2 = this.mTmpFontMetrics;
        paint.getFontMetricsInt(fontMetricsInt2);
        android.graphics.Paint.FontMetricsInt fontMetricsInt3 = this.mTmpFontMetrics;
        int value3 = fontMetricsInt3.descent;
        int value4 = fontMetricsInt3.ascent;
        int value5 = (value3 - value4);
        int value6 = Math.abs(value5);
        float value7 = (float) value6;
        float value8 = (value7 * 1.0f);
        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer = this.mRasterizer;
        int value9 = typefaceEmojiRasterizer.getHeight();
        float value10 = (float) value9;
        float value11 = (value8 / value10);
        this.mRatio = value11;
        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer2 = this.mRasterizer;
        int value12 = typefaceEmojiRasterizer2.getHeight();
        float value13 = (float) value12;
        float value14 = this.mRatio;
        float value15 = (value13 * value14);
        int value16 = (int) value15;
        short value17 = (short) value16;
        this.mHeight = value17;
        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer3 = this.mRasterizer;
        int value18 = typefaceEmojiRasterizer3.getWidth();
        float value19 = (float) value18;
        float value20 = this.mRatio;
        float value21 = (value19 * value20);
        int value22 = (int) value21;
        short value23 = (short) value22;
        this.mWidth = value23;
        if (fontMetricsInt == null) {
            return (int) value23;
        }
        android.graphics.Paint.FontMetricsInt fontMetricsInt4 = this.mTmpFontMetrics;
        int value24 = fontMetricsInt4.ascent;
        fontMetricsInt.ascent = value24;
        int value25 = fontMetricsInt4.descent;
        fontMetricsInt.descent = value25;
        int value26 = fontMetricsInt4.top;
        fontMetricsInt.top = value26;
        int value27 = fontMetricsInt4.bottom;
        fontMetricsInt.bottom = value27;
        return (int) value23;
    }

    public final androidx.emoji2.text.TypefaceEmojiRasterizer getTypefaceRasterizer() {
        return this.mRasterizer;
    }

    public final int getWidth() {
        short value = this.mWidth;
        return (int) value;
    }
}
