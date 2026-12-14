package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.HyperSpline */
public final class HyperSpline {
    /** [[D */
    public double[][] mCtl;
    /** [[Landroidx/constraintlayout/core/motion/utils/HyperSpline$Cubic; */
    public Object[][] mCurve;
    /** [D */
    public double[] mCurveLength;
    public int mDimensionality;
    public int mPoints;
    public double mTotalLength;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>([[D)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).setup(arg1);
        return;
    }

    /** calcNaturalCubic(I[D)[Landroidx/constraintlayout/core/motion/utils/HyperSpline$Cubic; */
    public static Object calcNaturalCubic(int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o14 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i14 = 0;
        long l5 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    o1 = new double[i0];
                    o2 = new double[i0];
                    o3 = new double[i0];
                    i4 = i0 + -1;
                    l5 = 4602678819172646912L;
                    i7 = 0;
                    o7 = null;
                    ((double[]) o1)[i7] = Double.longBitsToDouble(l5);
                    i5 = 1;
                    i6 = i5;
                case 1:
                    l8 = 4607182418800017408L;
                    if (i6 >= i4) { block = 3; continue; }
                case 2:
                    i10 = i6 + -1;
                    l10 = Double.doubleToRawLongBits(((double[]) o1)[i10]);
                    l12 = 4616189618054758400L;
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l12));
                    ((double[]) o1)[i6] = Double.longBitsToDouble(l8);
                    i6 = i6 + 1;
                    block = 1; continue;
                case 3:
                    i0 = i0 + -2;
                    l10 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    l12 = 4611686018427387904L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l10));
                    ((double[]) o1)[i4] = Double.longBitsToDouble(l8);
                    l8 = Double.doubleToRawLongBits(((double[]) arg2)[i5]);
                    l10 = Double.doubleToRawLongBits(((double[]) arg2)[i7]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l10));
                    l10 = 4613937818241073152L;
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l10));
                    l14 = Double.doubleToRawLongBits(((double[]) o1)[i7]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l14));
                    ((double[]) o2)[i7] = Double.longBitsToDouble(l8);
                case 4:
                    if (i5 >= i4) { block = 6; continue; }
                case 5:
                    i6 = i5 + 1;
                    l8 = Double.doubleToRawLongBits(((double[]) arg2)[i6]);
                    i14 = i5 + -1;
                    l15 = Double.doubleToRawLongBits(((double[]) arg2)[i14]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l15));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l10));
                    l14 = Double.doubleToRawLongBits(((double[]) o2)[i14]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l14));
                    l14 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l14));
                    ((double[]) o2)[i5] = Double.longBitsToDouble(l8);
                    i5 = i6;
                    block = 4; continue;
                case 6:
                    l5 = Double.doubleToRawLongBits(((double[]) arg2)[i4]);
                    l8 = Double.doubleToRawLongBits(((double[]) arg2)[i0]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l8));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(((double[]) o2)[i0]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l8));
                    l8 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l8));
                    ((double[]) o2)[i4] = Double.longBitsToDouble(l5);
                    ((double[]) o3)[i4] = Double.longBitsToDouble(l5);
                case 7:
                    if (i0 < 0) { block = 9; continue; }
                case 8:
                    l5 = Double.doubleToRawLongBits(((double[]) o2)[i0]);
                    l8 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    i14 = i0 + 1;
                    l14 = Double.doubleToRawLongBits(((double[]) o3)[i14]);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l14));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l8));
                    ((double[]) o3)[i0] = Double.longBitsToDouble(l5);
                    i0 = i0 + -1;
                    block = 7; continue;
                case 9:
                    o0 = new api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[i4];
                case 10:
                    if (i7 >= i4) { block = 12; continue; }
                case 11:
                    o1 = api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic.$allocate();
                    l5 = Double.doubleToRawLongBits(((double[]) arg2)[i7]);
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l17 = Double.doubleToRawLongBits(((double[]) o3)[i7]);
                    i2 = i7 + 1;
                    l14 = Double.doubleToRawLongBits(((double[]) arg2)[i2]);
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l5));
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) * Double.longBitsToDouble(l10));
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) * Double.longBitsToDouble(l12));
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) - Double.longBitsToDouble(l21));
                    l21 = Double.doubleToRawLongBits(((double[]) o3)[i2]);
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) - Double.longBitsToDouble(l21));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l14));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l12));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l17));
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) + Double.longBitsToDouble(l21));
                    o14 = o1;
                    l15 = l8;
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) o14).$init(Double.longBitsToDouble(l15), Double.longBitsToDouble(l17), Double.longBitsToDouble(l19), Double.longBitsToDouble(l21));
                    ((Object[]) o0)[i7] = o1;
                    i7 = i2;
                    block = 10; continue;
                case 12:
                    return o0;
            }
        }
    }

    /** approxLength([Landroidx/constraintlayout/core/motion/utils/HyperSpline$Cubic;)D */
    public static double approxLength(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o10 = null, o11 = null;
        int i1 = 0, i4 = 0, i10 = 0, i11 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o1 = new double[i1];
                    l2 = 0L;
                    l4 = l2;
                    l6 = l4;
                case 1:
                    l8 = 4607182418800017408L;
                    i10 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l8));
                    i11 = 0;
                    o11 = null;
                    if (i10 >= 0) { block = 8; continue; }
                case 2:
                    l8 = l2;
                case 3:
                    i10 = java.lang.reflect.Array.getLength(o0);
                    if (i11 >= i10) { block = 5; continue; }
                case 4:
                    l12 = Double.doubleToRawLongBits(((double[]) o1)[i11]);
                    o10 = ((Object[]) o0)[i11];
                    l14 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) o10).eval(Double.longBitsToDouble(l4)));
                    ((double[]) o1)[i11] = Double.longBitsToDouble(l14);
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l14));
                    l12 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) * Double.longBitsToDouble(l12));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l12));
                    i11 = i11 + 1;
                    block = 3; continue;
                case 5:
                    i10 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l2));
                    if (i10 <= 0) { block = 7; continue; }
                case 6:
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l8)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                case 7:
                    l8 = 4591870180066957722L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l8));
                    block = 1; continue;
                case 8:
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (i11 >= i4) { block = 10; continue; }
                case 9:
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i11]);
                    o10 = ((Object[]) o0)[i11];
                    l12 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) o10).eval(Double.longBitsToDouble(l8)));
                    ((double[]) o1)[i11] = Double.longBitsToDouble(l12);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l12));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l4));
                    i11 = i11 + 1;
                    block = 8; continue;
                case 10:
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l2)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(l6);
            }
        }
    }

    /** getPos(DI)D */
    public static double getPos(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 + -1;
                    if (i0 >= i2) { block = 4; continue; }
                case 2:
                    l2 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits1));
                    if (i4 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l2));
                    i0 = i0 + 1;
                    block = 1; continue;
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve;
                    oA3 = ((Object[]) o2)[arg2];
                    oA3 = ((Object[]) oA3)[i0];
                    l0 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) oA3).eval(Double.longBitsToDouble(bits1)));
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getPos(D[D)V */
    public static void getPos$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i3 = i3 + -1;
                    if (i1 >= i3) { block = 4; continue; }
                case 2:
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits1));
                    if (i4 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l2));
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve;
                    o2 = ((Object[]) o2)[i0];
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    l3 = Double.doubleToRawLongBits(((double[]) o3)[i1]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l3));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) o2).eval(Double.longBitsToDouble(l3)));
                    ((double[]) arg2)[i0] = Double.longBitsToDouble(l2);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** getPos(D[F)V */
    public static void getPos$3(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i3 = i3 + -1;
                    if (i1 >= i3) { block = 4; continue; }
                case 2:
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits1));
                    if (i4 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l2));
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve;
                    o2 = ((Object[]) o2)[i0];
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    l3 = Double.doubleToRawLongBits(((double[]) o3)[i1]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l3));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) o2).eval(Double.longBitsToDouble(l3)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    ((float[]) arg2)[i0] = Float.intBitsToFloat(i2);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** getVelocity(D[D)V */
    public static void getVelocity(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i3 = i3 + -1;
                    if (i1 >= i3) { block = 4; continue; }
                case 2:
                    l2 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l2), Double.longBitsToDouble(bits1));
                    if (i4 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l2));
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve;
                    o2 = ((Object[]) o2)[i0];
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    l3 = Double.doubleToRawLongBits(((double[]) o3)[i1]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l3));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic) o2).vel(Double.longBitsToDouble(l3)));
                    ((double[]) arg2)[i0] = Double.longBitsToDouble(l2);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** setup([[D)V */
    public static void setup(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l2 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    i1 = java.lang.reflect.Array.getLength(o1);
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mDimensionality = i1;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mPoints = i2;
                    i3 = 2;
                    o3 = new int[i3];
                    i4 = 1;
                    ((int[]) o3)[i4] = i2;
                    ((int[]) o3)[i0] = i1;
                    o1 = api.java.lang.Double.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o3);
                    o1 = bridge.Runtime.cast(o1, double[][].class);
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCtl = o1;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mDimensionality;
                    o1 = new api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[i1][];
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve = o1;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mDimensionality;
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    i2 = i0;
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mPoints;
                    if (i2 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCtl;
                    o3 = ((Object[]) o3)[i1];
                    o5 = ((Object[]) arg1)[i2];
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i1]);
                    ((double[]) o3)[i2] = Double.longBitsToDouble(l5);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = i0;
                case 7:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mDimensionality;
                    if (iA1 >= i1) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve;
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCtl;
                    o2 = ((Object[]) o2)[iA1];
                    i3 = java.lang.reflect.Array.getLength(o2);
                    o2 = api.androidx.constraintlayout.core.motion.utils.HyperSpline.calcNaturalCubic(i3, o2);
                    ((Object[]) o1)[iA1] = o2;
                    iA1 = iA1 + 1;
                    block = 7; continue;
                case 9:
                    iA1 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mPoints;
                    iA1 = iA1 - i4;
                    arg1 = new double[iA1];
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength = arg1;
                    l2 = 0L;
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength = Double.longBitsToDouble(l2);
                    arg1 = new api.androidx.constraintlayout.core.motion.utils.HyperSpline$Cubic[i1];
                    i1 = i0;
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i2) { block = 15; continue; }
                case 11:
                    i2 = i0;
                case 12:
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mDimensionality;
                    if (i2 >= i3) { block = 14; continue; }
                case 13:
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurve;
                    o3 = ((Object[]) o3)[i2];
                    o3 = ((Object[]) o3)[i1];
                    ((Object[]) arg1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 12; continue;
                case 14:
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength);
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mCurveLength;
                    l5 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).approxLength(arg1));
                    ((double[]) o4)[i1] = Double.longBitsToDouble(l5);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l5));
                    ((api.androidx.constraintlayout.core.motion.utils.HyperSpline) self).mTotalLength = Double.longBitsToDouble(l2);
                    i1 = i1 + 1;
                    block = 10; continue;
                case 15:
                    return;
            }
        }
    }
}
