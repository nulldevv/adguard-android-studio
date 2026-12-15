package lowered.com.google.android.material.resources;

/** TextAppearance.java (com.google.android.material.resources.TextAppearance) */
public final class TextAppearance {
    public static final String TAG = "TextAppearance";
    public static final int TYPEFACE_MONOSPACE = 3;
    public static final int TYPEFACE_SANS = 1;
    public static final int TYPEFACE_SERIF = 2;
    /** Landroid/graphics/Typeface; */
    public Object font;
    public String fontFamily;
    public int fontFamilyResourceId;
    public boolean fontResolved;
    public boolean hasLetterSpacing;
    public float letterSpacing;
    /** Landroid/content/res/ColorStateList; */
    public Object shadowColor;
    public float shadowDx;
    public float shadowDy;
    public float shadowRadius;
    public boolean textAllCaps;
    /** Landroid/content/res/ColorStateList; */
    public Object textColor;
    /** Landroid/content/res/ColorStateList; */
    public Object textColorHint;
    /** Landroid/content/res/ColorStateList; */
    public Object textColorLink;
    public float textSize;
    public int textStyle;
    public int typeface;

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.resources.TextAppearance) self).fontResolved = i0;
        o1 = api.com.google.android.material.R$styleable.TextAppearance;
        o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1);
        i2 = api.com.google.android.material.R$styleable.TextAppearance_android_textSize;
        i3 = 0;
        o3 = null;
        i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o1).getDimension(i2, Float.intBitsToFloat(i3)));
        ((api.com.google.android.material.resources.TextAppearance) self).setTextSize(Float.intBitsToFloat(i2));
        i2 = api.com.google.android.material.R$styleable.TextAppearance_android_textColor;
        o2 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o1, i2);
        ((api.com.google.android.material.resources.TextAppearance) self).setTextColor(o2);
        i2 = api.com.google.android.material.R$styleable.TextAppearance_android_textColorHint;
        o2 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o1, i2);
        ((api.com.google.android.material.resources.TextAppearance) self).textColorHint = o2;
        i2 = api.com.google.android.material.R$styleable.TextAppearance_android_textColorLink;
        o2 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o1, i2);
        ((api.com.google.android.material.resources.TextAppearance) self).textColorLink = o2;
        i2 = api.com.google.android.material.R$styleable.TextAppearance_android_textStyle;
        i2 = ((api.android.content.res.TypedArray) o1).getInt(i2, i0);
        ((api.com.google.android.material.resources.TextAppearance) self).textStyle = i2;
        i2 = api.com.google.android.material.R$styleable.TextAppearance_android_typeface;
        i4 = 1;
        i2 = ((api.android.content.res.TypedArray) o1).getInt(i2, i4);
        ((api.com.google.android.material.resources.TextAppearance) self).typeface = i2;
        i2 = api.com.google.android.material.R$styleable.TextAppearance_fontFamily;
        i4 = api.com.google.android.material.R$styleable.TextAppearance_android_fontFamily;
        i2 = api.com.google.android.material.resources.MaterialResources.getIndexWithValue(o1, i2, i4);
        i4 = ((api.android.content.res.TypedArray) o1).getResourceId(i2, i0);
        ((api.com.google.android.material.resources.TextAppearance) self).fontFamilyResourceId = i4;
        o2 = ((api.android.content.res.TypedArray) o1).getString(i2);
        ((api.com.google.android.material.resources.TextAppearance) self).fontFamily = o2;
        i2 = api.com.google.android.material.R$styleable.TextAppearance_textAllCaps;
        i0 = ((api.android.content.res.TypedArray) o1).getBoolean(i2, i0);
        ((api.com.google.android.material.resources.TextAppearance) self).textAllCaps = i0;
        i0 = api.com.google.android.material.R$styleable.TextAppearance_android_shadowColor;
        o0 = api.com.google.android.material.resources.MaterialResources.getColorStateList(arg1, o1, i0);
        ((api.com.google.android.material.resources.TextAppearance) self).shadowColor = o0;
        i0 = api.com.google.android.material.R$styleable.TextAppearance_android_shadowDx;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o1).getFloat(i0, Float.intBitsToFloat(i3)));
        ((api.com.google.android.material.resources.TextAppearance) self).shadowDx = Float.intBitsToFloat(i0);
        i0 = api.com.google.android.material.R$styleable.TextAppearance_android_shadowDy;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o1).getFloat(i0, Float.intBitsToFloat(i3)));
        ((api.com.google.android.material.resources.TextAppearance) self).shadowDy = Float.intBitsToFloat(i0);
        i0 = api.com.google.android.material.R$styleable.TextAppearance_android_shadowRadius;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o1).getFloat(i0, Float.intBitsToFloat(i3)));
        ((api.com.google.android.material.resources.TextAppearance) self).shadowRadius = Float.intBitsToFloat(i0);
        ((api.android.content.res.TypedArray) o1).recycle();
        o0 = api.com.google.android.material.R$styleable.MaterialTextAppearance;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        arg2 = api.com.google.android.material.R$styleable.MaterialTextAppearance_android_letterSpacing;
        arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
        ((api.com.google.android.material.resources.TextAppearance) self).hasLetterSpacing = arg2;
        arg2 = api.com.google.android.material.R$styleable.MaterialTextAppearance_android_letterSpacing;
        arg2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(arg2, Float.intBitsToFloat(i3)));
        ((api.com.google.android.material.resources.TextAppearance) self).letterSpacing = Float.intBitsToFloat(arg2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** access$000(Lcom/google/android/material/resources/TextAppearance;)Landroid/graphics/Typeface; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.resources.TextAppearance) arg1).font;
        return arg1;
    }

    /** access$002(Lcom/google/android/material/resources/TextAppearance;Landroid/graphics/Typeface;)Landroid/graphics/Typeface; */
    public static Object access$002(Object arg1, Object arg2) throws Throwable {
        ((api.com.google.android.material.resources.TextAppearance) arg1).font = arg2;
        return arg2;
    }

    /** access$102(Lcom/google/android/material/resources/TextAppearance;Z)Z */
    public static int access$102(Object arg1, int arg2) throws Throwable {
        ((api.com.google.android.material.resources.TextAppearance) arg1).fontResolved = arg2;
        return arg2;
    }

    /** createFallbackFont()V */
    public static void createFallbackFont(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.resources.TextAppearance) self).font;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.resources.TextAppearance) self).fontFamily;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.google.android.material.resources.TextAppearance) self).textStyle;
                    o0 = api.android.graphics.Typeface.create$2(o0, i1);
                    ((api.com.google.android.material.resources.TextAppearance) self).font = o0;
                case 3:
                    o0 = ((api.com.google.android.material.resources.TextAppearance) self).font;
                    if (o0 != null) { block = 12; continue; }
                case 4:
                    i0 = ((api.com.google.android.material.resources.TextAppearance) self).typeface;
                    i1 = 1;
                    if (i0 == i1) { block = 10; continue; }
                case 5:
                    i1 = 2;
                    if (i0 == i1) { block = 9; continue; }
                case 6:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    o0 = api.android.graphics.Typeface.DEFAULT;
                    ((api.com.google.android.material.resources.TextAppearance) self).font = o0;
                    block = 11; continue;
                case 8:
                    o0 = api.android.graphics.Typeface.MONOSPACE;
                    ((api.com.google.android.material.resources.TextAppearance) self).font = o0;
                    block = 11; continue;
                case 9:
                    o0 = api.android.graphics.Typeface.SERIF;
                    ((api.com.google.android.material.resources.TextAppearance) self).font = o0;
                    block = 11; continue;
                case 10:
                    o0 = api.android.graphics.Typeface.SANS_SERIF;
                    ((api.com.google.android.material.resources.TextAppearance) self).font = o0;
                case 11:
                    o0 = ((api.com.google.android.material.resources.TextAppearance) self).font;
                    i1 = ((api.com.google.android.material.resources.TextAppearance) self).textStyle;
                    o0 = api.android.graphics.Typeface.create(o0, i1);
                    ((api.com.google.android.material.resources.TextAppearance) self).font = o0;
                case 12:
                    return;
            }
        }
    }

    /** shouldLoadFontSynchronously(Landroid/content/Context;)Z */
    public static int shouldLoadFontSynchronously(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.resources.TextAppearanceConfig.shouldLoadFontSynchronously();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.com.google.android.material.resources.TextAppearance) self).fontFamilyResourceId;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.content.res.ResourcesCompat.getCachedFont(arg1, i0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    return i1;
            }
        }
    }

    /** getFallbackFont()Landroid/graphics/Typeface; */
    public static Object getFallbackFont(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.google.android.material.resources.TextAppearance) self).createFallbackFont();
        o0 = ((api.com.google.android.material.resources.TextAppearance) self).font;
        return o0;
    }

    /** getFont(Landroid/content/Context;)Landroid/graphics/Typeface; */
    public static Object getFont(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.resources.TextAppearance) self).fontResolved;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.resources.TextAppearance) self).font;
                    return arg1;
                case 2:
                    i0 = ((api.android.content.Context) arg1).isRestricted();
                    if (i0 != 0) { block = 7; continue; }
                case 3:
                    try {
                        i0 = ((api.com.google.android.material.resources.TextAppearance) self).fontFamilyResourceId;
                        arg1 = api.androidx.core.content.res.ResourcesCompat.getFont(arg1, i0);
                        ((api.com.google.android.material.resources.TextAppearance) self).font = arg1;
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.com.google.android.material.resources.TextAppearance) self).textStyle;
                        arg1 = api.android.graphics.Typeface.create(arg1, i0);
                        ((api.com.google.android.material.resources.TextAppearance) self).font = arg1;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error loading font ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.google.android.material.resources.TextAppearance) self).fontFamily;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "TextAppearance";
                    api.android.util.Log.d(o1, o0, arg1);
                case 7:
                    ((api.com.google.android.material.resources.TextAppearance) self).createFallbackFont();
                    iA1 = 1;
                    ((api.com.google.android.material.resources.TextAppearance) self).fontResolved = iA1;
                    arg1 = ((api.com.google.android.material.resources.TextAppearance) self).font;
                    return arg1;
            }
        }
    }

    /** getFontAsync(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/TextAppearanceFontCallback;)V */
    public static void getFontAsync(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.resources.TextAppearance) self).getFallbackFont();
        ((api.com.google.android.material.resources.TextAppearance) self).updateTextPaintMeasureState(arg1, arg2, o0);
        o0 = api.com.google.android.material.resources.TextAppearance$2.$allocate();
        ((api.com.google.android.material.resources.TextAppearance$2) o0).$init(self, arg1, arg2, arg3);
        ((api.com.google.android.material.resources.TextAppearance) self).getFontAsync(arg1, o0);
        return;
    }

    /** getFontAsync(Landroid/content/Context;Lcom/google/android/material/resources/TextAppearanceFontCallback;)V */
    public static void getFontAsync$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.resources.TextAppearance) self).shouldLoadFontSynchronously(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.resources.TextAppearance) self).getFont(arg1);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.resources.TextAppearance) self).createFallbackFont();
                case 3:
                    i0 = ((api.com.google.android.material.resources.TextAppearance) self).fontFamilyResourceId;
                    i1 = 1;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.resources.TextAppearance) self).fontResolved = i1;
                case 5:
                    i2 = ((api.com.google.android.material.resources.TextAppearance) self).fontResolved;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.google.android.material.resources.TextAppearance) self).font;
                    ((api.com.google.android.material.resources.TextAppearanceFontCallback) arg2).onFontRetrieved(arg1, i1);
                    return;
                case 7:
                    try {
                        o2 = api.com.google.android.material.resources.TextAppearance$1.$allocate();
                        ((api.com.google.android.material.resources.TextAppearance$1) o2).$init(self, arg2);
                        i3 = 0;
                        o3 = null;
                        api.androidx.core.content.res.ResourcesCompat.getFont(arg1, i0, o2, o3);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = caughtError;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Error loading font ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.com.google.android.material.resources.TextAppearance) self).fontFamily;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = "TextAppearance";
                    api.android.util.Log.d(o2, o0, arg1);
                    ((api.com.google.android.material.resources.TextAppearance) self).fontResolved = i1;
                    iA1 = -3;
                    ((api.com.google.android.material.resources.TextAppearanceFontCallback) arg2).onFontRetrievalFailed(iA1);
                    block = 11; continue;
                case 10:
                    ((api.com.google.android.material.resources.TextAppearance) self).fontResolved = i1;
                    ((api.com.google.android.material.resources.TextAppearanceFontCallback) arg2).onFontRetrievalFailed(i1);
                case 11:
                    return;
            }
        }
    }

    /** getTextColor()Landroid/content/res/ColorStateList; */
    public static Object getTextColor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.resources.TextAppearance) self).textColor;
        return o0;
    }

    /** getTextSize()F */
    public static float getTextSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) self).textSize);
        return Float.intBitsToFloat(i0);
    }

    /** setTextColor(Landroid/content/res/ColorStateList;)V */
    public static void setTextColor(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.resources.TextAppearance) self).textColor = arg1;
        return;
    }

    /** setTextSize(F)V */
    public static void setTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.resources.TextAppearance) self).textSize = Float.intBitsToFloat(bits1);
        return;
    }

    /** updateDrawState(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/TextAppearanceFontCallback;)V */
    public static void updateDrawState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.resources.TextAppearance) self).updateMeasureState(arg1, arg2, arg3);
                    arg1 = ((api.com.google.android.material.resources.TextAppearance) self).textColor;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.android.text.TextPaint) arg2).drawableState;
                    i0 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    iA1 = ((api.android.content.res.ColorStateList) arg1).getColorForState(arg3, i0);
                    block = 3; continue;
                case 2:
                    iA1 = -16777216;
                case 3:
                    ((api.android.graphics.Paint) arg2).setColor(iA1);
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) self).shadowRadius);
                    iA3 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) self).shadowDx);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) self).shadowDy);
                    o1 = ((api.com.google.android.material.resources.TextAppearance) self).shadowColor;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.android.text.TextPaint) arg2).drawableState;
                    i3 = ((api.android.content.res.ColorStateList) o1).getDefaultColor();
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(o2, i3);
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    ((api.android.graphics.Paint) arg2).setShadowLayer(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3), Float.intBitsToFloat(i0), i1);
                    return;
            }
        }
    }

    /** updateMeasureState(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/resources/TextAppearanceFontCallback;)V */
    public static void updateMeasureState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.resources.TextAppearance) self).shouldLoadFontSynchronously(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.google.android.material.resources.TextAppearance) self).getFont(arg1);
                    ((api.com.google.android.material.resources.TextAppearance) self).updateTextPaintMeasureState(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.resources.TextAppearance) self).getFontAsync(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** updateTextPaintMeasureState(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V */
    public static void updateTextPaintMeasureState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.resources.TypefaceUtils.maybeCopyWithFontWeightAdjustment$2(arg1, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg3 = arg1;
                case 2:
                    ((api.android.graphics.Paint) arg2).setTypeface(arg3);
                    iA1 = ((api.com.google.android.material.resources.TextAppearance) self).textStyle;
                    iA3 = ((api.android.graphics.Typeface) arg3).getStyle();
                    iA3 = ~iA3;
                    iA1 = iA1 & iA3;
                    iA3 = iA1 & 1;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    iA3 = 1;
                    block = 5; continue;
                case 4:
                    iA3 = 0;
                    arg3 = null;
                case 5:
                    ((api.android.graphics.Paint) arg2).setFakeBoldText(iA3);
                    iA1 = iA1 & 2;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = -1098907648;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    ((api.android.graphics.Paint) arg2).setTextSkewX(Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) self).textSize);
                    ((api.android.graphics.Paint) arg2).setTextSize(Float.intBitsToFloat(iA1));
                    iA1 = ((api.com.google.android.material.resources.TextAppearance) self).hasLetterSpacing;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.resources.TextAppearance) self).letterSpacing);
                    ((api.android.graphics.Paint) arg2).setLetterSpacing(Float.intBitsToFloat(iA1));
                case 10:
                    return;
            }
        }
    }
}
