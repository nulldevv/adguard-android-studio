package lowered.com.google.android.material.internal;

/** StaticLayoutBuilderCompat.java (com.google.android.material.internal.StaticLayoutBuilderCompat) */
public final class StaticLayoutBuilderCompat {
    public static final int DEFAULT_HYPHENATION_FREQUENCY = 0;
    public static final float DEFAULT_LINE_SPACING_ADD = 0x0.0p+0f;
    public static final float DEFAULT_LINE_SPACING_MULTIPLIER = 0x1.0000000000000p+0f;
    public static final String TEXT_DIRS_CLASS = "android.text.TextDirectionHeuristics";
    public static final String TEXT_DIR_CLASS = "android.text.TextDirectionHeuristic";
    public static final String TEXT_DIR_CLASS_LTR = "LTR";
    public static final String TEXT_DIR_CLASS_RTL = "RTL";
    /** Ljava/lang/reflect/Constructor; */
    public static Object constructor;
    public static boolean initialized;
    /** Ljava/lang/Object; */
    public static Object textDirection;
    /** Landroid/text/Layout$Alignment; */
    public Object alignment;
    /** Landroid/text/TextUtils$TruncateAt; */
    public Object ellipsize;
    public int end;
    public int hyphenationFrequency;
    public boolean includePad;
    public boolean isRtl;
    public float lineSpacingAdd;
    public float lineSpacingMultiplier;
    public int maxLines;
    /** Landroid/text/TextPaint; */
    public Object paint;
    /** Ljava/lang/CharSequence; */
    public Object source;
    public int start;
    /** Lcom/google/android/material/internal/StaticLayoutBuilderConfigurer; */
    public Object staticLayoutBuilderConfigurer;
    public int width;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.com.google.android.material.internal.StaticLayoutBuilderCompat.DEFAULT_HYPHENATION_FREQUENCY = i0;
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).source = arg1;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).paint = arg2;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).width = arg3;
        iA2 = 0;
        arg2 = null;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).start = iA2;
        iA1 = ((api.java.lang.CharSequence) arg1).length();
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).end = iA1;
        arg1 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).alignment = arg1;
        iA1 = 0x7fffffff;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).maxLines = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingAdd = Float.intBitsToFloat(iA1);
        iA1 = 0x3f800000;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingMultiplier = Float.intBitsToFloat(iA1);
        iA1 = api.com.google.android.material.internal.StaticLayoutBuilderCompat.DEFAULT_HYPHENATION_FREQUENCY;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).hyphenationFrequency = iA1;
        iA1 = 1;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).includePad = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).ellipsize = arg1;
        return;
    }

    /** createConstructorWithReflection()V */
    public static void createConstructorWithReflection(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.internal.StaticLayoutBuilderCompat.initialized;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        i0 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).isRtl;
                        i1 = 1;
                        o8 = api.android.text.TextDirectionHeuristic.class;
                        if (i0 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.android.text.TextDirectionHeuristics.RTL;
                        block = 6; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = api.android.text.TextDirectionHeuristics.LTR;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        api.com.google.android.material.internal.StaticLayoutBuilderCompat.textDirection = o0;
                        o2 = api.java.lang.CharSequence.class;
                        o14 = api.java.lang.Integer.TYPE;
                        o5 = api.android.text.TextPaint.class;
                        o7 = api.android.text.Layout$Alignment.class;
                        o10 = api.java.lang.Float.TYPE;
                        o11 = api.java.lang.Boolean.TYPE;
                        o12 = api.android.text.TextUtils$TruncateAt.class;
                        o3 = o14;
                        o4 = o14;
                        o6 = o14;
                        o9 = o10;
                        o13 = o14;
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8, (api.java.lang.Class) o9, (api.java.lang.Class) o10, (api.java.lang.Class) o11, (api.java.lang.Class) o12, (api.java.lang.Class) o13, (api.java.lang.Class) o14};
                        o2 = api.android.text.StaticLayout.class;
                        o0 = ((api.java.lang.Class) o2).getDeclaredConstructor(o0);
                        api.com.google.android.material.internal.StaticLayoutBuilderCompat.constructor = o0;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                        api.com.google.android.material.internal.StaticLayoutBuilderCompat.initialized = i1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    return;
                case 8:
                    o1 = api.com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException.$allocate();
                    ((api.com.google.android.material.internal.StaticLayoutBuilderCompat$StaticLayoutBuilderCompatException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** obtain(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object obtain(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.internal.StaticLayoutBuilderCompat.$allocate();
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** build()Landroid/text/StaticLayout; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).source;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                    ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).source = o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).width;
                    i0 = api.java.lang.Math.max(i0, i1);
                    o1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).source;
                    i2 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).maxLines;
                    i3 = 1;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).paint;
                    i4 = Float.floatToRawIntBits((float) i0);
                    o5 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).ellipsize;
                    o1 = api.android.text.TextUtils.ellipsize(o1, o2, Float.intBitsToFloat(i4), o5);
                case 4:
                    i2 = ((api.java.lang.CharSequence) o1).length();
                    i4 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).end;
                    i2 = api.java.lang.Math.min(i2, i4);
                    ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).end = i2;
                    i4 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).isRtl;
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    i4 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).maxLines;
                    if (i4 != i3) { block = 7; continue; }
                case 6:
                    o4 = api.android.text.Layout$Alignment.ALIGN_OPPOSITE;
                    ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).alignment = o4;
                case 7:
                    i4 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).start;
                    o5 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).paint;
                    o0 = api.android.text.StaticLayout$Builder.obtain(o1, i4, i2, o5, i0);
                    o1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).alignment;
                    ((api.android.text.StaticLayout$Builder) o0).setAlignment(o1);
                    i1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).includePad;
                    ((api.android.text.StaticLayout$Builder) o0).setIncludePad(i1);
                    i1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).isRtl;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.android.text.TextDirectionHeuristics.RTL;
                    block = 10; continue;
                case 9:
                    o1 = api.android.text.TextDirectionHeuristics.LTR;
                case 10:
                    ((api.android.text.StaticLayout$Builder) o0).setTextDirection(o1);
                    o1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).ellipsize;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    ((api.android.text.StaticLayout$Builder) o0).setEllipsize(o1);
                case 12:
                    i1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).maxLines;
                    ((api.android.text.StaticLayout$Builder) o0).setMaxLines(i1);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingAdd);
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingMultiplier);
                    i4 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingMultiplier);
                    ((api.android.text.StaticLayout$Builder) o0).setLineSpacing(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                case 15:
                    i1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).maxLines;
                    if (i1 <= i3) { block = 17; continue; }
                case 16:
                    i1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).hyphenationFrequency;
                    ((api.android.text.StaticLayout$Builder) o0).setHyphenationFrequency(i1);
                case 17:
                    o1 = ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).staticLayoutBuilderConfigurer;
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    ((api.com.google.android.material.internal.StaticLayoutBuilderConfigurer) o1).configure(o0);
                case 19:
                    o0 = ((api.android.text.StaticLayout$Builder) o0).build();
                    return o0;
            }
        }
    }

    /** setAlignment(Landroid/text/Layout$Alignment;)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setAlignment(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).alignment = arg1;
        return self;
    }

    /** setEllipsize(Landroid/text/TextUtils$TruncateAt;)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setEllipsize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).ellipsize = arg1;
        return self;
    }

    /** setEnd(I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setEnd(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).end = arg1;
        return self;
    }

    /** setHyphenationFrequency(I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setHyphenationFrequency(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).hyphenationFrequency = arg1;
        return self;
    }

    /** setIncludePad(Z)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setIncludePad(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).includePad = arg1;
        return self;
    }

    /** setIsRtl(Z)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setIsRtl(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).isRtl = arg1;
        return self;
    }

    /** setLineSpacing(FF)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setLineSpacing(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingAdd = Float.intBitsToFloat(bits1);
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).lineSpacingMultiplier = Float.intBitsToFloat(bits2);
        return self;
    }

    /** setMaxLines(I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setMaxLines(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).maxLines = arg1;
        return self;
    }

    /** setStart(I)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setStart(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).start = arg1;
        return self;
    }

    /** setStaticLayoutBuilderConfigurer(Lcom/google/android/material/internal/StaticLayoutBuilderConfigurer;)Lcom/google/android/material/internal/StaticLayoutBuilderCompat; */
    public static Object setStaticLayoutBuilderConfigurer(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.internal.StaticLayoutBuilderCompat) self).staticLayoutBuilderConfigurer = arg1;
        return self;
    }
}
