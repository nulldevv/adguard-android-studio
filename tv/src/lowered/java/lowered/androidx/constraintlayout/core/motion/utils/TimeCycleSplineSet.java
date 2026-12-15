package lowered.androidx.constraintlayout.core.motion.utils;

/** TimeCycleSplineSet.java (androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) */
public final class TimeCycleSplineSet {
    public static final int CURVE_OFFSET = 2;
    public static final int CURVE_PERIOD = 1;
    public static final int CURVE_VALUE = 0;
    public static final String TAG = "SplineSet";
    public static float VAL_2PI;
    public int count;
    public float last_cycle;
    public long last_time;
    /** [F */
    public float[] mCache;
    public boolean mContinue;
    /** Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object mCurveFit;
    /** [I */
    public int[] mTimePoints;
    public String mType;
    /** [[F */
    public float[][] mValues;
    public int mWaveShape;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mWaveShape = i0;
        i1 = 10;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints = o2;
        i2 = 2;
        o2 = new int[i2];
        i3 = 1;
        i4 = 3;
        ((int[]) o2)[i3] = i4;
        ((int[]) o2)[i0] = i1;
        o1 = api.java.lang.Float.TYPE;
        o1 = api.java.lang.reflect.Array.newInstance(o1, o2);
        o1 = bridge.Runtime.cast(o1, float[][].class);
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mValues = o1;
        o1 = new float[i4];
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mCache = o1;
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mContinue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).last_cycle = Float.intBitsToFloat(i0);
        return;
    }

    /** calcWave(F)F */
    public static float calcWave(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mWaveShape;
                    i1 = 0x40000000;
                    i2 = 0x3f800000;
                    switch (i0) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet.VAL_2PI);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l0)));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(bits1);
                case 2:
                    i0 = 0x40800000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) % Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits1));
                case 3:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i2);
                case 4:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet.VAL_2PI);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    return Float.intBitsToFloat(bits1);
                case 5:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) % Float.intBitsToFloat(i1));
                    block = 3; continue;
                case 6:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) % Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    return Float.intBitsToFloat(bits1);
                case 7:
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    block = 3; continue;
                case 8:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet.VAL_2PI);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(bits1)));
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getCurveFit()Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public static Object getCurveFit(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mCurveFit;
        return o0;
    }

    /** setPoint(IFFIF)V */
    public static void setPoint(Object self, int arg1, float arg2, float arg3, int arg4, float arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints;
        i1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).count;
        ((int[]) o0)[i1] = arg1;
        oA1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mValues;
        oA1 = ((Object[]) oA1)[i1];
        i0 = 0;
        o0 = null;
        ((float[]) oA1)[i0] = Float.intBitsToFloat(bits2);
        bits2 = 1;
        ((float[]) oA1)[bits2] = Float.intBitsToFloat(bits3);
        bits3 = 2;
        ((float[]) oA1)[bits3] = Float.intBitsToFloat(bits5);
        arg1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mWaveShape;
        arg1 = api.java.lang.Math.max(arg1, arg4);
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mWaveShape = arg1;
        arg1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).count;
        arg1 = arg1 + bits2;
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).count = arg1;
        return;
    }

    /** setStartTime(J)V */
    public static void setStartTime(Object self, long arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).last_time = arg1;
        return;
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mType = arg1;
        return;
    }

    /** setup(I)V */
    public static void setup(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l7 = 0L, l8 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).count;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.System.err;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error no points added to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mType;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.io.PrintStream) oA1).println(o0);
                    return;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mValues;
                    i3 = 1;
                    i0 = i0 - i3;
                    i4 = 0;
                    o4 = null;
                    api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet$Sort.doubleQuickSort(o1, o2, i4, i0);
                    i0 = i3;
                    i1 = i4;
                case 3:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints;
                    i5 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i5) { block = 7; continue; }
                case 4:
                    i5 = ((int[]) o2)[i0];
                    i6 = i0 + -1;
                    i2 = ((int[]) o2)[i6];
                    if (i5 == i2) { block = 6; continue; }
                case 5:
                    i1 = i1 + 1;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    i1 = i3;
                case 9:
                    o0 = new double[i1];
                    i2 = 2;
                    o5 = new int[i2];
                    i6 = 3;
                    ((int[]) o5)[i3] = i6;
                    ((int[]) o5)[i4] = i1;
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o5);
                    o1 = bridge.Runtime.cast(o1, double[][].class);
                    i5 = i4;
                    i6 = i5;
                case 10:
                    i7 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).count;
                    if (i5 >= i7) { block = 16; continue; }
                case 11:
                    if (i5 <= 0) { block = 14; continue; }
                case 12:
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints;
                    i8 = ((int[]) o7)[i5];
                    i9 = i5 + -1;
                    i7 = ((int[]) o7)[i9];
                    if (i8 != i7) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints;
                    i7 = ((int[]) o7)[i5];
                    l7 = Double.doubleToRawLongBits((double) i7);
                    l9 = 4576918229304087675L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
                    ((double[]) o0)[i6] = Double.longBitsToDouble(l7);
                    o7 = ((Object[]) o1)[i6];
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mValues;
                    o8 = ((Object[]) o8)[i5];
                    i9 = Float.floatToRawIntBits(((float[]) o8)[i4]);
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    ((double[]) o7)[i4] = Double.longBitsToDouble(l9);
                    i9 = Float.floatToRawIntBits(((float[]) o8)[i3]);
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    ((double[]) o7)[i3] = Double.longBitsToDouble(l9);
                    i8 = Float.floatToRawIntBits(((float[]) o8)[i2]);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    ((double[]) o7)[i2] = Double.longBitsToDouble(l8);
                    i6 = i6 + 1;
                case 15:
                    i5 = i5 + 1;
                    block = 10; continue;
                case 16:
                    oA1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(arg1, o0, o1);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mCurveFit = oA1;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mType;
                    o1 = api.java.text.DecimalFormat.$allocate();
                    o2 = "##.##";
                    ((api.java.text.DecimalFormat) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).count;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "[";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mTimePoints;
                    i0 = ((int[]) o0)[i2];
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = " , ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) self).mValues;
                    o0 = ((Object[]) o0)[i2];
                    o0 = ((api.java.text.Format) o1).format(o0);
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
