package lowered.androidx.constraintlayout.core.motion;

/** Motion.java (androidx.constraintlayout.core.motion.Motion) */
public final class Motion {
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
    /** Landroidx/constraintlayout/core/motion/MotionPaths; */
    public Object mEndMotionPath;
    /** Landroidx/constraintlayout/core/motion/MotionConstrainedPoint; */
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
    /** [Landroidx/constraintlayout/core/motion/key/MotionKeyTrigger; */
    public Object[] mKeyTriggers;
    /** Ljava/util/ArrayList; */
    public Object mMotionPaths;
    public float mMotionStagger;
    public boolean mNoMovement;
    public int mPathMotionArc;
    /** Landroidx/constraintlayout/core/motion/utils/DifferentialInterpolator; */
    public Object mQuantizeMotionInterpolator;
    public float mQuantizeMotionPhase;
    public int mQuantizeMotionSteps;
    /** [Landroidx/constraintlayout/core/motion/utils/CurveFit; */
    public Object[] mSpline;
    public float mStaggerOffset;
    public float mStaggerScale;
    /** Landroidx/constraintlayout/core/motion/MotionPaths; */
    public Object mStartMotionPath;
    /** Landroidx/constraintlayout/core/motion/MotionConstrainedPoint; */
    public Object mStartPoint;
    /** Landroidx/constraintlayout/core/motion/utils/Rect; */
    public Object mTempRect;
    /** Ljava/util/HashMap; */
    public Object mTimeCycleAttributesMap;
    public int mTransformPivotTarget;
    /** Landroidx/constraintlayout/core/motion/MotionWidget; */
    public Object mTransformPivotView;
    /** [F */
    public float[] mValuesBuff;
    /** [F */
    public float[] mVelocity;
    /** Landroidx/constraintlayout/core/motion/MotionWidget; */
    public Object mView;

    /** <init>(Landroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.constraintlayout.core.motion.utils.Rect.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mTempRect = o0;
        i0 = -1;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mCurveFitType = i0;
        o1 = api.androidx.constraintlayout.core.motion.MotionPaths.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath = o1;
        o1 = api.androidx.constraintlayout.core.motion.MotionPaths.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath = o1;
        o1 = api.androidx.constraintlayout.core.motion.MotionConstrainedPoint.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o1).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mStartPoint = o1;
        o1 = api.androidx.constraintlayout.core.motion.MotionConstrainedPoint.$allocate();
        ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o1).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mEndPoint = o1;
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionStagger = Float.intBitsToFloat(i1);
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mStaggerOffset = Float.intBitsToFloat(i2);
        i2 = 0x3f800000;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mStaggerScale = Float.intBitsToFloat(i2);
        i2 = 4;
        ((api.androidx.constraintlayout.core.motion.Motion) self).MAX_DIMENSION = i2;
        o2 = new float[i2];
        ((api.androidx.constraintlayout.core.motion.Motion) self).mValuesBuff = o2;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths = o2;
        i2 = 1;
        o2 = new float[i2];
        ((api.androidx.constraintlayout.core.motion.Motion) self).mVelocity = o2;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.constraintlayout.core.motion.Motion) self).mKeyList = o2;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mPathMotionArc = i0;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mTransformPivotTarget = i0;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mTransformPivotView = o2;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mQuantizeMotionSteps = i0;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mQuantizeMotionPhase = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.Motion) self).mQuantizeMotionInterpolator = o2;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mNoMovement = i0;
        ((api.androidx.constraintlayout.core.motion.Motion) self).setView(arg1);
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
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).mStaggerScale);
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l6 = 4607182418800017408L;
                    i4 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i4 == 0) { block = 8; continue; }
                case 3:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).mStaggerOffset);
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
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o3 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o3).mKeyFrameEasing;
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    o4 = ((api.java.util.ArrayList) o4).iterator();
                    i5 = 0x7fc00000;
                case 9:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 15; continue; }
                case 10:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    o7 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o6).mKeyFrameEasing;
                    if (o7 == null) { block = 9; continue; }
                case 11:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o6).time);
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
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o6).time);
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

    /** getInterpolator(ILjava/lang/String;I)Landroidx/constraintlayout/core/motion/utils/DifferentialInterpolator; */
    public static Object getInterpolator(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = -1;
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return oA0;
                case 2:
                    oA0 = api.androidx.constraintlayout.core.motion.utils.Easing.getInterpolator(arg2);
                    arg2 = api.androidx.constraintlayout.core.motion.Motion$1.$allocate();
                    ((api.androidx.constraintlayout.core.motion.Motion$1) arg2).$init(oA0);
                    return arg2;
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
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o5).mKeyFrameEasing;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mMotionPaths;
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
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    o11 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o9).mKeyFrameEasing;
                    if (o11 == null) { block = 9; continue; }
                case 5:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o9).time);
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
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o9).time);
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
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i5 = 0;
                    o5 = null;
                    o2 = ((Object[]) o2)[i5];
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos(Double.longBitsToDouble(l3), o5);
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i9 = 0;
                    o9 = null;
                    i11 = i7;
                    o7 = o1;
                    i12 = i8;
                    i8 = i9;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o2).getCenter(Double.longBitsToDouble(l3), o5, o6, o7, i8);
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

    /** insertKey(Landroidx/constraintlayout/core/motion/MotionPaths;)V */
    public static void insertKey(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) arg1).position);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).position);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 != 0) { block = 1; continue; }
                case 3:
                    o1 = o2;
                    block = 1; continue;
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    ((api.java.util.ArrayList) o0).remove(o1);
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    i0 = api.java.util.Collections.binarySearch(o0, arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = " KeyPath position \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) arg1).position);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
                    o2 = "\" outside of range";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "MotionController";
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o1);
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    i0 = -i0;
                    i0 = i0 + -1;
                    ((api.java.util.ArrayList) o1).add(i0, arg1);
                    return;
            }
        }
    }

    /** readView(Landroidx/constraintlayout/core/motion/MotionPaths;)V */
    public static void readView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mView;
        i0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o0).getX();
        i0 = Float.floatToRawIntBits((float) i0);
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mView;
        i1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o1).getY();
        i1 = Float.floatToRawIntBits((float) i1);
        o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mView;
        i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o2).getWidth();
        i2 = Float.floatToRawIntBits((float) i2);
        o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mView;
        i3 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o3).getHeight();
        i3 = Float.floatToRawIntBits((float) i3);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) arg1).setBounds(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        return;
    }

    /** addKey(Landroidx/constraintlayout/core/motion/key/MotionKey;)V */
    public static void addKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mKeyList;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** addKeys(Ljava/util/ArrayList;)V */
    public static void addKeys(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mKeyList;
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
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o5 = "translationX";
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 3:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o6 = "translationY";
                    if (o4 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = ((api.java.util.HashMap) o4).get(o6);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 6:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                case 9:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o4 = ((api.java.util.HashMap) o4).get(o6);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                case 12:
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 13:
                    if (i5 >= i1) { block = 35; continue; }
                case 14:
                    i6 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).mStaggerScale);
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    i9 = 0;
                    o9 = null;
                    if (i8 == 0) { block = 20; continue; }
                case 15:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).mStaggerOffset);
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
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o10 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o10).mKeyFrameEasing;
                    o11 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mMotionPaths;
                    o11 = ((api.java.util.ArrayList) o11).iterator();
                    i12 = 0x7fc00000;
                case 21:
                    i13 = ((api.java.util.Iterator) o11).hasNext();
                    if (i13 == 0) { block = 27; continue; }
                case 22:
                    o13 = ((api.java.util.Iterator) o11).next();
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    o14 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o13).mKeyFrameEasing;
                    if (o14 == null) { block = 21; continue; }
                case 23:
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).time);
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
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).time);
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
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    o6 = ((Object[]) o6)[i4];
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o6).getPos(Double.longBitsToDouble(l7), o9);
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline;
                    if (o6 == null) { block = 34; continue; }
                case 32:
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i10 = java.lang.reflect.Array.getLength(o9);
                    if (i10 <= 0) { block = 34; continue; }
                case 33:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o6).getPos(Double.longBitsToDouble(l7), o9);
                case 34:
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i9 = i5 * 2;
                    o10 = arg1;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o6).getBounds(o7, o8, o10, i9);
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getTimePoints();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                    i3 = i0;
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    i5 = i3 + 1;
                    i4 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o4).mMode;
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
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o3 = ((Object[]) o3)[i0];
                    l4 = Double.doubleToRawLongBits(((double[]) o1)[iA2]);
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o3).getPos(Double.longBitsToDouble(l4), o6);
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o3).getBounds(o4, o5, arg1, i2);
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

    /** buildKeyFrames([F[I[I)I */
    public static int buildKeyFrames(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, iA2 = 0, iA3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getTimePoints();
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    o2 = ((api.java.util.ArrayList) o2).iterator();
                    i3 = i0;
                case 3:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    i5 = i3 + 1;
                    i4 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o4).mMode;
                    ((int[]) arg2)[i3] = i4;
                    i3 = i5;
                    block = 3; continue;
                case 5:
                    if (arg3 == null) { block = 9; continue; }
                case 6:
                    arg2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    arg2 = ((api.java.util.ArrayList) arg2).iterator();
                    i2 = i0;
                case 7:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    i4 = i2 + 1;
                    i5 = 0x42c80000;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o3).position);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i5));
                    i3 = (int) Float.intBitsToFloat(i3);
                    ((int[]) arg3)[i2] = i3;
                    i2 = i4;
                    block = 7; continue;
                case 9:
                    iA2 = i0;
                    iA3 = iA2;
                case 10:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (iA2 >= i2) { block = 12; continue; }
                case 11:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o2 = ((Object[]) o2)[i0];
                    l3 = Double.doubleToRawLongBits(((double[]) o1)[iA2]);
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos(Double.longBitsToDouble(l3), o5);
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    l3 = Double.doubleToRawLongBits(((double[]) o1)[iA2]);
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    o7 = arg1;
                    i8 = iA3;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o2).getCenter(Double.longBitsToDouble(l3), o5, o6, o7, i8);
                    iA3 = iA3 + 2;
                    iA2 = iA2 + 1;
                    block = 10; continue;
                case 12:
                    iA3 = iA3 / 2;
                    return iA3;
                case 13:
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    o13 = o3;
                    block = 9; continue;
                case 8:
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                    o13 = o1;
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o14 = o3;
                    block = 12; continue;
                case 11:
                    o1 = ((api.java.util.HashMap) o1).get(o4);
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                    block = 10; continue;
                case 12:
                    i7 = 0;
                    o7 = null;
                case 13:
                    if (i7 >= i8) { block = 45; continue; }
                case 14:
                    i1 = Float.floatToRawIntBits((float) i7);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i10));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).mStaggerScale);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i9));
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 20; continue; }
                case 15:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).mStaggerOffset);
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
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o3 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o3).mKeyFrameEasing;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mMotionPaths;
                    o5 = ((api.java.util.ArrayList) o5).iterator();
                    i16 = 0x7fc00000;
                case 21:
                    i17 = ((api.java.util.Iterator) o5).hasNext();
                    if (i17 == 0) { block = 28; continue; }
                case 22:
                    o17 = ((api.java.util.Iterator) o5).next();
                    o9 = o17;
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    o15 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o9).mKeyFrameEasing;
                    l18 = l1;
                    if (o15 == null) { block = 27; continue; }
                case 23:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o9).time);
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
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o9).time);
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i9 = 0;
                    o9 = null;
                    o1 = ((Object[]) o1)[i9];
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l2), o4);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline;
                    if (o1 == null) { block = 36; continue; }
                case 34:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i5 = java.lang.reflect.Array.getLength(o4);
                    if (i5 <= 0) { block = 36; continue; }
                case 35:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l2), o4);
                case 36:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i15 = i7 * 2;
                    i9 = i6;
                    o6 = arg1;
                    i16 = i7;
                    i7 = i15;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).getCenter(Double.longBitsToDouble(l2), o4, o5, o6, i7);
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
        bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).getAdjustedPosition(Float.intBitsToFloat(bits1), o0));
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
        i1 = 0;
        o1 = null;
        o0 = ((Object[]) o0)[i1];
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(l1), oA1);
        oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) oA1).getRect(o0, o1, arg2, arg3);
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
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).getAdjustedPosition(Float.intBitsToFloat(i3), o4));
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o4 = ((Object[]) o4)[i0];
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o4).getPos(Double.longBitsToDouble(l5), o3);
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    i6 = i2 * 8;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o3).getRect(o4, o5, arg1, i6);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** endTrigger(Z)V */
    public static void endTrigger(Object self, int arg1) throws Throwable {
        return;
    }

    /** getAnimateRelativeTo()I */
    public static int getAnimateRelativeTo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i0 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).mAnimateRelativeTo;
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
                    oA3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mAttributesMap;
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
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
        i1 = 0;
        o1 = null;
        o0 = ((Object[]) o0)[i1];
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(bits1), o5);
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
        o0 = ((Object[]) o0)[i1];
        ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getSlope(Double.longBitsToDouble(bits1), o7);
        i0 = 0;
        o0 = null;
        api.java.util.Arrays.fill(arg3, Float.intBitsToFloat(i0));
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
        l2 = bits1;
        o6 = arg2;
        o8 = arg3;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).getCenter(Double.longBitsToDouble(l2), o4, o5, o6, o7, o8);
        return;
    }

    /** getCenterX()F */
    public static float getCenterX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).mCurrentCenterX);
        return Float.intBitsToFloat(i0);
    }

    /** getCenterY()F */
    public static float getCenterY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).mCurrentCenterY);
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
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mVelocity;
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).getAdjustedPosition(Float.intBitsToFloat(bits1), o0));
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((Object[]) o0)[i1];
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getSlope(Double.longBitsToDouble(l2), oA1);
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    oA1 = ((Object[]) oA1)[i1];
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) oA1).getPos(Double.longBitsToDouble(l2), o0);
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mVelocity;
                    bits1 = Float.floatToRawIntBits(((float[]) oA1)[i1]);
                case 2:
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVelocity;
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
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mArcSpline;
                    if (oA1 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) oA1).getPos(Double.longBitsToDouble(l2), o0);
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mArcSpline;
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) oA1).getSlope(Double.longBitsToDouble(l2), o0);
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVelocity;
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    i5 = bits2;
                    i6 = bits3;
                    o7 = arg4;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o4).setDpDt(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7, o8, o9, o10);
                case 7:
                    return;
                case 8:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    i5 = bits2;
                    i6 = bits3;
                    o7 = arg4;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o4).setDpDt(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7, o8, o9, o10);
                    return;
                case 9:
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) oA1).x);
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).x);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) oA1).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).y);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) oA1).width);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).width);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) oA1).height);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).height);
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
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    i0 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).mDrawPath;
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o2).mDrawPath;
                    i0 = api.java.lang.Math.max(i0, i2);
                    block = 1; continue;
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).mDrawPath;
                    i0 = api.java.lang.Math.max(i0, i1);
                    return i0;
            }
        }
    }

    /** getFinalHeight()F */
    public static float getFinalHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).height);
        return Float.intBitsToFloat(i0);
    }

    /** getFinalWidth()F */
    public static float getFinalWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).width);
        return Float.intBitsToFloat(i0);
    }

    /** getFinalX()F */
    public static float getFinalX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
        return Float.intBitsToFloat(i0);
    }

    /** getFinalY()F */
    public static float getFinalY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
        return Float.intBitsToFloat(i0);
    }

    /** getKeyFrame(I)Landroidx/constraintlayout/core/motion/MotionPaths; */
    public static Object getKeyFrame(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mMotionPaths;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.core.motion.MotionPaths.class);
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mKeyList;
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
                    o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i1 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o12).mType;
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
                    i2 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o12).mFramePosition;
                    ((int[]) arg2)[i1] = i2;
                    i1 = Float.floatToRawIntBits((float) i2);
                    i2 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o2 = ((Object[]) o2)[i9];
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos(Double.longBitsToDouble(l3), o1);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    i7 = 0;
                    o7 = null;
                    l2 = l3;
                    o4 = o5;
                    o5 = o6;
                    o6 = o0;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).getCenter(Double.longBitsToDouble(l2), o4, o5, o6, i7);
                    i1 = i11 + 3;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i9]);
                    i2 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i2));
                    ((int[]) arg2)[i1] = i2;
                    i1 = i11 + 4;
                    i2 = 1;
                    i3 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    ((int[]) arg2)[i1] = i3;
                    i3 = (o12 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyPosition ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o12 = bridge.Runtime.cast(o12, api.androidx.constraintlayout.core.motion.key.MotionKeyPosition.class);
                    i1 = i11 + 5;
                    i3 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o12).mPositionType;
                    ((int[]) arg2)[i1] = i3;
                    i1 = i11 + 6;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o12).mPercentX);
                    i3 = api.java.lang.Float.floatToIntBits(Float.intBitsToFloat(i3));
                    ((int[]) arg2)[i1] = i3;
                    i1 = i11 + 7;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o12).mPercentY);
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
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).x);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).width);
                    i6 = 0x40000000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).height);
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
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mKeyList;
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
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i11 = i2 + 1;
                    i4 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o3).mFramePosition;
                    i3 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o3).mType;
                    i3 = i3 * 1000;
                    i3 = i3 + i4;
                    ((int[]) arg1)[i2] = i3;
                    i2 = Float.floatToRawIntBits((float) i4);
                    i3 = 0x42c80000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    o3 = ((Object[]) o3)[i1];
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o3).getPos(Double.longBitsToDouble(l4), o2);
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateVariables;
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    o8 = arg2;
                    i9 = i10;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o3).getCenter(Double.longBitsToDouble(l4), o6, o7, o8, i9);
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
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mSpline;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(bits1), o1);
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mArcSpline;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o0).getPos(Double.longBitsToDouble(bits1), o1);
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mInterpolateData;
                    return oA1;
            }
        }
    }

    /** getPositionKeyframe(IIFF)Landroidx/constraintlayout/core/motion/key/MotionKeyPosition; */
    public static Object getPositionKeyframe(Object self, int arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = api.androidx.constraintlayout.core.motion.utils.FloatRect.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o7).$init();
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o7).left = Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o7).top = Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o7).right = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).height);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o7).bottom = Float.intBitsToFloat(i2);
                    o8 = api.androidx.constraintlayout.core.motion.utils.FloatRect.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o8).$init();
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o8).left = Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o8).top = Float.intBitsToFloat(i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).width);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o8).right = Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).height);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o8).bottom = Float.intBitsToFloat(i2);
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mKeyList;
                    o9 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) o9).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o9).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyPosition ? 1 : 0);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.core.motion.key.MotionKeyPosition.class);
                    o0 = o10;
                    i1 = arg1;
                    i2 = arg2;
                    o3 = o7;
                    o4 = o8;
                    i5 = bits3;
                    i6 = bits4;
                    i0 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).intersects(i1, i2, o3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mVelocity;
                    i2 = bits1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).getAdjustedPosition(Float.intBitsToFloat(i2), o1));
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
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
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o6 = "translationY";
                    if (o5 != null) { block = 5; continue; }
                case 4:
                    o5 = o4;
                    block = 6; continue;
                case 5:
                    o5 = ((api.java.util.HashMap) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 6:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o8 = "rotationZ";
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    o7 = o4;
                    block = 9; continue;
                case 8:
                    o7 = ((api.java.util.HashMap) o7).get(o8);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 9:
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o10 = "scaleX";
                    if (o9 != null) { block = 11; continue; }
                case 10:
                    o9 = o4;
                    block = 12; continue;
                case 11:
                    o9 = ((api.java.util.HashMap) o9).get(o10);
                    o9 = bridge.Runtime.cast(o9, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 12:
                    o11 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o12 = "scaleY";
                    if (o11 != null) { block = 14; continue; }
                case 13:
                    o11 = o4;
                    block = 15; continue;
                case 14:
                    o11 = ((api.java.util.HashMap) o11).get(o12);
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                case 15:
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o13 != null) { block = 17; continue; }
                case 16:
                    o3 = o4;
                    block = 18; continue;
                case 17:
                    o3 = ((api.java.util.HashMap) o13).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                case 18:
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o13 != null) { block = 20; continue; }
                case 19:
                    o6 = o4;
                    block = 21; continue;
                case 20:
                    o6 = ((api.java.util.HashMap) o13).get(o6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                case 21:
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o13 != null) { block = 23; continue; }
                case 22:
                    o8 = o4;
                    block = 24; continue;
                case 23:
                    o8 = ((api.java.util.HashMap) o13).get(o8);
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                case 24:
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o13 != null) { block = 26; continue; }
                case 25:
                    o10 = o4;
                    block = 27; continue;
                case 26:
                    o10 = ((api.java.util.HashMap) o13).get(o10);
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                case 27:
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o13 != null) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    o4 = ((api.java.util.HashMap) o13).get(o12);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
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
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline;
                    if (o13 == null) { block = 34; continue; }
                case 31:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 33; continue; }
                case 32:
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o13).getPos(Double.longBitsToDouble(l3), o2);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline;
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getSlope(Double.longBitsToDouble(l3), o2);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i2 = bits4;
                    i3 = bits5;
                    o4 = arg6;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).setDpDt(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4, o5, o6, o7);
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
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i14 = 0;
                    o14 = null;
                    if (o13 == null) { block = 39; continue; }
                case 35:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mVelocity;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).getAdjustedPosition(Float.intBitsToFloat(i1), o2));
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    o2 = ((Object[]) o2)[i14];
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getSlope(Double.longBitsToDouble(l3), o1);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    o1 = ((Object[]) o1)[i14];
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l3), o2);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mVelocity;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i14]);
                case 36:
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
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
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i2 = bits4;
                    i3 = bits5;
                    o4 = arg6;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).setDpDt(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o4, o5, o6, o7);
                    o1 = o12;
                    i4 = arg2;
                    i5 = arg3;
                    o6 = arg6;
                    ((api.androidx.constraintlayout.core.motion.utils.VelocityMatrix) o1).applyTransform(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5, o6);
                    return;
                case 39:
                    o13 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndMotionPath;
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).x);
                    o14 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o14).x);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).y);
                    o16 = o4;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o14).y);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).width);
                    o17 = o10;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o14).width);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).height);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o14).height);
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
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).height);
        return Float.intBitsToFloat(i0);
    }

    /** getStartWidth()F */
    public static float getStartWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).width);
        return Float.intBitsToFloat(i0);
    }

    /** getStartX()F */
    public static float getStartX(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
        return Float.intBitsToFloat(i0);
    }

    /** getStartY()F */
    public static float getStartY(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
        return Float.intBitsToFloat(i0);
    }

    /** getTransformPivotTarget()I */
    public static int getTransformPivotTarget(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mTransformPivotTarget;
        return i0;
    }

    /** getView()Landroidx/constraintlayout/core/motion/MotionWidget; */
    public static Object getView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mView;
        return o0;
    }

    /** interpolate(Landroidx/constraintlayout/core/motion/MotionWidget;FJLandroidx/constraintlayout/core/motion/utils/KeyCache;)Z */
    public static int interpolate(Object self, Object arg1, float arg2, long arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i16 = 0;
        long l3 = 0L, l4 = 0L, l6 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o8 = arg1;
                    i1 = 0;
                    o1 = null;
                    i2 = bits2;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).getAdjustedPosition(Float.intBitsToFloat(i2), o1));
                    i2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mQuantizeMotionSteps;
                    i9 = 0;
                    o9 = null;
                    i10 = 0x3f800000;
                    i11 = -1;
                    if (i2 == i11) { block = 9; continue; }
                case 1:
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l3)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) % Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).mQuantizeMotionPhase);
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i4));
                    if (i4 != 0) { block = 3; continue; }
                case 2:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) o0).mQuantizeMotionPhase);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) % Float.intBitsToFloat(i10));
                case 3:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mQuantizeMotionInterpolator;
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.DifferentialInterpolator) o4).getInterpolation(Float.intBitsToFloat(i1)));
                    block = 8; continue;
                case 5:
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = 4602678819172646912L;
                    i1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i1 <= 0) { block = 7; continue; }
                case 6:
                    i1 = i10;
                    block = 8; continue;
                case 7:
                    i1 = i9;
                case 8:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                case 9:
                    i12 = i1;
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    if (o1 == null) { block = 13; continue; }
                case 10:
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o2).setProperty(o8, Float.intBitsToFloat(i12));
                    block = 11; continue;
                case 13:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i14 = 0;
                    o14 = null;
                    if (o1 == null) { block = 41; continue; }
                case 14:
                    o1 = ((Object[]) o1)[i14];
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l6), o2);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    o1 = ((Object[]) o1)[i14];
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getSlope(Double.longBitsToDouble(l6), o2);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline;
                    if (o1 == null) { block = 17; continue; }
                case 15:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getPos(Double.longBitsToDouble(l6), o2);
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline;
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o1).getSlope(Double.longBitsToDouble(l6), o2);
                case 17:
                    i1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mNoMovement;
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData;
                    o15 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    i16 = 0;
                    o16 = null;
                    i2 = i12;
                    o3 = arg1;
                    l13 = l6;
                    o6 = o15;
                    o7 = o16;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).setView(Float.intBitsToFloat(i2), o3, o4, o5, o6, o7);
                    block = 20; continue;
                case 19:
                    l13 = l6;
                case 20:
                    i1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotTarget;
                    if (i1 == i11) { block = 27; continue; }
                case 21:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotView;
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    o1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getParent();
                    i2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotTarget;
                    o1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o1).findViewById(i2);
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotView = o1;
                case 23:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotView;
                    if (o1 == null) { block = 27; continue; }
                case 24:
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o1).getTop();
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotView;
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o2).getBottom();
                    i1 = i1 + i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotView;
                    i3 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o3).getLeft();
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTransformPivotView;
                    i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o4).getRight();
                    i3 = i3 + i4;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getRight();
                    i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getLeft();
                    i2 = i2 - i4;
                    if (i2 <= 0) { block = 27; continue; }
                case 25:
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getBottom();
                    i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getTop();
                    i2 = i2 - i4;
                    if (i2 <= 0) { block = 27; continue; }
                case 26:
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getLeft();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) o8).setPivotX(Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) o8).setPivotY(Float.intBitsToFloat(i1));
                case 27:
                    i1 = 1;
                case 28:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 30; continue; }
                case 29:
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mValuesBuff;
                    ((api.androidx.constraintlayout.core.motion.utils.CurveFit) o2).getPos$2(Double.longBitsToDouble(l13), o3);
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o2 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o2).customAttributes;
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeNames;
                    i4 = i1 + -1;
                    o3 = ((Object[]) o3)[i4];
                    o2 = ((api.java.util.HashMap) o2).get(o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mValuesBuff;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) o2).setInterpolatedValue(o8, o3);
                    i1 = i1 + 1;
                    block = 28; continue;
                case 30:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartPoint;
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o1).mVisibilityMode;
                    if (i2 != 0) { block = 37; continue; }
                case 31:
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i9));
                    if (i2 > 0) { block = 33; continue; }
                case 32:
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o1).visibility;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) o8).setVisibility(i1);
                    block = 37; continue;
                case 33:
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i10));
                    if (i2 < 0) { block = 35; continue; }
                case 34:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndPoint;
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o1).visibility;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) o8).setVisibility(i1);
                    block = 37; continue;
                case 35:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndPoint;
                    i2 = ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o2).visibility;
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o1).visibility;
                    if (i2 == i1) { block = 37; continue; }
                case 36:
                    i1 = 4;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) o8).setVisibility(i1);
                case 37:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyTriggers;
                    if (o1 == null) { block = 42; continue; }
                case 38:
                    i1 = 0;
                    o1 = null;
                case 39:
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyTriggers;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 42; continue; }
                case 40:
                    o2 = ((Object[]) o2)[i1];
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger) o2).conditionallyFire(Float.intBitsToFloat(i12), o8);
                    i1 = i1 + 1;
                    block = 39; continue;
                case 41:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o1).x);
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndMotionPath;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o3).x);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i12));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o1).y);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o3).y);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i12));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o1).width);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o3).width);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i12));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o1).height);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o3).height);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i12));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    i3 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i6 = (int) Float.intBitsToFloat(i2);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i3 = (int) Float.intBitsToFloat(i4);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i5));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) o8).layout(i6, i3, i2, i1);
                case 42:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    if (o1 == null) { block = 48; continue; }
                case 43:
                    o1 = ((api.java.util.HashMap) o1).values();
                    o9 = ((api.java.util.Collection) o1).iterator();
                case 44:
                    i1 = ((api.java.util.Iterator) o9).hasNext();
                    if (i1 == 0) { block = 48; continue; }
                case 45:
                    o1 = ((api.java.util.Iterator) o9).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                    i2 = (o1 instanceof api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet ? 1 : 0);
                    if (i2 == 0) { block = 47; continue; }
                case 46:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet.class);
                    o2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity;
                    i3 = 0;
                    o3 = null;
                    l4 = Double.doubleToRawLongBits(((double[]) o2)[i3]);
                    i10 = 1;
                    l6 = Double.doubleToRawLongBits(((double[]) o2)[i10]);
                    o2 = arg1;
                    i3 = i12;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$PathRotateSet) o1).setPathRotate(o2, Float.intBitsToFloat(i3), Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    block = 44; continue;
                case 47:
                    i10 = 1;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o1).setProperty(o8, Float.intBitsToFloat(i12));
                    block = 44; continue;
                case 48:
                    i1 = 0;
                    o1 = null;
                    return i1;
            }
        }
    }

    /** name()Ljava/lang/String; */
    public static Object name(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mView;
        o0 = ((api.androidx.constraintlayout.core.motion.MotionWidget) o0).getName();
        return o0;
    }

    /** positionKeyframe(Landroidx/constraintlayout/core/motion/MotionWidget;Landroidx/constraintlayout/core/motion/key/MotionKeyPosition;FF[Ljava/lang/String;[F)V */
    public static void positionKeyframe(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        o2 = api.androidx.constraintlayout.core.motion.utils.FloatRect.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o2).$init();
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o2).left = Float.intBitsToFloat(i1);
        i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o2).top = Float.intBitsToFloat(i3);
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).width);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o2).right = Float.intBitsToFloat(i1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).height);
        i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o2).bottom = Float.intBitsToFloat(i3);
        o3 = api.androidx.constraintlayout.core.motion.utils.FloatRect.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o3).$init();
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).x);
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o3).left = Float.intBitsToFloat(i1);
        i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).y);
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o3).top = Float.intBitsToFloat(i4);
        i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).width);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i5));
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o3).right = Float.intBitsToFloat(i1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o0).height);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.core.motion.utils.FloatRect) o3).bottom = Float.intBitsToFloat(i4);
        o0 = arg2;
        o1 = arg1;
        i4 = bits3;
        i5 = bits4;
        o6 = arg5;
        o7 = arg6;
        ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o0).positionAttributes(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6, o7);
        return;
    }

    /** rotate(Landroidx/constraintlayout/core/motion/utils/Rect;Landroidx/constraintlayout/core/motion/utils/Rect;III)V */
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
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).left;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).right;
                    arg3 = arg3 + arg5;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).bottom;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).top;
                    arg5 = arg5 + i0;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg5 = arg5 + i0;
                    arg5 = arg5 / i1;
                    arg4 = arg4 - arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 - arg4;
                    arg3 = arg3 / i1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top = arg3;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).right = arg3;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top;
                    iA1 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).bottom = arg3;
                    block = 9; continue;
                case 6:
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).left;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).right;
                    arg3 = arg3 + arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg4 = arg4 / i1;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).top;
                    arg4 = arg4 + i0;
                    i0 = arg3 / 2;
                    arg4 = arg4 - i0;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 + arg4;
                    arg3 = arg3 / i1;
                    arg5 = arg5 - arg3;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top = arg5;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).right = arg3;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top;
                    iA1 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).bottom = arg3;
                    block = 9; continue;
                case 7:
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).left;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).right;
                    arg3 = arg3 + arg5;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).top;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).bottom;
                    arg5 = arg5 + i0;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg5 = arg5 + i0;
                    arg5 = arg5 / i1;
                    arg4 = arg4 - arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 - arg4;
                    arg3 = arg3 / i1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top = arg3;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).right = arg3;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top;
                    iA1 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).bottom = arg3;
                    block = 9; continue;
                case 8:
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).left;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).right;
                    arg3 = arg3 + arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).top;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).bottom;
                    arg4 = arg4 + i0;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg4 = arg4 - i0;
                    arg4 = arg4 / i1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 + arg4;
                    arg3 = arg3 / i1;
                    arg5 = arg5 - arg3;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top = arg5;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).left;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).width();
                    arg3 = arg3 + arg4;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).right = arg3;
                    arg3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).top;
                    iA1 = ((api.androidx.constraintlayout.core.motion.utils.Rect) arg1).height();
                    arg3 = arg3 + iA1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) arg2).bottom = arg3;
                case 9:
                    return;
            }
        }
    }

    /** setBothStates(Landroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void setBothStates(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).time = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).position = Float.intBitsToFloat(i1);
        i1 = 1;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mNoMovement = i1;
        i1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getX();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getY();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getX();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getY();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartPoint;
        ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o0).setState(arg1);
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndPoint;
        ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o0).setState(arg1);
        return;
    }

    /** setDrawPath(I)V */
    public static void setDrawPath(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).mDrawPath = arg1;
        return;
    }

    /** setEnd(Landroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void setEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).time = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).position = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.Motion) self).readView(o0);
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getLeft();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getTop();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).applyParameters(arg1);
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndPoint;
        ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o0).setState(arg1);
        return;
    }

    /** setPathMotionArc(I)V */
    public static void setPathMotionArc(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.Motion) self).mPathMotionArc = arg1;
        return;
    }

    /** setStart(Landroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void setStart(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).time = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).position = Float.intBitsToFloat(i1);
        i1 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getX();
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getY();
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getWidth();
        i3 = Float.floatToRawIntBits((float) i3);
        i4 = ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).getHeight();
        i4 = Float.floatToRawIntBits((float) i4);
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).setBounds(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).applyParameters(arg1);
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartPoint;
        ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o0).setState(arg1);
        return;
    }

    /** setStartState(Landroidx/constraintlayout/core/motion/utils/ViewState;Landroidx/constraintlayout/core/motion/MotionWidget;III)V */
    public static void setStartState(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).time = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).position = Float.intBitsToFloat(i1);
                    o0 = api.androidx.constraintlayout.core.motion.utils.Rect.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).$init();
                    i1 = 1;
                    i2 = 2;
                    if (arg3 == i1) { block = 4; continue; }
                case 1:
                    if (arg3 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).left;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).right;
                    arg4 = arg4 + i1;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).top;
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).bottom;
                    i1 = i1 + i3;
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).width();
                    i1 = i1 + i3;
                    i1 = i1 / i2;
                    arg5 = arg5 - i1;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).left = arg5;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).height();
                    arg4 = arg4 - arg5;
                    arg4 = arg4 / i2;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).top = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).left;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).width();
                    arg4 = arg4 + arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).right = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).top;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).height();
                    arg4 = arg4 + arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).bottom = arg4;
                    block = 5; continue;
                case 4:
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).left;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).right;
                    arg5 = arg5 + i1;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).top;
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).bottom;
                    i1 = i1 + i3;
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).width();
                    i1 = i1 - i3;
                    i1 = i1 / i2;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).left = i1;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).height();
                    arg5 = arg5 + i1;
                    arg5 = arg5 / i2;
                    arg4 = arg4 - arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).top = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).left;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).width();
                    arg4 = arg4 + arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).right = arg4;
                    arg4 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).top;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).height();
                    arg4 = arg4 + arg5;
                    ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).bottom = arg4;
                case 5:
                    oA4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
                    arg5 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).left;
                    arg5 = Float.floatToRawIntBits((float) arg5);
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).width();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.Rect) o0).height();
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) oA4).setBounds(Float.intBitsToFloat(arg5), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    oA4 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartPoint;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.ViewState) arg1).rotation);
                    ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) oA4).setState(o0, arg2, arg3, Float.intBitsToFloat(iA1));
                    return;
            }
        }
    }

    /** setTransformPivotTarget(I)V */
    public static void setTransformPivotTarget(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mTransformPivotTarget = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.core.motion.Motion) self).mTransformPivotView = oA1;
        return;
    }

    /** setView(Landroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void setView(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.Motion) self).mView = arg1;
        return;
    }

    /** setup(IIFJ)V */
    public static void setup(Object self, int arg1, int arg2, float arg3, long arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i17 = 0, iA4 = 0;
        long l1 = 0L, l8 = 0L, l10 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = arg4;
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init();
                    o3 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o3).$init();
                    o4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o4).$init();
                    o5 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o5).$init();
                    o6 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o6).$init();
                    i7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mPathMotionArc;
                    i8 = -1;
                    if (i7 == i8) { block = 2; continue; }
                case 1:
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o9).mPathMotionArc = i7;
                case 2:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartPoint;
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndPoint;
                    ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o7).different(o9, o4);
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    if (o7 == null) { block = 17; continue; }
                case 3:
                    o7 = ((api.java.util.ArrayList) o7).iterator();
                    i10 = 0;
                    o10 = null;
                case 4:
                    i11 = ((api.java.util.Iterator) o7).hasNext();
                    if (i11 == 0) { block = 18; continue; }
                case 5:
                    o11 = ((api.java.util.Iterator) o7).next();
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyPosition ? 1 : 0);
                    if (i12 == 0) { block = 8; continue; }
                case 6:
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.motion.key.MotionKeyPosition.class);
                    o12 = api.androidx.constraintlayout.core.motion.MotionPaths.$allocate();
                    o15 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o14 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndMotionPath;
                    o13 = o12;
                    o18 = o14;
                    i14 = arg1;
                    o17 = o15;
                    i15 = arg2;
                    o16 = o11;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o13).$init(i14, i15, o16, o17, o18);
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).insertKey(o12);
                    i11 = ((api.androidx.constraintlayout.core.motion.key.MotionKeyPosition) o11).mCurveFit;
                    if (i11 == i8) { block = 4; continue; }
                case 7:
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mCurveFitType = i11;
                    block = 4; continue;
                case 8:
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyCycle ? 1 : 0);
                    if (i12 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) o11).getAttributeNames(o5);
                    block = 4; continue;
                case 10:
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle ? 1 : 0);
                    if (i12 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) o11).getAttributeNames(o3);
                    block = 4; continue;
                case 12:
                    i12 = (o11 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger ? 1 : 0);
                    if (i12 == 0) { block = 16; continue; }
                case 13:
                    if (o10 != null) { block = 15; continue; }
                case 14:
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                case 15:
                    o11 = bridge.Runtime.cast(o11, api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger.class);
                    ((api.java.util.ArrayList) o10).add(o11);
                    block = 4; continue;
                case 16:
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) o11).setInterpolation(o6);
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) o11).getAttributeNames(o4);
                    block = 4; continue;
                case 17:
                    i10 = 0;
                    o10 = null;
                case 18:
                    i7 = 0;
                    o7 = null;
                    if (o10 == null) { block = 20; continue; }
                case 19:
                    o11 = new api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger[i7];
                    o10 = ((api.java.util.ArrayList) o10).toArray(o11);
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.core.motion.key.MotionKeyTrigger[].class);
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyTriggers = o10;
                case 20:
                    i10 = ((api.java.util.HashSet) o4).isEmpty();
                    o11 = ",";
                    o12 = "CUSTOM,";
                    i13 = 1;
                    if (i10 != 0) { block = 48; continue; }
                case 21:
                    o10 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o10).$init();
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap = o10;
                    o10 = ((api.java.util.HashSet) o4).iterator();
                case 22:
                    i14 = ((api.java.util.Iterator) o10).hasNext();
                    if (i14 == 0) { block = 35; continue; }
                case 23:
                    o14 = ((api.java.util.Iterator) o10).next();
                    o14 = bridge.Runtime.cast(o14, api.java.lang.String.class);
                    i15 = ((api.java.lang.String) o14).startsWith(o12);
                    if (i15 == 0) { block = 31; continue; }
                case 24:
                    o15 = api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o15).$init();
                    o16 = ((api.java.lang.String) o14).split(o11);
                    o9 = ((Object[]) o16)[i13];
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    o8 = ((api.java.util.ArrayList) o8).iterator();
                case 25:
                    i17 = ((api.java.util.Iterator) o8).hasNext();
                    if (i17 == 0) { block = 30; continue; }
                case 26:
                    o17 = ((api.java.util.Iterator) o8).next();
                    o13 = o17;
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    o7 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o13).mCustom;
                    if (o7 != null) { block = 28; continue; }
                case 27:
                    i7 = 0;
                    o7 = null;
                    i13 = 1;
                    block = 25; continue;
                case 28:
                    o7 = ((api.java.util.HashMap) o7).get(o9);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o7 == null) { block = 27; continue; }
                case 29:
                    i13 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o13).mFramePosition;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o15).append(i13, o7);
                    block = 27; continue;
                case 30:
                    o7 = api.androidx.constraintlayout.core.motion.utils.SplineSet.makeCustomSplineSet(o14, o15);
                    block = 32; continue;
                case 31:
                    o7 = api.androidx.constraintlayout.core.motion.utils.SplineSet.makeSpline(o14, l1);
                case 32:
                    if (o7 != null) { block = 34; continue; }
                case 33:
                    i7 = 0;
                    o7 = null;
                    i8 = -1;
                    i13 = 1;
                    block = 22; continue;
                case 34:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o7).setType(o14);
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    ((api.java.util.HashMap) o8).put(o14, o7);
                    block = 33; continue;
                case 35:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    if (o7 == null) { block = 40; continue; }
                case 36:
                    o7 = ((api.java.util.ArrayList) o7).iterator();
                case 37:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 40; continue; }
                case 38:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i9 = (o8 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyAttributes ? 1 : 0);
                    if (i9 == 0) { block = 37; continue; }
                case 39:
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKey) o8).addValues(o9);
                    block = 37; continue;
                case 40:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartPoint;
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    i9 = 0;
                    o9 = null;
                    ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o7).addValues(o8, i9);
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndPoint;
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    i9 = 100;
                    ((api.androidx.constraintlayout.core.motion.MotionConstrainedPoint) o7).addValues(o8, i9);
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o7 = ((api.java.util.HashMap) o7).keySet();
                    o7 = ((api.java.util.Set) o7).iterator();
                case 41:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 48; continue; }
                case 42:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    i9 = ((api.java.util.HashMap) o6).containsKey(o8);
                    if (i9 == 0) { block = 45; continue; }
                case 43:
                    o9 = ((api.java.util.HashMap) o6).get(o8);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Integer.class);
                    if (o9 == null) { block = 45; continue; }
                case 44:
                    i9 = ((api.java.lang.Integer) o9).intValue();
                    block = 46; continue;
                case 45:
                    i9 = 0;
                    o9 = null;
                case 46:
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributesMap;
                    o8 = ((api.java.util.HashMap) o10).get(o8);
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.core.motion.utils.SplineSet.class);
                    if (o8 == null) { block = 41; continue; }
                case 47:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o8).setup(i9);
                    block = 41; continue;
                case 48:
                    i7 = ((api.java.util.HashSet) o3).isEmpty();
                    if (i7 != 0) { block = 78; continue; }
                case 49:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTimeCycleAttributesMap;
                    if (o7 != null) { block = 51; continue; }
                case 50:
                    o7 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o7).$init();
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mTimeCycleAttributesMap = o7;
                case 51:
                    o3 = ((api.java.util.HashSet) o3).iterator();
                case 52:
                    i7 = ((api.java.util.Iterator) o3).hasNext();
                    if (i7 == 0) { block = 67; continue; }
                case 53:
                    o7 = ((api.java.util.Iterator) o3).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTimeCycleAttributesMap;
                    i8 = ((api.java.util.HashMap) o8).containsKey(o7);
                    if (i8 == 0) { block = 55; continue; }
                case 54:
                    block = 52; continue;
                case 55:
                    i8 = ((api.java.lang.String) o7).startsWith(o12);
                    if (i8 == 0) { block = 63; continue; }
                case 56:
                    o8 = api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar.$allocate();
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o8).$init();
                    o9 = ((api.java.lang.String) o7).split(o11);
                    i10 = 1;
                    o9 = ((Object[]) o9)[i10];
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    o10 = ((api.java.util.ArrayList) o10).iterator();
                case 57:
                    i13 = ((api.java.util.Iterator) o10).hasNext();
                    if (i13 == 0) { block = 62; continue; }
                case 58:
                    o13 = ((api.java.util.Iterator) o10).next();
                    o13 = bridge.Runtime.cast(o13, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    o14 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o13).mCustom;
                    if (o14 != null) { block = 60; continue; }
                case 59:
                    block = 57; continue;
                case 60:
                    o14 = ((api.java.util.HashMap) o14).get(o9);
                    o14 = bridge.Runtime.cast(o14, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o14 == null) { block = 57; continue; }
                case 61:
                    i13 = ((api.androidx.constraintlayout.core.motion.key.MotionKey) o13).mFramePosition;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomVar) o8).append(i13, o14);
                    block = 57; continue;
                case 62:
                    o8 = api.androidx.constraintlayout.core.motion.utils.SplineSet.makeCustomSplineSet(o7, o8);
                    block = 64; continue;
                case 63:
                    o8 = api.androidx.constraintlayout.core.motion.utils.SplineSet.makeSpline(o7, l1);
                case 64:
                    if (o8 != null) { block = 66; continue; }
                case 65:
                    block = 52; continue;
                case 66:
                    ((api.androidx.constraintlayout.core.motion.utils.SplineSet) o8).setType(o7);
                    block = 52; continue;
                case 67:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    if (o1 == null) { block = 72; continue; }
                case 68:
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 69:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 72; continue; }
                case 70:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle ? 1 : 0);
                    if (i3 == 0) { block = 69; continue; }
                case 71:
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle.class);
                    o3 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTimeCycleAttributesMap;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle) o2).addTimeValues(o3);
                    block = 69; continue;
                case 72:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTimeCycleAttributesMap;
                    o1 = ((api.java.util.HashMap) o1).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 73:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 78; continue; }
                case 74:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i3 = ((api.java.util.HashMap) o6).containsKey(o2);
                    if (i3 == 0) { block = 76; continue; }
                case 75:
                    o3 = ((api.java.util.HashMap) o6).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    block = 77; continue;
                case 76:
                    i3 = 0;
                    o3 = null;
                case 77:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mTimeCycleAttributesMap;
                    o2 = ((api.java.util.HashMap) o7).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet.class);
                    ((api.androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet) o2).setup(i3);
                    block = 73; continue;
                case 78:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mMotionPaths;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = i1 + 2;
                    o3 = new api.androidx.constraintlayout.core.motion.MotionPaths[i2];
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    i7 = 0;
                    o7 = null;
                    ((Object[]) o3)[i7] = o6;
                    i6 = 1;
                    i1 = i1 + i6;
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndMotionPath;
                    ((Object[]) o3)[i1] = o6;
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mMotionPaths;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= 0) { block = 81; continue; }
                case 79:
                    i1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCurveFitType;
                    i6 = api.androidx.constraintlayout.core.motion.key.MotionKey.UNSET;
                    if (i1 != i6) { block = 81; continue; }
                case 80:
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mCurveFitType = i7;
                case 81:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mMotionPaths;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                    i6 = 1;
                case 82:
                    i7 = ((api.java.util.Iterator) o1).hasNext();
                    if (i7 == 0) { block = 84; continue; }
                case 83:
                    o7 = ((api.java.util.Iterator) o1).next();
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.MotionPaths.class);
                    i8 = i6 + 1;
                    ((Object[]) o3)[i6] = o7;
                    i6 = i8;
                    block = 82; continue;
                case 84:
                    o1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o1).$init();
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mEndMotionPath;
                    o6 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o6).customAttributes;
                    o6 = ((api.java.util.HashMap) o6).keySet();
                    o6 = ((api.java.util.Set) o6).iterator();
                case 85:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 89; continue; }
                case 86:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mStartMotionPath;
                    o8 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o8).customAttributes;
                    i8 = ((api.java.util.HashMap) o8).containsKey(o7);
                    if (i8 == 0) { block = 85; continue; }
                case 87:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o12);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    i8 = ((api.java.util.HashSet) o4).contains(o8);
                    if (i8 != 0) { block = 85; continue; }
                case 88:
                    ((api.java.util.HashSet) o1).add(o7);
                    block = 85; continue;
                case 89:
                    i7 = 0;
                    o7 = null;
                    o4 = new api.java.lang.String[i7];
                    o1 = ((api.java.util.HashSet) o1).toArray(o4);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String[].class);
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeNames = o1;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o1 = new int[i1];
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeInterpolatorCount = o1;
                    i1 = 0;
                    o1 = null;
                case 90:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeNames;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i1 >= i6) { block = 98; continue; }
                case 91:
                    o4 = ((Object[]) o4)[i1];
                    o6 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeInterpolatorCount;
                    i7 = 0;
                    o7 = null;
                    ((int[]) o6)[i1] = i7;
                    i6 = 0;
                    o6 = null;
                case 92:
                    if (i6 >= i2) { block = 97; continue; }
                case 93:
                    o7 = ((Object[]) o3)[i6];
                    o7 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o7).customAttributes;
                    i7 = ((api.java.util.HashMap) o7).containsKey(o4);
                    if (i7 == 0) { block = 96; continue; }
                case 94:
                    o7 = ((Object[]) o3)[i6];
                    o7 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o7).customAttributes;
                    o7 = ((api.java.util.HashMap) o7).get(o4);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.core.motion.CustomVariable.class);
                    if (o7 == null) { block = 96; continue; }
                case 95:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeInterpolatorCount;
                    i6 = ((int[]) o4)[i1];
                    i7 = ((api.androidx.constraintlayout.core.motion.CustomVariable) o7).numberOfInterpolatedValues();
                    i6 = i6 + i7;
                    ((int[]) o4)[i1] = i6;
                    block = 97; continue;
                case 96:
                    i6 = i6 + 1;
                    block = 92; continue;
                case 97:
                    i1 = i1 + 1;
                    block = 90; continue;
                case 98:
                    i1 = 0;
                    o1 = null;
                    o6 = ((Object[]) o3)[i1];
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o6).mPathMotionArc;
                    i6 = -1;
                    if (i1 == i6) { block = 100; continue; }
                case 99:
                    i1 = 1;
                    block = 101; continue;
                case 100:
                    i1 = 0;
                    o1 = null;
                case 101:
                    i4 = java.lang.reflect.Array.getLength(o4);
                    i6 = 18;
                    i6 = i6 + i4;
                    o4 = new boolean[i6];
                    i7 = 1;
                case 102:
                    if (i7 >= i2) { block = 104; continue; }
                case 103:
                    o8 = ((Object[]) o3)[i7];
                    i9 = i7 + -1;
                    o9 = ((Object[]) o3)[i9];
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeNames;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o8).different(o9, o4, o10, i1);
                    i7 = i7 + 1;
                    block = 102; continue;
                case 104:
                    i1 = 1;
                    i7 = 0;
                    o7 = null;
                case 105:
                    if (i1 >= i6) { block = 109; continue; }
                case 106:
                    i8 = ((byte[]) o4)[i1];
                    if (i8 == 0) { block = 108; continue; }
                case 107:
                    i7 = i7 + 1;
                case 108:
                    i1 = i1 + 1;
                    block = 105; continue;
                case 109:
                    o1 = new int[i7];
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables = o1;
                    i1 = 2;
                    i7 = api.java.lang.Math.max(i1, i7);
                    o8 = new double[i7];
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateData = o8;
                    o7 = new double[i7];
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVelocity = o7;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                case 110:
                    if (i7 >= i6) { block = 114; continue; }
                case 111:
                    i9 = ((byte[]) o4)[i7];
                    if (i9 == 0) { block = 113; continue; }
                case 112:
                    o9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    i10 = i8 + 1;
                    ((int[]) o9)[i8] = i7;
                    i8 = i10;
                case 113:
                    i7 = i7 + 1;
                    block = 110; continue;
                case 114:
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    i4 = java.lang.reflect.Array.getLength(o4);
                    o6 = new int[i1];
                    i7 = 1;
                    ((int[]) o6)[i7] = i4;
                    i4 = 0;
                    o4 = null;
                    ((int[]) o6)[i4] = i2;
                    o4 = api.java.lang.Double.TYPE;
                    o4 = api.java.lang.reflect.Array.newInstance(o4, o6);
                    o4 = bridge.Runtime.cast(o4, double[][].class);
                    o6 = new double[i2];
                    i7 = 0;
                    o7 = null;
                case 115:
                    if (i7 >= i2) { block = 117; continue; }
                case 116:
                    o8 = ((Object[]) o3)[i7];
                    o9 = ((Object[]) o4)[i7];
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o8).fillStandard(o9, o10);
                    o8 = ((Object[]) o3)[i7];
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o8).time);
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    ((double[]) o6)[i7] = Double.longBitsToDouble(l8);
                    i7 = i7 + 1;
                    block = 115; continue;
                case 117:
                    i7 = 0;
                    o7 = null;
                case 118:
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    i9 = java.lang.reflect.Array.getLength(o8);
                    if (i7 >= i9) { block = 124; continue; }
                case 119:
                    i8 = ((int[]) o8)[i7];
                    o9 = api.androidx.constraintlayout.core.motion.MotionPaths.names;
                    i9 = java.lang.reflect.Array.getLength(o9);
                    if (i8 >= i9) { block = 123; continue; }
                case 120:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = api.androidx.constraintlayout.core.motion.MotionPaths.names;
                    o10 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mInterpolateVariables;
                    i10 = ((int[]) o10)[i7];
                    o9 = ((Object[]) o9)[i10];
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    o9 = " [";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    o9 = o8;
                    i8 = 0;
                    o8 = null;
                case 121:
                    if (i8 >= i2) { block = 123; continue; }
                case 122:
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    ((api.java.lang.StringBuilder) o10).append(o9);
                    o9 = ((Object[]) o4)[i8];
                    l11 = Double.doubleToRawLongBits(((double[]) o9)[i7]);
                    ((api.java.lang.StringBuilder) o10).append(Double.longBitsToDouble(l11));
                    o9 = ((api.java.lang.StringBuilder) o10).$toString();
                    i8 = i8 + 1;
                    block = 121; continue;
                case 123:
                    i7 = i7 + 1;
                    block = 118; continue;
                case 124:
                    o7 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeNames;
                    i7 = java.lang.reflect.Array.getLength(o7);
                    i8 = 1;
                    i7 = i7 + i8;
                    o7 = new api.androidx.constraintlayout.core.motion.utils.CurveFit[i7];
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline = o7;
                    i7 = 0;
                    o7 = null;
                case 125:
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mAttributeNames;
                    i9 = java.lang.reflect.Array.getLength(o8);
                    if (i7 >= i9) { block = 136; continue; }
                case 126:
                    o8 = ((Object[]) o8)[i7];
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                case 127:
                    if (i9 >= i2) { block = 135; continue; }
                case 128:
                    o13 = ((Object[]) o3)[i9];
                    i13 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o13).hasCustomData(o8);
                    if (i13 == 0) { block = 133; continue; }
                case 129:
                    if (o12 != null) { block = 131; continue; }
                case 130:
                    o11 = new double[i2];
                    o12 = ((Object[]) o3)[i9];
                    i12 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o12).getCustomDataCount(o8);
                    o13 = new int[i1];
                    i14 = 1;
                    ((int[]) o13)[i14] = i12;
                    i14 = 0;
                    o14 = null;
                    ((int[]) o13)[i14] = i2;
                    o12 = api.java.lang.Double.TYPE;
                    o12 = api.java.lang.reflect.Array.newInstance(o12, o13);
                    o12 = bridge.Runtime.cast(o12, double[][].class);
                    block = 132; continue;
                case 131:
                    i14 = 0;
                    o14 = null;
                case 132:
                    o13 = ((Object[]) o3)[i9];
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o13).time);
                    iA4 = i2;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i15));
                    ((double[]) o11)[i10] = Double.longBitsToDouble(l1);
                    o1 = ((Object[]) o12)[i10];
                    ((api.androidx.constraintlayout.core.motion.MotionPaths) o13).getCustomData(o8, o1, i14);
                    i10 = i10 + 1;
                    block = 134; continue;
                case 133:
                    iA4 = i2;
                case 134:
                    i9 = i9 + 1;
                    i2 = iA4;
                    i1 = 2;
                    block = 127; continue;
                case 135:
                    iA4 = i2;
                    o1 = api.java.util.Arrays.copyOf$6(o11, i10);
                    o2 = api.java.util.Arrays.copyOf$2(o12, i10);
                    o2 = bridge.Runtime.cast(o2, double[][].class);
                    o8 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i7 = i7 + 1;
                    i9 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCurveFitType;
                    o1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(i9, o1, o2);
                    ((Object[]) o8)[i7] = o1;
                    i2 = iA4;
                    i1 = 2;
                    block = 125; continue;
                case 136:
                    iA4 = i2;
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mSpline;
                    i2 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCurveFitType;
                    o2 = api.androidx.constraintlayout.core.motion.utils.CurveFit.get(i2, o6, o4);
                    i4 = 0;
                    o4 = null;
                    ((Object[]) o1)[i4] = o2;
                    o1 = ((Object[]) o3)[i4];
                    i1 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o1).mPathMotionArc;
                    i2 = -1;
                    if (i1 == i2) { block = 141; continue; }
                case 137:
                    i1 = iA4;
                    o2 = new int[i1];
                    o6 = new double[i1];
                    i7 = 2;
                    o8 = new int[i7];
                    i9 = 1;
                    ((int[]) o8)[i9] = i7;
                    ((int[]) o8)[i4] = i1;
                    o4 = api.java.lang.Double.TYPE;
                    o4 = api.java.lang.reflect.Array.newInstance(o4, o8);
                    o4 = bridge.Runtime.cast(o4, double[][].class);
                    i9 = 0;
                    o9 = null;
                case 138:
                    if (i9 >= i1) { block = 140; continue; }
                case 139:
                    o7 = ((Object[]) o3)[i9];
                    i8 = ((api.androidx.constraintlayout.core.motion.MotionPaths) o7).mPathMotionArc;
                    ((int[]) o2)[i9] = i8;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o7).time);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    ((double[]) o6)[i9] = Double.longBitsToDouble(l10);
                    o8 = ((Object[]) o4)[i9];
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o7).x);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    i12 = 0;
                    o12 = null;
                    ((double[]) o8)[i12] = Double.longBitsToDouble(l10);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o7).y);
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    i7 = 1;
                    ((double[]) o8)[i7] = Double.longBitsToDouble(l10);
                    i9 = i9 + 1;
                    block = 138; continue;
                case 140:
                    o1 = api.androidx.constraintlayout.core.motion.utils.CurveFit.getArc(o2, o6, o4);
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mArcSpline = o1;
                case 141:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap = o1;
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    if (o1 == null) { block = 157; continue; }
                case 142:
                    o1 = ((api.java.util.HashSet) o5).iterator();
                    i2 = 0x7fc00000;
                case 143:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 150; continue; }
                case 144:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.makeWidgetCycle(o3);
                    if (o4 != null) { block = 146; continue; }
                case 145:
                    block = 143; continue;
                case 146:
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o4).variesByPath();
                    if (i5 == 0) { block = 149; continue; }
                case 147:
                    i5 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i5 == 0) { block = 149; continue; }
                case 148:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.Motion) self).getPreCycleDistance());
                case 149:
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o4).setType(o3);
                    o5 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    ((api.java.util.HashMap) o5).put(o3, o4);
                    block = 143; continue;
                case 150:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mKeyList;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 151:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 154; continue; }
                case 152:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.key.MotionKey.class);
                    i4 = (o3 instanceof api.androidx.constraintlayout.core.motion.key.MotionKeyCycle ? 1 : 0);
                    if (i4 == 0) { block = 151; continue; }
                case 153:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.key.MotionKeyCycle.class);
                    o4 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    ((api.androidx.constraintlayout.core.motion.key.MotionKeyCycle) o3).addCycleValues(o4);
                    block = 151; continue;
                case 154:
                    o1 = ((api.androidx.constraintlayout.core.motion.Motion) o0).mCycleMap;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 155:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 157; continue; }
                case 156:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.class);
                    ((api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator) o3).setup(Float.intBitsToFloat(i2));
                    block = 155; continue;
                case 157:
                    return;
            }
        }
    }

    /** setupRelative(Landroidx/constraintlayout/core/motion/Motion;)V */
    public static void setupRelative(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) arg1).mStartMotionPath;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).setupRelative(arg1, o1);
        o0 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) arg1).mEndMotionPath;
        ((api.androidx.constraintlayout.core.motion.MotionPaths) o0).setupRelative(arg1, o1);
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
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o1).x);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = " y: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mStartMotionPath;
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).y);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i2));
        o2 = " end: x: ";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o2).x);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i2));
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.motion.Motion) self).mEndMotionPath;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.MotionPaths) o1).y);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
