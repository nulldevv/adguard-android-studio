package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.SplineSet */
public final class SplineSet {
    public static final String TAG = "SplineSet";
    public int count;
    /** Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object mCurveFit;
    /** [I */
    public int[] mTimePoints;
    public String mType;
    /** [F */
    public float[] mValues;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 10;
        o1 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints = o1;
        o0 = new float[i0];
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues = o0;
        return;
    }

    /** makeCustomSpline(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomArray;)Landroidx/constraintlayout/core/motion/utils/SplineSet; */
    public static Object makeCustomSpline(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSet.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSet) o0).$init(arg1, arg2);
        return o0;
    }

    /** makeCustomSplineSet(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomVar;)Landroidx/constraintlayout/core/motion/utils/SplineSet; */
    public static Object makeCustomSplineSet(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CustomSpline) o0).$init(arg1, arg2);
        return o0;
    }

    /** makeSpline(Ljava/lang/String;J)Landroidx/constraintlayout/core/motion/utils/SplineSet; */
    public static Object makeSpline(Object arg1, long arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.utils.SplineSet$CoreSpline.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet$CoreSpline) o0).$init(arg1, arg2);
        return o0;
    }

    /** get(F)F */
    public static float get(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        long l0 = 0L, l1 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mCurveFit;
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        bits1 = 0;
        oA1 = null;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(l1), bits1));
        bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(bits1);
    }

    /** getCurveFit()Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public static Object getCurveFit(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mCurveFit;
        return o0;
    }

    /** getSlope(F)F */
    public static float getSlope(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null;
        long l0 = 0L, l1 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mCurveFit;
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        bits1 = 0;
        oA1 = null;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getSlope(Double.longBitsToDouble(l1), bits1));
        bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(bits1);
    }

    /** setPoint(IF)V */
    public static void setPoint(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count;
                    i2 = i2 + 1;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints = o0;
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$3(o0, i1);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues;
                    ((float[]) oA1)[i1] = Float.intBitsToFloat(bits2);
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count = i1;
                    return;
            }
        }
    }

    /** setProperty(Landroidx/constraintlayout/core/motion/utils/TypedValues;F)V */
    public static void setProperty(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mType;
        i0 = api.androidx.constraintlayout.core.motion.utils.TypedValues$Attributes.getId(o0);
        bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).get(Float.intBitsToFloat(bits2)));
        ((api.androidx.constraintlayout.core.motion.utils.TypedValues) arg1).setValue(i0, Float.intBitsToFloat(bits2));
        return;
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mType = arg1;
        return;
    }

    /** setup(I)V */
    public static void setup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues;
                    i3 = 1;
                    i0 = i0 - i3;
                    i4 = 0;
                    o4 = null;
                    api.androidx.constraintlayout.core.motion.utils.SplineSet$Sort.doubleQuickSort(o1, o2, i4, i0);
                    i0 = i3;
                    i1 = i0;
                case 3:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count;
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    i5 = i0 + -1;
                    i5 = ((int[]) o2)[i5];
                    i2 = ((int[]) o2)[i0];
                    if (i5 == i2) { block = 6; continue; }
                case 5:
                    i1 = i1 + 1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    o0 = new double[i1];
                    i2 = 2;
                    o2 = new int[i2];
                    ((int[]) o2)[i3] = i3;
                    ((int[]) o2)[i4] = i1;
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o2);
                    o1 = bridge.Runtime.cast(o1, double[][].class);
                    i2 = i4;
                    i3 = i2;
                case 8:
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count;
                    if (i2 >= i5) { block = 14; continue; }
                case 9:
                    if (i2 <= 0) { block = 12; continue; }
                case 10:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    i6 = ((int[]) o5)[i2];
                    i7 = i2 + -1;
                    i5 = ((int[]) o5)[i7];
                    if (i6 != i5) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    i5 = ((int[]) o5)[i2];
                    l5 = Double.doubleToRawLongBits((double) i5);
                    l7 = 4576918229304087675L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l5);
                    o5 = ((Object[]) o1)[i3];
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues;
                    i6 = Float.floatToRawIntBits(((float[]) o6)[i2]);
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    ((double[]) o5)[i4] = Double.longBitsToDouble(l6);
                    i3 = i3 + 1;
                case 13:
                    i2 = i2 + 1;
                    block = 8; continue;
                case 14:
                    oA1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(arg1, o0, o1);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mCurveFit = oA1;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mType;
                    o1 = api.java.text.DecimalFormat.$allocate();
                    o2 = "##.##";
                    ((api.java.text.DecimalFormat) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).count;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "[";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mTimePoints;
                    i0 = ((int[]) o0)[i2];
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = " , ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.SplineSet) self).mValues;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    o0 = ((api.java.text.NumberFormat) o1).format(Double.longBitsToDouble(l4));
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "] ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }
}
