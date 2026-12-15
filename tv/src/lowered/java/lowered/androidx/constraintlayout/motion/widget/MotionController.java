package lowered.androidx.constraintlayout.motion.widget;

/** MotionController.java (androidx.constraintlayout.motion.widget.MotionController) */
public final class MotionController {
    public static final int BOUNCE = 4;
    public static final boolean DEBUG = false;
    public static final int DRAW_PATH_AS_CONFIGURED = 4;
    public static final int DRAW_PATH_BASIC = 1;
    public static final int DRAW_PATH_CARTESIAN = 3;
    public static final int DRAW_PATH_NONE = 0;
    public static final int DRAW_PATH_RECTANGLE = 5;
    public static final int DRAW_PATH_RELATIVE = 2;
    public static final int DRAW_PATH_SCREEN = 6;
    public static final int EASE_IN = 1;
    public static final int EASE_IN_OUT = 0;
    public static final int EASE_OUT = 2;
    public static final boolean FAVOR_FIXED_SIZE_VIEWS = false;
    public static final int HORIZONTAL_PATH_X = 2;
    public static final int HORIZONTAL_PATH_Y = 3;
    public static final int INTERPOLATOR_REFERENCE_ID = -2;
    public static final int INTERPOLATOR_UNDEFINED = -3;
    public static final int LINEAR = 3;
    public static final int OVERSHOOT = 5;
    public static final int PATH_PERCENT = 0;
    public static final int PATH_PERPENDICULAR = 1;
    public static final int ROTATION_LEFT = 2;
    public static final int ROTATION_RIGHT = 1;
    public static final int SPLINE_STRING = -1;
    public static final String TAG = "MotionController";
    public static final int VERTICAL_PATH_X = 4;
    public static final int VERTICAL_PATH_Y = 5;
    public int MAX_DIMENSION;
    /** [Ljava/lang/String; */
    public String[] attributeTable;
    /** Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object mArcSpline;
    /** [I */
    public int[] mAttributeInterpolatorCount;
    /** [Ljava/lang/String; */
    public String[] mAttributeNames;
    /** Ljava/util/HashMap; */
    public Object mAttributesMap;
    public String mConstraintTag;
    public float mCurrentCenterX;
    public float mCurrentCenterY;
    public int mCurveFitType;
    /** Ljava/util/HashMap; */
    public Object mCycleMap;
    /** Landroidx/constraintlayout/motion/widget/MotionPaths; */
    public Object mEndMotionPath;
    /** Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint; */
    public Object mEndPoint;
    public int mId;
    /** [D */
    public double[] mInterpolateData;
    /** [I */
    public int[] mInterpolateVariables;
    /** [D */
    public double[] mInterpolateVelocity;
    /** Ljava/util/ArrayList; */
    public Object mKeyList;
    /** [Landroidx/constraintlayout/motion/widget/KeyTrigger; */
    public Object[] mKeyTriggers;
    /** Ljava/util/ArrayList; */
    public Object mMotionPaths;
    public float mMotionStagger;
    public boolean mNoMovement;
    public int mPathMotionArc;
    /** Landroid/view/animation/Interpolator; */
    public Object mQuantizeMotionInterpolator;
    public float mQuantizeMotionPhase;
    public int mQuantizeMotionSteps;
    /** [Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object[] mSpline;
    public float mStaggerOffset;
    public float mStaggerScale;
    /** Landroidx/constraintlayout/motion/widget/MotionPaths; */
    public Object mStartMotionPath;
    /** Landroidx/constraintlayout/motion/widget/MotionConstrainedPoint; */
    public Object mStartPoint;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    /** Ljava/util/HashMap; */
    public Object mTimeCycleAttributesMap;
    public int mTransformPivotTarget;
    /** Landroid/view/View; */
    public Object mTransformPivotView;
    /** [F */
    public float[] mValuesBuff;
    /** [F */
    public float[] mVelocity;
    /** Landroid/view/View; */
    public Object mView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTempRect = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mCurveFitType = i0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionPaths.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath = o0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionPaths.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath = o0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartPoint = o0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndPoint = o0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionStagger = Float.intBitsToFloat(i0);
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStaggerOffset = Float.intBitsToFloat(i1);
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStaggerScale = Float.intBitsToFloat(i1);
        i1 = 4;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).MAX_DIMENSION = i1;
        o1 = new float[i1];
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mValuesBuff = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths = o1;
        i1 = 1;
        o1 = new float[i1];
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mVelocity = o1;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyList = o1;
        i1 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mPathMotionArc = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTransformPivotTarget = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTransformPivotView = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mQuantizeMotionSteps = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mQuantizeMotionPhase = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mQuantizeMotionInterpolator = o2;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mNoMovement = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).setView(arg1);
        return;
    }

    /** getAdjustedPosition(F[F)F */
    public static float getAdjustedPosition(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0x3f800000;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i2);
                    block = 8; continue;
                case 2:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).mStaggerScale);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l6 = 4607182418800017408L;
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i4 == 0) { block = 8; continue; }
                case 3:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).mStaggerOffset);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i5 >= 0) { block = 5; continue; }
                case 4:
                    bits1 = i0;
                case 5:
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i5 <= 0) { block = 8; continue; }
                case 6:
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l8), Double.longBitsToDouble(l6));
                    if (i5 >= 0) { block = 8; continue; }
                case 7:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i3));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2)));
                case 8:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).mKeyFrameEasing;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                    i5 = 0x7fc00000;
                case 9:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 15; continue; }
                case 10:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o6).mKeyFrameEasing;
                    if (o7 == null) { block = 9; continue; }
                case 11:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o6).time);
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(bits1));
                    if (i9 >= 0) { block = 13; continue; }
                case 12:
                    o3 = o7;
                    i0 = i8;
                    block = 9; continue;
                case 13:
                    i7 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i7 == 0) { block = 9; continue; }
                case 14:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o6).time);
                    block = 9; continue;
                case 15:
                    if (o3 == null) { block = 21; continue; }
                case 16:
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i2 = i5;
                case 19:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i2));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing) o3).get(Double.longBitsToDouble(l4)));
                    bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    if (arg2 == null) { block = 21; continue; }
                case 20:
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing) o3).getDiff(Double.longBitsToDouble(l4)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    ((float[]) arg2)[i1] = Float.intBitsToFloat(i0);
                case 21:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getInterpolator(Landroid/content/Context;ILjava/lang/String;I)Landroid/view/animation/Interpolator; */
    public static Object getInterpolator(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2;
                    if (arg2 == i0) { block = 14; continue; }
                case 1:
                    iA0 = -1;
                    if (arg2 == iA0) { block = 13; continue; }
                case 2:
                    if (arg2 == 0) { block = 12; continue; }
                case 3:
                    iA0 = 1;
                    if (arg2 == iA0) { block = 11; continue; }
                case 4:
                    iA0 = 2;
                    if (arg2 == iA0) { block = 10; continue; }
                case 5:
                    iA0 = 4;
                    if (arg2 == iA0) { block = 9; continue; }
                case 6:
                    iA0 = 5;
                    if (arg2 == iA0) { block = 8; continue; }
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 8:
                    arg1 = api.android.view.animation.OvershootInterpolator.$allocate();
                    ((api.android.view.animation.OvershootInterpolator) arg1).$init();
                    return arg1;
                case 9:
                    arg1 = api.android.view.animation.BounceInterpolator.$allocate();
                    ((api.android.view.animation.BounceInterpolator) arg1).$init();
                    return arg1;
                case 10:
                    arg1 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) arg1).$init();
                    return arg1;
                case 11:
                    arg1 = api.android.view.animation.AccelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateInterpolator) arg1).$init();
                    return arg1;
                case 12:
                    arg1 = api.android.view.animation.AccelerateDecelerateInterpolator.$allocate();
                    ((api.android.view.animation.AccelerateDecelerateInterpolator) arg1).$init();
                    return arg1;
                case 13:
                    arg1 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(arg3);
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionController$1.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionController$1) oA1).$init(arg1);
                    return oA1;
                case 14:
                    arg1 = api.android.view.animation.AnimationUtils.loadInterpolator(arg1, arg4);
                    return arg1;
            }
        }
    }

    /** getPreCycleDistance()F */
    public static float getPreCycleDistance(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l8 = 0L, l13 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 2;
                    o1 = new float[i1];
                    i2 = 99;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i9 = 0x3f800000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i2));
                    l2 = 0L;
                    l13 = l2;
                    l15 = l13;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                case 1:
                    i2 = 100;
                    if (i8 >= i2) { block = 18; continue; }
                case 2:
                    i2 = Float.floatToRawIntBits((float) i8);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i10));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o5).mKeyFrameEasing;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mMotionPaths;
                    o6 = ((api.java.util.ArrayList) o6).iterator();
                    i17 = 0x7fc00000;
                    i18 = 0;
                    o18 = null;
                case 3:
                    i19 = ((api.java.util.Iterator) o6).hasNext();
                    if (i19 == 0) { block = 10; continue; }
                case 4:
                    o19 = ((api.java.util.Iterator) o6).next();
                    o9 = o19;
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).mKeyFrameEasing;
                    if (o11 == null) { block = 9; continue; }
                case 5:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).time);
                    i20 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i2));
                    if (i20 >= 0) { block = 7; continue; }
                case 6:
                    o5 = o11;
                    i18 = i12;
                    block = 9; continue;
                case 7:
                    i11 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i17));
                    if (i11 == 0) { block = 9; continue; }
                case 8:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).time);
                    i17 = i9;
                case 9:
                    i9 = 0x3f800000;
                    block = 3; continue;
                case 10:
                    if (o5 == null) { block = 14; continue; }
                case 11:
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i17));
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i17 = 0x3f800000;
                case 13:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i18));
                    i17 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) - Float.intBitsToFloat(i18));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i17));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l2 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing) o5).get(Double.longBitsToDouble(l2)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i17));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i18));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l3 = l2;
                case 14:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i5 = 0;
                    o5 = null;
                    o2 = ((Object[]) o2)[i5];
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos(Double.longBitsToDouble(l3), o5);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i9 = 0;
                    o9 = null;
                    i11 = i7;
                    o7 = o1;
                    i12 = i8;
                    i8 = i9;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).getCenter(Double.longBitsToDouble(l3), o5, o6, o7, i8);
                    i2 = 1;
                    if (i12 <= 0) { block = 16; continue; }
                case 15:
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    i5 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l5));
                    i7 = 0;
                    o7 = null;
                    i8 = Float.floatToRawIntBits(((float[]) o1)[i7]);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) - Double.longBitsToDouble(l8));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l5), Double.longBitsToDouble(l13)));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) + Double.longBitsToDouble(l5));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    block = 17; continue;
                case 16:
                    i7 = 0;
                    o7 = null;
                    i3 = i11;
                case 17:
                    i4 = Float.floatToRawIntBits(((float[]) o1)[i7]);
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i2]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    i8 = i12 + 1;
                    i7 = i3;
                    l15 = l4;
                    i9 = 0x3f800000;
                    block = 1; continue;
                case 18:
                    i11 = i7;
                    return Float.intBitsToFloat(i11);
            }
        }
    }

    /** insertKey(Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void insertKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
                    i0 = api.java.util.Collections.binarySearch(o0, arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " KeyPath position \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).position);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
                    o2 = "\" outside of range";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "MotionController";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o1);
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
                    i0 = -i0;
                    i0 = i0 + -1;
                    ((api.java.util.ArrayList) o1).add(i0, arg1);
                    return;
            }
        }
    }

    /** readView(Landroidx/constraintlayout/motion/widget/MotionPaths;)V */
    public static void readView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getX());
        i0 = (int) Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits((float) i0);
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        i1 = Float.floatToRawIntBits(((api.android.view.View) o1).getY());
        i1 = (int) Float.intBitsToFloat(i1);
        i1 = Float.floatToRawIntBits((float) i1);
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        i2 = ((api.android.view.View) o2).getWidth();
        i2 = Float.floatToRawIntBits((float) i2);
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        i3 = ((api.android.view.View) o3).getHeight();
        i3 = Float.floatToRawIntBits((float) i3);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) arg1).setBounds(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        return;
    }

    /** addKey(Landroidx/constraintlayout/motion/widget/Key;)V */
    public static void addKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyList;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** addKeys(Ljava/util/ArrayList;)V */
    public static void addKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyList;
        ((api.java.util.ArrayList) o0).addAll(arg1);
        return;
    }

    /** buildBounds([FI)V */
    public static void buildBounds(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l6 = 0L, l7 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg2;
                    i2 = i1 + -1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o5 = "translationX";
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 3:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o6 = "translationY";
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = ((api.java.util.HashMap) o4).get(o6);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 6:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 9:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o4 = ((api.java.util.HashMap) o4).get(o6);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 12:
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 13:
                    if (i5 >= i1) { block = 35; continue; }
                case 14:
                    i6 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStaggerScale);
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    i9 = 0;
                    o9 = null;
                    if (i8 == 0) { block = 20; continue; }
                case 15:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStaggerOffset);
                    i10 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i8));
                    if (i10 >= 0) { block = 17; continue; }
                case 16:
                    i6 = i9;
                case 17:
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i8));
                    if (i10 <= 0) { block = 20; continue; }
                case 18:
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l12 = 4607182418800017408L;
                    i10 = bridge.Runtime.cmpg(Double.longBitsToDouble(l10), Double.longBitsToDouble(l12));
                    if (i10 >= 0) { block = 20; continue; }
                case 19:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i8));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i3)));
                case 20:
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o10).mKeyFrameEasing;
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mMotionPaths;
                    o11 = ((api.java.util.ArrayList) o11).iterator();
                    i12 = 0x7fc00000;
                case 21:
                    i13 = ((api.java.util.Iterator) o11).hasNext();
                    if (i13 == 0) { block = 27; continue; }
                case 22:
                    o13 = ((api.java.util.Iterator) o11).next();
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    o14 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).mKeyFrameEasing;
                    if (o14 == null) { block = 21; continue; }
                case 23:
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).time);
                    i16 = bridge.Runtime.cmpg(Float.intBitsToFloat(i15), Float.intBitsToFloat(i6));
                    if (i16 >= 0) { block = 25; continue; }
                case 24:
                    o10 = o14;
                    i9 = i15;
                    block = 21; continue;
                case 25:
                    i14 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i12));
                    if (i14 == 0) { block = 21; continue; }
                case 26:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).time);
                    block = 21; continue;
                case 27:
                    if (o10 == null) { block = 31; continue; }
                case 28:
                    i7 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i12));
                    if (i7 == 0) { block = 30; continue; }
                case 29:
                    i12 = i3;
                case 30:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i9));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i12));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l6 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing) o10).get(Double.longBitsToDouble(l6)));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i12));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i9));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                case 31:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    o6 = ((Object[]) o6)[i4];
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o6).getPos(Double.longBitsToDouble(l7), o9);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline;
                    if (o6 == null) { block = 34; continue; }
                case 32:
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i10 = java.lang.reflect.Array.getLength(o9);
                    if (i10 <= 0) { block = 34; continue; }
                case 33:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o6).getPos(Double.longBitsToDouble(l7), o9);
                case 34:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i9 = i5 * 2;
                    o10 = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o6).getBounds(o7, o8, o10, i9);
                    i5 = i5 + 1;
                    block = 13; continue;
                case 35:
                    return;
            }
        }
    }

    /** buildKeyBounds([F[I)I */
    public static int buildKeyBounds(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getTimePoints();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                    i3 = i0;
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    i5 = i3 + 1;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o4).mMode;
                    ((int[]) arg2)[i3] = i4;
                    i3 = i5;
                    block = 3; continue;
                case 5:
                    iA2 = i0;
                    i2 = iA2;
                case 6:
                    i3 = java.lang.reflect.Array.getLength(o1);
                    if (iA2 >= i3) { block = 8; continue; }
                case 7:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o3 = ((Object[]) o3)[i0];
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[iA2]);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o3).getPos(Double.longBitsToDouble(l4), o6);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).getBounds(o4, o5, arg1, i2);
                    i2 = i2 + 2;
                    iA2 = iA2 + 1;
                    block = 6; continue;
                case 8:
                    i2 = i2 / 2;
                    return i2;
                case 9:
                    return i0;
            }
        }
    }

    /** buildKeyFrames([F[I)I */
    public static int buildKeyFrames(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, iA2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getTimePoints();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                    i3 = i0;
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    i5 = i3 + 1;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o4).mMode;
                    ((int[]) arg2)[i3] = i4;
                    i3 = i5;
                    block = 3; continue;
                case 5:
                    iA2 = i0;
                    i9 = iA2;
                case 6:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (iA2 >= i2) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o2 = ((Object[]) o2)[i0];
                    l3 = Double.doubleToRawLongBits(((double[]) o1)[iA2]);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos(Double.longBitsToDouble(l3), o5);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    l3 = Double.doubleToRawLongBits(((double[]) o1)[iA2]);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    o7 = arg1;
                    i8 = i9;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).getCenter(Double.longBitsToDouble(l3), o5, o6, o7, i8);
                    i9 = i9 + 2;
                    iA2 = iA2 + 1;
                    block = 6; continue;
                case 8:
                    i9 = i9 / 2;
                    return i9;
                case 9:
                    return i0;
            }
        }
    }

    /** buildPath([FI)V */
    public static void buildPath(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l1 = 0L, l2 = 0L, l5 = 0L, l16 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i8 = arg2;
                    i1 = i8 + -1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i9 = 0x3f800000;
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o2 = "translationX";
                    i3 = 0;
                    o3 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o11 = o3;
                    block = 3; continue;
                case 2:
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    o11 = o1;
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o4 = "translationY";
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o12 = o3;
                    block = 6; continue;
                case 5:
                    o1 = ((api.java.util.HashMap) o1).get(o4);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    o12 = o1;
                case 6:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o13 = o3;
                    block = 9; continue;
                case 8:
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                    o13 = o1;
                case 9:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o14 = o3;
                    block = 12; continue;
                case 11:
                    o1 = ((api.java.util.HashMap) o1).get(o4);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                    block = 10; continue;
                case 12:
                    i7 = 0;
                    o7 = null;
                case 13:
                    if (i7 >= i8) { block = 45; continue; }
                case 14:
                    i1 = Float.floatToRawIntBits((float) i7);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i10));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStaggerScale);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i9));
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 20; continue; }
                case 15:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStaggerOffset);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i5 >= 0) { block = 17; continue; }
                case 16:
                    i1 = i4;
                case 17:
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i5 <= 0) { block = 20; continue; }
                case 18:
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l16 = 4607182418800017408L;
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l16));
                    if (i5 >= 0) { block = 20; continue; }
                case 19:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(i9)));
                case 20:
                    i6 = i1;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).mKeyFrameEasing;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mMotionPaths;
                    o5 = ((api.java.util.ArrayList) o5).iterator();
                    i16 = 0x7fc00000;
                case 21:
                    i17 = ((api.java.util.Iterator) o5).hasNext();
                    if (i17 == 0) { block = 28; continue; }
                case 22:
                    o17 = ((api.java.util.Iterator) o5).next();
                    o9 = o17;
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    o15 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).mKeyFrameEasing;
                    l18 = l1;
                    if (o15 == null) { block = 27; continue; }
                case 23:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).time);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6));
                    if (i2 >= 0) { block = 25; continue; }
                case 24:
                    i4 = i1;
                    o3 = o15;
                    block = 27; continue;
                case 25:
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i16));
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).time);
                    i16 = i1;
                case 27:
                    l1 = l18;
                    i9 = 0x3f800000;
                    block = 21; continue;
                case 28:
                    l18 = l1;
                    if (o3 == null) { block = 32; continue; }
                case 29:
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i16));
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    i16 = 0x3f800000;
                case 31:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i4));
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i16) - Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i16));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(((api.androidx.constraintlayout.core.motion.utils.Easing) o3).get(Double.longBitsToDouble(l1)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i16));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l2 = l1;
                    block = 33; continue;
                case 32:
                    l2 = l18;
                case 33:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i9 = 0;
                    o9 = null;
                    o1 = ((Object[]) o1)[i9];
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l2), o4);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline;
                    if (o1 == null) { block = 36; continue; }
                case 34:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i5 <= 0) { block = 36; continue; }
                case 35:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l2), o4);
                case 36:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i15 = i7 * 2;
                    i9 = i6;
                    o6 = arg1;
                    i16 = i7;
                    i7 = i15;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).getCenter(Double.longBitsToDouble(l2), o4, o5, o6, i7);
                    if (o13 == null) { block = 38; continue; }
                case 37:
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i15]);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o13).get(Float.intBitsToFloat(i9)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((float[]) arg1)[i15] = Float.intBitsToFloat(i1);
                    block = 40; continue;
                case 38:
                    if (o11 == null) { block = 40; continue; }
                case 39:
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i15]);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) o11).get(Float.intBitsToFloat(i9)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((float[]) arg1)[i15] = Float.intBitsToFloat(i1);
                case 40:
                    if (o14 == null) { block = 42; continue; }
                case 41:
                    i15 = i15 + 1;
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i15]);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o14).get(Float.intBitsToFloat(i9)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((float[]) arg1)[i15] = Float.intBitsToFloat(i1);
                    block = 44; continue;
                case 42:
                    if (o12 == null) { block = 44; continue; }
                case 43:
                    i15 = i15 + 1;
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i15]);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) o12).get(Float.intBitsToFloat(i9)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((float[]) arg1)[i15] = Float.intBitsToFloat(i1);
                case 44:
                    i7 = i16 + 1;
                    i9 = 0x3f800000;
                    block = 13; continue;
                case 45:
                    return;
            }
        }
    }

    /** buildRect(F[FI)V */
    public static void buildRect(Object self, float arg1, Object arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        i0 = 0;
        o0 = null;
        bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).getAdjustedPosition(Float.intBitsToFloat(bits1), o0));
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
        i1 = 0;
        o1 = null;
        o0 = ((Object[]) o0)[i1];
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(l1), oA1);
        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA1).getRect(o0, o1, arg2, arg3);
        return;
    }

    /** buildRectangles([FI)V */
    public static void buildRectangles(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + -1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 1:
                    if (i2 >= arg2) { block = 3; continue; }
                case 2:
                    i3 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i4 = 0;
                    o4 = null;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).getAdjustedPosition(Float.intBitsToFloat(i3), o4));
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o4 = ((Object[]) o4)[i0];
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o4).getPos(Double.longBitsToDouble(l5), o3);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    i6 = i2 * 8;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).getRect(o4, o5, arg1, i6);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** endTrigger(Z)V */
    public static void endTrigger(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
                    o0 = api.androidx.constraintlayout.motion.widget.Debug.getName(o0);
                    o1 = "button";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyTriggers;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyTriggers;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 8; continue; }
                case 4:
                    o1 = ((Object[]) o1)[i0];
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    i2 = -1027080192;
                    block = 7; continue;
                case 6:
                    i2 = 0x42c80000;
                case 7:
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) o1).conditionallyFire(Float.intBitsToFloat(i2), o3);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }

    /** getAnimateRelativeTo()I */
    public static int getAnimateRelativeTo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mAnimateRelativeTo;
        return i0;
    }

    /** getAttributeValues(Ljava/lang/String;[FI)I */
    public static int getAttributeValues(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mAttributesMap;
                    arg1 = ((api.java.util.HashMap) oA3).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg3 = 0;
                    oA3 = null;
                case 3:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    if (arg3 >= i0) { block = 5; continue; }
                case 4:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i0 = i0 + -1;
                    i0 = arg3 / i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.SplineSet) arg1).get(Float.intBitsToFloat(i0)));
                    ((float[]) arg2)[arg3] = Float.intBitsToFloat(i0);
                    arg3 = arg3 + 1;
                    block = 3; continue;
                case 5:
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    return iA1;
            }
        }
    }

    /** getCenter(D[F[F)V */
    public static void getCenter(Object self, double arg1, Object arg2, Object arg3) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        i0 = 4;
        o5 = new double[i0];
        o7 = new double[i0];
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
        i1 = 0;
        o1 = null;
        o0 = ((Object[]) o0)[i1];
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(bits1), o5);
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
        o0 = ((Object[]) o0)[i1];
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getSlope(Double.longBitsToDouble(bits1), o7);
        i0 = 0;
        o0 = null;
        api.java.util.Arrays.fill(arg3, Float.intBitsToFloat(i0));
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
        l2 = bits1;
        o6 = arg2;
        o8 = arg3;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).getCenter(Double.longBitsToDouble(l2), o4, o5, o6, o7, o8);
        return;
    }

    /** getCenterX()F */
    public static float getCenterX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).mCurrentCenterX);
        return Float.intBitsToFloat(i0);
    }

    /** getCenterY()F */
    public static float getCenterY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).mCurrentCenterY);
        return Float.intBitsToFloat(i0);
    }

    /** getDpDt(FFF[F)V */
    public static void getDpDt(Object self, float arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mVelocity;
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).getAdjustedPosition(Float.intBitsToFloat(bits1), o0));
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getSlope(Double.longBitsToDouble(l2), oA1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    oA1 = ((Object[]) oA1)[i1];
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) oA1).getPos(Double.longBitsToDouble(l2), o0);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mVelocity;
                    bits1 = Float.floatToRawIntBits(((float[]) oA1)[i1]);
                case 2:
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVelocity;
                    i0 = java.lang.reflect.Array.getLength(o9);
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    l4 = Double.doubleToRawLongBits(((double[]) o9)[i1]);
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l6));
                    ((double[]) o9)[i1] = Double.longBitsToDouble(l4);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mArcSpline;
                    if (oA1 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) oA1).getPos(Double.longBitsToDouble(l2), o0);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mArcSpline;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) oA1).getSlope(Double.longBitsToDouble(l2), o0);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVelocity;
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    i5 = bits2;
                    i6 = bits3;
                    o7 = arg4;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o4).setDpDt(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7, o8, o9, o10);
                case 7:
                    return;
                case 8:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    i5 = bits2;
                    i6 = bits3;
                    o7 = arg4;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o4).setDpDt(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7, o8, o9, o10);
                    return;
                case 9:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) oA1).x);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).x);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) oA1).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).y);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) oA1).width);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).width);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) oA1).height);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).height);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i3));
                    i2 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i4));
                    ((float[]) arg4)[i1] = Float.intBitsToFloat(i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(bits3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(bits1));
                    bits1 = 1;
                    ((float[]) arg4)[bits1] = Float.intBitsToFloat(i3);
                    return;
            }
        }
    }

    /** getDrawPath()I */
    public static int getDrawPath(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mDrawPath;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).mDrawPath;
                    i0 = api.java.lang.Math.max(i0, i2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).mDrawPath;
                    i0 = api.java.lang.Math.max(i0, i1);
                    return i0;
            }
        }
    }

    /** getFinalHeight()F */
    public static float getFinalHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
        return Float.intBitsToFloat(i0);
    }

    /** getFinalWidth()F */
    public static float getFinalWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
        return Float.intBitsToFloat(i0);
    }

    /** getFinalX()F */
    public static float getFinalX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
        return Float.intBitsToFloat(i0);
    }

    /** getFinalY()F */
    public static float getFinalY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
        return Float.intBitsToFloat(i0);
    }

    /** getKeyFrame(I)Landroidx/constraintlayout/motion/widget/MotionPaths; */
    public static Object getKeyFrame(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionPaths;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
        return oA1;
    }

    /** getKeyFrameInfo(I[I)I */
    public static int getKeyFrameInfo(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new float[i0];
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyList;
                    o8 = ((api.java.util.ArrayList) o1).iterator();
                    i9 = 0;
                    o9 = null;
                    i10 = i9;
                    i11 = i10;
                case 1:
                    i1 = ((api.java.util.Iterator) o8).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o8).next();
                    o12 = o1;
                    o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.motion.widget.Key.class);
                    i1 = ((api.androidx.constraintlayout.motion.widget.Key) o12).mType;
                    if (i1 == arg1) { block = 5; continue; }
                case 3:
                    i2 = -1;
                    if (arg1 != i2) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    ((int[]) arg2)[i11] = i9;
                    i2 = i11 + 1;
                    ((int[]) arg2)[i2] = i1;
                    i1 = i11 + 2;
                    i2 = ((api.androidx.constraintlayout.motion.widget.Key) o12).mFramePosition;
                    ((int[]) arg2)[i1] = i2;
                    i1 = Float.floatToRawIntBits((float) i2);
                    i2 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o2 = ((Object[]) o2)[i9];
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos(Double.longBitsToDouble(l3), o1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    i7 = 0;
                    o7 = null;
                    l2 = l3;
                    o4 = o5;
                    o5 = o6;
                    o6 = o0;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).getCenter(Double.longBitsToDouble(l2), o4, o5, o6, i7);
                    i1 = i11 + 3;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i9]);
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    ((int[]) arg2)[i1] = i2;
                    i1 = i11 + 4;
                    i2 = 1;
                    i3 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    ((int[]) arg2)[i1] = i3;
                    i3 = (o12 instanceof api.androidx.constraintlayout.motion.widget.KeyPosition ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.motion.widget.KeyPosition.class);
                    i1 = i11 + 5;
                    i3 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o12).mPositionType;
                    ((int[]) arg2)[i1] = i3;
                    i1 = i11 + 6;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o12).mPercentX);
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    ((int[]) arg2)[i1] = i3;
                    i1 = i11 + 7;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) o12).mPercentY);
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    ((int[]) arg2)[i1] = i3;
                case 7:
                    i1 = i1 + i2;
                    i2 = i1 - i11;
                    ((int[]) arg2)[i11] = i2;
                    i10 = i10 + 1;
                    i11 = i1;
                    block = 1; continue;
                case 8:
                    return i10;
            }
        }
    }

    /** getKeyFrameParameter(IFF)F */
    public static float getKeyFrameParameter(Object self, int arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).x);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).width);
                    i6 = 0x40000000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).height);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i6));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l7 = 4502148214488346440L;
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    if (i5 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x7fc00000;
                    return Float.intBitsToFloat(arg1);
                case 2:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i3));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i4));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits2));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i4 = 0;
                    o4 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i4);
                case 4:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    if (arg1 == 0) { block = 16; continue; }
                case 5:
                    i5 = 1;
                    if (arg1 == i5) { block = 15; continue; }
                case 6:
                    i2 = 2;
                    if (arg1 == i2) { block = 14; continue; }
                case 7:
                    i2 = 3;
                    if (arg1 == i2) { block = 13; continue; }
                case 8:
                    i1 = 4;
                    if (arg1 == i1) { block = 12; continue; }
                case 9:
                    bits2 = 5;
                    if (arg1 == bits2) { block = 11; continue; }
                case 10:
                    return Float.intBitsToFloat(i4);
                case 11:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits3);
                case 12:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits2);
                case 13:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(bits3);
                case 14:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(bits2);
                case 15:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    lA1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    lA1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(lA1)));
                    arg1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(lA1));
                    return Float.intBitsToFloat(arg1);
                case 16:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    return Float.intBitsToFloat(i3);
            }
        }
    }

    /** getKeyFramePositions([I[F)I */
    public static int getKeyFramePositions(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyList;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i10 = i2;
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.Key.class);
                    i11 = i2 + 1;
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) o3).mFramePosition;
                    i3 = ((api.androidx.constraintlayout.motion.widget.Key) o3).mType;
                    i3 = i3 * 1000;
                    i3 = i3 + i4;
                    ((int[]) arg1)[i2] = i3;
                    i2 = Float.floatToRawIntBits((float) i4);
                    i3 = 0x42c80000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    o3 = ((Object[]) o3)[i1];
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o3).getPos(Double.longBitsToDouble(l4), o2);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateVariables;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    o8 = arg2;
                    i9 = i10;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).getCenter(Double.longBitsToDouble(l4), o6, o7, o8, i9);
                    i10 = i10 + 2;
                    i2 = i11;
                    block = 1; continue;
                case 3:
                    return i2;
            }
        }
    }

    /** getPos(D)[D */
    public static Object getPos(Object self, double arg1) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mSpline;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(bits1), o1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mArcSpline;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(bits1), o1);
                case 3:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mInterpolateData;
                    return oA1;
            }
        }
    }

    /** getPositionKeyframe(IIFF)Landroidx/constraintlayout/motion/widget/KeyPositionBase; */
    public static Object getPositionKeyframe(Object self, int arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o7).$init();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    ((api.android.graphics.RectF) o7).left = Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    ((api.android.graphics.RectF) o7).top = Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o7).right = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) o7).bottom = Float.intBitsToFloat(i2);
                    o8 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o8).$init();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
                    ((api.android.graphics.RectF) o8).left = Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
                    ((api.android.graphics.RectF) o8).top = Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    ((api.android.graphics.RectF) o8).right = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.android.graphics.RectF) o8).bottom = Float.intBitsToFloat(i2);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mKeyList;
                    o9 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o9).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o9).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.Key.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.motion.widget.KeyPositionBase ? 1 : 0);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.motion.widget.KeyPositionBase.class);
                    o0 = o10;
                    i1 = arg1;
                    i2 = arg2;
                    o3 = o7;
                    o4 = o8;
                    i5 = bits3;
                    i6 = bits4;
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) o0).intersects(i1, i2, o3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i0 == 0) { block = 1; continue; }
                case 4:
                    return o10;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getPostLayoutDvDp(FIIFF[F)V */
    public static void getPostLayoutDvDp(Object self, float arg1, int arg2, int arg3, float arg4, float arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mVelocity;
                    i2 = bits1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).getAdjustedPosition(Float.intBitsToFloat(i2), o1));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o3 = "translationX";
                    i4 = 0;
                    o4 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = o4;
                    block = 3; continue;
                case 2:
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 3:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o6 = "translationY";
                    if (o5 != null) { block = 5; continue; }
                case 4:
                    o5 = o4;
                    block = 6; continue;
                case 5:
                    o5 = ((api.java.util.HashMap) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 6:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o8 = "rotation";
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    o7 = o4;
                    block = 9; continue;
                case 8:
                    o7 = ((api.java.util.HashMap) o7).get(o8);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 9:
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o10 = "scaleX";
                    if (o9 != null) { block = 11; continue; }
                case 10:
                    o9 = o4;
                    block = 12; continue;
                case 11:
                    o9 = ((api.java.util.HashMap) o9).get(o10);
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 12:
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o12 = "scaleY";
                    if (o11 != null) { block = 14; continue; }
                case 13:
                    o11 = o4;
                    block = 15; continue;
                case 14:
                    o11 = ((api.java.util.HashMap) o11).get(o12);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 15:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o13 != null) { block = 17; continue; }
                case 16:
                    o3 = o4;
                    block = 18; continue;
                case 17:
                    o3 = ((api.java.util.HashMap) o13).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 18:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o13 != null) { block = 20; continue; }
                case 19:
                    o6 = o4;
                    block = 21; continue;
                case 20:
                    o6 = ((api.java.util.HashMap) o13).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 21:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o13 != null) { block = 23; continue; }
                case 22:
                    o8 = o4;
                    block = 24; continue;
                case 23:
                    o8 = ((api.java.util.HashMap) o13).get(o8);
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 24:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o13 != null) { block = 26; continue; }
                case 25:
                    o10 = o4;
                    block = 27; continue;
                case 26:
                    o10 = ((api.java.util.HashMap) o13).get(o10);
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 27:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o13 != null) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    o4 = ((api.java.util.HashMap) o13).get(o12);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                case 30:
                    o12 = api.androidx.constraintlayout.core.motion.utils.VelocityMatrix.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).$init();
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).clear();
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setRotationVelocity(o7, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setTranslationVelocity(o2, o5, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setScaleVelocity(o9, o11, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setRotationVelocity$2(o8, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setTranslationVelocity$2(o3, o6, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setScaleVelocity$2(o10, o4, Float.intBitsToFloat(i1));
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline;
                    if (o13 == null) { block = 34; continue; }
                case 31:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 33; continue; }
                case 32:
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o13).getPos(Double.longBitsToDouble(l3), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getSlope(Double.longBitsToDouble(l3), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i2 = bits4;
                    i3 = bits5;
                    o4 = arg6;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).setDpDt(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4, o5, o6, o7);
                case 33:
                    o1 = o12;
                    i2 = bits4;
                    i3 = bits5;
                    i4 = arg2;
                    i5 = arg3;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o1).applyTransform(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, o6);
                    return;
                case 34:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i14 = 0;
                    o14 = null;
                    if (o13 == null) { block = 39; continue; }
                case 35:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mVelocity;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).getAdjustedPosition(Float.intBitsToFloat(i1), o2));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    o2 = ((Object[]) o2)[i14];
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getSlope(Double.longBitsToDouble(l3), o1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    o1 = ((Object[]) o1)[i14];
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l3), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mVelocity;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i14]);
                case 36:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    i2 = java.lang.reflect.Array.getLength(o6);
                    if (i14 >= i2) { block = 38; continue; }
                case 37:
                    l2 = Double.doubleToRawLongBits(((double[]) o6)[i14]);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                    ((double[]) o6)[i14] = Double.longBitsToDouble(l2);
                    i14 = i14 + 1;
                    block = 36; continue;
                case 38:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i2 = bits4;
                    i3 = bits5;
                    o4 = arg6;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).setDpDt(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4, o5, o6, o7);
                    o1 = o12;
                    i4 = arg2;
                    i5 = arg3;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o1).applyTransform(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, o6);
                    return;
                case 39:
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndMotionPath;
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).x);
                    o14 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o14).x);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).y);
                    o16 = o4;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o14).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).width);
                    o17 = o10;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o14).width);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o13).height);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o14).height);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i13));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i15));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i0));
                    i13 = 0x3f800000;
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(bits4));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) * Float.intBitsToFloat(i14));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits4));
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i4));
                    i4 = 0;
                    o4 = null;
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(i15);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(bits5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i13));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(bits5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i10));
                    i4 = 1;
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).clear();
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setRotationVelocity(o7, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setTranslationVelocity(o2, o5, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setScaleVelocity(o9, o11, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setRotationVelocity$2(o8, Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setTranslationVelocity$2(o3, o6, Float.intBitsToFloat(i1));
                    o4 = o16;
                    o10 = o17;
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o12).setScaleVelocity$2(o10, o4, Float.intBitsToFloat(i1));
                    o1 = o12;
                    i2 = bits4;
                    i3 = bits5;
                    i4 = arg2;
                    i5 = arg3;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o1).applyTransform(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, o6);
                    return;
            }
        }
    }

    /** getStartHeight()F */
    public static float getStartHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
        return Float.intBitsToFloat(i0);
    }

    /** getStartWidth()F */
    public static float getStartWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
        return Float.intBitsToFloat(i0);
    }

    /** getStartX()F */
    public static float getStartX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
        return Float.intBitsToFloat(i0);
    }

    /** getStartY()F */
    public static float getStartY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
        return Float.intBitsToFloat(i0);
    }

    /** getTransformPivotTarget()I */
    public static int getTransformPivotTarget(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTransformPivotTarget;
        return i0;
    }

    /** getView()Landroid/view/View; */
    public static Object getView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        return o0;
    }

    /** interpolate(Landroid/view/View;FJLandroidx/constraintlayout/core/motion/utils/KeyCache;)Z */
    public static int interpolate(Object self, Object arg1, float arg2, long arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l12 = 0L, l18 = 0L, l20 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o11 = arg1;
                    i1 = 0;
                    o1 = null;
                    i2 = bits2;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).getAdjustedPosition(Float.intBitsToFloat(i2), o1));
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mQuantizeMotionSteps;
                    i4 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    i13 = 0x3f800000;
                    if (i3 == i4) { block = 9; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) / Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l4)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) % Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).mQuantizeMotionPhase);
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i5));
                    if (i5 != 0) { block = 3; continue; }
                case 2:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o0).mQuantizeMotionPhase);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) % Float.intBitsToFloat(i13));
                case 3:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mQuantizeMotionInterpolator;
                    if (o5 == null) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o5).getInterpolation(Float.intBitsToFloat(i2)));
                    block = 8; continue;
                case 5:
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l7 = 4602678819172646912L;
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l5), Double.longBitsToDouble(l7));
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    i2 = i13;
                    block = 8; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                case 9:
                    i14 = i2;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    o2 = ((api.java.util.HashMap) o2).values();
                    o2 = ((api.java.util.Collection) o2).iterator();
                case 11:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.utils.ViewSpline.class);
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline) o3).setProperty(o11, Float.intBitsToFloat(i14));
                    block = 11; continue;
                case 13:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    i15 = 0;
                    o15 = null;
                    if (o2 == null) { block = 20; continue; }
                case 14:
                    o2 = ((api.java.util.HashMap) o2).values();
                    o7 = ((api.java.util.Collection) o2).iterator();
                    o8 = o1;
                    i9 = i15;
                case 15:
                    i1 = ((api.java.util.Iterator) o7).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o7).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.utils.ViewTimeCycle.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.motion.utils.ViewTimeCycle$PathRotate ? 1 : 0);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o8 = o1;
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.utils.ViewTimeCycle$PathRotate.class);
                    block = 15; continue;
                case 18:
                    o2 = arg1;
                    i3 = i14;
                    l4 = arg3;
                    o6 = arg4;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle) o1).setProperty(o2, Float.intBitsToFloat(i3), l4, o6);
                    i9 = i9 | i1;
                    block = 15; continue;
                case 19:
                    i16 = i9;
                    block = 21; continue;
                case 20:
                    o8 = o1;
                    i16 = i15;
                case 21:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i9 = 1;
                    if (o1 == null) { block = 58; continue; }
                case 22:
                    o1 = ((Object[]) o1)[i15];
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i14));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l6), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    o1 = ((Object[]) o1)[i15];
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getSlope(Double.longBitsToDouble(l6), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline;
                    if (o1 == null) { block = 25; continue; }
                case 23:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l6), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getSlope(Double.longBitsToDouble(l6), o2);
                case 25:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mNoMovement;
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData;
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    i17 = 0;
                    o17 = null;
                    i2 = i14;
                    o3 = arg1;
                    l12 = l6;
                    o6 = o10;
                    o7 = o17;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).setView(Float.intBitsToFloat(i2), o3, o4, o5, o6, o7);
                    block = 28; continue;
                case 27:
                    l12 = l6;
                case 28:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotTarget;
                    i2 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i1 == i2) { block = 35; continue; }
                case 29:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotView;
                    if (o1 != null) { block = 31; continue; }
                case 30:
                    o1 = ((api.android.view.View) arg1).getParent();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotTarget;
                    o1 = ((api.android.view.View) o1).findViewById(i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotView = o1;
                case 31:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotView;
                    if (o1 == null) { block = 35; continue; }
                case 32:
                    i1 = ((api.android.view.View) o1).getTop();
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotView;
                    i2 = ((api.android.view.View) o2).getBottom();
                    i1 = i1 + i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotView;
                    i3 = ((api.android.view.View) o3).getLeft();
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTransformPivotView;
                    i4 = ((api.android.view.View) o4).getRight();
                    i3 = i3 + i4;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = ((api.android.view.View) arg1).getRight();
                    i4 = ((api.android.view.View) arg1).getLeft();
                    i2 = i2 - i4;
                    if (i2 <= 0) { block = 35; continue; }
                case 33:
                    i2 = ((api.android.view.View) arg1).getBottom();
                    i4 = ((api.android.view.View) arg1).getTop();
                    i2 = i2 - i4;
                    if (i2 <= 0) { block = 35; continue; }
                case 34:
                    i2 = ((api.android.view.View) arg1).getLeft();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    i2 = ((api.android.view.View) arg1).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    ((api.android.view.View) o11).setPivotX(Float.intBitsToFloat(i3));
                    ((api.android.view.View) o11).setPivotY(Float.intBitsToFloat(i1));
                case 35:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    if (o1 == null) { block = 41; continue; }
                case 36:
                    o1 = ((api.java.util.HashMap) o1).values();
                    o10 = ((api.java.util.Collection) o1).iterator();
                case 37:
                    i1 = ((api.java.util.Iterator) o10).hasNext();
                    if (i1 == 0) { block = 41; continue; }
                case 38:
                    o1 = ((api.java.util.Iterator) o10).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.motion.utils.ViewSpline$PathRotate ? 1 : 0);
                    if (i2 == 0) { block = 37; continue; }
                case 39:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= i9) { block = 37; continue; }
                case 40:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.utils.ViewSpline$PathRotate.class);
                    l4 = Double.doubleToRawLongBits(((double[]) o2)[i15]);
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i9]);
                    o2 = arg1;
                    i3 = i14;
                    ((api.androidx.constraintlayout.motion.utils.ViewSpline$PathRotate) o1).setPathRotate(o2, Float.intBitsToFloat(i3), Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    block = 37; continue;
                case 41:
                    if (o8 == null) { block = 43; continue; }
                case 42:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    l18 = Double.doubleToRawLongBits(((double[]) o1)[i15]);
                    l20 = Double.doubleToRawLongBits(((double[]) o1)[i9]);
                    o1 = o8;
                    o2 = arg1;
                    o3 = arg4;
                    i4 = i14;
                    l5 = arg3;
                    l7 = l18;
                    i17 = i9;
                    l9 = l20;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewTimeCycle$PathRotate) o1).setPathRotate(o2, o3, Float.intBitsToFloat(i4), l5, Double.longBitsToDouble(l7), Double.longBitsToDouble(l9));
                    i16 = i16 | i1;
                    block = 44; continue;
                case 43:
                    i17 = i9;
                case 44:
                    i9 = i17;
                case 45:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i9 >= i2) { block = 47; continue; }
                case 46:
                    o1 = ((Object[]) o1)[i9];
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mValuesBuff;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos$2(Double.longBitsToDouble(l12), o2);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).attributes;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeNames;
                    i3 = i9 + -1;
                    o2 = ((Object[]) o2)[i3];
                    o1 = ((api.java.util.LinkedHashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mValuesBuff;
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) o1).setInterpolatedValue(o11, o2);
                    i9 = i9 + 1;
                    block = 45; continue;
                case 47:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartPoint;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o1).mVisibilityMode;
                    if (i2 != 0) { block = 54; continue; }
                case 48:
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i14), Float.intBitsToFloat(i2));
                    if (i2 > 0) { block = 50; continue; }
                case 49:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o1).visibility;
                    ((api.android.view.View) o11).setVisibility(i1);
                    block = 54; continue;
                case 50:
                    i2 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i14), Float.intBitsToFloat(i2));
                    if (i2 < 0) { block = 52; continue; }
                case 51:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndPoint;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o1).visibility;
                    ((api.android.view.View) o11).setVisibility(i1);
                    block = 54; continue;
                case 52:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndPoint;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o2).visibility;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o1).visibility;
                    if (i2 == i1) { block = 54; continue; }
                case 53:
                    ((api.android.view.View) o11).setVisibility(i15);
                case 54:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyTriggers;
                    if (o1 == null) { block = 62; continue; }
                case 55:
                    i1 = i15;
                case 56:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyTriggers;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 62; continue; }
                case 57:
                    o2 = ((Object[]) o2)[i1];
                    ((api.androidx.constraintlayout.motion.widget.KeyTrigger) o2).conditionallyFire(Float.intBitsToFloat(i14), o11);
                    i1 = i1 + 1;
                    block = 56; continue;
                case 58:
                    i17 = i9;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).x);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndMotionPath;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).x);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i14));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).y);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).y);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i14));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).width);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).width);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i14));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i5));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).height);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o3).height);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i1));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i14));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i1));
                    i9 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i9));
                    i10 = (int) Float.intBitsToFloat(i2);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i9));
                    i9 = (int) Float.intBitsToFloat(i4);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i7));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i8));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i7 = i2 - i10;
                    i8 = i4 - i9;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i5));
                    if (i5 != 0) { block = 60; continue; }
                case 59:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 61; continue; }
                case 60:
                    i1 = 0x40000000;
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i7, i1);
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i8, i1);
                    ((api.android.view.View) o11).measure(i3, i1);
                case 61:
                    ((api.android.view.View) o11).layout(i10, i9, i2, i4);
                case 62:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    if (o1 == null) { block = 68; continue; }
                case 63:
                    o1 = ((api.java.util.HashMap) o1).values();
                    o8 = ((api.java.util.Collection) o1).iterator();
                case 64:
                    i1 = ((api.java.util.Iterator) o8).hasNext();
                    if (i1 == 0) { block = 68; continue; }
                case 65:
                    o1 = ((api.java.util.Iterator) o8).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.motion.utils.ViewOscillator$PathRotateSet ? 1 : 0);
                    if (i2 == 0) { block = 67; continue; }
                case 66:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.utils.ViewOscillator$PathRotateSet.class);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity;
                    l4 = Double.doubleToRawLongBits(((double[]) o2)[i15]);
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i17]);
                    o2 = arg1;
                    i3 = i14;
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator$PathRotateSet) o1).setPathRotate(o2, Float.intBitsToFloat(i3), Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    block = 64; continue;
                case 67:
                    ((api.androidx.constraintlayout.motion.utils.ViewOscillator) o1).setProperty(o11, Float.intBitsToFloat(i14));
                    block = 64; continue;
                case 68:
                    return i16;
            }
        }
    }

    /** name()Ljava/lang/String; */
    public static Object name(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        o0 = ((api.android.view.View) o0).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
        i1 = ((api.android.view.View) o1).getId();
        o0 = ((api.android.content.res.Resources) o0).getResourceEntryName(i1);
        return o0;
    }

    /** positionKeyframe(Landroid/view/View;Landroidx/constraintlayout/motion/widget/KeyPositionBase;FF[Ljava/lang/String;[F)V */
    public static void positionKeyframe(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o2 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o2).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
        ((api.android.graphics.RectF) o2).left = Float.intBitsToFloat(i1);
        i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
        ((api.android.graphics.RectF) o2).top = Float.intBitsToFloat(i3);
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
        ((api.android.graphics.RectF) o2).right = Float.intBitsToFloat(i1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
        ((api.android.graphics.RectF) o2).bottom = Float.intBitsToFloat(i3);
        o3 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o3).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).x);
        ((api.android.graphics.RectF) o3).left = Float.intBitsToFloat(i1);
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).y);
        ((api.android.graphics.RectF) o3).top = Float.intBitsToFloat(i4);
        i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).width);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i5));
        ((api.android.graphics.RectF) o3).right = Float.intBitsToFloat(i1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).height);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
        ((api.android.graphics.RectF) o3).bottom = Float.intBitsToFloat(i4);
        o0 = arg2;
        o1 = arg1;
        i4 = bits3;
        i5 = bits4;
        o6 = arg5;
        o7 = arg6;
        ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) o0).positionAttributes(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6, o7);
        return;
    }

    /** rotate(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V */
    public static void rotate(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 2;
                    if (arg3 == i0) { block = 8; continue; }
                case 1:
                    if (arg3 == i1) { block = 7; continue; }
                case 2:
                    i0 = 3;
                    if (arg3 == i0) { block = 6; continue; }
                case 3:
                    arg5 = 4;
                    if (arg3 == arg5) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    arg3 = ((api.android.graphics.Rect) arg1).left;
                    arg5 = ((api.android.graphics.Rect) arg1).right;
                    arg3 = arg3 + arg5;
                    arg5 = ((api.android.graphics.Rect) arg1).bottom;
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    arg5 = arg5 + i0;
                    i0 = ((api.android.graphics.Rect) arg1).width();
                    arg5 = arg5 + i0;
                    arg5 = arg5 / i1;
                    arg4 = arg4 - arg5;
                    ((api.android.graphics.Rect) arg2).left = arg4;
                    arg4 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 - arg4;
                    arg3 = arg3 / i1;
                    ((api.android.graphics.Rect) arg2).top = arg3;
                    arg3 = ((api.android.graphics.Rect) arg2).left;
                    arg4 = ((api.android.graphics.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.android.graphics.Rect) arg2).right = arg3;
                    arg3 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.android.graphics.Rect) arg2).bottom = arg3;
                    block = 9; continue;
                case 6:
                    arg3 = ((api.android.graphics.Rect) arg1).left;
                    arg4 = ((api.android.graphics.Rect) arg1).right;
                    arg3 = arg3 + arg4;
                    arg4 = ((api.android.graphics.Rect) arg1).height();
                    arg4 = arg4 / i1;
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    arg4 = arg4 + i0;
                    i0 = arg3 / 2;
                    arg4 = arg4 - i0;
                    ((api.android.graphics.Rect) arg2).left = arg4;
                    arg4 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 + arg4;
                    arg3 = arg3 / i1;
                    arg5 = arg5 - arg3;
                    ((api.android.graphics.Rect) arg2).top = arg5;
                    arg3 = ((api.android.graphics.Rect) arg2).left;
                    arg4 = ((api.android.graphics.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.android.graphics.Rect) arg2).right = arg3;
                    arg3 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.android.graphics.Rect) arg2).bottom = arg3;
                    block = 9; continue;
                case 7:
                    arg3 = ((api.android.graphics.Rect) arg1).left;
                    arg5 = ((api.android.graphics.Rect) arg1).right;
                    arg3 = arg3 + arg5;
                    arg5 = ((api.android.graphics.Rect) arg1).top;
                    i0 = ((api.android.graphics.Rect) arg1).bottom;
                    arg5 = arg5 + i0;
                    i0 = ((api.android.graphics.Rect) arg1).width();
                    arg5 = arg5 + i0;
                    arg5 = arg5 / i1;
                    arg4 = arg4 - arg5;
                    ((api.android.graphics.Rect) arg2).left = arg4;
                    arg4 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 - arg4;
                    arg3 = arg3 / i1;
                    ((api.android.graphics.Rect) arg2).top = arg3;
                    arg3 = ((api.android.graphics.Rect) arg2).left;
                    arg4 = ((api.android.graphics.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.android.graphics.Rect) arg2).right = arg3;
                    arg3 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.android.graphics.Rect) arg2).bottom = arg3;
                    block = 9; continue;
                case 8:
                    arg3 = ((api.android.graphics.Rect) arg1).left;
                    arg4 = ((api.android.graphics.Rect) arg1).right;
                    arg3 = arg3 + arg4;
                    arg4 = ((api.android.graphics.Rect) arg1).top;
                    i0 = ((api.android.graphics.Rect) arg1).bottom;
                    arg4 = arg4 + i0;
                    i0 = ((api.android.graphics.Rect) arg1).width();
                    arg4 = arg4 - i0;
                    arg4 = arg4 / i1;
                    ((api.android.graphics.Rect) arg2).left = arg4;
                    arg4 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 + arg4;
                    arg3 = arg3 / i1;
                    arg5 = arg5 - arg3;
                    ((api.android.graphics.Rect) arg2).top = arg5;
                    arg3 = ((api.android.graphics.Rect) arg2).left;
                    arg4 = ((api.android.graphics.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.android.graphics.Rect) arg2).right = arg3;
                    arg3 = ((api.android.graphics.Rect) arg2).top;
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.android.graphics.Rect) arg2).bottom = arg3;
                case 9:
                    return;
            }
        }
    }

    /** setBothStates(Landroid/view/View;)V */
    public static void setBothStates(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).position = Float.intBitsToFloat(i1);
        i1 = 1;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mNoMovement = i1;
        i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getX());
        i2 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
        i3 = ((api.android.view.View) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.android.view.View) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getX());
        i2 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
        i3 = ((api.android.view.View) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.android.view.View) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartPoint;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).setState(arg1);
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndPoint;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).setState(arg1);
        return;
    }

    /** setDrawPath(I)V */
    public static void setDrawPath(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).mDrawPath = arg1;
        return;
    }

    /** setEndState(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/ConstraintSet;II)V */
    public static void setEndState(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).mRotate;
                    if (i6 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTempRect;
                    o0 = self;
                    o1 = arg1;
                    i3 = i6;
                    i4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).rotate(o1, o2, i3, i4, i5);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTempRect;
                case 2:
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    arg4 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).time = Float.intBitsToFloat(arg4);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).position = Float.intBitsToFloat(arg4);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).readView(oA3);
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    arg4 = ((api.android.graphics.Rect) arg1).left;
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) arg1).width();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.graphics.Rect) arg1).height();
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).setBounds(Float.intBitsToFloat(arg4), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
                    arg4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mId;
                    oA4 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getParameters(arg4);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).applyParameters(oA4);
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndPoint;
                    arg4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mId;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) oA3).setState(arg1, arg2, i6, arg4);
                    return;
            }
        }
    }

    /** setPathMotionArc(I)V */
    public static void setPathMotionArc(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mPathMotionArc = arg1;
        return;
    }

    /** setStartCurrentState(Landroid/view/View;)V */
    public static void setStartCurrentState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).position = Float.intBitsToFloat(i1);
        i1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getX());
        i2 = Float.floatToRawIntBits(((api.android.view.View) arg1).getY());
        i3 = ((api.android.view.View) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.android.view.View) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartPoint;
        ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o0).setState(arg1);
        return;
    }

    /** setStartState(Landroid/graphics/Rect;Landroidx/constraintlayout/widget/ConstraintSet;II)V */
    public static void setStartState(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i6 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).mRotate;
                    if (i6 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTempRect;
                    o0 = self;
                    o1 = arg1;
                    i3 = i6;
                    i4 = arg3;
                    i5 = arg4;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).rotate(o1, o2, i3, i4, i5);
                case 2:
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    arg4 = 0;
                    oA4 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).time = Float.intBitsToFloat(arg4);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).position = Float.intBitsToFloat(arg4);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).readView(oA3);
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    arg4 = ((api.android.graphics.Rect) arg1).left;
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) arg1).width();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.graphics.Rect) arg1).height();
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA3).setBounds(Float.intBitsToFloat(arg4), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    arg3 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mId;
                    oA3 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getParameters(arg3);
                    oA4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA4).applyParameters(oA3);
                    oA4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) oA3).motion;
                    arg4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) oA4).mMotionStagger);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mMotionStagger = Float.intBitsToFloat(arg4);
                    oA4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartPoint;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mId;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) oA4).setState(arg1, arg2, i6, i0);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) oA3).transform;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Transform) arg1).transformPivotTarget;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTransformPivotTarget = iA1;
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) oA3).motion;
                    iA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mQuantizeMotionSteps;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mQuantizeMotionSteps = iA2;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mQuantizeMotionPhase);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mQuantizeMotionPhase = Float.intBitsToFloat(iA1);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    arg2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint) oA3).motion;
                    arg3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg2).mQuantizeInterpolatorType;
                    oA4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg2).mQuantizeInterpolatorString;
                    iA2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg2).mQuantizeInterpolatorID;
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionController.getInterpolator(arg1, arg3, oA4, iA2);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mQuantizeMotionInterpolator = arg1;
                    return;
            }
        }
    }

    /** setStartState(Landroidx/constraintlayout/motion/utils/ViewState;Landroid/view/View;III)V */
    public static void setStartState$2(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).time = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).position = Float.intBitsToFloat(i1);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    i1 = 1;
                    i2 = 2;
                    if (arg3 == i1) { block = 4; continue; }
                case 1:
                    if (arg3 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg4 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).left;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).right;
                    arg4 = arg4 + i1;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).top;
                    i3 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).bottom;
                    i1 = i1 + i3;
                    i3 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).width();
                    i1 = i1 + i3;
                    i1 = i1 / i2;
                    arg5 = arg5 - i1;
                    ((api.android.graphics.Rect) o0).left = arg5;
                    arg5 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).height();
                    arg4 = arg4 - arg5;
                    arg4 = arg4 / i2;
                    ((api.android.graphics.Rect) o0).top = arg4;
                    arg4 = ((api.android.graphics.Rect) o0).left;
                    arg5 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).width();
                    arg4 = arg4 + arg5;
                    ((api.android.graphics.Rect) o0).right = arg4;
                    arg4 = ((api.android.graphics.Rect) o0).top;
                    arg5 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).height();
                    arg4 = arg4 + arg5;
                    ((api.android.graphics.Rect) o0).bottom = arg4;
                    block = 5; continue;
                case 4:
                    arg5 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).left;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).right;
                    arg5 = arg5 + i1;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).top;
                    i3 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).bottom;
                    i1 = i1 + i3;
                    i3 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).width();
                    i1 = i1 - i3;
                    i1 = i1 / i2;
                    ((api.android.graphics.Rect) o0).left = i1;
                    i1 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).height();
                    arg5 = arg5 + i1;
                    arg5 = arg5 / i2;
                    arg4 = arg4 - arg5;
                    ((api.android.graphics.Rect) o0).top = arg4;
                    arg4 = ((api.android.graphics.Rect) o0).left;
                    arg5 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).width();
                    arg4 = arg4 + arg5;
                    ((api.android.graphics.Rect) o0).right = arg4;
                    arg4 = ((api.android.graphics.Rect) o0).top;
                    arg5 = ((api.androidx.constraintlayout.motion.utils.ViewState) arg1).height();
                    arg4 = arg4 + arg5;
                    ((api.android.graphics.Rect) o0).bottom = arg4;
                case 5:
                    oA4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
                    arg5 = ((api.android.graphics.Rect) o0).left;
                    arg5 = Float.floatToRawIntBits((float) arg5);
                    i1 = ((api.android.graphics.Rect) o0).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.graphics.Rect) o0).width();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.android.graphics.Rect) o0).height();
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) oA4).setBounds(Float.intBitsToFloat(arg5), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    oA4 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartPoint;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.utils.ViewState) arg1).rotation);
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) oA4).setState(o0, arg2, arg3, Float.intBitsToFloat(iA1));
                    return;
            }
        }
    }

    /** setTransformPivotTarget(I)V */
    public static void setTransformPivotTarget(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTransformPivotTarget = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionController) self).mTransformPivotView = oA1;
        return;
    }

    /** setView(Landroid/view/View;)V */
    public static void setView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mView = arg1;
                    i0 = ((api.android.view.View) arg1).getId();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mId = i0;
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i0 = (arg1 instanceof api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.class);
                    arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) arg1).getConstraintTag();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) self).mConstraintTag = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setup(IIFJ)V */
    public static void setup(Object self, int arg1, int arg2, float arg3, long arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l1 = 0L, l10 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o2).$init();
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mPathMotionArc;
                    i6 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i5 == i6) { block = 2; continue; }
                case 1:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o6).mPathMotionArc = i5;
                case 2:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartPoint;
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndPoint;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o5).different(o6, o2);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    if (o5 == null) { block = 17; continue; }
                case 3:
                    o5 = ((api.java.util.ArrayList) o5).iterator();
                    i7 = 0;
                    o7 = null;
                case 4:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 18; continue; }
                case 5:
                    o8 = ((api.java.util.Iterator) o5).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.widget.Key.class);
                    i9 = (o8 instanceof api.androidx.constraintlayout.motion.widget.KeyPosition ? 1 : 0);
                    if (i9 == 0) { block = 8; continue; }
                case 6:
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.widget.KeyPosition.class);
                    o9 = api.androidx.constraintlayout.motion.widget.MotionPaths.$allocate();
                    o14 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o15 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndMotionPath;
                    o10 = o9;
                    i11 = arg1;
                    i12 = arg2;
                    o13 = o8;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o10).$init(i11, i12, o13, o14, o15);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).insertKey(o9);
                    i8 = ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) o8).mCurveFit;
                    i9 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i8 == i9) { block = 4; continue; }
                case 7:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCurveFitType = i8;
                    block = 4; continue;
                case 8:
                    i9 = (o8 instanceof api.androidx.constraintlayout.motion.widget.KeyCycle ? 1 : 0);
                    if (i9 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.motion.widget.Key) o8).getAttributeNames(o3);
                    block = 4; continue;
                case 10:
                    i9 = (o8 instanceof api.androidx.constraintlayout.motion.widget.KeyTimeCycle ? 1 : 0);
                    if (i9 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.Key) o8).getAttributeNames(o1);
                    block = 4; continue;
                case 12:
                    i9 = (o8 instanceof api.androidx.constraintlayout.motion.widget.KeyTrigger ? 1 : 0);
                    if (i9 == 0) { block = 16; continue; }
                case 13:
                    if (o7 != null) { block = 15; continue; }
                case 14:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                case 15:
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.widget.KeyTrigger.class);
                    ((api.java.util.ArrayList) o7).add(o8);
                    block = 4; continue;
                case 16:
                    ((api.androidx.constraintlayout.motion.widget.Key) o8).setInterpolation(o4);
                    ((api.androidx.constraintlayout.motion.widget.Key) o8).getAttributeNames(o2);
                    block = 4; continue;
                case 17:
                    i7 = 0;
                    o7 = null;
                case 18:
                    i5 = 0;
                    o5 = null;
                    if (o7 == null) { block = 20; continue; }
                case 19:
                    o8 = new api.androidx.constraintlayout.motion.widget.KeyTrigger[i5];
                    o7 = ((api.java.util.ArrayList) o7).toArray(o8);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.motion.widget.KeyTrigger[].class);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyTriggers = o7;
                case 20:
                    i7 = ((api.java.util.HashSet) o2).isEmpty();
                    o8 = ",";
                    o9 = "CUSTOM,";
                    i10 = 1;
                    if (i7 != 0) { block = 48; continue; }
                case 21:
                    o7 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o7).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap = o7;
                    o7 = ((api.java.util.HashSet) o2).iterator();
                case 22:
                    i11 = ((api.java.util.Iterator) o7).hasNext();
                    if (i11 == 0) { block = 35; continue; }
                case 23:
                    o11 = ((api.java.util.Iterator) o7).next();
                    o11 = bridge.Runtime.cast(o11, api.java.lang.String.class);
                    i12 = ((api.java.lang.String) o11).startsWith(o9);
                    if (i12 == 0) { block = 31; continue; }
                case 24:
                    o12 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o12).$init();
                    o13 = ((api.java.lang.String) o11).split(o8);
                    o13 = ((Object[]) o13)[i10];
                    o14 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    o14 = ((api.java.util.ArrayList) o14).iterator();
                case 25:
                    i15 = ((api.java.util.Iterator) o14).hasNext();
                    if (i15 == 0) { block = 30; continue; }
                case 26:
                    o15 = ((api.java.util.Iterator) o14).next();
                    o15 = bridge.Runtime.cast(o15, api.androidx.constraintlayout.motion.widget.Key.class);
                    o6 = ((api.androidx.constraintlayout.motion.widget.Key) o15).mCustomConstraints;
                    if (o6 != null) { block = 28; continue; }
                case 27:
                    block = 25; continue;
                case 28:
                    o6 = ((api.java.util.HashMap) o6).get(o13);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o6 == null) { block = 25; continue; }
                case 29:
                    i15 = ((api.androidx.constraintlayout.motion.widget.Key) o15).mFramePosition;
                    ((api.android.util.SparseArray) o12).append(i15, o6);
                    block = 25; continue;
                case 30:
                    o6 = api.androidx.constraintlayout.motion.utils.ViewSpline.makeCustomSpline(o11, o12);
                    block = 32; continue;
                case 31:
                    o6 = api.androidx.constraintlayout.motion.utils.ViewSpline.makeSpline(o11);
                case 32:
                    if (o6 != null) { block = 34; continue; }
                case 33:
                    block = 22; continue;
                case 34:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o6).setType(o11);
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    ((api.java.util.HashMap) o12).put(o11, o6);
                    block = 22; continue;
                case 35:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    if (o6 == null) { block = 40; continue; }
                case 36:
                    o6 = ((api.java.util.ArrayList) o6).iterator();
                case 37:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 40; continue; }
                case 38:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.motion.widget.Key.class);
                    i11 = (o7 instanceof api.androidx.constraintlayout.motion.widget.KeyAttributes ? 1 : 0);
                    if (i11 == 0) { block = 37; continue; }
                case 39:
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    ((api.androidx.constraintlayout.motion.widget.Key) o7).addValues(o11);
                    block = 37; continue;
                case 40:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartPoint;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o6).addValues(o7, i5);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndPoint;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    i11 = 100;
                    ((api.androidx.constraintlayout.motion.widget.MotionConstrainedPoint) o6).addValues(o7, i11);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o6 = ((api.java.util.HashMap) o6).keySet();
                    o6 = ((api.java.util.Set) o6).iterator();
                case 41:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 48; continue; }
                case 42:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    i11 = ((api.java.util.HashMap) o4).containsKey(o7);
                    if (i11 == 0) { block = 45; continue; }
                case 43:
                    o11 = ((api.java.util.HashMap) o4).get(o7);
                    o11 = bridge.Runtime.cast(o11, api.java.lang.Integer.class);
                    if (o11 == null) { block = 45; continue; }
                case 44:
                    i11 = ((api.java.lang.Integer) o11).intValue();
                    block = 46; continue;
                case 45:
                    i11 = i5;
                case 46:
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributesMap;
                    o7 = ((api.java.util.HashMap) o12).get(o7);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    if (o7 == null) { block = 41; continue; }
                case 47:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o7).setup(i11);
                    block = 41; continue;
                case 48:
                    i6 = ((api.java.util.HashSet) o1).isEmpty();
                    if (i6 != 0) { block = 78; continue; }
                case 49:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    if (o6 != null) { block = 51; continue; }
                case 50:
                    o6 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o6).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap = o6;
                case 51:
                    o1 = ((api.java.util.HashSet) o1).iterator();
                case 52:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 67; continue; }
                case 53:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    i7 = ((api.java.util.HashMap) o7).containsKey(o6);
                    if (i7 == 0) { block = 55; continue; }
                case 54:
                    block = 52; continue;
                case 55:
                    i7 = ((api.java.lang.String) o6).startsWith(o9);
                    if (i7 == 0) { block = 63; continue; }
                case 56:
                    o7 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o7).$init();
                    o11 = ((api.java.lang.String) o6).split(o8);
                    o11 = ((Object[]) o11)[i10];
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    o12 = ((api.java.util.ArrayList) o12).iterator();
                case 57:
                    i13 = ((api.java.util.Iterator) o12).hasNext();
                    if (i13 == 0) { block = 62; continue; }
                case 58:
                    o13 = ((api.java.util.Iterator) o12).next();
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.motion.widget.Key.class);
                    o14 = ((api.androidx.constraintlayout.motion.widget.Key) o13).mCustomConstraints;
                    if (o14 != null) { block = 60; continue; }
                case 59:
                    block = 57; continue;
                case 60:
                    o14 = ((api.java.util.HashMap) o14).get(o11);
                    o14 = bridge.Runtime.cast(o14, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o14 == null) { block = 57; continue; }
                case 61:
                    i13 = ((api.androidx.constraintlayout.motion.widget.Key) o13).mFramePosition;
                    ((api.android.util.SparseArray) o7).append(i13, o14);
                    block = 57; continue;
                case 62:
                    o7 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle.makeCustomSpline(o6, o7);
                    l11 = arg4;
                    block = 64; continue;
                case 63:
                    l11 = arg4;
                    o7 = api.androidx.constraintlayout.motion.utils.ViewTimeCycle.makeSpline(o6, l11);
                case 64:
                    if (o7 != null) { block = 66; continue; }
                case 65:
                    block = 52; continue;
                case 66:
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o7).setType(o6);
                    o13 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    ((api.java.util.HashMap) o13).put(o6, o7);
                    block = 52; continue;
                case 67:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    if (o1 == null) { block = 72; continue; }
                case 68:
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 69:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 72; continue; }
                case 70:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.Key.class);
                    i7 = (o6 instanceof api.androidx.constraintlayout.motion.widget.KeyTimeCycle ? 1 : 0);
                    if (i7 == 0) { block = 69; continue; }
                case 71:
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.KeyTimeCycle.class);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    ((api.androidx.constraintlayout.motion.widget.KeyTimeCycle) o6).addTimeValues(o7);
                    block = 69; continue;
                case 72:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 73:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 78; continue; }
                case 74:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    i7 = ((api.java.util.HashMap) o4).containsKey(o6);
                    if (i7 == 0) { block = 76; continue; }
                case 75:
                    o7 = ((api.java.util.HashMap) o4).get(o6);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    i7 = ((api.java.lang.Integer) o7).intValue();
                    block = 77; continue;
                case 76:
                    i7 = i5;
                case 77:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mTimeCycleAttributesMap;
                    o6 = ((api.java.util.HashMap) o8).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.utils.ViewTimeCycle.class);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o6).setup(i7);
                    block = 73; continue;
                case 78:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mMotionPaths;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i4 = i1 + 2;
                    o6 = new api.androidx.constraintlayout.motion.widget.MotionPaths[i4];
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    ((Object[]) o6)[i5] = o7;
                    i1 = i1 + i10;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndMotionPath;
                    ((Object[]) o6)[i1] = o7;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mMotionPaths;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= 0) { block = 81; continue; }
                case 79:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCurveFitType;
                    i7 = -1;
                    if (i1 != i7) { block = 81; continue; }
                case 80:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCurveFitType = i5;
                case 81:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mMotionPaths;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                    i7 = i10;
                case 82:
                    i8 = ((api.java.util.Iterator) o1).hasNext();
                    if (i8 == 0) { block = 84; continue; }
                case 83:
                    o8 = ((api.java.util.Iterator) o1).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.widget.MotionPaths.class);
                    i11 = i7 + 1;
                    ((Object[]) o6)[i7] = o8;
                    i7 = i11;
                    block = 82; continue;
                case 84:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mEndMotionPath;
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o7).attributes;
                    o7 = ((api.java.util.LinkedHashMap) o7).keySet();
                    o7 = ((api.java.util.Set) o7).iterator();
                case 85:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 89; continue; }
                case 86:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mStartMotionPath;
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o11).attributes;
                    i11 = ((api.java.util.AbstractMap) o11).containsKey(o8);
                    if (i11 == 0) { block = 85; continue; }
                case 87:
                    o11 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o11).$init();
                    ((api.java.lang.StringBuilder) o11).append(o9);
                    ((api.java.lang.StringBuilder) o11).append(o8);
                    o11 = ((api.java.lang.StringBuilder) o11).$toString();
                    i11 = ((api.java.util.HashSet) o2).contains(o11);
                    if (i11 != 0) { block = 85; continue; }
                case 88:
                    ((api.java.util.HashSet) o1).add(o8);
                    block = 85; continue;
                case 89:
                    o2 = new api.java.lang.String[i5];
                    o1 = ((api.java.util.HashSet) o1).toArray(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String[].class);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeNames = o1;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o1 = new int[i1];
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeInterpolatorCount = o1;
                    i1 = i5;
                case 90:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeNames;
                    i7 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i7) { block = 98; continue; }
                case 91:
                    o2 = ((Object[]) o2)[i1];
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeInterpolatorCount;
                    ((int[]) o7)[i1] = i5;
                    i7 = i5;
                case 92:
                    if (i7 >= i4) { block = 97; continue; }
                case 93:
                    o8 = ((Object[]) o6)[i7];
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o8).attributes;
                    i8 = ((api.java.util.AbstractMap) o8).containsKey(o2);
                    if (i8 == 0) { block = 96; continue; }
                case 94:
                    o8 = ((Object[]) o6)[i7];
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o8).attributes;
                    o8 = ((api.java.util.LinkedHashMap) o8).get(o2);
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    if (o8 == null) { block = 96; continue; }
                case 95:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeInterpolatorCount;
                    i7 = ((int[]) o2)[i1];
                    i8 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o8).numberOfInterpolatedValues();
                    i7 = i7 + i8;
                    ((int[]) o2)[i1] = i7;
                    block = 97; continue;
                case 96:
                    i7 = i7 + 1;
                    block = 92; continue;
                case 97:
                    i1 = i1 + 1;
                    block = 90; continue;
                case 98:
                    o1 = ((Object[]) o6)[i5];
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).mPathMotionArc;
                    i7 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i1 == i7) { block = 100; continue; }
                case 99:
                    i1 = i10;
                    block = 101; continue;
                case 100:
                    i1 = i5;
                case 101:
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i7 = 18;
                    i7 = i7 + i2;
                    o2 = new boolean[i7];
                    i8 = i10;
                case 102:
                    if (i8 >= i4) { block = 104; continue; }
                case 103:
                    o9 = ((Object[]) o6)[i8];
                    i11 = i8 + -1;
                    o11 = ((Object[]) o6)[i11];
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeNames;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).different(o11, o2, o12, i1);
                    i8 = i8 + 1;
                    block = 102; continue;
                case 104:
                    i8 = i5;
                    i1 = i10;
                case 105:
                    if (i1 >= i7) { block = 109; continue; }
                case 106:
                    i9 = ((byte[]) o2)[i1];
                    if (i9 == 0) { block = 108; continue; }
                case 107:
                    i8 = i8 + 1;
                case 108:
                    i1 = i1 + 1;
                    block = 105; continue;
                case 109:
                    o1 = new int[i8];
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables = o1;
                    i1 = 2;
                    i8 = api.java.lang.Math.max(i1, i8);
                    o9 = new double[i8];
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateData = o9;
                    o8 = new double[i8];
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVelocity = o8;
                    i9 = i5;
                    i8 = i10;
                case 110:
                    if (i8 >= i7) { block = 114; continue; }
                case 111:
                    i11 = ((byte[]) o2)[i8];
                    if (i11 == 0) { block = 113; continue; }
                case 112:
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    i12 = i9 + 1;
                    ((int[]) o11)[i9] = i8;
                    i9 = i12;
                case 113:
                    i8 = i8 + 1;
                    block = 110; continue;
                case 114:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    o7 = new int[i1];
                    ((int[]) o7)[i10] = i2;
                    ((int[]) o7)[i5] = i4;
                    o2 = api.java.lang.Double.TYPE;
                    o2 = api.java.lang.reflect.Array.newInstance(o2, o7);
                    o2 = bridge.Runtime.cast(o2, double[][].class);
                    o7 = new double[i4];
                    i8 = i5;
                case 115:
                    if (i8 >= i4) { block = 117; continue; }
                case 116:
                    o9 = ((Object[]) o6)[i8];
                    o11 = ((Object[]) o2)[i8];
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).fillStandard(o11, o12);
                    o9 = ((Object[]) o6)[i8];
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).time);
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    ((double[]) o7)[i8] = Double.longBitsToDouble(l11);
                    i8 = i8 + 1;
                    block = 115; continue;
                case 117:
                    i8 = i5;
                case 118:
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    i11 = java.lang.reflect.Array.getLength(o9);
                    if (i8 >= i11) { block = 124; continue; }
                case 119:
                    i9 = ((int[]) o9)[i8];
                    o11 = api.androidx.constraintlayout.motion.widget.MotionPaths.names;
                    i11 = java.lang.reflect.Array.getLength(o11);
                    if (i9 >= i11) { block = 123; continue; }
                case 120:
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o11 = api.androidx.constraintlayout.motion.widget.MotionPaths.names;
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mInterpolateVariables;
                    i12 = ((int[]) o12)[i8];
                    o11 = ((Object[]) o11)[i12];
                    ((api.java.lang.StringBuilder) o9).append(o11);
                    o11 = " [";
                    ((api.java.lang.StringBuilder) o9).append(o11);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    i11 = i5;
                case 121:
                    if (i11 >= i4) { block = 123; continue; }
                case 122:
                    o12 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o12).$init();
                    ((api.java.lang.StringBuilder) o12).append(o9);
                    o9 = ((Object[]) o2)[i11];
                    l13 = Double.doubleToRawLongBits(((double[]) o9)[i8]);
                    ((api.java.lang.StringBuilder) o12).append(Double.longBitsToDouble(l13));
                    o9 = ((api.java.lang.StringBuilder) o12).$toString();
                    i11 = i11 + 1;
                    block = 121; continue;
                case 123:
                    i8 = i8 + 1;
                    block = 118; continue;
                case 124:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeNames;
                    i8 = java.lang.reflect.Array.getLength(o8);
                    i8 = i8 + i10;
                    o8 = new api.androidx.constraintlayout.core.motion.utils.CurveFit[i8];
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline = o8;
                    i8 = i5;
                case 125:
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mAttributeNames;
                    i11 = java.lang.reflect.Array.getLength(o9);
                    if (i8 >= i11) { block = 135; continue; }
                case 126:
                    o9 = ((Object[]) o9)[i8];
                    i11 = i5;
                    i13 = i11;
                    i12 = 0;
                    o12 = null;
                    i14 = 0;
                    o14 = null;
                case 127:
                    if (i11 >= i4) { block = 134; continue; }
                case 128:
                    o15 = ((Object[]) o6)[i11];
                    i15 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o15).hasCustomData(o9);
                    if (i15 == 0) { block = 132; continue; }
                case 129:
                    if (o14 != null) { block = 131; continue; }
                case 130:
                    o12 = new double[i4];
                    o14 = ((Object[]) o6)[i11];
                    i14 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o14).getCustomDataCount(o9);
                    o15 = new int[i1];
                    ((int[]) o15)[i10] = i14;
                    ((int[]) o15)[i5] = i4;
                    o14 = api.java.lang.Double.TYPE;
                    o14 = api.java.lang.reflect.Array.newInstance(o14, o15);
                    o14 = bridge.Runtime.cast(o14, double[][].class);
                case 131:
                    o15 = ((Object[]) o6)[i11];
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o15).time);
                    oA4 = o2;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    ((double[]) o12)[i13] = Double.longBitsToDouble(l1);
                    o1 = ((Object[]) o14)[i13];
                    ((api.androidx.constraintlayout.motion.widget.MotionPaths) o15).getCustomData(o9, o1, i5);
                    i13 = i13 + 1;
                    block = 133; continue;
                case 132:
                    oA4 = o2;
                case 133:
                    i11 = i11 + 1;
                    o2 = oA4;
                    i1 = 2;
                    i10 = 1;
                    block = 127; continue;
                case 134:
                    oA4 = o2;
                    o1 = api.java.util.Arrays.copyOf$6(o12, i13);
                    o2 = api.java.util.Arrays.copyOf$2(o14, i13);
                    o2 = bridge.Runtime.cast(o2, double[][].class);
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i8 = i8 + 1;
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCurveFitType;
                    o1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(i10, o1, o2);
                    ((Object[]) o9)[i8] = o1;
                    o2 = oA4;
                    i1 = 2;
                    i10 = 1;
                    block = 125; continue;
                case 135:
                    oA4 = o2;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mSpline;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCurveFitType;
                    o8 = oA4;
                    o2 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(i2, o7, o8);
                    ((Object[]) o1)[i5] = o2;
                    o1 = ((Object[]) o6)[i5];
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).mPathMotionArc;
                    i2 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
                    if (i1 == i2) { block = 140; continue; }
                case 136:
                    o1 = new int[i4];
                    o2 = new double[i4];
                    i7 = 2;
                    o8 = new int[i7];
                    i9 = 1;
                    ((int[]) o8)[i9] = i7;
                    ((int[]) o8)[i5] = i4;
                    o7 = api.java.lang.Double.TYPE;
                    o7 = api.java.lang.reflect.Array.newInstance(o7, o8);
                    o7 = bridge.Runtime.cast(o7, double[][].class);
                    i8 = i5;
                case 137:
                    if (i8 >= i4) { block = 139; continue; }
                case 138:
                    o9 = ((Object[]) o6)[i8];
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).mPathMotionArc;
                    ((int[]) o1)[i8] = i10;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).time);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    ((double[]) o2)[i8] = Double.longBitsToDouble(l10);
                    o10 = ((Object[]) o7)[i8];
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).x);
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    ((double[]) o10)[i5] = Double.longBitsToDouble(l11);
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o9).y);
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    i9 = 1;
                    ((double[]) o10)[i9] = Double.longBitsToDouble(l11);
                    i8 = i8 + 1;
                    block = 137; continue;
                case 139:
                    o1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.getArc(o1, o2, o7);
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mArcSpline = o1;
                case 140:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap = o1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    if (o1 == null) { block = 156; continue; }
                case 141:
                    o1 = ((api.java.util.HashSet) o3).iterator();
                    i2 = 0x7fc00000;
                case 142:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 149; continue; }
                case 143:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.androidx.constraintlayout.motion.utils.ViewOscillator.makeSpline(o3);
                    if (o4 != null) { block = 145; continue; }
                case 144:
                    block = 142; continue;
                case 145:
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o4).variesByPath();
                    if (i5 == 0) { block = 148; continue; }
                case 146:
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i5 == 0) { block = 148; continue; }
                case 147:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) self).getPreCycleDistance());
                case 148:
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o4).setType(o3);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    ((api.java.util.HashMap) o5).put(o3, o4);
                    block = 142; continue;
                case 149:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mKeyList;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 150:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 153; continue; }
                case 151:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.Key.class);
                    i4 = (o3 instanceof api.androidx.constraintlayout.motion.widget.KeyCycle ? 1 : 0);
                    if (i4 == 0) { block = 150; continue; }
                case 152:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.KeyCycle.class);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    ((api.androidx.constraintlayout.motion.widget.KeyCycle) o3).addCycleValues(o4);
                    block = 150; continue;
                case 153:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) o0).mCycleMap;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 154:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 156; continue; }
                case 155:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.utils.ViewOscillator.class);
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o3).setup(Float.intBitsToFloat(i2));
                    block = 154; continue;
                case 156:
                    return;
            }
        }
    }

    /** setupRelative(Landroidx/constraintlayout/motion/widget/MotionController;)V */
    public static void setupRelative(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).mStartMotionPath;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).setupRelative(arg1, o1);
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) arg1).mEndMotionPath;
        ((api.androidx.constraintlayout.motion.widget.MotionPaths) o0).setupRelative(arg1, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = " start: x: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).x);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = " y: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mStartMotionPath;
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).y);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i2));
        o2 = " end: x: ";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o2).x);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i2));
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.motion.widget.MotionController) self).mEndMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionPaths) o1).y);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
