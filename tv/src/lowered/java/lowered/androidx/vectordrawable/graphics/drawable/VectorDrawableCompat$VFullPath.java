package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath */
public final class VectorDrawableCompat$VFullPath {
    public float mFillAlpha;
    /** Landroidx/core/content/res/ComplexColorCompat; */
    public Object mFillColor;
    public float mStrokeAlpha;
    /** Landroidx/core/content/res/ComplexColorCompat; */
    public Object mStrokeColor;
    /** Landroid/graphics/Paint$Cap; */
    public Object mStrokeLineCap;
    /** Landroid/graphics/Paint$Join; */
    public Object mStrokeLineJoin;
    public float mStrokeMiterlimit;
    public float mStrokeWidth;
    /** [I */
    public int[] mThemeAttrs;
    public float mTrimPathEnd;
    public float mTrimPathOffset;
    public float mTrimPathStart;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth = Float.intBitsToFloat(i0);
        i1 = 0x3f800000;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart = Float.intBitsToFloat(i0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset = Float.intBitsToFloat(i0);
        o0 = api.android.graphics.Paint$Cap.BUTT;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineCap = o0;
        o0 = api.android.graphics.Paint$Join.MITER;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineJoin = o0;
        i0 = 0x40800000;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeMiterlimit = Float.intBitsToFloat(i0);
        return;
    }

    /** <init>(Landroidx/vectordrawable/graphics/drawable/VectorDrawableCompat$VFullPath;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).$init(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth = Float.intBitsToFloat(i0);
        i1 = 0x3f800000;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart = Float.intBitsToFloat(i0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd = Float.intBitsToFloat(i1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset = Float.intBitsToFloat(i0);
        o0 = api.android.graphics.Paint$Cap.BUTT;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineCap = o0;
        o0 = api.android.graphics.Paint$Join.MITER;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineJoin = o0;
        i0 = 0x40800000;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeMiterlimit = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mThemeAttrs;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mThemeAttrs = o0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mStrokeColor;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeColor = o0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mStrokeWidth);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mStrokeAlpha);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mFillColor;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillColor = o0;
        i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) arg1).mFillRule;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mFillRule = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mFillAlpha);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mTrimPathStart);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mTrimPathEnd);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mTrimPathOffset);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mStrokeLineCap;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineCap = o0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mStrokeLineJoin;
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineJoin = o0;
        iA1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) arg1).mStrokeMiterlimit);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeMiterlimit = Float.intBitsToFloat(iA1);
        return;
    }

    /** getStrokeLineCap(ILandroid/graphics/Paint$Cap;)Landroid/graphics/Paint$Cap; */
    public static Object getStrokeLineCap(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    oA1 = api.android.graphics.Paint$Cap.SQUARE;
                    return oA1;
                case 5:
                    oA1 = api.android.graphics.Paint$Cap.ROUND;
                    return oA1;
                case 6:
                    oA1 = api.android.graphics.Paint$Cap.BUTT;
                    return oA1;
            }
        }
    }

    /** getStrokeLineJoin(ILandroid/graphics/Paint$Join;)Landroid/graphics/Paint$Join; */
    public static Object getStrokeLineJoin(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    oA1 = api.android.graphics.Paint$Join.BEVEL;
                    return oA1;
                case 5:
                    oA1 = api.android.graphics.Paint$Join.ROUND;
                    return oA1;
                case 6:
                    oA1 = api.android.graphics.Paint$Join.MITER;
                    return oA1;
            }
        }
    }

    /** updateStateFromTypedArray(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Landroid/content/res/Resources$Theme;)V */
    public static void updateStateFromTypedArray(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mThemeAttrs = o0;
                    o0 = "pathData";
                    i0 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg2, o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.android.content.res.TypedArray) arg1).getString(i0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mPathName = o0;
                case 4:
                    i0 = 2;
                    o0 = ((api.android.content.res.TypedArray) arg1).getString(i0);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.core.graphics.PathParser.createNodesFromPathData(o0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mNodes = o0;
                case 6:
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    o4 = "fillColor";
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o0 = api.androidx.core.content.res.TypedArrayUtils.getNamedComplexColor(o1, o2, o3, o4, i5, i6);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillColor = o0;
                    i0 = 12;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha);
                    o2 = "fillAlpha";
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha = Float.intBitsToFloat(i0);
                    o0 = "strokeLineCap";
                    i1 = 8;
                    i2 = -1;
                    i0 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg1, arg2, o0, i1, i2);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineCap;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).getStrokeLineCap(i0, o1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineCap = o0;
                    o0 = "strokeLineJoin";
                    i1 = 9;
                    i0 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg1, arg2, o0, i1, i2);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineJoin;
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).getStrokeLineJoin(i0, o1);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeLineJoin = o0;
                    i0 = 10;
                    i1 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeMiterlimit);
                    o2 = "strokeMiterLimit";
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i0, Float.intBitsToFloat(i1)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeMiterlimit = Float.intBitsToFloat(i0);
                    i5 = 3;
                    o4 = "strokeColor";
                    o1 = arg1;
                    o2 = arg2;
                    arg3 = api.androidx.core.content.res.TypedArrayUtils.getNamedComplexColor(o1, o2, o3, o4, i5, i6);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeColor = arg3;
                    iA3 = 11;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha);
                    o1 = "strokeAlpha";
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o1, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha = Float.intBitsToFloat(iA3);
                    iA3 = 4;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth);
                    o1 = "strokeWidth";
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o1, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth = Float.intBitsToFloat(iA3);
                    iA3 = 6;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd);
                    o1 = "trimPathEnd";
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o1, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd = Float.intBitsToFloat(iA3);
                    iA3 = 7;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset);
                    o1 = "trimPathOffset";
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o1, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset = Float.intBitsToFloat(iA3);
                    iA3 = 5;
                    i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart);
                    o1 = "trimPathStart";
                    iA3 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o1, iA3, Float.intBitsToFloat(i0)));
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart = Float.intBitsToFloat(iA3);
                    iA3 = 13;
                    i0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mFillRule;
                    o1 = "fillType";
                    iA1 = api.androidx.core.content.res.TypedArrayUtils.getNamedInt(arg1, arg2, o1, iA3, i0);
                    ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPath) self).mFillRule = iA1;
                    return;
            }
        }
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        return;
    }

    /** canApplyTheme()Z */
    public static int canApplyTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mThemeAttrs;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getFillAlpha()F */
    public static float getFillAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha);
        return Float.intBitsToFloat(i0);
    }

    /** getFillColor()I */
    public static int getFillColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillColor;
        i0 = ((api.androidx.core.content.res.ComplexColorCompat) o0).getColor();
        return i0;
    }

    /** getStrokeAlpha()F */
    public static float getStrokeAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha);
        return Float.intBitsToFloat(i0);
    }

    /** getStrokeColor()I */
    public static int getStrokeColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeColor;
        i0 = ((api.androidx.core.content.res.ComplexColorCompat) o0).getColor();
        return i0;
    }

    /** getStrokeWidth()F */
    public static float getStrokeWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth);
        return Float.intBitsToFloat(i0);
    }

    /** getTrimPathEnd()F */
    public static float getTrimPathEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd);
        return Float.intBitsToFloat(i0);
    }

    /** getTrimPathOffset()F */
    public static float getTrimPathOffset(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset);
        return Float.intBitsToFloat(i0);
    }

    /** getTrimPathStart()F */
    public static float getTrimPathStart(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart);
        return Float.intBitsToFloat(i0);
    }

    /** inflate(Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void inflate(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_VECTOR_DRAWABLE_PATH;
        arg1 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg3, arg2, o0);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).updateStateFromTypedArray(arg1, arg4, arg3);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillColor;
                    i0 = ((api.androidx.core.content.res.ComplexColorCompat) o0).isStateful();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeColor;
                    i0 = ((api.androidx.core.content.res.ComplexColorCompat) o0).isStateful();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** onStateChanged([I)Z */
    public static int onStateChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillColor;
        i0 = ((api.androidx.core.content.res.ComplexColorCompat) o0).onStateChanged(arg1);
        o1 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeColor;
        iA1 = ((api.androidx.core.content.res.ComplexColorCompat) o1).onStateChanged(arg1);
        iA1 = iA1 | i0;
        return iA1;
    }

    /** setFillAlpha(F)V */
    public static void setFillAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillAlpha = Float.intBitsToFloat(bits1);
        return;
    }

    /** setFillColor(I)V */
    public static void setFillColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mFillColor;
        ((api.androidx.core.content.res.ComplexColorCompat) o0).setColor(arg1);
        return;
    }

    /** setStrokeAlpha(F)V */
    public static void setStrokeAlpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeAlpha = Float.intBitsToFloat(bits1);
        return;
    }

    /** setStrokeColor(I)V */
    public static void setStrokeColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeColor;
        ((api.androidx.core.content.res.ComplexColorCompat) o0).setColor(arg1);
        return;
    }

    /** setStrokeWidth(F)V */
    public static void setStrokeWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mStrokeWidth = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTrimPathEnd(F)V */
    public static void setTrimPathEnd(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathEnd = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTrimPathOffset(F)V */
    public static void setTrimPathOffset(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathOffset = Float.intBitsToFloat(bits1);
        return;
    }

    /** setTrimPathStart(F)V */
    public static void setTrimPathStart(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VFullPath) self).mTrimPathStart = Float.intBitsToFloat(bits1);
        return;
    }
}
