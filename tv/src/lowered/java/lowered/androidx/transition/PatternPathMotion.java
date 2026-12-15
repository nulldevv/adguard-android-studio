package lowered.androidx.transition;

/** PatternPathMotion.java (androidx.transition.PatternPathMotion) */
public final class PatternPathMotion {
    /** Landroid/graphics/Path; */
    public Object mOriginalPatternPath;
    /** Landroid/graphics/Path; */
    public Object mPatternPath;
    /** Landroid/graphics/Matrix; */
    public Object mTempMatrix;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        ((api.androidx.transition.PathMotion) self).$init();
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.androidx.transition.PatternPathMotion) self).mPatternPath = o0;
        o1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o1).$init();
        ((api.androidx.transition.PatternPathMotion) self).mTempMatrix = o1;
        i1 = 0x3f800000;
        i2 = 0;
        o2 = null;
        ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
        ((api.androidx.transition.PatternPathMotion) self).mOriginalPatternPath = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.transition.PathMotion) self).$init();
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.androidx.transition.PatternPathMotion) self).mPatternPath = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.androidx.transition.PatternPathMotion) self).mTempMatrix = o0;
                    o0 = api.androidx.transition.Styleable.PATTERN_PATH_MOTION;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                case 1:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.org.xmlpull.v1.XmlPullParser.class);
                        o0 = "patternPathData";
                        i1 = 0;
                        o1 = null;
                        arg2 = api.androidx.core.content.res.TypedArrayUtils.getNamedString(arg1, arg2, o0, i1);
                        if (arg2 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = api.androidx.core.graphics.PathParser.createPathFromPathData(arg2);
                        ((api.androidx.transition.PatternPathMotion) self).setPatternPath(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
                case 4:
                    arg2 = caughtError;
                    block = 6; continue;
                case 5:
                    try {
                        arg2 = api.java.lang.RuntimeException.$allocate();
                        o0 = "pathData must be supplied for patternPathMotion";
                        ((api.java.lang.RuntimeException) arg2).$init(o0);
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    throw (Throwable) arg2;
            }
        }
    }

    /** <init>(Landroid/graphics/Path;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.transition.PathMotion) self).$init();
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.androidx.transition.PatternPathMotion) self).mPatternPath = o0;
        o0 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o0).$init();
        ((api.androidx.transition.PatternPathMotion) self).mTempMatrix = o0;
        ((api.androidx.transition.PatternPathMotion) self).setPatternPath(arg1);
        return;
    }

    /** distance(FF)F */
    public static float distance(float arg1, float arg2) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        long lA0 = 0L;
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits1));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits1));
        lA0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
        lA0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(lA0)));
        bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA0));
        return Float.intBitsToFloat(bits0);
    }

    /** getPath(FFFF)Landroid/graphics/Path; */
    public static Object getPath(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0;
        long l1 = 0L, lA3 = 0L;
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
        i0 = Float.floatToRawIntBits(api.androidx.transition.PatternPathMotion.distance(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4)));
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits4));
        lA3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits3));
        lA3 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l1), Double.longBitsToDouble(lA3)));
        o1 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
        ((api.android.graphics.Matrix) o1).setScale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
        o0 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
        lA3 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(lA3)));
        bits3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA3));
        ((api.android.graphics.Matrix) o0).postRotate(Float.intBitsToFloat(bits3));
        oA3 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
        ((api.android.graphics.Matrix) oA3).postTranslate(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        oA1 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) oA1).$init();
        oA2 = ((api.androidx.transition.PatternPathMotion) self).mPatternPath;
        oA3 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
        ((api.android.graphics.Path) oA2).transform(oA3, oA1);
        return oA1;
    }

    /** getPatternPath()Landroid/graphics/Path; */
    public static Object getPatternPath(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.transition.PatternPathMotion) self).mOriginalPatternPath;
        return o0;
    }

    /** setPatternPath(Landroid/graphics/Path;)V */
    public static void setPatternPath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.PathMeasure.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.PathMeasure) o0).$init(arg1, i1);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PathMeasure) o0).getLength());
                    i3 = 2;
                    o3 = new float[i3];
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.PathMeasure) o0).getPosTan(Float.intBitsToFloat(i2), o3, o4);
                    i2 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    i5 = 1;
                    i6 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.PathMeasure) o0).getPosTan(Float.intBitsToFloat(i7), o3, o4);
                    i0 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    i1 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i3 != 0) { block = 4; continue; }
                case 1:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6));
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "pattern must not end at the starting point";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    o3 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.graphics.Matrix) o3).setTranslate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(api.androidx.transition.PatternPathMotion.distance(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6)));
                    i1 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
                    ((api.android.graphics.Matrix) o0).postScale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
                    o2 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
                    l0 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l0)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    ((api.android.graphics.Matrix) o2).postRotate(Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.transition.PatternPathMotion) self).mTempMatrix;
                    o1 = ((api.androidx.transition.PatternPathMotion) self).mPatternPath;
                    ((api.android.graphics.Path) arg1).transform(o0, o1);
                    ((api.androidx.transition.PatternPathMotion) self).mOriginalPatternPath = arg1;
                    return;
            }
        }
    }
}
