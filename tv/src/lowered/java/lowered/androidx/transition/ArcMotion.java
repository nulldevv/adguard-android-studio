package lowered.androidx.transition;

/** androidx.transition.ArcMotion */
public final class ArcMotion {
    public static final float DEFAULT_MAX_ANGLE_DEGREES = 0x1.1800000000000p+6f;
    public static float DEFAULT_MAX_TANGENT;
    public static float DEFAULT_MIN_ANGLE_DEGREES;
    public float mMaximumAngle;
    public float mMaximumTangent;
    public float mMinimumHorizontalAngle;
    public float mMinimumHorizontalTangent;
    public float mMinimumVerticalAngle;
    public float mMinimumVerticalTangent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = 4630122629401935872L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.tan(Double.longBitsToDouble(l0)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        api.androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT = Float.intBitsToFloat(i0);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.transition.PathMotion) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.ArcMotion) self).mMinimumHorizontalAngle = Float.intBitsToFloat(i0);
        ((api.androidx.transition.ArcMotion) self).mMinimumVerticalAngle = Float.intBitsToFloat(i0);
        i1 = 0x428c0000;
        ((api.androidx.transition.ArcMotion) self).mMaximumAngle = Float.intBitsToFloat(i1);
        ((api.androidx.transition.ArcMotion) self).mMinimumHorizontalTangent = Float.intBitsToFloat(i0);
        ((api.androidx.transition.ArcMotion) self).mMinimumVerticalTangent = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(api.androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT);
        ((api.androidx.transition.ArcMotion) self).mMaximumTangent = Float.intBitsToFloat(i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        ((api.androidx.transition.PathMotion) self).$init(arg1, arg2);
        i0 = 0;
        o0 = null;
        ((api.androidx.transition.ArcMotion) self).mMinimumHorizontalAngle = Float.intBitsToFloat(i0);
        ((api.androidx.transition.ArcMotion) self).mMinimumVerticalAngle = Float.intBitsToFloat(i0);
        i1 = 0x428c0000;
        ((api.androidx.transition.ArcMotion) self).mMaximumAngle = Float.intBitsToFloat(i1);
        ((api.androidx.transition.ArcMotion) self).mMinimumHorizontalTangent = Float.intBitsToFloat(i0);
        ((api.androidx.transition.ArcMotion) self).mMinimumVerticalTangent = Float.intBitsToFloat(i0);
        i2 = Float.floatToRawIntBits(api.androidx.transition.ArcMotion.DEFAULT_MAX_TANGENT);
        ((api.androidx.transition.ArcMotion) self).mMaximumTangent = Float.intBitsToFloat(i2);
        o2 = api.androidx.transition.Styleable.ARC_MOTION;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o2);
        arg2 = bridge.Runtime.cast(arg2, api.org.xmlpull.v1.XmlPullParser.class);
        o2 = "minimumVerticalAngle";
        i3 = 1;
        i2 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i3, Float.intBitsToFloat(i0)));
        ((api.androidx.transition.ArcMotion) self).setMinimumVerticalAngle(Float.intBitsToFloat(i2));
        o2 = "minimumHorizontalAngle";
        i3 = 0;
        o3 = null;
        i0 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o2, i3, Float.intBitsToFloat(i0)));
        ((api.androidx.transition.ArcMotion) self).setMinimumHorizontalAngle(Float.intBitsToFloat(i0));
        o0 = "maximumAngle";
        i2 = 2;
        iA2 = Float.floatToRawIntBits(api.androidx.core.content.res.TypedArrayUtils.getNamedFloat(arg1, arg2, o0, i2, Float.intBitsToFloat(i1)));
        ((api.androidx.transition.ArcMotion) self).setMaximumAngle(Float.intBitsToFloat(iA2));
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** toTangent(F)F */
    public static float toTangent(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA0 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    i0 = 0x42b40000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    i0 = 0x40000000;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) / Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l0)));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.tan(Double.longBitsToDouble(l0)));
                    bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(bits0);
                case 3:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Arc must be between 0 and 90 degrees";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** getMaximumAngle()F */
    public static float getMaximumAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.transition.ArcMotion) self).mMaximumAngle);
        return Float.intBitsToFloat(i0);
    }

    /** getMinimumHorizontalAngle()F */
    public static float getMinimumHorizontalAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.transition.ArcMotion) self).mMinimumHorizontalAngle);
        return Float.intBitsToFloat(i0);
    }

    /** getMinimumVerticalAngle()F */
    public static float getMinimumVerticalAngle(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.transition.ArcMotion) self).mMinimumVerticalAngle);
        return Float.intBitsToFloat(i0);
    }

    /** getPath(FFFF)Landroid/graphics/Path; */
    public static Object getPath(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o7).$init();
                    ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits3));
                    i4 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4));
                    i6 = 0x3e800000;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits4));
                    if (i8 <= 0) { block = 2; continue; }
                case 1:
                    i8 = 1;
                    block = 3; continue;
                case 2:
                    i8 = 0;
                    o8 = null;
                case 3:
                    i9 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i10 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    if (i9 >= 0) { block = 9; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    if (i8 == 0) { block = 6; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits4));
                    i1 = bits3;
                    block = 7; continue;
                case 6:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
                    i1 = bits1;
                case 7:
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ArcMotion) self).mMinimumVerticalTangent);
                case 8:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i2));
                    block = 13; continue;
                case 9:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
                    i0 = bits2;
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i2));
                    i1 = i0;
                    i0 = bits4;
                case 12:
                    i2 = Float.floatToRawIntBits(((api.androidx.transition.ArcMotion) self).mMinimumHorizontalTangent);
                    block = 8; continue;
                case 13:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i1));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i2));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i9));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(((api.androidx.transition.ArcMotion) self).mMaximumTangent);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i9));
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i8));
                    i10 = 0;
                    o10 = null;
                    if (i9 >= 0) { block = 15; continue; }
                case 14:
                    block = 18; continue;
                case 15:
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6));
                    if (i8 <= 0) { block = 17; continue; }
                case 16:
                    i8 = i6;
                    block = 18; continue;
                case 17:
                    i8 = i10;
                case 18:
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i8), Float.intBitsToFloat(i10));
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i2));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l8)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                case 20:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i4));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    o0 = o7;
                    i1 = bits1;
                    i5 = bits3;
                    i6 = bits4;
                    ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    return o7;
            }
        }
    }

    /** setMaximumAngle(F)V */
    public static void setMaximumAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.transition.ArcMotion) self).mMaximumAngle = Float.intBitsToFloat(bits1);
        bits1 = Float.floatToRawIntBits(api.androidx.transition.ArcMotion.toTangent(Float.intBitsToFloat(bits1)));
        ((api.androidx.transition.ArcMotion) self).mMaximumTangent = Float.intBitsToFloat(bits1);
        return;
    }

    /** setMinimumHorizontalAngle(F)V */
    public static void setMinimumHorizontalAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.transition.ArcMotion) self).mMinimumHorizontalAngle = Float.intBitsToFloat(bits1);
        bits1 = Float.floatToRawIntBits(api.androidx.transition.ArcMotion.toTangent(Float.intBitsToFloat(bits1)));
        ((api.androidx.transition.ArcMotion) self).mMinimumHorizontalTangent = Float.intBitsToFloat(bits1);
        return;
    }

    /** setMinimumVerticalAngle(F)V */
    public static void setMinimumVerticalAngle(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.transition.ArcMotion) self).mMinimumVerticalAngle = Float.intBitsToFloat(bits1);
        bits1 = Float.floatToRawIntBits(api.androidx.transition.ArcMotion.toTangent(Float.intBitsToFloat(bits1)));
        ((api.androidx.transition.ArcMotion) self).mMinimumVerticalTangent = Float.intBitsToFloat(bits1);
        return;
    }
}
