package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintSet$Motion */
public final class ConstraintSet$Motion {
    public static final int ANIMATE_CIRCLE_ANGLE_TO = 6;
    public static final int ANIMATE_RELATIVE_TO = 5;
    public static final int INTERPOLATOR_REFERENCE_ID = -2;
    public static final int INTERPOLATOR_UNDEFINED = -3;
    public static final int MOTION_DRAW_PATH = 4;
    public static final int MOTION_STAGGER = 7;
    public static final int PATH_MOTION_ARC = 2;
    public static final int QUANTIZE_MOTION_INTERPOLATOR = 10;
    public static final int QUANTIZE_MOTION_PHASE = 9;
    public static final int QUANTIZE_MOTION_STEPS = 8;
    public static final int SPLINE_STRING = -1;
    public static final int TRANSITION_EASING = 3;
    public static final int TRANSITION_PATH_ROTATE = 1;
    /** Landroid/util/SparseIntArray; */
    public static Object mapToConstant;
    public int mAnimateCircleAngleTo;
    public int mAnimateRelativeTo;
    public boolean mApply;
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

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant = o0;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_motionPathRotate;
        i2 = 1;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_pathMotionArc;
        i2 = 2;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_transitionEasing;
        i2 = 3;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_drawPath;
        i2 = 4;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_animateRelativeTo;
        i2 = 5;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_animateCircleAngleTo;
        i2 = 6;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_motionStagger;
        i2 = 7;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_quantizeMotionSteps;
        i2 = 8;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_quantizeMotionPhase;
        i2 = 9;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
        i1 = api.androidx.constraintlayout.widget.R$styleable.Motion_quantizeMotionInterpolator;
        i2 = 10;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mApply = i0;
        i1 = -1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateRelativeTo = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateCircleAngleTo = i0;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mTransitionEasing = o2;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathMotionArc = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mDrawPath = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mMotionStagger = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPolarRelativeTo = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeMotionPhase = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeMotionSteps = i1;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorString = o2;
        i0 = -3;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorType = i0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorID = i1;
        return;
    }

    /** copyFrom(Landroidx/constraintlayout/widget/ConstraintSet$Motion;)V */
    public static void copyFrom(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mApply;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mApply = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mAnimateRelativeTo;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateRelativeTo = i0;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mTransitionEasing;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mTransitionEasing = o0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mPathMotionArc;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathMotionArc = i0;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mDrawPath;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mDrawPath = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mPathRotate);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathRotate = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mMotionStagger);
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mMotionStagger = Float.intBitsToFloat(i0);
        iA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) arg1).mPolarRelativeTo;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPolarRelativeTo = iA1;
        return;
    }

    /** fillFromAttributeList(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void fillFromAttributeList(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.R$styleable.Motion;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mApply = iA2;
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 24; continue; }
                case 2:
                    i3 = ((api.android.content.res.TypedArray) arg1).getIndex(i2);
                    o4 = api.androidx.constraintlayout.widget.ConstraintSet$Motion.mapToConstant;
                    i4 = ((api.android.util.SparseIntArray) o4).get(i3);
                    i5 = 3;
                    switch (i4) {
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 18; continue;
                        case 4: block = 17; continue;
                        case 5: block = 16; continue;
                        case 6: block = 15; continue;
                        case 7: block = 14; continue;
                        case 8: block = 13; continue;
                        case 9: block = 12; continue;
                        case 10: block = 4; continue;
                    }
                case 3:
                    block = 23; continue;
                case 4:
                    o4 = ((api.android.content.res.TypedArray) arg1).peekValue(i3);
                    i4 = ((api.android.util.TypedValue) o4).type;
                    i6 = -2;
                    i7 = -1;
                    if (i4 != iA2) { block = 7; continue; }
                case 5:
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i7);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorID = i3;
                    if (i3 == i7) { block = 23; continue; }
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorType = i6;
                    block = 23; continue;
                case 7:
                    if (i4 != i5) { block = 11; continue; }
                case 8:
                    o4 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorString = o4;
                    o5 = "/";
                    i4 = ((api.java.lang.String) o4).indexOf(o5);
                    if (i4 <= 0) { block = 10; continue; }
                case 9:
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i7);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorID = i3;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorType = i6;
                    block = 23; continue;
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorType = i7;
                    block = 23; continue;
                case 11:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorID;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInteger(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeInterpolatorType = i3;
                    block = 23; continue;
                case 12:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeMotionPhase);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeMotionPhase = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 13:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeMotionSteps;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInteger(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mQuantizeMotionSteps = i3;
                    block = 23; continue;
                case 14:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mMotionStagger);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mMotionStagger = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 15:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateCircleAngleTo;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInteger(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateCircleAngleTo = i3;
                    block = 23; continue;
                case 16:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateRelativeTo;
                    i3 = api.androidx.constraintlayout.widget.ConstraintSet.access$100(arg1, i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mAnimateRelativeTo = i3;
                    block = 23; continue;
                case 17:
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mDrawPath = i3;
                    block = 23; continue;
                case 18:
                    o4 = ((api.android.content.res.TypedArray) arg1).peekValue(i3);
                    i4 = ((api.android.util.TypedValue) o4).type;
                    if (i4 != i5) { block = 20; continue; }
                case 19:
                    o3 = ((api.android.content.res.TypedArray) arg1).getString(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mTransitionEasing = o3;
                    block = 23; continue;
                case 20:
                    o4 = api.androidx.constraintlayout.core.motion.utils.Easing.NAMED_EASING;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInteger(i3, i1);
                    o3 = ((Object[]) o4)[i3];
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mTransitionEasing = o3;
                    block = 23; continue;
                case 21:
                    i4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathMotionArc;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathMotionArc = i3;
                    block = 23; continue;
                case 22:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathRotate);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Motion) self).mPathRotate = Float.intBitsToFloat(i3);
                case 23:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 24:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }
}
