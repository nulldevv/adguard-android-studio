package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.R.styleable;

/** ConstraintSet.java */
public class ConstraintSet$Motion {
    private static final int ANIMATE_CIRCLE_ANGLE_TO = 6;
    private static final int ANIMATE_RELATIVE_TO = 5;
    private static final int INTERPOLATOR_REFERENCE_ID = -2;
    private static final int INTERPOLATOR_UNDEFINED = -3;
    private static final int MOTION_DRAW_PATH = 4;
    private static final int MOTION_STAGGER = 7;
    private static final int PATH_MOTION_ARC = 2;
    private static final int QUANTIZE_MOTION_INTERPOLATOR = 10;
    private static final int QUANTIZE_MOTION_PHASE = 9;
    private static final int QUANTIZE_MOTION_STEPS = 8;
    private static final int SPLINE_STRING = -1;
    private static final int TRANSITION_EASING = 3;
    private static final int TRANSITION_PATH_ROTATE = 1;
    private static SparseIntArray mapToConstant;
    public int mAnimateCircleAngleTo;
    public int mAnimateRelativeTo;
    public boolean mApply = false;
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

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        mapToConstant = sparseIntArray;
        sparseIntArray.append(styleable.Motion_motionPathRotate, 1);
        mapToConstant.append(styleable.Motion_pathMotionArc, 2);
        mapToConstant.append(styleable.Motion_transitionEasing, 3);
        mapToConstant.append(styleable.Motion_drawPath, 4);
        mapToConstant.append(styleable.Motion_animateRelativeTo, 5);
        mapToConstant.append(styleable.Motion_animateCircleAngleTo, 6);
        mapToConstant.append(styleable.Motion_motionStagger, 7);
        mapToConstant.append(styleable.Motion_quantizeMotionSteps, 8);
        mapToConstant.append(styleable.Motion_quantizeMotionPhase, 9);
        mapToConstant.append(styleable.Motion_quantizeMotionInterpolator, 10);
    }

    public ConstraintSet$Motion() {
        this.mAnimateRelativeTo = -1;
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

    public void copyFrom(ConstraintSet$Motion motion) {
        this.mApply = motion.mApply;
        this.mAnimateRelativeTo = motion.mAnimateRelativeTo;
        this.mTransitionEasing = motion.mTransitionEasing;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mDrawPath = motion.mDrawPath;
        this.mPathRotate = motion.mPathRotate;
        this.mMotionStagger = motion.mMotionStagger;
        this.mPolarRelativeTo = motion.mPolarRelativeTo;
    }

    public void fillFromAttributeList(Context context, AttributeSet attributeSet) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.Motion);
        this.mApply = true;
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            switch (mapToConstant.get(index2)) {
                case 1:
                    this.mPathRotate = typedArray.getFloat(index2, this.mPathRotate);
                    break;
                case 2:
                    this.mPathMotionArc = typedArray.getInt(index2, this.mPathMotionArc);
                    break;
                case 3:
                    if (typedArray.peekValue(index2).type == 3) {
                        this.mTransitionEasing = typedArray.getString(index2);
                    } else {
                        this.mTransitionEasing = Easing.NAMED_EASING[typedArray.getInteger(index2, 0)];
                    }
                    break;
                case 4:
                    this.mDrawPath = typedArray.getInt(index2, 0);
                    break;
                case 5:
                    this.mAnimateRelativeTo = ConstraintSet.access$100(typedArray, index2, this.mAnimateRelativeTo);
                    break;
                case 6:
                    this.mAnimateCircleAngleTo = typedArray.getInteger(index2, this.mAnimateCircleAngleTo);
                    break;
                case 7:
                    this.mMotionStagger = typedArray.getFloat(index2, this.mMotionStagger);
                    break;
                case 8:
                    this.mQuantizeMotionSteps = typedArray.getInteger(index2, this.mQuantizeMotionSteps);
                    break;
                case 9:
                    this.mQuantizeMotionPhase = typedArray.getFloat(index2, this.mQuantizeMotionPhase);
                    break;
                case 10:
                    int number = typedArray.peekValue(index2).type;
                    if (number == 1) {
                        index2 = typedArray.getResourceId(index2, -1);
                        this.mQuantizeInterpolatorID = index2;
                        if (index2 != -1) {
                            this.mQuantizeInterpolatorType = -2;
                        }
                    } else if (number == 3) {
                        String string = typedArray.getString(index2);
                        this.mQuantizeInterpolatorString = string;
                        if (string.indexOf("/") > 0) {
                            this.mQuantizeInterpolatorID = typedArray.getResourceId(index2, -1);
                            this.mQuantizeInterpolatorType = -2;
                        } else {
                            this.mQuantizeInterpolatorType = -1;
                        }
                    } else {
                        this.mQuantizeInterpolatorType = typedArray.getInteger(index2, this.mQuantizeInterpolatorID);
                    }
            }
        }

        typedArray.recycle();
    }
}
