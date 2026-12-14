package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator */
public final class KeyCycleOscillator$CycleOscillator {
    public static final String TAG = "CycleOscillator";
    public static final int UNSET = -1;
    public int OFFST;
    public int PHASE;
    public int VALUE;
    /** Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object mCurveFit;
    /** [F */
    public float[] mOffset;
    /** Landroidx/constraintlayout/core/motion/utils/Oscillator; */
    public Object mOscillator;
    public float mPathLength;
    /** [F */
    public float[] mPeriod;
    /** [F */
    public float[] mPhase;
    /** [D */
    public double[] mPosition;
    /** [F */
    public float[] mScale;
    /** [D */
    public double[] mSplineSlopeCache;
    /** [D */
    public double[] mSplineValueCache;
    /** [F */
    public float[] mValues;
    public int mVariesBy;
    public int mWaveShape;

    /** <init>(ILjava/lang/String;II)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.constraintlayout.core.motion.utils.Oscillator.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).$init();
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).OFFST = i1;
        i1 = 1;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).PHASE = i1;
        i1 = 2;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).VALUE = i1;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mWaveShape = arg1;
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mVariesBy = arg3;
        ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).setType(arg1, arg2);
        oA1 = new float[arg4];
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mValues = oA1;
        oA1 = new double[arg4];
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition = oA1;
        oA1 = new float[arg4];
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPeriod = oA1;
        oA1 = new float[arg4];
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOffset = oA1;
        oA1 = new float[arg4];
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPhase = oA1;
        oA1 = new float[arg4];
        ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mScale = oA1;
        return;
    }

    /** getLastPhase()D */
    public static double getLastPhase(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l0 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
        i1 = 1;
        l0 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
        return Double.longBitsToDouble(l0);
    }

    /** getSlope(F)D */
    public static double getSlope(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o4 = null, o6 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mCurveFit;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineSlopeCache;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getSlope(Double.longBitsToDouble(l4), o6);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mCurveFit;
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(l4), o6);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineSlopeCache;
                    l4 = 0L;
                    ((double[]) o0)[i1] = Double.longBitsToDouble(l4);
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l4);
                    ((double[]) o0)[i2] = Double.longBitsToDouble(l4);
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    l7 = Double.doubleToRawLongBits(((double[]) oA1)[i3]);
                    l11 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).getValue(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7)));
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    l7 = Double.doubleToRawLongBits(((double[]) oA1)[i3]);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineSlopeCache;
                    l9 = Double.doubleToRawLongBits(((double[]) oA1)[i3]);
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) o4).getSlope(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7), Double.longBitsToDouble(l9)));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineSlopeCache;
                    l0 = Double.doubleToRawLongBits(((double[]) oA1)[i1]);
                    l5 = Double.doubleToRawLongBits(((double[]) oA1)[i2]);
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l5));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l11));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    l5 = Double.doubleToRawLongBits(((double[]) oA1)[i2]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l3));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getValues(F)D */
    public static double getValues(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o3 = null, o4 = null, o6 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mCurveFit;
                    i1 = 2;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(l4), o6);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOffset;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    ((double[]) o0)[i3] = Double.longBitsToDouble(l4);
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPhase;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    ((double[]) o0)[i2] = Double.longBitsToDouble(l4);
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mValues;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    ((double[]) o0)[i1] = Double.longBitsToDouble(l4);
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    l3 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    l5 = Double.doubleToRawLongBits(((double[]) o0)[i2]);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).getValue(Double.longBitsToDouble(l7), Double.longBitsToDouble(l5)));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache;
                    l0 = Double.doubleToRawLongBits(((double[]) oA1)[i1]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l0));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    return Double.longBitsToDouble(l3);
            }
        }
    }

    /** setPoint(IIFFFF)V */
    public static void setPoint(Object self, int arg1, int arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, oA2 = null;
        long l1 = 0L, l3 = 0L;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition;
        l1 = Double.doubleToRawLongBits((double) arg2);
        l3 = 4636737291354636288L;
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
        ((double[]) o0)[arg1] = Double.longBitsToDouble(l1);
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPeriod;
        ((float[]) oA2)[arg1] = Float.intBitsToFloat(bits3);
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOffset;
        ((float[]) oA2)[arg1] = Float.intBitsToFloat(bits4);
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPhase;
        ((float[]) oA2)[arg1] = Float.intBitsToFloat(bits5);
        oA2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mValues;
        ((float[]) oA2)[arg1] = Float.intBitsToFloat(bits6);
        return;
    }

    /** setup(F)V */
    public static void setup(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        long l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPathLength = Float.intBitsToFloat(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition;
                    bits1 = java.lang.reflect.Array.getLength(oA1);
                    i0 = 2;
                    o1 = new int[i0];
                    i2 = 1;
                    i3 = 3;
                    ((int[]) o1)[i2] = i3;
                    i3 = 0;
                    o3 = null;
                    ((int[]) o1)[i3] = bits1;
                    oA1 = api.java.lang.Double.TYPE;
                    oA1 = api.java.lang.reflect.Array.newInstance(oA1, o1);
                    oA1 = bridge.Runtime.cast(oA1, double[][].class);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mValues;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 + i0;
                    o4 = new double[i4];
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineValueCache = o4;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i1 = i1 + i0;
                    o1 = new double[i1];
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mSplineSlopeCache = o1;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition;
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    l6 = 0L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPeriod;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i3]);
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o1).addPoint(Double.longBitsToDouble(l6), Float.intBitsToFloat(i4));
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i4 = i4 - i2;
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    l7 = 4607182418800017408L;
                    i1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPeriod;
                    i4 = Float.floatToRawIntBits(((float[]) o5)[i4]);
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o1).addPoint(Double.longBitsToDouble(l7), Float.intBitsToFloat(i4));
                case 4:
                    i1 = i3;
                case 5:
                    i4 = java.lang.reflect.Array.getLength(oA1);
                    if (i1 >= i4) { block = 7; continue; }
                case 6:
                    o4 = ((Object[]) oA1)[i1];
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOffset;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i1]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    ((double[]) o4)[i3] = Double.longBitsToDouble(l5);
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPhase;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i1]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    ((double[]) o4)[i2] = Double.longBitsToDouble(l5);
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mValues;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i1]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    ((double[]) o4)[i0] = Double.longBitsToDouble(l5);
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition;
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPeriod;
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i1]);
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o4).addPoint(Double.longBitsToDouble(l5), Float.intBitsToFloat(i7));
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mOscillator;
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).normalize();
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mPosition;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= i2) { block = 9; continue; }
                case 8:
                    oA1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(i3, o0, oA1);
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mCurveFit = oA1;
                    block = 10; continue;
                case 9:
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$CycleOscillator) self).mCurveFit = oA1;
                case 10:
                    return;
            }
        }
    }
}
