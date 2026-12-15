package androidx.constraintlayout.core.motion;

/** MotionWidget.java */
public class MotionWidget$Motion {
    private static final int INTERPOLATOR_REFERENCE_ID = -2;
    private static final int INTERPOLATOR_UNDEFINED = -3;
    private static final int SPLINE_STRING = -1;
    public int mAnimateCircleAngleTo;
    public int mAnimateRelativeTo = -1;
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

    public MotionWidget$Motion() {
        this.mAnimateCircleAngleTo = 0;
        this.mTransitionEasing = null;
        this.mPathMotionArc = -1;
        this.mDrawPath = 0;
        this.mMotionStagger = Float.NaN;
        this.mPolarRelativeTo = -1;
        this.mPathRotate = Float.NaN;
        this.mQuantizeMotionPhase = Float.NaN;
        this.mQuantizeMotionSteps = -1;
        this.mQuantizeInterpolatorString = null;
        this.mQuantizeInterpolatorType = -3;
        this.mQuantizeInterpolatorID = -1;
    }
}
