package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.SpringStopEngine */
public final class SpringStopEngine {
    public static final double UNSET = 0x1.fffffffffffffp+1023d;
    public int mBoundaryMode;
    public double mDamping;
    public boolean mInitialized;
    public float mLastTime;
    public double mLastVelocity;
    public float mMass;
    public float mPos;
    public double mStiffness;
    public float mStopThreshold;
    public double mTargetPos;
    public float mV;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L;
        ((api.java.lang.Object) self).$init();
        l0 = 4602678819172646912L;
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mDamping = Double.longBitsToDouble(l0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mInitialized = i0;
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mBoundaryMode = i0;
        return;
    }

    /** compute(D)V */
    public static void compute(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o4 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l14 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mStiffness);
                    l3 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mDamping);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mMass);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l5));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l5)));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(bits1));
                    l7 = 4616189618054758400L;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l5) * Double.longBitsToDouble(l7));
                    l7 = 4621256167635550208L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) / Double.longBitsToDouble(l5));
                    l5 = 4607182418800017408L;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l5));
                    i5 = (int) Double.longBitsToDouble(l7);
                    l6 = Double.doubleToRawLongBits((double) i5);
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) / Double.longBitsToDouble(l6));
                    i8 = 0;
                    o8 = null;
                case 1:
                    if (i8 >= i5) { block = 10; continue; }
                case 2:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mPos);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l12 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mTargetPos);
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) - Double.longBitsToDouble(l12));
                    l14 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l1));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l10));
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mV);
                    l16 = l1;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mMass);
                    l18 = l3;
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) / Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l6));
                    l20 = 4611686018427387904L;
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) / Double.longBitsToDouble(l20));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) + Double.longBitsToDouble(l14));
                    l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l22 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l2));
                    l22 = Double.doubleToRawLongBits(Double.longBitsToDouble(l22) / Double.longBitsToDouble(l20));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) + Double.longBitsToDouble(l22));
                    l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) - Double.longBitsToDouble(l12));
                    l11 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l14));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l16));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l18));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) - Double.longBitsToDouble(l2));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l1));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l6));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l20));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l11));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mV = Float.intBitsToFloat(i3);
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l6));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) + Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mPos = Float.intBitsToFloat(i1);
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mBoundaryMode;
                    if (i2 <= 0) { block = 9; continue; }
                case 3:
                    i4 = 0;
                    o4 = null;
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i4 >= 0) { block = 6; continue; }
                case 4:
                    i4 = i2 & 1;
                    i9 = 1;
                    if (i4 != i9) { block = 6; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mPos = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mV = Float.intBitsToFloat(i1);
                case 6:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mPos);
                    i3 = 0x3f800000;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i3 <= 0) { block = 9; continue; }
                case 7:
                    i2 = i2 & 2;
                    i3 = 2;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i2 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mPos = Float.intBitsToFloat(i2);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mV);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) o0).mV = Float.intBitsToFloat(i1);
                case 9:
                    i8 = i8 + 1;
                    l1 = l16;
                    l3 = l18;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** debug(Ljava/lang/String;F)Ljava/lang/String; */
    public static Object debug(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** getAcceleration()F */
    public static float getAcceleration(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        l0 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mStiffness);
        l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mDamping);
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mPos);
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
        l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mTargetPos);
        l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) - Double.longBitsToDouble(l6));
        l0 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l0));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l4));
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mV);
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
        l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
        l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mMass);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** getInterpolation(F)F */
    public static float getInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mLastTime);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).compute(Double.longBitsToDouble(l0));
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mLastTime = Float.intBitsToFloat(bits1);
        bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mPos);
        return Float.intBitsToFloat(bits1);
    }

    /** getVelocity()F */
    public static float getVelocity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return Float.intBitsToFloat(i0);
    }

    /** getVelocity(F)F */
    public static float getVelocity$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mV);
        return Float.intBitsToFloat(bits1);
    }

    /** isStopped()Z */
    public static int isStopped(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i2 = 0, i4 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mPos);
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mTargetPos);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mStiffness);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mV);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mMass);
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l4));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l0));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l0));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) + Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l2));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l4)));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mStopThreshold);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** log(Ljava/lang/String;)V */
    public static void log(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.Throwable.$allocate();
        ((api.java.lang.Throwable) o0).$init();
        o0 = ((api.java.lang.Throwable) o0).getStackTrace();
        i1 = 1;
        o0 = ((Object[]) o0)[i1];
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ".(";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ":";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
        ((api.java.lang.StringBuilder) o1).append(i2);
        o2 = ") ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o0 = ((api.java.lang.StackTraceElement) o0).getMethodName();
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = "() ";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.java.lang.System.out;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
        ((api.java.io.PrintStream) o1).println(arg1);
        return;
    }

    /** springConfig(FFFFFFFI)V */
    public static void springConfig(Object self, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, int arg8) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        Object oA1 = null, oA2 = null;
        long l0 = 0L, lA1 = 0L;
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mTargetPos = Double.longBitsToDouble(l0);
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits6));
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mDamping = Double.longBitsToDouble(l0);
        bits2 = 0;
        oA2 = null;
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mInitialized = bits2;
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mPos = Float.intBitsToFloat(bits1);
        lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits3));
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mLastVelocity = Double.longBitsToDouble(lA1);
        lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits5));
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mStiffness = Double.longBitsToDouble(lA1);
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mMass = Float.intBitsToFloat(bits4);
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mStopThreshold = Float.intBitsToFloat(bits7);
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mBoundaryMode = arg8;
        bits1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.core.motion.utils.SpringStopEngine) self).mLastTime = Float.intBitsToFloat(bits1);
        return;
    }
}
