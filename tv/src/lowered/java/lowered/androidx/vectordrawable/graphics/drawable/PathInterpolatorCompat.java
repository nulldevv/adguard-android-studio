package lowered.androidx.vectordrawable.graphics.drawable;

/** androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat */
public final class PathInterpolatorCompat {
    public static final double EPSILON = 0x1.4f8b588e368f1p-17d;
    public static final int MAX_NUM_POINTS = 3000;
    public static final float PRECISION = 0x1.0624de0000000p-9f;
    /** [F */
    public float[] mX;
    /** [F */
    public float[] mY;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).$init(o0, arg1, arg2, arg3);
        return;
    }

    /** <init>(Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.vectordrawable.graphics.drawable.AndroidResources.STYLEABLE_PATH_INTERPOLATOR;
        arg1 = api.androidx.core.content.res.TypedArrayUtils.obtainAttributes(arg1, arg2, arg3, o0);
        ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).parseInterpolatorFromTypeArray(arg1, arg4);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** initCubic(FFFF)V */
    public static void initCubic(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o7 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o7).$init();
        i0 = 0;
        o0 = null;
        ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
        i5 = 0x3f800000;
        i6 = 0x3f800000;
        o0 = o7;
        i1 = bits1;
        i2 = bits2;
        i3 = bits3;
        i4 = bits4;
        ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
        ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).initPath(o7);
        return;
    }

    /** initPath(Landroid/graphics/Path;)V */
    public static void initPath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.PathMeasure.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.PathMeasure) o0).$init(arg1, i1);
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o0).getLength());
                    i2 = 0x3b03126f;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = 1;
                    i2 = i2 + i3;
                    i4 = 3000;
                    i2 = api.java.lang.Math.min(i4, i2);
                    if (i2 <= 0) { block = 17; continue; }
                case 1:
                    o4 = new float[i2];
                    ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX = o4;
                    o4 = new float[i2];
                    ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY = o4;
                    i4 = 2;
                    o4 = new float[i4];
                    i5 = i1;
                case 2:
                    if (i5 >= i2) { block = 4; continue; }
                case 3:
                    i6 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(iA1));
                    i7 = i2 + -1;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i7));
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.PathMeasure) o0).getPosTan(Float.intBitsToFloat(i6), o4, o7);
                    o6 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i7 = Float.floatToRawIntBits(((float[]) o4)[i1]);
                    ((float[]) o6)[i5] = Float.intBitsToFloat(i7);
                    o6 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    i7 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    ((float[]) o6)[i5] = Float.intBitsToFloat(i7);
                    i5 = i5 + 1;
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l6 = 4532020583610935537L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (iA1 > 0) { block = 16; continue; }
                case 5:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (iA1 > 0) { block = 16; continue; }
                case 6:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i4 = i2 + -1;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i4]);
                    i5 = 0x3f800000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i5));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l8), Double.longBitsToDouble(l6));
                    if (iA1 > 0) { block = 16; continue; }
                case 7:
                    arg1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i4]);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i5));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (iA1 > 0) { block = 16; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    i3 = i1;
                case 9:
                    if (i1 >= i2) { block = 13; continue; }
                case 10:
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i5 = i3 + 1;
                    i3 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(iA1));
                    if (iA1 < 0) { block = 12; continue; }
                case 11:
                    ((float[]) o4)[i1] = Float.intBitsToFloat(i3);
                    i1 = i1 + 1;
                    iA1 = i3;
                    i3 = i5;
                    block = 9; continue;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The Path cannot loop back on itself, x :";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i3));
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 13:
                    iA1 = ((api.android.graphics.PathMeasure) o0).nextContour();
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The Path should be continuous, can\'t have 2+ contours";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o4 = "The Path must start at (0,0) and end at (1,1) start: ";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o4 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i1]);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i4));
                    o4 = ",";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    i1 = Float.floatToRawIntBits(((float[]) o5)[i1]);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    o1 = " end:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i2 = i2 - i3;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 17:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The Path has a invalid length ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(iA1));
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** initQuad(FF)V */
    public static void initQuad(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.android.graphics.Path) o0).moveTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
        i1 = 0x3f800000;
        ((api.android.graphics.Path) o0).quadTo(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
        ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).initPath(o0);
        return;
    }

    /** parseInterpolatorFromTypeArray(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void parseInterpolatorFromTypeArray(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pathData";
                    i1 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg2, o0);
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i1 = 4;
                    arg1 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(arg1, arg2, o0, i1);
                    arg2 = api.androidx.core.graphics.PathParser.createPathFromPathData(arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).initPath(arg2);
                    block = 10; continue;
                case 3:
                    arg2 = api.android.view.InflateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The path is null, which is created from ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.android.view.InflateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    o0 = "controlX1";
                    i1 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg2, o0);
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    o1 = "controlY1";
                    i2 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg2, o1);
                    if (i2 == 0) { block = 12; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o0, i2, Float.intBitsToFloat(i3)));
                    i2 = 1;
                    i1 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o1, i2, Float.intBitsToFloat(i3)));
                    o2 = "controlX2";
                    i4 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg2, o2);
                    o5 = "controlY2";
                    i6 = api.androidx.core.content.res.TypedArrayUtils.hasAttribute(arg2, o5);
                    if (i4 != i6) { block = 11; continue; }
                case 7:
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).initQuad(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 10; continue;
                case 9:
                    i4 = 2;
                    i2 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i4, Float.intBitsToFloat(i3)));
                    i4 = 3;
                    iA1 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o5, i4, Float.intBitsToFloat(i3)));
                    ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).initCubic(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                case 10:
                    return;
                case 11:
                    arg1 = api.android.view.InflateException.$allocate();
                    arg2 = "pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.";
                    ((api.android.view.InflateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.android.view.InflateException.$allocate();
                    arg2 = "pathInterpolator requires the controlY1 attribute";
                    ((api.android.view.InflateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.android.view.InflateException.$allocate();
                    arg2 = "pathInterpolator requires the controlX1 attribute";
                    ((api.android.view.InflateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getInterpolation(F)F */
    public static float getInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    i1 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 1;
                    i1 = i1 - i2;
                    i3 = 0;
                    o3 = null;
                case 5:
                    i4 = i1 - i3;
                    if (i4 <= i2) { block = 9; continue; }
                case 6:
                    i4 = i3 + i1;
                    i4 = i4 / 2;
                    o5 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i4]);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i5));
                    if (i5 >= 0) { block = 8; continue; }
                case 7:
                    i1 = i4;
                    block = 5; continue;
                case 8:
                    i3 = i4;
                    block = 5; continue;
                case 9:
                    o2 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mX;
                    i4 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    bits1 = Float.floatToRawIntBits(((float[]) oA1)[i3]);
                    return Float.intBitsToFloat(bits1);
                case 11:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i4));
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat) self).mY;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i3]);
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i2);
            }
        }
    }
}
