package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.MonotonicCurveFit */
public final class MonotonicCurveFit {
    public static final String TAG = "MonotonicCurveFit";
    public boolean mExtrapolate;
    /** [D */
    public double[] mSlopeTemp;
    /** [D */
    public double[] mT;
    /** [[D */
    public double[][] mTangent;
    /** [[D */
    public double[][] mY;

    /** <init>([D[[D)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o18 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i17 = 0;
        long l10 = 0L, l12 = 0L, l13 = 0L, l14 = 0L, l15 = 0L, l16 = 0L, l17 = 0L, l18 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) self).$init();
                    i3 = 1;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mExtrapolate = i3;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i5 = 0;
                    o5 = null;
                    o6 = ((Object[]) o2)[i5];
                    i6 = java.lang.reflect.Array.getLength(o6);
                    o7 = new double[i6];
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp = o7;
                    i7 = i4 + -1;
                    i8 = 2;
                    o9 = new int[i8];
                    ((int[]) o9)[i3] = i6;
                    ((int[]) o9)[i5] = i7;
                    o10 = api.java.lang.Double.TYPE;
                    o9 = api.java.lang.reflect.Array.newInstance(o10, o9);
                    o9 = bridge.Runtime.cast(o9, double[][].class);
                    o11 = new int[i8];
                    ((int[]) o11)[i3] = i6;
                    ((int[]) o11)[i5] = i4;
                    o3 = api.java.lang.reflect.Array.newInstance(o10, o11);
                    o3 = bridge.Runtime.cast(o3, double[][].class);
                    i10 = i5;
                case 1:
                    if (i10 >= i6) { block = 9; continue; }
                case 2:
                    i11 = i5;
                case 3:
                    if (i11 >= i7) { block = 8; continue; }
                case 4:
                    i12 = i11 + 1;
                    l13 = Double.doubleToRawLongBits(((double[]) o1)[i12]);
                    l15 = Double.doubleToRawLongBits(((double[]) o1)[i11]);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l15));
                    o15 = ((Object[]) o9)[i11];
                    o16 = ((Object[]) o2)[i12];
                    l16 = Double.doubleToRawLongBits(((double[]) o16)[i10]);
                    o18 = ((Object[]) o2)[i11];
                    l18 = Double.doubleToRawLongBits(((double[]) o18)[i10]);
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) - Double.longBitsToDouble(l18));
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) / Double.longBitsToDouble(l13));
                    ((double[]) o15)[i10] = Double.longBitsToDouble(l16);
                    if (i11 != 0) { block = 6; continue; }
                case 5:
                    o11 = ((Object[]) o3)[i11];
                    ((double[]) o11)[i10] = Double.longBitsToDouble(l16);
                    block = 7; continue;
                case 6:
                    o13 = ((Object[]) o3)[i11];
                    i11 = i11 + -1;
                    o11 = ((Object[]) o9)[i11];
                    l14 = Double.doubleToRawLongBits(((double[]) o11)[i10]);
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l16));
                    l16 = 4602678819172646912L;
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l16));
                    ((double[]) o13)[i10] = Double.longBitsToDouble(l14);
                case 7:
                    i11 = i12;
                    block = 3; continue;
                case 8:
                    o11 = ((Object[]) o3)[i7];
                    i12 = i4 + -2;
                    o12 = ((Object[]) o9)[i12];
                    l12 = Double.doubleToRawLongBits(((double[]) o12)[i10]);
                    ((double[]) o11)[i10] = Double.longBitsToDouble(l12);
                    i10 = i10 + 1;
                    block = 1; continue;
                case 9:
                    i4 = i5;
                case 10:
                    if (i4 >= i7) { block = 19; continue; }
                case 11:
                    i8 = i5;
                case 12:
                    if (i8 >= i6) { block = 18; continue; }
                case 13:
                    o10 = ((Object[]) o9)[i4];
                    l10 = Double.doubleToRawLongBits(((double[]) o10)[i8]);
                    l12 = 0L;
                    i14 = bridge.Runtime.cmpl(Double.longBitsToDouble(l10), Double.longBitsToDouble(l12));
                    if (i14 != 0) { block = 15; continue; }
                case 14:
                    o10 = ((Object[]) o3)[i4];
                    ((double[]) o10)[i8] = Double.longBitsToDouble(l12);
                    i10 = i4 + 1;
                    o10 = ((Object[]) o3)[i10];
                    ((double[]) o10)[i8] = Double.longBitsToDouble(l12);
                    block = 17; continue;
                case 15:
                    o12 = ((Object[]) o3)[i4];
                    l12 = Double.doubleToRawLongBits(((double[]) o12)[i8]);
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) / Double.longBitsToDouble(l10));
                    i14 = i4 + 1;
                    o15 = ((Object[]) o3)[i14];
                    l15 = Double.doubleToRawLongBits(((double[]) o15)[i8]);
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l10));
                    l15 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l12), Double.longBitsToDouble(l10)));
                    l17 = 4621256167635550208L;
                    i17 = bridge.Runtime.cmpl(Double.longBitsToDouble(l15), Double.longBitsToDouble(l17));
                    if (i17 <= 0) { block = 17; continue; }
                case 16:
                    l17 = 4613937818241073152L;
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) / Double.longBitsToDouble(l15));
                    o15 = ((Object[]) o3)[i4];
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l17));
                    o16 = ((Object[]) o9)[i4];
                    l19 = Double.doubleToRawLongBits(((double[]) o16)[i8]);
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l19));
                    ((double[]) o15)[i8] = Double.longBitsToDouble(l12);
                    o12 = ((Object[]) o3)[i14];
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l10));
                    l10 = Double.doubleToRawLongBits(((double[]) o16)[i8]);
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l10));
                    ((double[]) o12)[i8] = Double.longBitsToDouble(l17);
                case 17:
                    i8 = i8 + 1;
                    block = 12; continue;
                case 18:
                    i4 = i4 + 1;
                    block = 10; continue;
                case 19:
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT = o1;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY = o2;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mTangent = o3;
                    return;
            }
        }
    }

    /** buildWave(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/MonotonicCurveFit; */
    public static Object buildWave(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l2 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 / 2;
                    o0 = new double[i0];
                    i1 = 40;
                    i1 = ((api.java.lang.String) arg1).indexOf(i1);
                    i1 = i1 + 1;
                    i2 = 44;
                    i3 = ((api.java.lang.String) arg1).indexOf(i2, i1);
                    i4 = 0;
                    o4 = null;
                case 1:
                    i5 = -1;
                    if (i3 == i5) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.lang.String) arg1).substring(i1, i3);
                    o1 = ((api.java.lang.String) o1).trim();
                    i5 = i4 + 1;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(o1));
                    ((double[]) o0)[i4] = Double.longBitsToDouble(l6);
                    i1 = i3 + 1;
                    i3 = ((api.java.lang.String) arg1).indexOf(i2, i1);
                    i4 = i5;
                    block = 1; continue;
                case 3:
                    i2 = 41;
                    i2 = ((api.java.lang.String) arg1).indexOf(i2, i1);
                    arg1 = ((api.java.lang.String) arg1).substring(i1, i2);
                    arg1 = ((api.java.lang.String) arg1).trim();
                    i1 = i4 + 1;
                    l2 = Double.doubleToRawLongBits(api.java.lang.Double.parseDouble(arg1));
                    ((double[]) o0)[i4] = Double.longBitsToDouble(l2);
                    arg1 = api.java.util.Arrays.copyOf$6(o0, i1);
                    arg1 = api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.buildWave(arg1);
                    return arg1;
            }
        }
    }

    /** buildWave([D)Landroidx/constraintlayout/core/motion/utils/MonotonicCurveFit; */
    public static Object buildWave$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o9 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0, i12 = 0;
        long l5 = 0L, l7 = 0L, l10 = 0L, l13 = 0L, l15 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 3;
                    i2 = 2;
                    i1 = i1 - i2;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = 1;
                    i3 = i3 - i4;
                    l5 = Double.doubleToRawLongBits((double) i3);
                    l7 = 4607182418800017408L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) / Double.longBitsToDouble(l5));
                    o2 = new int[i2];
                    ((int[]) o2)[i4] = i4;
                    i4 = 0;
                    o4 = null;
                    ((int[]) o2)[i4] = i1;
                    o9 = api.java.lang.Double.TYPE;
                    o2 = api.java.lang.reflect.Array.newInstance(o9, o2);
                    o2 = bridge.Runtime.cast(o2, double[][].class);
                    o1 = new double[i1];
                    i9 = i4;
                case 1:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    if (i9 >= i10) { block = 5; continue; }
                case 2:
                    l10 = Double.doubleToRawLongBits(((double[]) o0)[i9]);
                    i12 = i9 + i3;
                    o13 = ((Object[]) o2)[i12];
                    ((double[]) o13)[i4] = Double.longBitsToDouble(l10);
                    l13 = Double.doubleToRawLongBits((double) i9);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l5));
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l13);
                    if (i9 <= 0) { block = 4; continue; }
                case 3:
                    i12 = i3 * 2;
                    i12 = i12 + i9;
                    o15 = ((Object[]) o2)[i12];
                    l16 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) + Double.longBitsToDouble(l7));
                    ((double[]) o15)[i4] = Double.longBitsToDouble(l16);
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l7));
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l15);
                    i12 = i9 + -1;
                    o15 = ((Object[]) o2)[i12];
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l7));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l5));
                    ((double[]) o15)[i4] = Double.longBitsToDouble(l10);
                    l10 = -4616189618054758400L;
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) + Double.longBitsToDouble(l10));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l5));
                    ((double[]) o1)[i12] = Double.longBitsToDouble(l13);
                case 4:
                    i9 = i9 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).$init(o1, o2);
                    return o0;
            }
        }
    }

    /** diff(DDDDDD)D */
    public static double diff(double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        long bits3 = Double.doubleToRawLongBits(arg4);
        long bits4 = Double.doubleToRawLongBits(arg5);
        long bits5 = Double.doubleToRawLongBits(arg6);
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits1));
        l2 = -4604930618986332160L;
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits3));
        l4 = 4618441417868443648L;
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l4));
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits3));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l8));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l0));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits2));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits2));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l6));
        l4 = 4613937818241073152L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits0));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits5));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l6));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits4));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l0));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
        l0 = 4611686018427387904L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits0));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits5));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
        l0 = 4616189618054758400L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits0));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(bits4));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l0));
        return Double.longBitsToDouble(l2);
    }

    /** interpolate(DDDDDD)D */
    public static double interpolate(double arg1, double arg2, double arg3, double arg4, double arg5, double arg6) throws Throwable {
        long bits0 = Double.doubleToRawLongBits(arg1);
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        long bits3 = Double.doubleToRawLongBits(arg4);
        long bits4 = Double.doubleToRawLongBits(arg5);
        long bits5 = Double.doubleToRawLongBits(arg6);
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(bits1));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
        l4 = -4611686018427387904L;
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(bits3));
        l6 = 4613937818241073152L;
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
        l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits3));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l8));
        l8 = 4611686018427387904L;
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l8));
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(bits2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l10));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(bits2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(bits2));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(bits5));
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l2));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l10));
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(bits4));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l10));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l2));
        l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits0) * Double.longBitsToDouble(l8));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(bits4));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l2));
        l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(bits1));
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l10));
        return Double.longBitsToDouble(l4);
    }

    /** getPos(DI)D */
    public static double getPos(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg2;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mExtrapolate;
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 6; continue; }
                case 1:
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i5]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i4 > 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i5];
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(l6), i1));
                case 3:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
                    return Double.longBitsToDouble(l2);
                case 4:
                    i4 = i3 + -1;
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i2 < 0) { block = 10; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i4];
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(l6), i1));
                    block = 3; continue;
                case 6:
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i5]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i4 > 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i5];
                    l1 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    return Double.longBitsToDouble(l1);
                case 8:
                    i4 = i3 + -1;
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i2 < 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i4];
                    l1 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    return Double.longBitsToDouble(l1);
                case 10:
                    i2 = i3 + -1;
                    if (i5 >= i2) { block = 16; continue; }
                case 11:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i5]);
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i4 != 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i5];
                    l1 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    return Double.longBitsToDouble(l1);
                case 13:
                    i4 = i5 + 1;
                    l8 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l8));
                    if (i2 >= 0) { block = 15; continue; }
                case 14:
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l6));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l10));
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o3 = ((Object[]) o2)[i5];
                    l14 = Double.doubleToRawLongBits(((double[]) o3)[i1]);
                    o2 = ((Object[]) o2)[i4];
                    l16 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mTangent;
                    o3 = ((Object[]) o2)[i5];
                    l18 = Double.doubleToRawLongBits(((double[]) o3)[i1]);
                    o2 = ((Object[]) o2)[i4];
                    l20 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l1 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.interpolate(Double.longBitsToDouble(l10), Double.longBitsToDouble(l12), Double.longBitsToDouble(l14), Double.longBitsToDouble(l16), Double.longBitsToDouble(l18), Double.longBitsToDouble(l20)));
                    return Double.longBitsToDouble(l1);
                case 15:
                    i5 = i4;
                    block = 10; continue;
                case 16:
                    l1 = 0L;
                    return Double.longBitsToDouble(l1);
            }
        }
    }

    /** getPos(D[D)V */
    public static void getPos$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        long l1 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    i4 = 0;
                    o4 = null;
                    o3 = ((Object[]) o3)[i4];
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mExtrapolate;
                    if (i5 == 0) { block = 11; continue; }
                case 1:
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i7 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i7 > 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(l5), o1);
                    i1 = i4;
                case 3:
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i4];
                    l5 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l7 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l7));
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    l9 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l7));
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(l5);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    i5 = i2 + -1;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i1 < 0) { block = 20; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(l6), o1);
                case 8:
                    if (i4 >= i3) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o1 = ((Object[]) o1)[i5];
                    l1 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l6 = Double.doubleToRawLongBits(((double[]) o6)[i5]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    l8 = Double.doubleToRawLongBits(((double[]) o8)[i4]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l6));
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l1);
                    i4 = i4 + 1;
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i5 > 0) { block = 16; continue; }
                case 12:
                    i1 = i4;
                case 13:
                    if (i1 >= i3) { block = 15; continue; }
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i4];
                    l5 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    ((double[]) arg2)[i1] = Double.longBitsToDouble(l5);
                    i1 = i1 + 1;
                    block = 13; continue;
                case 15:
                    return;
                case 16:
                    i5 = i2 + -1;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i1 < 0) { block = 20; continue; }
                case 17:
                    if (i4 >= i3) { block = 19; continue; }
                case 18:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o1 = ((Object[]) o1)[i5];
                    l1 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l1);
                    i4 = i4 + 1;
                    block = 17; continue;
                case 19:
                    return;
                case 20:
                    i1 = i4;
                case 21:
                    i5 = i2 + -1;
                    if (i1 >= i5) { block = 32; continue; }
                case 22:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    i5 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i5 != 0) { block = 26; continue; }
                case 23:
                    i5 = i4;
                case 24:
                    if (i5 >= i3) { block = 26; continue; }
                case 25:
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o6 = ((Object[]) o6)[i1];
                    l6 = Double.doubleToRawLongBits(((double[]) o6)[i5]);
                    ((double[]) arg2)[i5] = Double.longBitsToDouble(l6);
                    i5 = i5 + 1;
                    block = 24; continue;
                case 26:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i6 = i1 + 1;
                    l7 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
                    i9 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l7));
                    if (i9 >= 0) { block = 31; continue; }
                case 27:
                    l9 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) - Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l7));
                case 28:
                    if (i4 >= i3) { block = 30; continue; }
                case 29:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o5 = ((Object[]) o2)[i1];
                    l15 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    o2 = ((Object[]) o2)[i6];
                    l17 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mTangent;
                    o5 = ((Object[]) o2)[i1];
                    l19 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    o2 = ((Object[]) o2)[i6];
                    l21 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    l11 = l7;
                    l13 = l9;
                    l11 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.interpolate(Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17), Double.longBitsToDouble(l19), Double.longBitsToDouble(l21)));
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l11);
                    i4 = i4 + 1;
                    block = 28; continue;
                case 30:
                    return;
                case 31:
                    i1 = i6;
                    block = 21; continue;
                case 32:
                    return;
            }
        }
    }

    /** getPos(D[F)V */
    public static void getPos$3(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        long l1 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    i4 = 0;
                    o4 = null;
                    o3 = ((Object[]) o3)[i4];
                    i3 = java.lang.reflect.Array.getLength(o3);
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mExtrapolate;
                    if (i5 == 0) { block = 11; continue; }
                case 1:
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i7 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i7 > 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(l5), o1);
                    i1 = i4;
                case 3:
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i4];
                    l5 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l7 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l7));
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    l9 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l9));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l7));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    i5 = i2 + -1;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i1 < 0) { block = 20; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).getSlope(Double.longBitsToDouble(l6), o1);
                case 8:
                    if (i4 >= i3) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o1 = ((Object[]) o1)[i5];
                    l1 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l6 = Double.doubleToRawLongBits(((double[]) o6)[i5]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    o8 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mSlopeTemp;
                    l8 = Double.doubleToRawLongBits(((double[]) o8)[i4]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l6));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    ((float[]) arg2)[i4] = Float.intBitsToFloat(i1);
                    i4 = i4 + 1;
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i5 > 0) { block = 16; continue; }
                case 12:
                    i1 = i4;
                case 13:
                    if (i1 >= i3) { block = 15; continue; }
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o2)[i4];
                    l5 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                    block = 13; continue;
                case 15:
                    return;
                case 16:
                    i5 = i2 + -1;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i1 < 0) { block = 20; continue; }
                case 17:
                    if (i4 >= i3) { block = 19; continue; }
                case 18:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o1 = ((Object[]) o1)[i5];
                    l1 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    ((float[]) arg2)[i4] = Float.intBitsToFloat(i1);
                    i4 = i4 + 1;
                    block = 17; continue;
                case 19:
                    return;
                case 20:
                    i1 = i4;
                case 21:
                    i5 = i2 + -1;
                    if (i1 >= i5) { block = 32; continue; }
                case 22:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    i5 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i5 != 0) { block = 26; continue; }
                case 23:
                    i5 = i4;
                case 24:
                    if (i5 >= i3) { block = 26; continue; }
                case 25:
                    o6 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o6 = ((Object[]) o6)[i1];
                    l6 = Double.doubleToRawLongBits(((double[]) o6)[i5]);
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((float[]) arg2)[i5] = Float.intBitsToFloat(i6);
                    i5 = i5 + 1;
                    block = 24; continue;
                case 26:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i6 = i1 + 1;
                    l7 = Double.doubleToRawLongBits(((double[]) o5)[i6]);
                    i9 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l7));
                    if (i9 >= 0) { block = 31; continue; }
                case 27:
                    l9 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) - Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l7));
                case 28:
                    if (i4 >= i3) { block = 30; continue; }
                case 29:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o5 = ((Object[]) o2)[i1];
                    l15 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    o2 = ((Object[]) o2)[i6];
                    l17 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mTangent;
                    o5 = ((Object[]) o2)[i1];
                    l19 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    o2 = ((Object[]) o2)[i6];
                    l21 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    l11 = l7;
                    l13 = l9;
                    l11 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.interpolate(Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17), Double.longBitsToDouble(l19), Double.longBitsToDouble(l21)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    ((float[]) arg2)[i4] = Float.intBitsToFloat(i2);
                    i4 = i4 + 1;
                    block = 28; continue;
                case 30:
                    return;
                case 31:
                    i1 = i6;
                    block = 21; continue;
                case 32:
                    return;
            }
        }
    }

    /** getSlope(DI)D */
    public static double getSlope(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i9 = 0;
        long l1 = 0L, l4 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 >= 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i4 = i2 + -1;
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    l4 = bits1;
                case 5:
                    i1 = i2 + -1;
                    if (i3 >= i1) { block = 9; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i6 = i3 + 1;
                    l7 = Double.doubleToRawLongBits(((double[]) o1)[i6]);
                    i9 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l7));
                    if (i9 > 0) { block = 8; continue; }
                case 7:
                    l1 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) - Double.longBitsToDouble(l1));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l1));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l7));
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o2 = ((Object[]) o1)[i3];
                    l13 = Double.doubleToRawLongBits(((double[]) o2)[arg2]);
                    o1 = ((Object[]) o1)[i6];
                    l15 = Double.doubleToRawLongBits(((double[]) o1)[arg2]);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mTangent;
                    o2 = ((Object[]) o1)[i3];
                    l17 = Double.doubleToRawLongBits(((double[]) o2)[arg2]);
                    o1 = ((Object[]) o1)[i6];
                    l19 = Double.doubleToRawLongBits(((double[]) o1)[arg2]);
                    l9 = l7;
                    l1 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.diff(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17), Double.longBitsToDouble(l19)));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l7));
                    return Double.longBitsToDouble(l1);
                case 8:
                    i3 = i6;
                    block = 5; continue;
                case 9:
                    l1 = 0L;
                    return Double.longBitsToDouble(l1);
            }
        }
    }

    /** getSlope(D[D)V */
    public static void getSlope$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i11 = 0;
        long l5 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    i4 = 0;
                    o4 = null;
                    o3 = ((Object[]) o3)[i4];
                    i3 = java.lang.reflect.Array.getLength(o3);
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i7 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i7 > 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i5 = i2 + -1;
                    l5 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    l5 = bits1;
                case 5:
                    i1 = i4;
                case 6:
                    i7 = i2 + -1;
                    if (i1 >= i7) { block = 12; continue; }
                case 7:
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mT;
                    i8 = i1 + 1;
                    l9 = Double.doubleToRawLongBits(((double[]) o7)[i8]);
                    i11 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l9));
                    if (i11 > 0) { block = 11; continue; }
                case 8:
                    l11 = Double.doubleToRawLongBits(((double[]) o7)[i1]);
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) - Double.longBitsToDouble(l11));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l11));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) / Double.longBitsToDouble(l9));
                case 9:
                    if (i4 >= i3) { block = 12; continue; }
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mY;
                    o7 = ((Object[]) o2)[i1];
                    l17 = Double.doubleToRawLongBits(((double[]) o7)[i4]);
                    o2 = ((Object[]) o2)[i8];
                    l19 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) o0).mTangent;
                    o7 = ((Object[]) o2)[i1];
                    l21 = Double.doubleToRawLongBits(((double[]) o7)[i4]);
                    o2 = ((Object[]) o2)[i8];
                    l23 = Double.doubleToRawLongBits(((double[]) o2)[i4]);
                    l13 = l9;
                    l15 = l5;
                    l11 = Double.doubleToRawLongBits(api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit.diff(Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17), Double.longBitsToDouble(l19), Double.longBitsToDouble(l21), Double.longBitsToDouble(l23)));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l9));
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l11);
                    i4 = i4 + 1;
                    block = 9; continue;
                case 11:
                    i1 = i8;
                    block = 6; continue;
                case 12:
                    return;
            }
        }
    }

    /** getTimePoints()[D */
    public static Object getTimePoints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.MonotonicCurveFit) self).mT;
        return o0;
    }
}
