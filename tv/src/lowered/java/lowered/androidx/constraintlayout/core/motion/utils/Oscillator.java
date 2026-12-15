package lowered.androidx.constraintlayout.core.motion.utils;

/** Oscillator.java (androidx.constraintlayout.core.motion.utils.Oscillator) */
public final class Oscillator {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int CUSTOM = 7;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG;
    public static final int TRIANGLE_WAVE = 2;
    public double PI2;
    /** [D */
    public double[] mArea;
    /** Landroidx/constraintlayout/core/motion/utils/MonotonicCurveFit; */
    public Object mCustomCurve;
    public String mCustomType;
    public boolean mNormalized;
    /** [F */
    public float[] mPeriod;
    /** [D */
    public double[] mPosition;
    public int mType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l1 = 0L;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        o1 = new float[i0];
        ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod = o1;
        o1 = new double[i0];
        ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition = o1;
        l1 = 4618760256179416344L;
        ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).PI2 = Double.longBitsToDouble(l1);
        ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mNormalized = i0;
        return;
    }

    /** addPoint(DF)V */
    public static void addPoint(Object self, double arg1, float arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + 1;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    i1 = api.java.util.Arrays.binarySearch(o1, Double.longBitsToDouble(bits1));
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    i1 = -i1;
                    i1 = i1 + -1;
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    o2 = api.java.util.Arrays.copyOf$6(o2, i0);
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition = o2;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod;
                    o2 = api.java.util.Arrays.copyOf$3(o2, i0);
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod = o2;
                    o2 = new double[i0];
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mArea = o2;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    i3 = i1 + 1;
                    i0 = i0 - i1;
                    i0 = i0 + -1;
                    api.java.lang.System.arraycopy(o2, i1, o2, i3, i0);
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    ((double[]) o0)[i1] = Double.longBitsToDouble(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod;
                    ((float[]) oA1)[i1] = Float.intBitsToFloat(bits2);
                    iA1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mNormalized = iA1;
                    return;
            }
        }
    }

    /** getDP(D)D */
    public static double getDP(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    bits1 = 4532020583610935537L;
                    block = 4; continue;
                case 2:
                    l2 = 4607182418800017408L;
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l2));
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    bits1 = 4607182409792818153L;
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    i2 = api.java.util.Arrays.binarySearch(o2, Double.longBitsToDouble(bits1));
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    return Double.longBitsToDouble(l0);
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i0 = -i2;
                    i1 = i0 + -1;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i0 = i0 + -2;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    l6 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    l0 = Double.doubleToRawLongBits(((double[]) o5)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l0));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l6));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l3));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l0));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l3));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                case 8:
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getP(D)D */
    public static double getP(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    l3 = 4607182418800017408L;
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    bits1 = l0;
                    block = 4; continue;
                case 2:
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    bits1 = l3;
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    i2 = api.java.util.Arrays.binarySearch(o2, Double.longBitsToDouble(bits1));
                    if (i2 <= 0) { block = 6; continue; }
                case 5:
                    l0 = l3;
                    block = 8; continue;
                case 6:
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i0 = -i2;
                    i1 = i0 + -1;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i0 = i0 + -2;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
                    l6 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    l8 = Double.doubleToRawLongBits(((double[]) o5)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l8));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l6));
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mArea;
                    l0 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l8));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l10));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l8));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l10));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits1));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l8));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l8));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(bits1));
                    bits1 = 4611686018427387904L;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(bits1));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l3));
                case 8:
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getSlope(DDD)D */
    public static double getSlope(Object self, double arg1, double arg2, double arg3) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        Object oA1 = null, oA2 = null;
        int iA2 = 0, iA5 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).getP(Double.longBitsToDouble(bits1)));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) + Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).getDP(Double.longBitsToDouble(bits1)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(bits3));
                    iA5 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mType;
                    l0 = 4611686018427387904L;
                    l2 = 4616189618054758400L;
                    switch (iA5) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    bits3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).PI2);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits3));
                    bits3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits3) * Double.longBitsToDouble(bits2));
                    bits2 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(bits3)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits2));
                    return Double.longBitsToDouble(bits1);
                case 2:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mCustomCurve;
                    bits3 = 4607182418800017408L;
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) % Double.longBitsToDouble(bits3));
                    iA2 = 0;
                    oA2 = null;
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) oA1).getSlope(Double.longBitsToDouble(bits2), iA2));
                    return Double.longBitsToDouble(bits1);
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l2));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) * Double.longBitsToDouble(l2));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) + Double.longBitsToDouble(l0));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) % Double.longBitsToDouble(l2));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) - Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits2));
                    return Double.longBitsToDouble(bits1);
                case 4:
                    bits3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).PI2);
                    l0 = Double.doubleToRawLongBits(-Double.longBitsToDouble(bits3));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
                    bits3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits3) * Double.longBitsToDouble(bits2));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(bits3)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l0);
                case 5:
                    bits1 = Double.doubleToRawLongBits(-Double.longBitsToDouble(bits1));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(bits1);
                case 6:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(bits1);
                case 7:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l2));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) * Double.longBitsToDouble(l2));
                    bits3 = 4613937818241073152L;
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) + Double.longBitsToDouble(bits3));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) % Double.longBitsToDouble(l2));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) - Double.longBitsToDouble(l0));
                    bits2 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(bits2)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits2));
                    return Double.longBitsToDouble(bits1);
                case 8:
                    bits1 = 0L;
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getValue(DD)D */
    public static double getValue(Object self, double arg1, double arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        Object oA3 = null, oA4 = null;
        int i0 = 0, iA4 = 0;
        long l0 = 0L, l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).getP(Double.longBitsToDouble(bits1)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(bits2));
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mType;
                    l1 = 4616189618054758400L;
                    l3 = 4611686018427387904L;
                    l5 = 4607182418800017408L;
                    switch (i0) {
                        case 1: block = 9; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 6; continue;
                        case 5: block = 5; continue;
                        case 6: block = 3; continue;
                        case 7: block = 2; continue;
                    }
                case 1:
                    bits2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).PI2);
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) * Double.longBitsToDouble(bits1));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(bits2)));
                    return Double.longBitsToDouble(bits1);
                case 2:
                    oA3 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mCustomCurve;
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) % Double.longBitsToDouble(l5));
                    iA4 = 0;
                    oA4 = null;
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) oA3).getPos(Double.longBitsToDouble(bits1), iA4));
                    return Double.longBitsToDouble(bits1);
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l1));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) % Double.longBitsToDouble(l1));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l3));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(bits1)));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(bits1));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits1));
                case 4:
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l5);
                case 5:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).PI2);
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) + Double.longBitsToDouble(bits1));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits2));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    return Double.longBitsToDouble(bits1);
                case 6:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l3));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) % Double.longBitsToDouble(l3));
                    block = 4; continue;
                case 7:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l3));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) % Double.longBitsToDouble(l3));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l5));
                    return Double.longBitsToDouble(bits1);
                case 8:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l1));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l5));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) % Double.longBitsToDouble(l1));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l3));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(bits1)));
                    block = 4; continue;
                case 9:
                    bits2 = 4602678819172646912L;
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) % Double.longBitsToDouble(l5));
                    bits2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) - Double.longBitsToDouble(bits1));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.signum(Double.longBitsToDouble(bits2)));
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** normalize()V */
    public static void normalize(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o7 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l1 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L, l13 = 0L, l14 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = 0L;
                    i3 = 0;
                    o3 = null;
                    l5 = l1;
                    i4 = i3;
                case 1:
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mPeriod;
                    i8 = java.lang.reflect.Array.getLength(o7);
                    if (i4 >= i8) { block = 3; continue; }
                case 2:
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i4]);
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l7));
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    i4 = 1;
                    l8 = l1;
                    i7 = i4;
                case 4:
                    o10 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mPeriod;
                    i11 = java.lang.reflect.Array.getLength(o10);
                    i12 = 0x40000000;
                    if (i7 >= i11) { block = 6; continue; }
                case 5:
                    i11 = i7 + -1;
                    i13 = Float.floatToRawIntBits(((float[]) o10)[i11]);
                    i10 = Float.floatToRawIntBits(((float[]) o10)[i7]);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i10));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) / Float.intBitsToFloat(i12));
                    o10 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mPosition;
                    l14 = Double.doubleToRawLongBits(((double[]) o10)[i7]);
                    l10 = Double.doubleToRawLongBits(((double[]) o10)[i11]);
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l10));
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l14));
                    i7 = i7 + 1;
                    block = 4; continue;
                case 6:
                    i7 = i3;
                case 7:
                    o10 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mPeriod;
                    i11 = java.lang.reflect.Array.getLength(o10);
                    if (i7 >= i11) { block = 9; continue; }
                case 8:
                    i11 = Float.floatToRawIntBits(((float[]) o10)[i7]);
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) / Double.longBitsToDouble(l8));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l15));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    ((float[]) o10)[i7] = Float.intBitsToFloat(i11);
                    i7 = i7 + 1;
                    block = 7; continue;
                case 9:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mArea;
                    ((double[]) o5)[i3] = Double.longBitsToDouble(l1);
                    i1 = i4;
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mPeriod;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 12; continue; }
                case 11:
                    i3 = i1 + -1;
                    i5 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i12));
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mPosition;
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l8 = Double.doubleToRawLongBits(((double[]) o2)[i3]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l8));
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mArea;
                    l8 = Double.doubleToRawLongBits(((double[]) o2)[i3]);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l6));
                    ((double[]) o2)[i1] = Double.longBitsToDouble(l8);
                    i1 = i1 + 1;
                    block = 10; continue;
                case 12:
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) o0).mNormalized = i4;
                    return;
            }
        }
    }

    /** setType(ILjava/lang/String;)V */
    public static void setType(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mType = arg1;
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mCustomType = arg2;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.buildWave$2(arg2);
                    ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mCustomCurve = oA1;
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "pos =";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPosition;
        o1 = api.java.util.Arrays.$toString$5(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " period=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.motion.utils.Oscillator) self).mPeriod;
        o1 = api.java.util.Arrays.$toString$3(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
