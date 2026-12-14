package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc */
public final class ArcCurveFit$Arc {
    public static final double EPSILON = 0x1.0624dd2f1a9fcp-10d;
    public static final String TAG = "Arc";
    /** [D */
    public static double[] ourPercent;
    public boolean linear;
    public double mArcDistance;
    public double mArcVelocity;
    public double mEllipseA;
    public double mEllipseB;
    public double mEllipseCenterX;
    public double mEllipseCenterY;
    /** [D */
    public double[] mLut;
    public double mOneOverDeltaTime;
    public double mTime1;
    public double mTime2;
    public double mTmpCosAngle;
    public double mTmpSinAngle;
    public boolean mVertical;
    public double mX1;
    public double mX2;
    public double mY1;
    public double mY2;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 91;
        o0 = new double[i0];
        api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent = o0;
        return;
    }

    /** <init>(IDDDDDD)V */
    public static void initialize(Object self, int arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) throws Throwable {
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        long bits4 = Double.doubleToRawLongBits(arg4);
        long bits5 = Double.doubleToRawLongBits(arg5);
        long bits6 = Double.doubleToRawLongBits(arg6);
        long bits7 = Double.doubleToRawLongBits(arg7);
        Object o0 = null, o4 = null, o9 = null, o14 = null;
        int i0 = 0, i1 = 0, i4 = 0, i14 = 0, i15 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l10 = 0L, l12 = 0L, l16 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    i0 = arg1;
                    l1 = bits2;
                    l3 = bits3;
                    l5 = bits4;
                    l7 = bits5;
                    l10 = bits6;
                    l12 = bits7;
                    ((api.java.lang.Object) self).$init();
                    i14 = 0;
                    o14 = null;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).linear = i14;
                    i15 = 1;
                    if (i0 != i15) { block = 2; continue; }
                case 1:
                    i14 = i15;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mVertical = i14;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mTime1 = Double.longBitsToDouble(l1);
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mTime2 = Double.longBitsToDouble(l3);
                    l16 = 4607182418800017408L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l1));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l16) / Double.longBitsToDouble(l1));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mOneOverDeltaTime = Double.longBitsToDouble(l1);
                    i1 = 3;
                    if (i1 != i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).linear = i15;
                case 4:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l5));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l12) - Double.longBitsToDouble(l7));
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).linear;
                    if (i4 != 0) { block = 21; continue; }
                case 5:
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l0)));
                    l18 = 4562254508917369340L;
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l16), Double.longBitsToDouble(l18));
                    if (i4 < 0) { block = 21; continue; }
                case 6:
                    l16 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l2)));
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l16), Double.longBitsToDouble(l18));
                    if (i4 >= 0) { block = 8; continue; }
                case 7:
                    block = 21; continue;
                case 8:
                    i4 = 101;
                    o4 = new double[i4];
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mLut = o4;
                    i4 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mVertical;
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    i14 = -1;
                    block = 11; continue;
                case 10:
                    i14 = i15;
                case 11:
                    l12 = Double.doubleToRawLongBits((double) i14);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l12));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mEllipseA = Double.longBitsToDouble(l0);
                    if (i4 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i15 = -1;
                case 14:
                    l0 = Double.doubleToRawLongBits((double) i15);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mEllipseB = Double.longBitsToDouble(l2);
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    l0 = l10;
                    block = 17; continue;
                case 16:
                    l0 = l5;
                case 17:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mEllipseCenterX = Double.longBitsToDouble(l0);
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    l0 = l7;
                    block = 20; continue;
                case 19:
                    l0 = bits7;
                case 20:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mEllipseCenterY = Double.longBitsToDouble(l0);
                    o0 = self;
                    l1 = bits4;
                    l3 = bits5;
                    l5 = bits6;
                    l7 = bits7;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).buildTable(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3), Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mArcDistance);
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mOneOverDeltaTime);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mArcVelocity = Double.longBitsToDouble(l0);
                    return;
                case 21:
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).linear = i15;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mX1 = Double.longBitsToDouble(l5);
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mX2 = Double.longBitsToDouble(l10);
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mY1 = Double.longBitsToDouble(l7);
                    l4 = bits7;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mY2 = Double.longBitsToDouble(l4);
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0)));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mArcDistance = Double.longBitsToDouble(l4);
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mOneOverDeltaTime);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mArcVelocity = Double.longBitsToDouble(l4);
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mTime2);
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mTime1);
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) / Double.longBitsToDouble(l10));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mEllipseCenterX = Double.longBitsToDouble(l0);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o9).mEllipseCenterY = Double.longBitsToDouble(l2);
                    return;
            }
        }
    }

    /** buildTable(DDDD)V */
    public static void buildTable(Object self, double arg1, double arg2, double arg3, double arg4) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long bits2 = Double.doubleToRawLongBits(arg2);
        long bits3 = Double.doubleToRawLongBits(arg3);
        long bits4 = Double.doubleToRawLongBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o7 = null, o8 = null, o10 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l8 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l16 = 0L, l18 = 0L, lA4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits3) - Double.longBitsToDouble(bits1));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) - Double.longBitsToDouble(bits4));
                    i8 = 0;
                    o8 = null;
                    l9 = 0L;
                    l11 = 0L;
                    l13 = 0L;
                case 1:
                    o15 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent;
                    i7 = java.lang.reflect.Array.getLength(o15);
                    if (i8 >= i7) { block = 6; continue; }
                case 2:
                    l16 = 4636033603912859648L;
                    l5 = Double.doubleToRawLongBits((double) i8);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l16));
                    i7 = java.lang.reflect.Array.getLength(o15);
                    i7 = i7 + -1;
                    lA4 = l9;
                    l9 = Double.doubleToRawLongBits((double) i7);
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) / Double.longBitsToDouble(l9));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l5)));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l5)));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l5)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l1));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l3));
                    if (i8 <= 0) { block = 4; continue; }
                case 3:
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) - Double.longBitsToDouble(l11));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) - Double.longBitsToDouble(l13));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l11), Double.longBitsToDouble(l13)));
                    l13 = lA4;
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l13));
                    o7 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent;
                    ((double[]) o7)[i8] = Double.longBitsToDouble(l11);
                    block = 5; continue;
                case 4:
                    l13 = lA4;
                    l11 = l13;
                case 5:
                    i8 = i8 + 1;
                    l13 = l5;
                    l18 = l9;
                    l9 = l11;
                    l11 = l18;
                    block = 1; continue;
                case 6:
                    l13 = l9;
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mArcDistance = Double.longBitsToDouble(l13);
                    i1 = 0;
                    o1 = null;
                case 7:
                    o2 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 9; continue; }
                case 8:
                    l3 = Double.doubleToRawLongBits(((double[]) o2)[i1]);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l13));
                    ((double[]) o2)[i1] = Double.longBitsToDouble(l3);
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    i7 = 0;
                    o7 = null;
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mLut;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i7 >= i2) { block = 17; continue; }
                case 11:
                    l2 = Double.doubleToRawLongBits((double) i7);
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i1 = i1 + -1;
                    l4 = Double.doubleToRawLongBits((double) i1);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
                    o1 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent;
                    i1 = api.java.util.Arrays.binarySearch(o1, Double.longBitsToDouble(l2));
                    if (i1 < 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mLut;
                    l3 = Double.doubleToRawLongBits((double) i1);
                    o1 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i1 = i1 + -1;
                    l5 = Double.doubleToRawLongBits((double) i1);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) / Double.longBitsToDouble(l5));
                    ((double[]) o2)[i7] = Double.longBitsToDouble(l3);
                    l4 = 0L;
                    block = 16; continue;
                case 13:
                    i4 = -1;
                    if (i1 != i4) { block = 15; continue; }
                case 14:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mLut;
                    l4 = 0L;
                    ((double[]) o1)[i7] = Double.longBitsToDouble(l4);
                    block = 16; continue;
                case 15:
                    l4 = 0L;
                    i1 = -i1;
                    i6 = i1 + -2;
                    i1 = i1 + -1;
                    l8 = Double.doubleToRawLongBits((double) i6);
                    o10 = api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc.ourPercent;
                    l11 = Double.doubleToRawLongBits(((double[]) o10)[i6]);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l11));
                    l13 = Double.doubleToRawLongBits(((double[]) o10)[i1]);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l11));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l13));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l2));
                    i1 = java.lang.reflect.Array.getLength(o10);
                    i1 = i1 + -1;
                    l1 = Double.doubleToRawLongBits((double) i1);
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l1));
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) o0).mLut;
                    ((double[]) o1)[i7] = Double.longBitsToDouble(l8);
                case 16:
                    i7 = i7 + 1;
                    block = 10; continue;
                case 17:
                    return;
            }
        }
    }

    /** getDX()D */
    public static double getDX(Object self) throws Throwable {
        int i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseA);
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpCosAngle);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseB);
                    l2 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpSinAngle);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mArcVelocity);
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mVertical;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l0));
                case 2:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getDY()D */
    public static double getDY(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseA);
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpCosAngle);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseB);
                    l2 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpSinAngle);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mArcVelocity);
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l0));
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mVertical;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
                    block = 3; continue;
                case 2:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                case 3:
                    return Double.longBitsToDouble(l0);
            }
        }
    }

    /** getLinearDX(D)D */
    public static double getLinearDX(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseCenterX);
        return Double.longBitsToDouble(bits1);
    }

    /** getLinearDY(D)D */
    public static double getLinearDY(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseCenterY);
        return Double.longBitsToDouble(bits1);
    }

    /** getLinearX(D)D */
    public static double getLinearX(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L, l2 = 0L;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTime1);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mOneOverDeltaTime);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mX1);
        l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mX2);
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(bits1));
        return Double.longBitsToDouble(l0);
    }

    /** getLinearY(D)D */
    public static double getLinearY(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        long l0 = 0L, l2 = 0L;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTime1);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mOneOverDeltaTime);
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mY1);
        l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mY2);
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
        bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l2));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(bits1));
        return Double.longBitsToDouble(l0);
    }

    /** getX()D */
    public static double getX(Object self) throws Throwable {
        long l0 = 0L, l2 = 0L, l4 = 0L;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseCenterX);
        l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseA);
        l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpSinAngle);
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** getY()D */
    public static double getY(Object self) throws Throwable {
        long l0 = 0L, l2 = 0L, l4 = 0L;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseCenterY);
        l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mEllipseB);
        l4 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpCosAngle);
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l2));
        return Double.longBitsToDouble(l0);
    }

    /** lookup(D)D */
    public static double lookup(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null;
        int i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i2 > 0) { block = 2; continue; }
                case 1:
                    return Double.longBitsToDouble(l0);
                case 2:
                    l0 = 4607182418800017408L;
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(bits1), Double.longBitsToDouble(l0));
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    return Double.longBitsToDouble(l0);
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mLut;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -1;
                    l1 = Double.doubleToRawLongBits((double) i1);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l1));
                    i1 = (int) Double.longBitsToDouble(bits1);
                    l2 = Double.doubleToRawLongBits((double) i1);
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
                    i1 = i1 + 1;
                    l0 = Double.doubleToRawLongBits(((double[]) o0)[i1]);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
                    bits1 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) * Double.longBitsToDouble(l0));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(bits1));
                    return Double.longBitsToDouble(l2);
            }
        }
    }

    /** setPoint(D)V */
    public static void setPoint(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mVertical;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTime2);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(bits1));
                    block = 3; continue;
                case 2:
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTime1);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) - Double.longBitsToDouble(l0));
                case 3:
                    bits1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mOneOverDeltaTime);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
                    bits1 = 4609753056924675352L;
                    l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).lookup(Double.longBitsToDouble(l0)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(bits1));
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l0)));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpSinAngle = Double.longBitsToDouble(bits1);
                    bits1 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l0)));
                    ((api.androidx.constraintlayout.core.motion.utils.ArcCurveFit$Arc) self).mTmpCosAngle = Double.longBitsToDouble(bits1);
                    return;
            }
        }
    }
}
