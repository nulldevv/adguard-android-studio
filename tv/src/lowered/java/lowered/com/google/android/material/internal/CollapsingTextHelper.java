package lowered.com.google.android.material.internal;

/** CollapsingTextHelper.java (com.google.android.material.internal.CollapsingTextHelper) */
public final class CollapsingTextHelper {
    public static final boolean DEBUG_DRAW = false;
    /** Landroid/graphics/Paint; */
    public static Object DEBUG_DRAW_PAINT;
    public static final String ELLIPSIS_NORMAL = "\u2026";
    public static final float FADE_MODE_THRESHOLD_FRACTION_RELATIVE = 0x1.0000000000000p-1f;
    public static final String TAG = "CollapsingTextHelper";
    public static boolean USE_SCALING_TEXTURE;
    public boolean boundsChanged;
    /** Landroid/graphics/Rect; */
    public Object collapsedBounds;
    public float collapsedDrawX;
    public float collapsedDrawY;
    /** Lcom/google/android/material/resources/CancelableFontCallback; */
    public Object collapsedFontCallback;
    public float collapsedLetterSpacing;
    /** Landroid/content/res/ColorStateList; */
    public Object collapsedShadowColor;
    public float collapsedShadowDx;
    public float collapsedShadowDy;
    public float collapsedShadowRadius;
    public float collapsedTextBlend;
    /** Landroid/content/res/ColorStateList; */
    public Object collapsedTextColor;
    public int collapsedTextGravity;
    public float collapsedTextSize;
    public float collapsedTextWidth;
    /** Landroid/graphics/Typeface; */
    public Object collapsedTypeface;
    /** Landroid/graphics/Typeface; */
    public Object collapsedTypefaceBold;
    /** Landroid/graphics/Typeface; */
    public Object collapsedTypefaceDefault;
    /** Landroid/graphics/RectF; */
    public Object currentBounds;
    public float currentDrawX;
    public float currentDrawY;
    public float currentLetterSpacing;
    public int currentOffsetY;
    public int currentShadowColor;
    public float currentShadowDx;
    public float currentShadowDy;
    public float currentShadowRadius;
    public float currentTextSize;
    /** Landroid/graphics/Typeface; */
    public Object currentTypeface;
    /** Landroid/graphics/Rect; */
    public Object expandedBounds;
    public float expandedDrawX;
    public float expandedDrawY;
    /** Lcom/google/android/material/resources/CancelableFontCallback; */
    public Object expandedFontCallback;
    public float expandedFraction;
    public float expandedLetterSpacing;
    public int expandedLineCount;
    /** Landroid/content/res/ColorStateList; */
    public Object expandedShadowColor;
    public float expandedShadowDx;
    public float expandedShadowDy;
    public float expandedShadowRadius;
    public float expandedTextBlend;
    /** Landroid/content/res/ColorStateList; */
    public Object expandedTextColor;
    public int expandedTextGravity;
    public float expandedTextSize;
    /** Landroid/graphics/Bitmap; */
    public Object expandedTitleTexture;
    /** Landroid/graphics/Typeface; */
    public Object expandedTypeface;
    /** Landroid/graphics/Typeface; */
    public Object expandedTypefaceBold;
    /** Landroid/graphics/Typeface; */
    public Object expandedTypefaceDefault;
    public boolean fadeModeEnabled;
    public float fadeModeStartFraction;
    public float fadeModeThresholdFraction;
    public int hyphenationFrequency;
    public boolean isRtl;
    public boolean isRtlTextDirectionHeuristicsEnabled;
    public float lineSpacingAdd;
    public float lineSpacingMultiplier;
    public int maxLines;
    /** Landroid/animation/TimeInterpolator; */
    public Object positionInterpolator;
    public float scale;
    /** [I */
    public int[] state;
    /** Lcom/google/android/material/internal/StaticLayoutBuilderConfigurer; */
    public Object staticLayoutBuilderConfigurer;
    /** Ljava/lang/CharSequence; */
    public Object text;
    /** Landroid/text/StaticLayout; */
    public Object textLayout;
    /** Landroid/text/TextPaint; */
    public Object textPaint;
    /** Landroid/animation/TimeInterpolator; */
    public Object textSizeInterpolator;
    /** Ljava/lang/CharSequence; */
    public Object textToDraw;
    /** Ljava/lang/CharSequence; */
    public Object textToDrawCollapsed;
    /** Landroid/graphics/Paint; */
    public Object texturePaint;
    /** Landroid/text/TextUtils$TruncateAt; */
    public Object titleTextEllipsize;
    /** Landroid/text/TextPaint; */
    public Object tmpPaint;
    public boolean useTexture;
    /** Landroid/view/View; */
    public Object view;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.internal.CollapsingTextHelper.USE_SCALING_TEXTURE = i0;
        i0 = 0;
        o0 = null;
        api.com.google.android.material.internal.CollapsingTextHelper.DEBUG_DRAW_PAINT = o0;
        return;
    }

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 16;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextGravity = i0;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextGravity = i0;
        i0 = 0x41700000;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize = Float.intBitsToFloat(i0);
        o0 = api.android.text.TextUtils$TruncateAt.END;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).titleTextEllipsize = o0;
        i0 = 1;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtlTextDirectionHeuristicsEnabled = i0;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines = i0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).lineSpacingAdd = Float.intBitsToFloat(i0);
        i0 = 0x3f800000;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).lineSpacingMultiplier = Float.intBitsToFloat(i0);
        i0 = api.com.google.android.material.internal.StaticLayoutBuilderCompat.DEFAULT_HYPHENATION_FREQUENCY;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).hyphenationFrequency = i0;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).view = arg1;
        o0 = api.android.text.TextPaint.$allocate();
        i1 = 129;
        ((api.android.text.TextPaint) o0).$init(i1);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint = o0;
        o1 = api.android.text.TextPaint.$allocate();
        ((api.android.text.TextPaint) o1).$init(o0);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint = o1;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds = o0;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds = o0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateFadeModeThresholdFraction());
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction = Float.intBitsToFloat(i0);
        arg1 = ((api.android.view.View) arg1).getContext();
        arg1 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).maybeUpdateFontWeightAdjustment(arg1);
        return;
    }

    /** blendARGB(IIF)I */
    public static int blendARGB(int arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = 0x3f800000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits2));
        i1 = api.android.graphics.Color.alpha(arg1);
        i1 = Float.floatToRawIntBits((float) i1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
        i2 = api.android.graphics.Color.alpha(arg2);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = api.android.graphics.Color.red(arg1);
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
        i3 = api.android.graphics.Color.red(arg2);
        i3 = Float.floatToRawIntBits((float) i3);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits2));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        i3 = api.android.graphics.Color.green(arg1);
        i3 = Float.floatToRawIntBits((float) i3);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i0));
        i4 = api.android.graphics.Color.green(arg2);
        i4 = Float.floatToRawIntBits((float) i4);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits2));
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
        arg1 = api.android.graphics.Color.blue(arg1);
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        arg2 = api.android.graphics.Color.blue(arg2);
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits2));
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(arg2));
        arg2 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
        bits2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
        arg1 = api.java.lang.Math.round(Float.intBitsToFloat(arg1));
        arg1 = api.android.graphics.Color.argb(arg2, bits2, i0, arg1);
        return arg1;
    }

    /** calculateBaseOffsets(Z)V */
    public static void calculateBaseOffsets(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateUsingTextSize(Float.intBitsToFloat(i0), arg1);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i1 = ((api.android.text.Layout) o1).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).titleTextEllipsize;
                    o0 = api.android.text.TextUtils.ellipsize(o0, o2, Float.intBitsToFloat(i1), o3);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDrawCollapsed = o0;
                case 3:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDrawCollapsed;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).measureTextWidth(o2, o0));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth = Float.intBitsToFloat(i0);
                    block = 6; continue;
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth = Float.intBitsToFloat(i1);
                case 6:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextGravity;
                    i2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    i0 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i0, i2);
                    i2 = i0 & 112;
                    i3 = 80;
                    i4 = 48;
                    i5 = 0x40000000;
                    if (i2 == i4) { block = 10; continue; }
                case 7:
                    if (i2 == i3) { block = 9; continue; }
                case 8:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.Paint) o2).descent());
                    o6 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.Paint) o6).ascent());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i6));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i5));
                    o6 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i6 = ((api.android.graphics.Rect) o6).centerY();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i2));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawY = Float.intBitsToFloat(i6);
                    block = 11; continue;
                case 9:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i2 = Float.floatToRawIntBits((float) i2);
                    o6 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i6 = Float.floatToRawIntBits(((api.android.graphics.Paint) o6).ascent());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i6));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawY = Float.intBitsToFloat(i2);
                    block = 11; continue;
                case 10:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i2 = ((api.android.graphics.Rect) o2).top;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawY = Float.intBitsToFloat(i2);
                case 11:
                    i2 = 0x800007;
                    i0 = i0 & i2;
                    i6 = 5;
                    i7 = 1;
                    if (i0 == i7) { block = 15; continue; }
                case 12:
                    if (i0 == i6) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i0 = ((api.android.graphics.Rect) o0).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawX = Float.intBitsToFloat(i0);
                    block = 16; continue;
                case 14:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i8));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawX = Float.intBitsToFloat(i0);
                    block = 16; continue;
                case 15:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i0 = ((api.android.graphics.Rect) o0).centerX();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i8));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawX = Float.intBitsToFloat(i0);
                case 16:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateUsingTextSize(Float.intBitsToFloat(i1), arg1);
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    if (oA1 == null) { block = 18; continue; }
                case 17:
                    arg1 = ((api.android.text.Layout) oA1).getHeight();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    block = 19; continue;
                case 18:
                    arg1 = i1;
                case 19:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    if (o0 == null) { block = 22; continue; }
                case 20:
                    i8 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines;
                    if (i8 <= i7) { block = 22; continue; }
                case 21:
                    i0 = ((api.android.text.Layout) o0).getWidth();
                    i1 = Float.floatToRawIntBits((float) i0);
                    block = 24; continue;
                case 22:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw;
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).measureTextWidth(o1, o0));
                case 24:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    i0 = ((api.android.text.StaticLayout) o0).getLineCount();
                    block = 27; continue;
                case 26:
                    i0 = 0;
                    o0 = null;
                case 27:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLineCount = i0;
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextGravity;
                    i8 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    i0 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i0, i8);
                    i8 = i0 & 112;
                    if (i8 == i4) { block = 31; continue; }
                case 28:
                    if (i8 == i3) { block = 30; continue; }
                case 29:
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i5));
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i3 = ((api.android.graphics.Rect) o3).centerY();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(arg1));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawY = Float.intBitsToFloat(i3);
                    block = 32; continue;
                case 30:
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i3 = ((api.android.graphics.Rect) o3).bottom;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(arg1));
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    arg1 = Float.floatToRawIntBits(((api.android.graphics.Paint) oA1).descent());
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(arg1));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawY = Float.intBitsToFloat(i3);
                    block = 32; continue;
                case 31:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).top;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawY = Float.intBitsToFloat(arg1);
                case 32:
                    arg1 = i0 & i2;
                    if (arg1 == i7) { block = 36; continue; }
                case 33:
                    if (arg1 == i6) { block = 35; continue; }
                case 34:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).left;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawX = Float.intBitsToFloat(arg1);
                    block = 37; continue;
                case 35:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).right;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawX = Float.intBitsToFloat(arg1);
                    block = 37; continue;
                case 36:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).centerX();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i5));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i1));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawX = Float.intBitsToFloat(arg1);
                case 37:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).clearTexture();
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFraction);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).setInterpolatedTextSize(Float.intBitsToFloat(arg1));
                    return;
            }
        }
    }

    /** calculateCurrentOffsets()V */
    public static void calculateCurrentOffsets(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFraction);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateOffsets(Float.intBitsToFloat(i0));
        return;
    }

    /** calculateFadeModeTextAlpha(F)F */
    public static float calculateFadeModeTextAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i2 = 0;
                    o2 = null;
                    i3 = 0x3f800000;
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeStartFraction);
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2), Float.intBitsToFloat(i1), Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
                    return Float.intBitsToFloat(bits1);
                case 2:
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1)));
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** calculateFadeModeThresholdFraction()F */
    public static float calculateFadeModeThresholdFraction(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeStartFraction);
        i1 = 0x3f800000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
        i2 = 0x3f000000;
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** calculateIsRtl(Ljava/lang/CharSequence;)Z */
    public static int calculateIsRtl(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isDefaultIsRtl();
                    i1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtlTextDirectionHeuristicsEnabled;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isTextDirectionHeuristicsIsRtl(arg1, i0);
                case 2:
                    return i0;
            }
        }
    }

    /** calculateOffsets(F)V */
    public static void calculateOffsets(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).interpolateBounds(Float.intBitsToFloat(bits1));
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled;
                    i1 = 0;
                    o1 = null;
                    i2 = 0x3f800000;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawX);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawY);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawY = Float.intBitsToFloat(i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).setInterpolatedTextSize(Float.intBitsToFloat(i1));
                    i0 = i1;
                    block = 5; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawX);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawY);
                    i3 = 0;
                    o3 = null;
                    i4 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentOffsetY;
                    i3 = api.java.lang.Math.max(i3, i4);
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawY = Float.intBitsToFloat(i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).setInterpolatedTextSize(Float.intBitsToFloat(i2));
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawX);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawX);
                    o4 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), o4));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawY);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawY);
                    o4 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), o4));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawY = Float.intBitsToFloat(i0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).setInterpolatedTextSize(Float.intBitsToFloat(bits1));
                    i0 = bits1;
                case 5:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits1));
                    o4 = api.com.google.android.material.animation.AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
                    i3 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).setCollapsedTextBlend(Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1), o4));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).setExpandedTextBlend(Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor;
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor;
                    if (o1 == o2) { block = 7; continue; }
                case 6:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentExpandedTextColor();
                    i3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentCollapsedTextColor();
                    i0 = api.com.google.android.material.internal.CollapsingTextHelper.blendARGB(i2, i3, Float.intBitsToFloat(i0));
                    ((api.android.graphics.Paint) o1).setColor(i0);
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentCollapsedTextColor();
                    ((api.android.graphics.Paint) o0).setColor(i1);
                case 8:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedLetterSpacing);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLetterSpacing);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1), o4));
                    ((api.android.graphics.Paint) o2).setLetterSpacing(Float.intBitsToFloat(i0));
                    block = 11; continue;
                case 10:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    ((api.android.graphics.Paint) o1).setLetterSpacing(Float.intBitsToFloat(i0));
                case 11:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowRadius);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowRadius);
                    i2 = 0;
                    o2 = null;
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1), o2));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowRadius = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowDx);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowDx);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1), o2));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowDx = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowDy);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowDy);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1), o2));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowDy = Float.intBitsToFloat(i0);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowColor;
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentColor(o0);
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowColor;
                    i1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentColor(o1);
                    i0 = api.com.google.android.material.internal.CollapsingTextHelper.blendARGB(i0, i1, Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowColor = i0;
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowRadius);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowDx);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentShadowDy);
                    ((api.android.graphics.Paint) o1).setShadowLayer(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i0);
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i0 = ((api.android.graphics.Paint) o0).getAlpha();
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateFadeModeTextAlpha(Float.intBitsToFloat(bits1)));
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    ((api.android.graphics.Paint) o0).setAlpha(bits1);
                case 13:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(oA1);
                    return;
            }
        }
    }

    /** calculateUsingTextSize(F)V */
    public static void calculateUsingTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateUsingTextSize(Float.intBitsToFloat(bits1), i0);
        return;
    }

    /** calculateUsingTextSize(FZ)V */
    public static void calculateUsingTextSize$2(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).text;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i0 = ((api.android.graphics.Rect) o0).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i1 = ((api.android.graphics.Rect) o1).width();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x3f800000;
                    i3 = api.com.google.android.material.internal.CollapsingTextHelper.isClose(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize);
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedLetterSpacing);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).scale = Float.intBitsToFloat(i2);
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypeface;
                    block = 12; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLetterSpacing);
                    o6 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypeface;
                    i7 = api.com.google.android.material.internal.CollapsingTextHelper.isClose(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).scale = Float.intBitsToFloat(i2);
                    block = 7; continue;
                case 6:
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize);
                    o9 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textSizeInterpolator;
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(bits1), o9));
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i7));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).scale = Float.intBitsToFloat(bits1);
                case 7:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize);
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i7));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    if (arg2 == 0) { block = 10; continue; }
                case 8:
                    i0 = i1;
                case 9:
                    bits1 = i3;
                    arg2 = i5;
                    o1 = o6;
                    block = 12; continue;
                case 10:
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i0));
                    if (arg2 <= 0) { block = 8; continue; }
                case 11:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i0 = bits1;
                    block = 9; continue;
                case 12:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (i3 <= 0) { block = 37; continue; }
                case 13:
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTextSize);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1));
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i3 = i4;
                    block = 16; continue;
                case 15:
                    i3 = i5;
                case 16:
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentLetterSpacing);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(arg2));
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    i6 = i4;
                    block = 19; continue;
                case 18:
                    i6 = i5;
                case 19:
                    o7 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTypeface;
                    if (o7 == o1) { block = 21; continue; }
                case 20:
                    i7 = i4;
                    block = 22; continue;
                case 21:
                    i7 = i5;
                case 22:
                    o8 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    if (o8 == null) { block = 25; continue; }
                case 23:
                    i8 = ((api.android.text.Layout) o8).getWidth();
                    i8 = Float.floatToRawIntBits((float) i8);
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i8));
                    if (i8 == 0) { block = 25; continue; }
                case 24:
                    i8 = i4;
                    block = 26; continue;
                case 25:
                    i8 = i5;
                case 26:
                    if (i3 != 0) { block = 33; continue; }
                case 27:
                    if (i6 != 0) { block = 33; continue; }
                case 28:
                    if (i8 != 0) { block = 33; continue; }
                case 29:
                    if (i7 != 0) { block = 33; continue; }
                case 30:
                    i3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).boundsChanged;
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    i3 = i5;
                    block = 34; continue;
                case 33:
                    i3 = i4;
                case 34:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTextSize = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentLetterSpacing = Float.intBitsToFloat(arg2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTypeface = o1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).boundsChanged = i5;
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).scale);
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i2));
                    if (arg2 == 0) { block = 36; continue; }
                case 35:
                    i5 = i4;
                case 36:
                    ((api.android.graphics.Paint) oA1).setLinearText(i5);
                    i5 = i3;
                case 37:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw;
                    if (oA1 == null) { block = 39; continue; }
                case 38:
                    if (i5 == 0) { block = 42; continue; }
                case 39:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTextSize);
                    ((api.android.graphics.Paint) oA1).setTextSize(Float.intBitsToFloat(arg2));
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    oA2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTypeface;
                    ((api.android.graphics.Paint) oA1).setTypeface(oA2);
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentLetterSpacing);
                    ((api.android.graphics.Paint) oA1).setLetterSpacing(Float.intBitsToFloat(arg2));
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).text;
                    bits1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateIsRtl(oA1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl = bits1;
                    bits1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).shouldDrawMultiline();
                    if (bits1 == 0) { block = 41; continue; }
                case 40:
                    i4 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines;
                case 41:
                    bits1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).createStaticLayout(i4, Float.intBitsToFloat(i0), bits1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout = oA1;
                    oA1 = ((api.android.text.Layout) oA1).getText();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw = oA1;
                case 42:
                    return;
            }
        }
    }

    /** clearTexture()V */
    public static void clearTexture(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Bitmap) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture = o0;
                case 2:
                    return;
            }
        }
    }

    /** createStaticLayout(IFZ)Landroid/text/StaticLayout; */
    public static Object createStaticLayout(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    try {
                        o0 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                        block = 4; continue;
                    } catch (caught.api.com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA1 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getMultilineTextLayoutAlignment();
                    } catch (caught.api.com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).text;
                        o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                        bits2 = (int) Float.intBitsToFloat(bits2);
                        oA2 = api.com.google.android.material.internal.StaticLayoutBuilderCompat.obtain(o1, o2, bits2);
                        o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).titleTextEllipsize;
                        oA2 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA2).setEllipsize(o1);
                        oA2 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA2).setIsRtl(arg3);
                        oA2 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA2).setAlignment(o0);
                        arg3 = 0;
                        oA3 = null;
                        oA2 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA2).setIncludePad(arg3);
                        oA1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA2).setMaxLines(arg1);
                        bits2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).lineSpacingAdd);
                        arg3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).lineSpacingMultiplier);
                        oA1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA1).setLineSpacing(Float.intBitsToFloat(bits2), Float.intBitsToFloat(arg3));
                        bits2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).hyphenationFrequency;
                        oA1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA1).setHyphenationFrequency(bits2);
                        oA2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).staticLayoutBuilderConfigurer;
                        oA1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA1).setStaticLayoutBuilderConfigurer(oA2);
                        oA1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) oA1).build();
                    } catch (caught.api.com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    oA2 = ((api.java.lang.Throwable) oA1).getCause();
                    oA2 = ((api.java.lang.Throwable) oA2).getMessage();
                    oA3 = "CollapsingTextHelper";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA3, oA2, oA1);
                    arg1 = 0;
                    oA1 = null;
                case 7:
                    oA1 = api.androidx.core.util.Preconditions.checkNotNull(oA1);
                    oA1 = bridge.Runtime.cast(oA1, api.android.text.StaticLayout.class);
                    return oA1;
            }
        }
    }

    /** drawMultilineTransition(Landroid/graphics/Canvas;FF)V */
    public static void drawMultilineTransition(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i1 = ((api.android.graphics.Paint) o1).getAlpha();
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    i2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).fadeModeEnabled;
                    i3 = 31;
                    if (i2 != 0) { block = 4; continue; }
                case 1:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).expandedTextBlend);
                    i5 = Float.floatToRawIntBits((float) i1);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i4 = (int) Float.intBitsToFloat(i4);
                    ((api.android.graphics.Paint) o2).setAlpha(i4);
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    if (i2 < i3) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowRadius);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowDx);
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowDy);
                    i7 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowColor;
                    i8 = ((api.android.graphics.Paint) o2).getAlpha();
                    i7 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i7, i8);
                    ((api.android.graphics.Paint) o2).setShadowLayer(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7);
                case 3:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textLayout;
                    o11 = arg1;
                    ((api.android.text.Layout) o2).draw(arg1);
                    block = 5; continue;
                case 4:
                    o11 = arg1;
                case 5:
                    i2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).fadeModeEnabled;
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).collapsedTextBlend);
                    i5 = Float.floatToRawIntBits((float) i1);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i4 = (int) Float.intBitsToFloat(i4);
                    ((api.android.graphics.Paint) o2).setAlpha(i4);
                case 7:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    if (i2 < i3) { block = 9; continue; }
                case 8:
                    o4 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowRadius);
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowDx);
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowDy);
                    i8 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowColor;
                    i9 = ((api.android.graphics.Paint) o4).getAlpha();
                    i8 = api.com.google.android.material.color.MaterialColors.compositeARGBWithAlpha(i8, i9);
                    ((api.android.graphics.Paint) o4).setShadowLayer(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8);
                case 9:
                    o4 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textLayout;
                    i12 = 0;
                    o12 = null;
                    i4 = ((api.android.text.Layout) o4).getLineBaseline(i12);
                    o5 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textToDrawCollapsed;
                    i7 = ((api.java.lang.CharSequence) o5).length();
                    i13 = Float.floatToRawIntBits((float) i4);
                    o10 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    o4 = arg1;
                    i9 = i13;
                    ((api.android.graphics.Canvas) o4).drawText$3(o5, i6, i7, Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10);
                    if (i2 < i3) { block = 11; continue; }
                case 10:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowRadius);
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowDx);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowDy);
                    i6 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).currentShadowColor;
                    ((api.android.graphics.Paint) o2).setShadowLayer(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6);
                case 11:
                    i2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).fadeModeEnabled;
                    if (i2 != 0) { block = 15; continue; }
                case 12:
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textToDrawCollapsed;
                    o2 = ((api.java.lang.CharSequence) o2).$toString();
                    o2 = ((api.java.lang.String) o2).trim();
                    o3 = "\u2026";
                    i3 = ((api.java.lang.String) o2).endsWith(o3);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    i3 = ((api.java.lang.String) o2).length();
                    i3 = i3 + -1;
                    o2 = ((api.java.lang.String) o2).substring(i12, i3);
                case 14:
                    o5 = o2;
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    ((api.android.graphics.Paint) o2).setAlpha(i1);
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textLayout;
                    i1 = ((api.android.text.Layout) o1).getLineEnd(i12);
                    i2 = ((api.java.lang.String) o5).length();
                    i7 = api.java.lang.Math.min(i1, i2);
                    i8 = 0;
                    o8 = null;
                    o10 = ((api.com.google.android.material.internal.CollapsingTextHelper) o0).textPaint;
                    i6 = 0;
                    o6 = null;
                    o4 = arg1;
                    i9 = i13;
                    ((api.android.graphics.Canvas) o4).drawText(o5, i6, i7, Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), o10);
                case 15:
                    return;
            }
        }
    }

    /** ensureExpandedTexture()V */
    public static void ensureExpandedTexture(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture;
                    if (o0 != null) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i0 = ((api.android.graphics.Rect) o0).isEmpty();
                    if (i0 != 0) { block = 9; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateOffsets(Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    i0 = ((api.android.text.Layout) o0).getWidth();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    i1 = ((api.android.text.Layout) o1).getHeight();
                    if (i0 <= 0) { block = 9; continue; }
                case 5:
                    if (i1 > 0) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o2 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = api.android.graphics.Bitmap.createBitmap(i0, i1, o2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture = o0;
                    o0 = api.android.graphics.Canvas.$allocate();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture;
                    ((api.android.graphics.Canvas) o0).$init(o1);
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    ((api.android.text.Layout) o1).draw(o0);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).texturePaint;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.android.graphics.Paint.$allocate();
                    i1 = 3;
                    ((api.android.graphics.Paint) o0).$init(i1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).texturePaint = o0;
                case 9:
                    return;
            }
        }
    }

    /** getCollapsedTextLeftBound(II)F */
    public static float getCollapsedTextLeftBound(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    if (arg2 == i0) { block = 14; continue; }
                case 1:
                    i0 = arg2 & 7;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    arg1 = 0x800005;
                    i0 = arg2 & arg1;
                    if (i0 == arg1) { block = 10; continue; }
                case 4:
                    arg1 = 5;
                    arg2 = arg2 & arg1;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).right;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(arg2));
                    block = 9; continue;
                case 8:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).left;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                case 9:
                    return Float.intBitsToFloat(arg1);
                case 10:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).left;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    block = 13; continue;
                case 12:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).right;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(arg2));
                case 13:
                    return Float.intBitsToFloat(arg1);
                case 14:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = 0x40000000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** getCollapsedTextRightBound(Landroid/graphics/RectF;II)F */
    public static float getCollapsedTextRightBound(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 17;
                    if (arg3 == i0) { block = 14; continue; }
                case 1:
                    i0 = arg3 & 7;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    arg2 = 0x800005;
                    i0 = arg3 & arg2;
                    if (i0 == arg2) { block = 10; continue; }
                case 4:
                    arg2 = 5;
                    arg3 = arg3 & arg2;
                    if (arg3 != arg2) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    block = 9; continue;
                case 8:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(arg2));
                case 9:
                    return Float.intBitsToFloat(iA1);
                case 10:
                    arg2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
                    arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(arg2));
                    block = 13; continue;
                case 12:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                case 13:
                    return Float.intBitsToFloat(iA1);
                case 14:
                    iA1 = Float.floatToRawIntBits((float) arg2);
                    arg2 = 0x40000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(arg2));
                    arg3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextWidth);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(arg2));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(arg3));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getCurrentColor(Landroid/content/res/ColorStateList;)I */
    public static int getCurrentColor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).state;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(o1, i0);
                    return iA1;
                case 4:
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    return iA1;
            }
        }
    }

    /** getCurrentExpandedTextColor()I */
    public static int getCurrentExpandedTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentColor(o0);
        return i0;
    }

    /** getMultilineTextLayoutAlignment()Landroid/text/Layout$Alignment; */
    public static Object getMultilineTextLayoutAlignment(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextGravity;
                    i1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    i0 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i0, i1);
                    i0 = i0 & 7;
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = 5;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.android.text.Layout$Alignment.ALIGN_OPPOSITE;
                    block = 5; continue;
                case 4:
                    o0 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                case 5:
                    return o0;
                case 6:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                    block = 9; continue;
                case 8:
                    o0 = api.android.text.Layout$Alignment.ALIGN_OPPOSITE;
                case 9:
                    return o0;
                case 10:
                    o0 = api.android.text.Layout$Alignment.ALIGN_CENTER;
                    return o0;
            }
        }
    }

    /** getTextPaintCollapsed(Landroid/text/TextPaint;)V */
    public static void getTextPaintCollapsed(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize);
        ((api.android.graphics.Paint) arg1).setTextSize(Float.intBitsToFloat(i0));
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypeface;
        ((api.android.graphics.Paint) arg1).setTypeface(o0);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedLetterSpacing);
        ((api.android.graphics.Paint) arg1).setLetterSpacing(Float.intBitsToFloat(i0));
        return;
    }

    /** getTextPaintExpanded(Landroid/text/TextPaint;)V */
    public static void getTextPaintExpanded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
        ((api.android.graphics.Paint) arg1).setTextSize(Float.intBitsToFloat(i0));
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypeface;
        ((api.android.graphics.Paint) arg1).setTypeface(o0);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLetterSpacing);
        ((api.android.graphics.Paint) arg1).setLetterSpacing(Float.intBitsToFloat(i0));
        return;
    }

    /** interpolateBounds(F)V */
    public static void interpolateBounds(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (bits1 >= 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    block = 4; continue;
                case 3:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                case 4:
                    ((api.android.graphics.RectF) o0).set$2(oA1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i1 = ((api.android.graphics.Rect) o1).left;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i2 = ((api.android.graphics.Rect) o2).left;
                    i2 = Float.floatToRawIntBits((float) i2);
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), o3));
                    ((api.android.graphics.RectF) o0).left = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedDrawY);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedDrawY);
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), o3));
                    ((api.android.graphics.RectF) o0).top = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i2 = ((api.android.graphics.Rect) o2).right;
                    i2 = Float.floatToRawIntBits((float) i2);
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), o3));
                    ((api.android.graphics.RectF) o0).right = Float.intBitsToFloat(i1);
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i1 = ((api.android.graphics.Rect) o1).bottom;
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i2 = Float.floatToRawIntBits((float) i2);
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.internal.CollapsingTextHelper.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), o3));
                    ((api.android.graphics.RectF) o0).bottom = Float.intBitsToFloat(bits1);
                case 6:
                    return;
            }
        }
    }

    /** isClose(FF)Z */
    public static int isClose(float arg1, float arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(bits1));
                    bits0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits0)));
                    bits1 = 0x3727c5ac;
                    bits0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (bits0 >= 0) { block = 2; continue; }
                case 1:
                    bits0 = 1;
                    block = 3; continue;
                case 2:
                    bits0 = 0;
                    oA0 = null;
                case 3:
                    return bits0;
            }
        }
    }

    /** isDefaultIsRtl()Z */
    public static int isDefaultIsRtl(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(o0);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** isTextDirectionHeuristicsIsRtl(Ljava/lang/CharSequence;Z)Z */
    public static int isTextDirectionHeuristicsIsRtl(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = api.androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL;
                    block = 3; continue;
                case 2:
                    oA2 = api.androidx.core.text.TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
                case 3:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    iA1 = ((api.androidx.core.text.TextDirectionHeuristicCompat) oA2).isRtl(arg1, i1, i0);
                    return iA1;
            }
        }
    }

    /** lerp(FFFLandroid/animation/TimeInterpolator;)F */
    public static float lerp(float arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    bits2 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) arg4).getInterpolation(Float.intBitsToFloat(bits2)));
                case 2:
                    bits0 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** measureTextWidth(Landroid/text/TextPaint;Ljava/lang/CharSequence;)F */
    public static float measureTextWidth(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.java.lang.CharSequence) arg2).length();
        i1 = 0;
        o1 = null;
        iA1 = Float.floatToRawIntBits(((api.android.graphics.Paint) arg1).measureText$2(arg2, i1, i0));
        return Float.intBitsToFloat(iA1);
    }

    /** rectEquals(Landroid/graphics/Rect;IIII)Z */
    public static int rectEquals(Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Rect) arg1).left;
                    if (i0 != arg2) { block = 5; continue; }
                case 1:
                    arg2 = ((api.android.graphics.Rect) arg1).top;
                    if (arg2 != arg3) { block = 5; continue; }
                case 2:
                    arg2 = ((api.android.graphics.Rect) arg1).right;
                    if (arg2 != arg4) { block = 5; continue; }
                case 3:
                    iA0 = ((api.android.graphics.Rect) arg1).bottom;
                    if (iA0 != arg5) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** setCollapsedTextBlend(F)V */
    public static void setCollapsedTextBlend(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextBlend = Float.intBitsToFloat(bits1);
        oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
        api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(oA1);
        return;
    }

    /** setCollapsedTypefaceInternal(Landroid/graphics/Typeface;)Z */
    public static int setCollapsedTypefaceInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedFontCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.resources.CancelableFontCallback) o0).cancel();
                case 2:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceDefault;
                    if (o0 == arg1) { block = 6; continue; }
                case 3:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceDefault = arg1;
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    o0 = ((api.android.view.View) o0).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    arg1 = api.com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment(o0, arg1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceBold = arg1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceDefault;
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypeface = arg1;
                    iA1 = 1;
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setExpandedTextBlend(F)V */
    public static void setExpandedTextBlend(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextBlend = Float.intBitsToFloat(bits1);
        oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
        api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(oA1);
        return;
    }

    /** setExpandedTypefaceInternal(Landroid/graphics/Typeface;)Z */
    public static int setExpandedTypefaceInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFontCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.resources.CancelableFontCallback) o0).cancel();
                case 2:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceDefault;
                    if (o0 == arg1) { block = 6; continue; }
                case 3:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceDefault = arg1;
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    o0 = ((api.android.view.View) o0).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getConfiguration();
                    arg1 = api.com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment(o0, arg1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceBold = arg1;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceDefault;
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypeface = arg1;
                    iA1 = 1;
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setInterpolatedTextSize(F)V */
    public static void setInterpolatedTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateUsingTextSize(Float.intBitsToFloat(bits1));
                    bits1 = api.com.google.android.material.internal.CollapsingTextHelper.USE_SCALING_TEXTURE;
                    if (bits1 == 0) { block = 3; continue; }
                case 1:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).scale);
                    i0 = 0x3f800000;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 == 0) { block = 3; continue; }
                case 2:
                    bits1 = 1;
                    block = 4; continue;
                case 3:
                    bits1 = 0;
                    oA1 = null;
                case 4:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).useTexture = bits1;
                    if (bits1 == 0) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).ensureExpandedTexture();
                case 6:
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(oA1);
                    return;
            }
        }
    }

    /** shouldDrawMultiline()Z */
    public static int shouldDrawMultiline(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines;
                    i1 = 1;
                    if (i0 <= i1) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).useTexture;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw;
                    if (o1 == null) { block = 18; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).width());
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 18; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentBounds;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o1).height());
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 18; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textPaint;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentTextSize);
                    ((api.android.graphics.Paint) o1).setTextSize(Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawX);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawY);
                    i3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).useTexture;
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 6; continue; }
                case 4:
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture;
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    i3 = 1;
                    block = 7; continue;
                case 6:
                    i3 = i4;
                case 7:
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).scale);
                    i6 = 0x3f800000;
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 10; continue; }
                case 8:
                    i6 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled;
                    if (i6 != 0) { block = 10; continue; }
                case 9:
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                case 10:
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTitleTexture;
                    o4 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).texturePaint;
                    ((api.android.graphics.Canvas) arg1).drawBitmap(o3, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o4);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    return;
                case 12:
                    i3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).shouldDrawMultiline();
                    if (i3 == 0) { block = 16; continue; }
                case 13:
                    i3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled;
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFraction);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    if (i3 <= 0) { block = 16; continue; }
                case 15:
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).currentDrawX);
                    o3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    i3 = ((api.android.text.StaticLayout) o3).getLineStart(i4);
                    i3 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).drawMultilineTransition(arg1, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    block = 17; continue;
                case 16:
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    ((api.android.text.Layout) o1).draw(arg1);
                case 17:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 18:
                    return;
            }
        }
    }

    /** getCollapsedTextActualBounds(Landroid/graphics/RectF;II)V */
    public static void getCollapsedTextActualBounds(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).text;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateIsRtl(o0);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtl = i0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).getCollapsedTextLeftBound(arg2, arg3));
        o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
        i1 = ((api.android.graphics.Rect) o1).left;
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
        ((api.android.graphics.RectF) arg1).left = Float.intBitsToFloat(i0);
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
        i0 = ((api.android.graphics.Rect) o0).top;
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.android.graphics.RectF) arg1).top = Float.intBitsToFloat(i0);
        arg2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).getCollapsedTextRightBound(arg1, arg2, arg3));
        oA3 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
        arg3 = ((api.android.graphics.Rect) oA3).right;
        arg3 = Float.floatToRawIntBits((float) arg3);
        arg2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3)));
        ((api.android.graphics.RectF) arg1).right = Float.intBitsToFloat(arg2);
        oA2 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
        arg2 = ((api.android.graphics.Rect) oA2).top;
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg3 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).getCollapsedTextHeight());
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(arg3));
        ((api.android.graphics.RectF) arg1).bottom = Float.intBitsToFloat(arg2);
        return;
    }

    /** getCollapsedTextColor()Landroid/content/res/ColorStateList; */
    public static Object getCollapsedTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor;
        return o0;
    }

    /** getCollapsedTextGravity()I */
    public static int getCollapsedTextGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextGravity;
        return i0;
    }

    /** getCollapsedTextHeight()F */
    public static float getCollapsedTextHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).getTextPaintCollapsed(o0);
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).ascent());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i0);
    }

    /** getCollapsedTextSize()F */
    public static float getCollapsedTextSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize);
        return Float.intBitsToFloat(i0);
    }

    /** getCollapsedTypeface()Landroid/graphics/Typeface; */
    public static Object getCollapsedTypeface(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypeface;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.android.graphics.Typeface.DEFAULT;
                case 3:
                    return o0;
            }
        }
    }

    /** getCurrentCollapsedTextColor()I */
    public static int getCurrentCollapsedTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).getCurrentColor(o0);
        return i0;
    }

    /** getExpandedLineCount()I */
    public static int getExpandedLineCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLineCount;
        return i0;
    }

    /** getExpandedTextColor()Landroid/content/res/ColorStateList; */
    public static Object getExpandedTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor;
        return o0;
    }

    /** getExpandedTextFullHeight()F */
    public static float getExpandedTextFullHeight(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).getTextPaintExpanded(o0);
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).ascent());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).descent());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** getExpandedTextGravity()I */
    public static int getExpandedTextGravity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextGravity;
        return i0;
    }

    /** getExpandedTextHeight()F */
    public static float getExpandedTextHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).getTextPaintExpanded(o0);
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).tmpPaint;
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).ascent());
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
        return Float.intBitsToFloat(i0);
    }

    /** getExpandedTextSize()F */
    public static float getExpandedTextSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
        return Float.intBitsToFloat(i0);
    }

    /** getExpandedTypeface()Landroid/graphics/Typeface; */
    public static Object getExpandedTypeface(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypeface;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.android.graphics.Typeface.DEFAULT;
                case 3:
                    return o0;
            }
        }
    }

    /** getExpansionFraction()F */
    public static float getExpansionFraction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFraction);
        return Float.intBitsToFloat(i0);
    }

    /** getFadeModeThresholdFraction()F */
    public static float getFadeModeThresholdFraction(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction);
        return Float.intBitsToFloat(i0);
    }

    /** getHyphenationFrequency()I */
    public static int getHyphenationFrequency(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).hyphenationFrequency;
        return i0;
    }

    /** getLineCount()I */
    public static int getLineCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.text.StaticLayout) o0).getLineCount();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getLineSpacingAdd()F */
    public static float getLineSpacingAdd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
        i0 = Float.floatToRawIntBits(((api.android.text.Layout) o0).getSpacingAdd());
        return Float.intBitsToFloat(i0);
    }

    /** getLineSpacingMultiplier()F */
    public static float getLineSpacingMultiplier(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).textLayout;
        i0 = Float.floatToRawIntBits(((api.android.text.Layout) o0).getSpacingMultiplier());
        return Float.intBitsToFloat(i0);
    }

    /** getMaxLines()I */
    public static int getMaxLines(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines;
        return i0;
    }

    /** getPositionInterpolator()Landroid/animation/TimeInterpolator; */
    public static Object getPositionInterpolator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator;
        return o0;
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).text;
        return o0;
    }

    /** getTitleTextEllipsize()Landroid/text/TextUtils$TruncateAt; */
    public static Object getTitleTextEllipsize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).titleTextEllipsize;
        return o0;
    }

    /** isRtlTextDirectionHeuristicsEnabled()Z */
    public static int isRtlTextDirectionHeuristicsEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtlTextDirectionHeuristicsEnabled;
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** maybeUpdateFontWeightAdjustment(Landroid/content/res/Configuration;)V */
    public static void maybeUpdateFontWeightAdjustment(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 31;
                    if (i0 < i1) { block = 12; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceDefault;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment(arg1, o0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceBold = o0;
                case 3:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceDefault;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = api.com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment(arg1, o0);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceBold = arg1;
                case 5:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceBold;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypefaceDefault;
                case 8:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTypeface = arg1;
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceBold;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypefaceDefault;
                case 11:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTypeface = arg1;
                    iA1 = 1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate(iA1);
                case 12:
                    return;
            }
        }
    }

    /** recalculate()V */
    public static void recalculate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate(i0);
        return;
    }

    /** recalculate(Z)V */
    public static void recalculate$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    i0 = ((api.android.view.View) o0).getHeight();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    i0 = ((api.android.view.View) o0).getWidth();
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateBaseOffsets(arg1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateCurrentOffsets();
                case 4:
                    return;
            }
        }
    }

    /** setCollapsedAndExpandedTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setCollapsedAndExpandedTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor;
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 3:
                    return;
            }
        }
    }

    /** setCollapsedBounds(IIII)V */
    public static void setCollapsedBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    i0 = api.com.google.android.material.internal.CollapsingTextHelper.rectEquals(o0, arg1, arg2, arg3, arg4);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedBounds;
                    ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
                    arg1 = 1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).boundsChanged = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setCollapsedBounds(Landroid/graphics/Rect;)V */
    public static void setCollapsedBounds$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Rect) arg1).left;
        i1 = ((api.android.graphics.Rect) arg1).top;
        i2 = ((api.android.graphics.Rect) arg1).right;
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).setCollapsedBounds(i0, i1, i2, iA1);
        return;
    }

    /** setCollapsedTextAppearance(I)V */
    public static void setCollapsedTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.resources.TextAppearance.$allocate();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    o1 = ((api.android.view.View) o1).getContext();
                    ((api.com.google.android.material.resources.TextAppearance) o0).$init(o1, arg1);
                    oA1 = ((api.com.google.android.material.resources.TextAppearance) o0).getTextColor();
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.resources.TextAppearance) o0).getTextColor();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor = oA1;
                case 2:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).getTextSize());
                    i1 = 0;
                    o1 = null;
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).getTextSize());
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize = Float.intBitsToFloat(arg1);
                case 4:
                    oA1 = ((api.com.google.android.material.resources.TextAppearance) o0).shadowColor;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowColor = oA1;
                case 6:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).shadowDx);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowDx = Float.intBitsToFloat(arg1);
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).shadowDy);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowDy = Float.intBitsToFloat(arg1);
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).shadowRadius);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedShadowRadius = Float.intBitsToFloat(arg1);
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).letterSpacing);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedLetterSpacing = Float.intBitsToFloat(arg1);
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedFontCallback;
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.resources.CancelableFontCallback) oA1).cancel();
                case 8:
                    oA1 = api.com.google.android.material.resources.CancelableFontCallback.$allocate();
                    o1 = api.com.google.android.material.internal.CollapsingTextHelper$1.$allocate();
                    ((api.com.google.android.material.internal.CollapsingTextHelper$1) o1).$init(self);
                    o2 = ((api.com.google.android.material.resources.TextAppearance) o0).getFallbackFont();
                    ((api.com.google.android.material.resources.CancelableFontCallback) oA1).$init(o1, o2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedFontCallback = oA1;
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedFontCallback;
                    ((api.com.google.android.material.resources.TextAppearance) o0).getFontAsync(oA1, o1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                    return;
            }
        }
    }

    /** setCollapsedTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setCollapsedTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextColor = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setCollapsedTextGravity(I)V */
    public static void setCollapsedTextGravity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextGravity;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextGravity = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setCollapsedTextSize(F)V */
    public static void setCollapsedTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).collapsedTextSize = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setCollapsedTypeface(Landroid/graphics/Typeface;)V */
    public static void setCollapsedTypeface(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).setCollapsedTypefaceInternal(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setCurrentOffsetY(I)V */
    public static void setCurrentOffsetY(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).currentOffsetY = arg1;
        return;
    }

    /** setExpandedBounds(IIII)V */
    public static void setExpandedBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    i0 = api.com.google.android.material.internal.CollapsingTextHelper.rectEquals(o0, arg1, arg2, arg3, arg4);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedBounds;
                    ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
                    arg1 = 1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).boundsChanged = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setExpandedBounds(Landroid/graphics/Rect;)V */
    public static void setExpandedBounds$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Rect) arg1).left;
        i1 = ((api.android.graphics.Rect) arg1).top;
        i2 = ((api.android.graphics.Rect) arg1).right;
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).setExpandedBounds(i0, i1, i2, iA1);
        return;
    }

    /** setExpandedLetterSpacing(F)V */
    public static void setExpandedLetterSpacing(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLetterSpacing);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLetterSpacing = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setExpandedTextAppearance(I)V */
    public static void setExpandedTextAppearance(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.resources.TextAppearance.$allocate();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    o1 = ((api.android.view.View) o1).getContext();
                    ((api.com.google.android.material.resources.TextAppearance) o0).$init(o1, arg1);
                    oA1 = ((api.com.google.android.material.resources.TextAppearance) o0).getTextColor();
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.com.google.android.material.resources.TextAppearance) o0).getTextColor();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor = oA1;
                case 2:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).getTextSize());
                    i1 = 0;
                    o1 = null;
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).getTextSize());
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize = Float.intBitsToFloat(arg1);
                case 4:
                    oA1 = ((api.com.google.android.material.resources.TextAppearance) o0).shadowColor;
                    if (oA1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowColor = oA1;
                case 6:
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).shadowDx);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowDx = Float.intBitsToFloat(arg1);
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).shadowDy);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowDy = Float.intBitsToFloat(arg1);
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).shadowRadius);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedShadowRadius = Float.intBitsToFloat(arg1);
                    arg1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) o0).letterSpacing);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedLetterSpacing = Float.intBitsToFloat(arg1);
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFontCallback;
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.google.android.material.resources.CancelableFontCallback) oA1).cancel();
                case 8:
                    oA1 = api.com.google.android.material.resources.CancelableFontCallback.$allocate();
                    o1 = api.com.google.android.material.internal.CollapsingTextHelper$2.$allocate();
                    ((api.com.google.android.material.internal.CollapsingTextHelper$2) o1).$init(self);
                    o2 = ((api.com.google.android.material.resources.TextAppearance) o0).getFallbackFont();
                    ((api.com.google.android.material.resources.CancelableFontCallback) oA1).$init(o1, o2);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFontCallback = oA1;
                    oA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).view;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    o1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFontCallback;
                    ((api.com.google.android.material.resources.TextAppearance) o0).getFontAsync(oA1, o1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                    return;
            }
        }
    }

    /** setExpandedTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setExpandedTextColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextColor = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setExpandedTextGravity(I)V */
    public static void setExpandedTextGravity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextGravity;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextGravity = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setExpandedTextSize(F)V */
    public static void setExpandedTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedTextSize = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setExpandedTypeface(Landroid/graphics/Typeface;)V */
    public static void setExpandedTypeface(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).setExpandedTypefaceInternal(arg1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setExpansionFraction(F)V */
    public static void setExpansionFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0x3f800000;
                    bits1 = Float.floatToRawIntBits(api.androidx.core.math.MathUtils.clamp(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFraction);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).expandedFraction = Float.intBitsToFloat(bits1);
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateCurrentOffsets();
                case 2:
                    return;
            }
        }
    }

    /** setFadeModeEnabled(Z)V */
    public static void setFadeModeEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeEnabled = arg1;
        return;
    }

    /** setFadeModeStartFraction(F)V */
    public static void setFadeModeStartFraction(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeStartFraction = Float.intBitsToFloat(bits1);
        bits1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.CollapsingTextHelper) self).calculateFadeModeThresholdFraction());
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).fadeModeThresholdFraction = Float.intBitsToFloat(bits1);
        return;
    }

    /** setHyphenationFrequency(I)V */
    public static void setHyphenationFrequency(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).hyphenationFrequency = arg1;
        return;
    }

    /** setLineSpacingAdd(F)V */
    public static void setLineSpacingAdd(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).lineSpacingAdd = Float.intBitsToFloat(bits1);
        return;
    }

    /** setLineSpacingMultiplier(F)V */
    public static void setLineSpacingMultiplier(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).lineSpacingMultiplier = Float.intBitsToFloat(bits1);
        return;
    }

    /** setMaxLines(I)V */
    public static void setMaxLines(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).maxLines = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).clearTexture();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 2:
                    return;
            }
        }
    }

    /** setPositionInterpolator(Landroid/animation/TimeInterpolator;)V */
    public static void setPositionInterpolator(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).positionInterpolator = arg1;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
        return;
    }

    /** setRtlTextDirectionHeuristicsEnabled(Z)V */
    public static void setRtlTextDirectionHeuristicsEnabled(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).isRtlTextDirectionHeuristicsEnabled = arg1;
        return;
    }

    /** setState([I)Z */
    public static int setState(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).state = arg1;
                    iA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).isStateful();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** setStaticLayoutBuilderConfigurer(Lcom/google/android/material/internal/StaticLayoutBuilderConfigurer;)V */
    public static void setStaticLayoutBuilderConfigurer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).staticLayoutBuilderConfigurer;
                    if (o0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).staticLayoutBuilderConfigurer = arg1;
                    iA1 = 1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate(iA1);
                case 2:
                    return;
            }
        }
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).text;
                    i0 = api.android.text.TextUtils.$equals(o0, arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).text = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).textToDraw = arg1;
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).clearTexture();
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 3:
                    return;
            }
        }
    }

    /** setTextSizeInterpolator(Landroid/animation/TimeInterpolator;)V */
    public static void setTextSizeInterpolator(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).textSizeInterpolator = arg1;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
        return;
    }

    /** setTitleTextEllipsize(Landroid/text/TextUtils$TruncateAt;)V */
    public static void setTitleTextEllipsize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).titleTextEllipsize = arg1;
        ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
        return;
    }

    /** setTypefaces(Landroid/graphics/Typeface;)V */
    public static void setTypefaces(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).setCollapsedTypefaceInternal(arg1);
                    iA1 = ((api.com.google.android.material.internal.CollapsingTextHelper) self).setExpandedTypefaceInternal(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.android.material.internal.CollapsingTextHelper) self).recalculate();
                case 3:
                    return;
            }
        }
    }
}
