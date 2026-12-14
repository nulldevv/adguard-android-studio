package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.TypefaceEmojiSpan */
public final class TypefaceEmojiSpan {
    /** Landroid/graphics/Paint; */
    public static Object sDebugPaint;
    /** Landroid/text/TextPaint; */
    public Object mWorkingPaint;

    /** <init>(Landroidx/emoji2/text/TypefaceEmojiRasterizer;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiSpan) self).$init(arg1);
        return;
    }

    /** applyCharacterSpanStyles(Ljava/lang/CharSequence;IILandroid/graphics/Paint;)Landroid/text/TextPaint; */
    public static Object applyCharacterSpanStyles(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.text.Spanned ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.text.Spanned.class);
                    o0 = api.android.text.style.CharacterStyle.class;
                    arg1 = ((api.android.text.Spanned) arg1).getSpans(arg2, arg3, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.text.style.CharacterStyle[].class);
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 == 0) { block = 11; continue; }
                case 2:
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                    arg3 = 0;
                    oA3 = null;
                    i0 = 1;
                    if (arg2 != i0) { block = 5; continue; }
                case 3:
                    oA2 = ((Object[]) arg1)[arg3];
                    if (oA2 != self) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    oA2 = ((api.androidx.emoji2.text.TypefaceEmojiSpan) self).mWorkingPaint;
                    if (oA2 != null) { block = 7; continue; }
                case 6:
                    oA2 = api.android.text.TextPaint.$allocate();
                    ((api.android.text.TextPaint) oA2).$init();
                    ((api.androidx.emoji2.text.TypefaceEmojiSpan) self).mWorkingPaint = oA2;
                case 7:
                    ((api.android.graphics.Paint) oA2).set(arg4);
                case 8:
                    iA4 = java.lang.reflect.Array.getLength(arg1);
                    if (arg3 >= iA4) { block = 10; continue; }
                case 9:
                    arg4 = ((Object[]) arg1)[arg3];
                    ((api.android.text.style.CharacterStyle) arg4).updateDrawState(oA2);
                    arg3 = arg3 + 1;
                    block = 8; continue;
                case 10:
                    return oA2;
                case 11:
                    iA1 = (arg4 instanceof api.android.text.TextPaint ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg4 = bridge.Runtime.cast(arg4, api.android.text.TextPaint.class);
                    return arg4;
                case 13:
                    return o1;
                case 14:
                    iA1 = (arg4 instanceof api.android.text.TextPaint ? 1 : 0);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg4 = bridge.Runtime.cast(arg4, api.android.text.TextPaint.class);
                    return arg4;
                case 16:
                    return o1;
            }
        }
    }

    /** getDebugPaint()Landroid/graphics/Paint; */
    public static Object getDebugPaint() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.TypefaceEmojiSpan.sDebugPaint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.text.TextPaint.$allocate();
                    ((api.android.text.TextPaint) o0).$init();
                    api.androidx.emoji2.text.TypefaceEmojiSpan.sDebugPaint = o0;
                    o1 = api.androidx.emoji2.text.EmojiCompat.get();
                    i1 = ((api.androidx.emoji2.text.EmojiCompat) o1).getEmojiSpanIndicatorColor();
                    ((api.android.graphics.Paint) o0).setColor(i1);
                    o0 = api.androidx.emoji2.text.TypefaceEmojiSpan.sDebugPaint;
                    o1 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o0).setStyle(o1);
                case 2:
                    o0 = api.androidx.emoji2.text.TypefaceEmojiSpan.sDebugPaint;
                    return o0;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V */
    public static void draw(Object self, Object arg1, Object arg2, int arg3, int arg4, float arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o5 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i7 = bits5;
                    i8 = arg6;
                    i9 = arg8;
                    o10 = self;
                    o0 = arg2;
                    i1 = arg3;
                    i2 = arg4;
                    o11 = arg9;
                    o12 = ((api.androidx.emoji2.text.TypefaceEmojiSpan) self).applyCharacterSpanStyles(arg2, i1, i2, o11);
                    if (o12 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.text.TextPaint) o12).bgColor;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.emoji2.text.EmojiSpan) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits((float) i8);
                    i6 = Float.floatToRawIntBits((float) i9);
                    o0 = self;
                    o1 = arg1;
                    o2 = o12;
                    i3 = bits5;
                    ((api.androidx.emoji2.text.TypefaceEmojiSpan) o0).drawBackground(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                case 3:
                    o0 = api.androidx.emoji2.text.EmojiCompat.get();
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) o0).isEmojiSpanIndicatorEnabled();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits((float) i8);
                    i0 = ((api.androidx.emoji2.text.EmojiSpan) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits((float) i9);
                    o5 = api.androidx.emoji2.text.TypefaceEmojiSpan.getDebugPaint();
                    o0 = arg1;
                    i1 = bits5;
                    ((api.android.graphics.Canvas) o0).drawRect(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5);
                case 5:
                    o0 = ((api.androidx.emoji2.text.EmojiSpan) self).getTypefaceRasterizer();
                    i1 = arg7;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = arg1;
                    if (o12 == null) { block = 7; continue; }
                case 6:
                    o11 = o12;
                case 7:
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) o0).draw(arg1, Float.intBitsToFloat(i7), Float.intBitsToFloat(i1), o11);
                    return;
            }
        }
    }

    /** drawBackground(Landroid/graphics/Canvas;Landroid/text/TextPaint;FFFF)V */
    public static void drawBackground(Object self, Object arg1, Object arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o1 = null, o2 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = ((api.android.graphics.Paint) arg2).getColor();
        o1 = ((api.android.graphics.Paint) arg2).getStyle();
        i2 = ((api.android.text.TextPaint) arg2).bgColor;
        ((api.android.graphics.Paint) arg2).setColor(i2);
        o2 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) arg2).setStyle(o2);
        o2 = arg1;
        i3 = bits3;
        i4 = bits5;
        i5 = bits4;
        i6 = bits6;
        o7 = arg2;
        ((api.android.graphics.Canvas) o2).drawRect(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
        ((api.android.graphics.Paint) arg2).setStyle(o1);
        ((api.android.graphics.Paint) arg2).setColor(i0);
        return;
    }
}
