package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.LinearCurveFit */
public final class LinearCurveFit {
    public static final String TAG = "LinearCurveFit";
    public boolean mExtrapolate;
    /** [D */
    public double[] mSlopeTemp;
    /** [D */
    public double[] mT;
    public double mTotalLength;
    /** [[D */
    public double[][] mY;

    /** <init>([D[[D)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0;
        long l0 = 0L, l1 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) self).$init();
                    l0 = 9221120237041090560L;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mTotalLength = Double.longBitsToDouble(l0);
                    i0 = 1;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mExtrapolate = i0;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg2)[i0];
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o2 = new double[i1];
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp = o2;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT = arg1;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY = arg2;
                    i2 = 2;
                    if (i1 <= i2) { block = 7; continue; }
                case 1:
                    l1 = 0L;
                    i3 = i0;
                    l4 = l1;
                case 2:
                    l6 = l4;
                    i8 = java.lang.reflect.Array.getLength(arg1);
                    if (i3 >= i8) { block = 6; continue; }
                case 3:
                    o8 = ((Object[]) arg2)[i3];
                    l8 = Double.doubleToRawLongBits(((double[]) o8)[i0]);
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l4));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l6));
                    api.java.lang.Math.hypot(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                case 5:
                    i3 = i3 + 1;
                    l4 = l8;
                    block = 2; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mTotalLength = Double.longBitsToDouble(l1);
                case 7:
                    return;
            }
        }
    }

    /** getLength2D(D)D */
    public static double getLength2D(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o4 = null, o5 = null, o9 = null, o13 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i12 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) o0).mTotalLength);
                    i1 = api.java.lang.Double.isNaN(Double.longBitsToDouble(l1));
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(l2);
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) o0).mT;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i5 = 0;
                    o5 = null;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i6 > 0) { block = 4; continue; }
                case 3:
                    return Double.longBitsToDouble(l2);
                case 4:
                    i6 = 1;
                    i4 = i4 - i6;
                    l7 = Double.doubleToRawLongBits(((double[]) o1)[i4]);
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l7));
                    if (i1 < 0) { block = 6; continue; }
                case 5:
                    l1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) o0).mTotalLength);
                    return Double.longBitsToDouble(l1);
                case 6:
                    l7 = l2;
                    l9 = l7;
                    l11 = l9;
                    i1 = i5;
                case 7:
                    if (i1 >= i4) { block = 15; continue; }
                case 8:
                    o13 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) o0).mY;
                    o13 = ((Object[]) o13)[i1];
                    l14 = Double.doubleToRawLongBits(((double[]) o13)[i5]);
                    l16 = Double.doubleToRawLongBits(((double[]) o13)[i6]);
                    if (i1 <= 0) { block = 10; continue; }
                case 9:
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l9));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) - Double.longBitsToDouble(l11));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11)));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
                case 10:
                    o9 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) o0).mT;
                    l10 = Double.doubleToRawLongBits(((double[]) o9)[i1]);
                    i12 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l10));
                    if (i12 != 0) { block = 12; continue; }
                case 11:
                    return Double.longBitsToDouble(l7);
                case 12:
                    i12 = i1 + 1;
                    l18 = Double.doubleToRawLongBits(((double[]) o9)[i12]);
                    i9 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l18));
                    if (i9 >= 0) { block = 14; continue; }
                case 13:
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) - Double.longBitsToDouble(l10));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l10));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l18));
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) o0).mY;
                    o1 = ((Object[]) o4)[i1];
                    l9 = Double.doubleToRawLongBits(((double[]) o1)[i5]);
                    o4 = ((Object[]) o4)[i12];
                    l11 = Double.doubleToRawLongBits(((double[]) o4)[i5]);
                    l18 = Double.doubleToRawLongBits(((double[]) o1)[i6]);
                    l4 = Double.doubleToRawLongBits(((double[]) o4)[i6]);
                    l20 = 4607182418800017408L;
                    l20 = Double.doubleToRawLongBits(Double.longBitsToDouble(l20) - Double.longBitsToDouble(l2));
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) * Double.longBitsToDouble(l20));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    l18 = Double.doubleToRawLongBits(Double.longBitsToDouble(l18) + Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) - Double.longBitsToDouble(l18));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l20));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l2));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l11));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l9));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l4), Double.longBitsToDouble(l14)));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l1));
                    return Double.longBitsToDouble(l7);
                case 14:
                    i1 = i12;
                    l9 = l14;
                    l11 = l16;
                    block = 7; continue;
                case 15:
                    return Double.longBitsToDouble(l2);
            }
        }
    }

    /** getPos(DI)D */
    public static double getPos(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mExtrapolate;
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 6; continue; }
                case 1:
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i2 > 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o0 = ((Object[]) o0)[i3];
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[arg2]);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).getSlope(Double.longBitsToDouble(l4), arg2));
                case 3:
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l0);
                case 4:
                    i2 = i1 + -1;
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i2]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i0 < 0) { block = 10; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o0 = ((Object[]) o0)[i2];
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[arg2]);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l4));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).getSlope(Double.longBitsToDouble(l4), arg2));
                    block = 3; continue;
                case 6:
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i2 > 0) { block = 8; continue; }
                case 7:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA1 = ((Object[]) oA1)[i3];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[arg2]);
                    return Double.longBitsToDouble(bits1);
                case 8:
                    i2 = i1 + -1;
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i2]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i0 < 0) { block = 10; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA1 = ((Object[]) oA1)[i2];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[arg2]);
                    return Double.longBitsToDouble(bits1);
                case 10:
                    i0 = i1 + -1;
                    if (i3 >= i0) { block = 16; continue; }
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i2 != 0) { block = 13; continue; }
                case 12:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA1 = ((Object[]) oA1)[i3];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[arg2]);
                    return Double.longBitsToDouble(bits1);
                case 13:
                    i2 = i3 + 1;
                    l6 = Double.doubleToRawLongBits(((double[]) o0)[i2]);
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i0 >= 0) { block = 15; continue; }
                case 14:
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l4));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l4));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l6));
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o1 = ((Object[]) o0)[i3];
                    l3 = Double.doubleToRawLongBits(((double[]) o1)[arg2]);
                    o0 = ((Object[]) o0)[i2];
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[arg2]);
                    l5 = 4607182418800017408L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(bits1));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l5));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l0));
                    return Double.longBitsToDouble(l3);
                case 15:
                    i3 = i2;
                    block = 10; continue;
                case 16:
                    bits1 = 0L;
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getPos(D[D)V */
    public static void getPos$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        long l0 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    i3 = 0;
                    o3 = null;
                    o2 = ((Object[]) o2)[i3];
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mExtrapolate;
                    if (i4 == 0) { block = 11; continue; }
                case 1:
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 > 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).getSlope(Double.longBitsToDouble(l4), o0);
                    i0 = i3;
                case 3:
                    if (i0 >= i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o1 = ((Object[]) o1)[i3];
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    l8 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l6));
                    ((double[]) arg2)[i0] = Double.longBitsToDouble(l4);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    i4 = i1 + -1;
                    l5 = Double.doubleToRawLongBits(((double[]) o0)[i4]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i0 < 0) { block = 20; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).getSlope(Double.longBitsToDouble(l5), o0);
                case 8:
                    if (i3 >= i2) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o0 = ((Object[]) o0)[i4];
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l5));
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    l7 = Double.doubleToRawLongBits(((double[]) o7)[i3]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l5));
                    ((double[]) arg2)[i3] = Double.longBitsToDouble(l0);
                    i3 = i3 + 1;
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i4 > 0) { block = 16; continue; }
                case 12:
                    iA1 = i3;
                case 13:
                    if (iA1 >= i2) { block = 15; continue; }
                case 14:
                    oA2 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA2 = ((Object[]) oA2)[i3];
                    l0 = Double.doubleToRawLongBits(((double[]) oA2)[iA1]);
                    ((double[]) arg2)[iA1] = Double.longBitsToDouble(l0);
                    iA1 = iA1 + 1;
                    block = 13; continue;
                case 15:
                    return;
                case 16:
                    i4 = i1 + -1;
                    l5 = Double.doubleToRawLongBits(((double[]) o0)[i4]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i0 < 0) { block = 20; continue; }
                case 17:
                    if (i3 >= i2) { block = 19; continue; }
                case 18:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA1 = ((Object[]) oA1)[i4];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[i3]);
                    ((double[]) arg2)[i3] = Double.longBitsToDouble(bits1);
                    i3 = i3 + 1;
                    block = 17; continue;
                case 19:
                    return;
                case 20:
                    i0 = i3;
                case 21:
                    i4 = i1 + -1;
                    if (i0 >= i4) { block = 32; continue; }
                case 22:
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l4 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i4 != 0) { block = 26; continue; }
                case 23:
                    i4 = i3;
                case 24:
                    if (i4 >= i2) { block = 26; continue; }
                case 25:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o5 = ((Object[]) o5)[i0];
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    ((double[]) arg2)[i4] = Double.longBitsToDouble(l5);
                    i4 = i4 + 1;
                    block = 24; continue;
                case 26:
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i5 = i0 + 1;
                    l6 = Double.doubleToRawLongBits(((double[]) o4)[i5]);
                    i8 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i8 >= 0) { block = 31; continue; }
                case 27:
                    l8 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l8));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l8));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l6));
                case 28:
                    if (i3 >= i2) { block = 30; continue; }
                case 29:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o4 = ((Object[]) o1)[i0];
                    l6 = Double.doubleToRawLongBits(((double[]) o4)[i3]);
                    o1 = ((Object[]) o1)[i5];
                    l8 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    l10 = 4607182418800017408L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    ((double[]) arg2)[i3] = Double.longBitsToDouble(l6);
                    i3 = i3 + 1;
                    block = 28; continue;
                case 30:
                    return;
                case 31:
                    i0 = i5;
                    block = 21; continue;
                case 32:
                    return;
            }
        }
    }

    /** getPos(D[F)V */
    public static void getPos$3(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    i3 = 0;
                    o3 = null;
                    o2 = ((Object[]) o2)[i3];
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mExtrapolate;
                    if (i4 == 0) { block = 11; continue; }
                case 1:
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 > 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).getSlope(Double.longBitsToDouble(l4), o0);
                    i0 = i3;
                case 3:
                    if (i0 >= i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o1 = ((Object[]) o1)[i3];
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l6 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l6));
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    l8 = Double.doubleToRawLongBits(((double[]) o1)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l6));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    ((float[]) arg2)[i0] = Float.intBitsToFloat(i1);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    i4 = i1 + -1;
                    l5 = Double.doubleToRawLongBits(((double[]) o0)[i4]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i0 < 0) { block = 20; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).getSlope(Double.longBitsToDouble(l5), o0);
                case 8:
                    if (i3 >= i2) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o0 = ((Object[]) o0)[i4];
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l5));
                    o7 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mSlopeTemp;
                    l7 = Double.doubleToRawLongBits(((double[]) o7)[i3]);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l5));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    ((float[]) arg2)[i3] = Float.intBitsToFloat(i0);
                    i3 = i3 + 1;
                    block = 8; continue;
                case 10:
                    return;
                case 11:
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i4 > 0) { block = 16; continue; }
                case 12:
                    iA1 = i3;
                case 13:
                    if (iA1 >= i2) { block = 15; continue; }
                case 14:
                    oA2 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA2 = ((Object[]) oA2)[i3];
                    l0 = Double.doubleToRawLongBits(((double[]) oA2)[iA1]);
                    iA2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    ((float[]) arg2)[iA1] = Float.intBitsToFloat(iA2);
                    iA1 = iA1 + 1;
                    block = 13; continue;
                case 15:
                    return;
                case 16:
                    i4 = i1 + -1;
                    l5 = Double.doubleToRawLongBits(((double[]) o0)[i4]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l5));
                    if (i0 < 0) { block = 20; continue; }
                case 17:
                    if (i3 >= i2) { block = 19; continue; }
                case 18:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA1 = ((Object[]) oA1)[i4];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[i3]);
                    iA1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(bits1));
                    ((float[]) arg2)[i3] = Float.intBitsToFloat(iA1);
                    i3 = i3 + 1;
                    block = 17; continue;
                case 19:
                    return;
                case 20:
                    i0 = i3;
                case 21:
                    i4 = i1 + -1;
                    if (i0 >= i4) { block = 32; continue; }
                case 22:
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    l4 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i4 != 0) { block = 26; continue; }
                case 23:
                    i4 = i3;
                case 24:
                    if (i4 >= i2) { block = 26; continue; }
                case 25:
                    o5 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o5 = ((Object[]) o5)[i0];
                    l5 = Double.doubleToRawLongBits(((double[]) o5)[i4]);
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    ((float[]) arg2)[i4] = Float.intBitsToFloat(i5);
                    i4 = i4 + 1;
                    block = 24; continue;
                case 26:
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i5 = i0 + 1;
                    l6 = Double.doubleToRawLongBits(((double[]) o4)[i5]);
                    i8 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i8 >= 0) { block = 31; continue; }
                case 27:
                    l8 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l8));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l8));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l6));
                case 28:
                    if (i3 >= i2) { block = 30; continue; }
                case 29:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    o4 = ((Object[]) o1)[i0];
                    l6 = Double.doubleToRawLongBits(((double[]) o4)[i3]);
                    o1 = ((Object[]) o1)[i5];
                    l8 = Double.doubleToRawLongBits(((double[]) o1)[i3]);
                    l10 = 4607182418800017408L;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(bits1));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((float[]) arg2)[i3] = Float.intBitsToFloat(i1);
                    i3 = i3 + 1;
                    block = 28; continue;
                case 30:
                    return;
                case 31:
                    i0 = i5;
                    block = 21; continue;
                case 32:
                    return;
            }
        }
    }

    /** getSlope(DI)D */
    public static double getSlope(Object self, double arg1, int arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    l3 = Double.doubleToRawLongBits(((double[]) o0)[i2]);
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i5 >= 0) { block = 2; continue; }
                case 1:
                    bits1 = l3;
                    block = 4; continue;
                case 2:
                    i3 = i1 + -1;
                    l3 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l3));
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i0 = i1 + -1;
                    if (i2 >= i0) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i3 = i2 + 1;
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 > 0) { block = 7; continue; }
                case 6:
                    bits1 = Double.doubleToRawLongBits(((double[]) o0)[i2]);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA2 = ((Object[]) oA1)[i2];
                    l0 = Double.doubleToRawLongBits(((double[]) oA2)[arg2]);
                    oA1 = ((Object[]) oA1)[i3];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[arg2]);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l0));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l4));
                    return Double.longBitsToDouble(bits1);
                case 7:
                    i2 = i3;
                    block = 4; continue;
                case 8:
                    bits1 = 0L;
                    return Double.longBitsToDouble(bits1);
            }
        }
    }

    /** getSlope(D[D)V */
    public static void getSlope$2(Object self, double arg1, Object arg2) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    i3 = 0;
                    o3 = null;
                    o2 = ((Object[]) o2)[i3];
                    i2 = java.lang.reflect.Array.getLength(o2);
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i3]);
                    i6 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i6 > 0) { block = 2; continue; }
                case 1:
                    bits1 = l4;
                    block = 4; continue;
                case 2:
                    i4 = i1 + -1;
                    l4 = Double.doubleToRawLongBits(((double[]) o0)[i4]);
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l4));
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    i0 = i3;
                case 5:
                    i4 = i1 + -1;
                    if (i0 >= i4) { block = 11; continue; }
                case 6:
                    o4 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
                    i5 = i0 + 1;
                    l6 = Double.doubleToRawLongBits(((double[]) o4)[i5]);
                    i8 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l6));
                    if (i8 > 0) { block = 10; continue; }
                case 7:
                    bits1 = Double.doubleToRawLongBits(((double[]) o4)[i0]);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(bits1));
                case 8:
                    if (i3 >= i2) { block = 11; continue; }
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mY;
                    oA2 = ((Object[]) oA1)[i0];
                    l8 = Double.doubleToRawLongBits(((double[]) oA2)[i3]);
                    oA1 = ((Object[]) oA1)[i5];
                    bits1 = Double.doubleToRawLongBits(((double[]) oA1)[i3]);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l8));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l6));
                    ((double[]) arg2)[i3] = Double.longBitsToDouble(bits1);
                    i3 = i3 + 1;
                    block = 8; continue;
                case 10:
                    i0 = i5;
                    block = 5; continue;
                case 11:
                    return;
            }
        }
    }

    /** getTimePoints()[D */
    public static Object getTimePoints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.LinearCurveFit) self).mT;
        return o0;
    }
}
