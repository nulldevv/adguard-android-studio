package lowered.androidx.core.view;

/** androidx.core.view.DifferentialMotionFlingController */
public final class DifferentialMotionFlingController {
    /** Landroid/content/Context; */
    public Object mContext;
    /** [I */
    public int[] mFlingVelocityThresholds;
    public float mLastFlingVelocity;
    public int mLastProcessedAxis;
    public int mLastProcessedDeviceId;
    public int mLastProcessedSource;
    /** Landroidx/core/view/DifferentialMotionFlingTarget; */
    public Object mTarget;
    /** Landroidx/core/view/DifferentialMotionFlingController$DifferentialVelocityProvider; */
    public Object mVelocityProvider;
    /** Landroidx/core/view/DifferentialMotionFlingController$FlingVelocityThresholdCalculator; */
    public Object mVelocityThresholdCalculator;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;

    /** <init>(Landroid/content/Context;Landroidx/core/view/DifferentialMotionFlingTarget;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.view.q.$allocate();
        ((api.androidx.core.view.q) o0).$init();
        o1 = api.androidx.core.view.r.$allocate();
        ((api.androidx.core.view.r) o1).$init();
        ((api.androidx.core.view.DifferentialMotionFlingController) self).$init(arg1, arg2, o0, o1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/core/view/DifferentialMotionFlingTarget;Landroidx/core/view/DifferentialMotionFlingController$FlingVelocityThresholdCalculator;Landroidx/core/view/DifferentialMotionFlingController$DifferentialVelocityProvider;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedAxis = i0;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedSource = i0;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedDeviceId = i0;
        i0 = 0x7fffffff;
        i1 = 0;
        o1 = null;
        o0 = new int[] {i0, i1};
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mFlingVelocityThresholds = o0;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mContext = arg1;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mTarget = arg2;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityThresholdCalculator = arg3;
        ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityProvider = arg4;
        return;
    }

    /** a(Landroid/content/Context;[ILandroid/view/MotionEvent;I)V */
    public static void a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        api.androidx.core.view.DifferentialMotionFlingController.calculateFlingVelocityThresholds(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;I)F */
    public static float b(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.DifferentialMotionFlingController.getCurrentVelocity(arg1, arg2, arg3));
        return Float.intBitsToFloat(iA0);
    }

    /** calculateFlingVelocityThresholds(Landroid/content/Context;[ILandroid/view/MotionEvent;I)V */
    public static void calculateFlingVelocityThresholds(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0, iA2 = 0;
        o0 = api.android.view.ViewConfiguration.get(arg1);
        i1 = ((api.android.view.MotionEvent) arg3).getDeviceId();
        i2 = ((api.android.view.MotionEvent) arg3).getSource();
        i1 = api.androidx.core.view.ViewConfigurationCompat.getScaledMinimumFlingVelocity(arg1, o0, i1, arg4, i2);
        i2 = 0;
        o2 = null;
        ((int[]) arg2)[i2] = i1;
        i1 = ((api.android.view.MotionEvent) arg3).getDeviceId();
        iA2 = ((api.android.view.MotionEvent) arg3).getSource();
        iA0 = api.androidx.core.view.ViewConfigurationCompat.getScaledMaximumFlingVelocity(arg1, o0, i1, arg4, iA2);
        iA2 = 1;
        ((int[]) arg2)[iA2] = iA0;
        return;
    }

    /** calculateFlingVelocityThresholds(Landroid/view/MotionEvent;I)Z */
    public static int calculateFlingVelocityThresholds$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getSource();
                    i1 = ((api.android.view.MotionEvent) arg1).getDeviceId();
                    i2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedSource;
                    if (i2 != i0) { block = 5; continue; }
                case 1:
                    i2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedDeviceId;
                    if (i2 != i1) { block = 5; continue; }
                case 2:
                    i2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedAxis;
                    if (i2 == arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 5:
                    o2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityThresholdCalculator;
                    o3 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mContext;
                    o4 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mFlingVelocityThresholds;
                    ((api.androidx.core.view.DifferentialMotionFlingController$FlingVelocityThresholdCalculator) o2).calculateFlingVelocityThresholds(o3, o4, arg1, arg2);
                    ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedSource = i0;
                    ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedDeviceId = i1;
                    ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastProcessedAxis = arg2;
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getCurrentVelocity(Landroid/view/MotionEvent;I)F */
    public static float getCurrentVelocity(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityTracker = o0;
                case 2:
                    o0 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityProvider;
                    o1 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityTracker;
                    iA1 = Float.floatToRawIntBits(((api.androidx.core.view.DifferentialMotionFlingController$DifferentialVelocityProvider) o0).getCurrentVelocity(o1, arg1, arg2));
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getCurrentVelocity(Landroid/view/VelocityTracker;Landroid/view/MotionEvent;I)F */
    public static float getCurrentVelocity$2(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0, iA1 = 0;
        api.androidx.core.view.VelocityTrackerCompat.addMovement(arg1, arg2);
        iA1 = 1000;
        api.androidx.core.view.VelocityTrackerCompat.computeCurrentVelocity(arg1, iA1);
        iA0 = Float.floatToRawIntBits(api.androidx.core.view.VelocityTrackerCompat.getAxisVelocity(arg1, arg3));
        return Float.intBitsToFloat(iA0);
    }

    /** onMotionEvent(Landroid/view/MotionEvent;I)V */
    public static void onMotionEvent(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.DifferentialMotionFlingController) self).calculateFlingVelocityThresholds(arg1, arg2);
                    o1 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mFlingVelocityThresholds;
                    i2 = 0;
                    o2 = null;
                    i1 = ((int[]) o1)[i2];
                    i3 = 0x7fffffff;
                    if (i1 != i3) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityTracker;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.VelocityTracker) arg1).recycle();
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.core.view.DifferentialMotionFlingController) self).mVelocityTracker = arg1;
                case 3:
                    return;
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.androidx.core.view.DifferentialMotionFlingController) self).getCurrentVelocity(arg1, arg2));
                    oA2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mTarget;
                    arg2 = Float.floatToRawIntBits(((api.androidx.core.view.DifferentialMotionFlingTarget) oA2).getScaledScrollFactor());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(iA1)));
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.view.DifferentialMotionFlingController) self).mLastFlingVelocity);
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i1));
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mTarget;
                    ((api.androidx.core.view.DifferentialMotionFlingTarget) oA2).stopDifferentialMotionFling();
                case 8:
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    o0 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mFlingVelocityThresholds;
                    i2 = ((int[]) o0)[i2];
                    i2 = Float.floatToRawIntBits((float) i2);
                    arg2 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i2));
                    if (arg2 >= 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    arg2 = 1;
                    arg2 = ((int[]) o0)[arg2];
                    i0 = -arg2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(iA1), Float.intBitsToFloat(arg2)));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1)));
                    oA2 = ((api.androidx.core.view.DifferentialMotionFlingController) self).mTarget;
                    arg2 = ((api.androidx.core.view.DifferentialMotionFlingTarget) oA2).startDifferentialMotionFling(Float.intBitsToFloat(iA1));
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    i1 = iA1;
                case 12:
                    ((api.androidx.core.view.DifferentialMotionFlingController) self).mLastFlingVelocity = Float.intBitsToFloat(i1);
                    return;
            }
        }
    }
}
