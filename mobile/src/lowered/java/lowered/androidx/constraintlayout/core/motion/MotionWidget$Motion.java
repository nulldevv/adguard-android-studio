package lowered.androidx.constraintlayout.core.motion;

/** androidx.constraintlayout.core.motion.MotionWidget$Motion */
public final class MotionWidget$Motion {
    public static final int INTERPOLATOR_REFERENCE_ID = -2;
    public static final int INTERPOLATOR_UNDEFINED = -3;
    public static final int SPLINE_STRING = -1;
    public int mAnimateCircleAngleTo;
    public int mAnimateRelativeTo;
    public int mDrawPath;
    public float mMotionStagger;
    public int mPathMotionArc;
    public float mPathRotate;
    public int mPolarRelativeTo;
    public int mQuantizeInterpolatorID;
    public String mQuantizeInterpolatorString;
    public int mQuantizeInterpolatorType;
    public float mQuantizeMotionPhase;
    public int mQuantizeMotionSteps;
    public String mTransitionEasing;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mAnimateRelativeTo = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mAnimateCircleAngleTo = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mTransitionEasing = o2;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mPathMotionArc = i0;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mDrawPath = i1;
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mMotionStagger = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mPolarRelativeTo = i0;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mPathRotate = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mQuantizeMotionPhase = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mQuantizeMotionSteps = i0;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mQuantizeInterpolatorString = o2;
        i1 = -3;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mQuantizeInterpolatorType = i1;
        ((api.androidx.constraintlayout.core.motion.MotionWidget$Motion) self).mQuantizeInterpolatorID = i0;
        return;
    }
}
