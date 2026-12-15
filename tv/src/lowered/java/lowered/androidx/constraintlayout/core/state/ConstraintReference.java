package lowered.androidx.constraintlayout.core.state;

/** ConstraintReference.java (androidx.constraintlayout.core.state.ConstraintReference) */
public final class ConstraintReference {
    /** Ljava/lang/Object; */
    public Object key;
    public float mAlpha;
    /** Ljava/lang/Object; */
    public Object mBaselineToBaseline;
    /** Ljava/lang/Object; */
    public Object mBottomToBottom;
    /** Ljava/lang/Object; */
    public Object mBottomToTop;
    public float mCircularAngle;
    /** Ljava/lang/Object; */
    public Object mCircularConstraint;
    public float mCircularDistance;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mConstraintWidget;
    /** Ljava/util/HashMap; */
    public Object mCustomColors;
    /** Ljava/util/HashMap; */
    public Object mCustomFloats;
    /** Ljava/lang/Object; */
    public Object mEndToEnd;
    /** Ljava/lang/Object; */
    public Object mEndToStart;
    /** Landroidx/constraintlayout/core/state/helpers/Facade; */
    public Object mFacade;
    public float mHorizontalBias;
    public int mHorizontalChainStyle;
    /** Landroidx/constraintlayout/core/state/Dimension; */
    public Object mHorizontalDimension;
    /** Landroidx/constraintlayout/core/state/State$Constraint; */
    public Object mLast;
    /** Ljava/lang/Object; */
    public Object mLeftToLeft;
    /** Ljava/lang/Object; */
    public Object mLeftToRight;
    public int mMarginBottom;
    public int mMarginBottomGone;
    public int mMarginEnd;
    public int mMarginEndGone;
    public int mMarginLeft;
    public int mMarginLeftGone;
    public int mMarginRight;
    public int mMarginRightGone;
    public int mMarginStart;
    public int mMarginStartGone;
    public int mMarginTop;
    public int mMarginTopGone;
    public float mPivotX;
    public float mPivotY;
    /** Ljava/lang/Object; */
    public Object mRightToLeft;
    /** Ljava/lang/Object; */
    public Object mRightToRight;
    public float mRotationX;
    public float mRotationY;
    public float mRotationZ;
    public float mScaleX;
    public float mScaleY;
    /** Ljava/lang/Object; */
    public Object mStartToEnd;
    /** Ljava/lang/Object; */
    public Object mStartToStart;
    /** Landroidx/constraintlayout/core/state/State; */
    public Object mState;
    public String mTag;
    /** Ljava/lang/Object; */
    public Object mTopToBottom;
    /** Ljava/lang/Object; */
    public Object mTopToTop;
    public float mTranslationX;
    public float mTranslationY;
    public float mTranslationZ;
    public float mVerticalBias;
    public int mVerticalChainStyle;
    /** Landroidx/constraintlayout/core/state/Dimension; */
    public Object mVerticalDimension;
    /** Ljava/lang/Object; */
    public Object mView;
    public int mVisibility;

    /** <init>(Landroidx/constraintlayout/core/state/State;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTag = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mFacade = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalChainStyle = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalChainStyle = i1;
        i2 = 0x3f000000;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalBias = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalBias = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone = i1;
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationZ = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mAlpha = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVisibility = i1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularConstraint = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        o0 = api.androidx.constraintlayout.core.state.Dimension.WRAP_DIMENSION;
        o1 = api.androidx.constraintlayout.core.state.Dimension.Fixed(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalDimension = o1;
        o0 = api.androidx.constraintlayout.core.state.Dimension.Fixed(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalDimension = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomColors = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomFloats = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mState = arg1;
        return;
    }

    /** applyConnection(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/lang/Object;Landroidx/constraintlayout/core/state/State$Constraint;)V */
    public static void applyConnection(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).getTarget(arg2);
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                    i0 = ((api.java.lang.Enum) arg3).ordinal();
                    i0 = ((int[]) arg2)[i0];
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA2 = ((int[]) arg2)[iA3];
                    iA3 = 0;
                    arg3 = null;
                    switch (iA2) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 14; continue;
                        case 5: block = 13; continue;
                        case 6: block = 12; continue;
                        case 7: block = 11; continue;
                        case 8: block = 10; continue;
                        case 9: block = 9; continue;
                        case 10: block = 8; continue;
                        case 11: block = 7; continue;
                        case 12: block = 6; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                    }
                case 3:
                    block = 18; continue;
                case 4:
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularAngle);
                    iA3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularDistance);
                    iA3 = (int) Float.intBitsToFloat(iA3);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).connectCircularConstraint(o2, Float.intBitsToFloat(iA2), iA3);
                    block = 18; continue;
                case 5:
                    o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    o1 = o3;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).immediateConnect(o1, o2, o3, i4, i5);
                    block = 18; continue;
                case 6:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 7:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 8:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 9:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 10:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 11:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 12:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 13:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 14:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 15:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 16:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                    block = 18; continue;
                case 17:
                    arg2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchor(arg2);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(arg2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft;
                    i1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).connect(arg2, i0, i1, iA3);
                case 18:
                    return;
            }
        }
    }

    /** dereference()V */
    public static void dereference(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom = o0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(o0);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline = o0;
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.state.ConstraintReference ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mState;
                    arg1 = ((api.androidx.constraintlayout.core.state.State) o0).reference(arg1);
                case 4:
                    return arg1;
            }
        }
    }

    /** getTarget(Ljava/lang/Object;)Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getTarget(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.state.Reference ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Reference.class);
                    arg1 = ((api.androidx.constraintlayout.core.state.Reference) arg1).getConstraintWidget();
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** addCustomColor(Ljava/lang/String;I)V */
    public static void addCustomColor(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomColors;
        oA2 = api.java.lang.Integer.valueOf(arg2);
        ((api.java.util.HashMap) o0).put(arg1, oA2);
        return;
    }

    /** addCustomFloat(Ljava/lang/String;F)V */
    public static void addCustomFloat(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomFloats;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomFloats = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomFloats;
                    oA2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(bits2));
                    ((api.java.util.HashMap) o0).put(arg1, oA2);
                    return;
            }
        }
    }

    /** alpha(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object alpha(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mAlpha = Float.intBitsToFloat(bits1);
        return self;
    }

    /** apply()V */
    public static void apply(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mFacade;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.state.helpers.Facade) o0).apply();
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalDimension;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mState;
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.core.state.Dimension) o0).apply(o1, o2, i3);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalDimension;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mState;
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    i3 = 1;
                    ((api.androidx.constraintlayout.core.state.Dimension) o0).apply(o1, o2, i3);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).dereference();
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_LEFT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_RIGHT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_LEFT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_RIGHT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_START;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_END;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_START;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_END;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_TOP;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_BOTTOM;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_TOP;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_BOTTOM;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.BASELINE_TO_BASELINE;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularConstraint;
                    o2 = api.androidx.constraintlayout.core.state.State$Constraint.CIRCULAR_CONSTRAINT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).applyConnection(o0, o1, o2);
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalChainStyle;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setHorizontalChainStyle(i0);
                case 6:
                    i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalChainStyle;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).setVerticalChainStyle(i0);
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalBias);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setHorizontalBiasPercent(Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalBias);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setVerticalBiasPercent(Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).frame;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).pivotX = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).pivotY = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).rotationX = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).rotationY = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationZ);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).rotationZ = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).translationX = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).translationY = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationZ);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).translationZ = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleX);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).scaleX = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleY);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).scaleY = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mAlpha);
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).alpha = Float.intBitsToFloat(i2);
                    i2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVisibility;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o1).visibility = i2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setVisibility(i2);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomColors;
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 10:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomColors;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    o3 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).frame;
                    i4 = 902;
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).setCustomAttribute(o1, i4, i2);
                    block = 10; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomFloats;
                    if (o0 == null) { block = 16; continue; }
                case 13:
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 14:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCustomFloats;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    o3 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o3).frame;
                    i4 = 901;
                    ((api.androidx.constraintlayout.core.state.WidgetFrame) o3).setCustomAttribute(o1, i4, Float.intBitsToFloat(i2));
                    block = 14; continue;
                case 16:
                    return;
            }
        }
    }

    /** baseline()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object baseline(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.BASELINE_TO_BASELINE;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        return self;
    }

    /** baselineToBaseline(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object baselineToBaseline(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.BASELINE_TO_BASELINE;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline = arg1;
        return self;
    }

    /** bias(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object bias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o1 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 5; continue;
                        case 2: block = 5; continue;
                        case 3: block = 5; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                        case 10: block = 4; continue;
                        case 11: block = 4; continue;
                        case 12: block = 4; continue;
                        case 13: block = 3; continue;
                        case 14: block = 3; continue;
                        case 15: block = 5; continue;
                        case 16: block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalBias = Float.intBitsToFloat(bits1);
                    block = 6; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalBias = Float.intBitsToFloat(bits1);
                case 6:
                    return self;
            }
        }
    }

    /** bottom()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object bottom(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_TOP;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_BOTTOM;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                case 3:
                    return self;
            }
        }
    }

    /** bottomToBottom(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object bottomToBottom(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_BOTTOM;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom = arg1;
        return self;
    }

    /** bottomToTop(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object bottomToTop(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.BOTTOM_TO_TOP;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop = arg1;
        return self;
    }

    /** centerHorizontally(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object centerHorizontally(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart = arg1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd = arg1;
        arg1 = api.androidx.constraintlayout.core.state.State$Constraint.CENTER_HORIZONTALLY;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = arg1;
        iA1 = 0x3f000000;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalBias = Float.intBitsToFloat(iA1);
        return self;
    }

    /** centerVertically(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object centerVertically(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop = arg1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom = arg1;
        arg1 = api.androidx.constraintlayout.core.state.State$Constraint.CENTER_VERTICALLY;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = arg1;
        iA1 = 0x3f000000;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalBias = Float.intBitsToFloat(iA1);
        return self;
    }

    /** circularConstraint(Ljava/lang/Object;FF)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object circularConstraint(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).get(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularConstraint = arg1;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularAngle = Float.intBitsToFloat(bits2);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularDistance = Float.intBitsToFloat(bits3);
        arg1 = api.androidx.constraintlayout.core.state.State$Constraint.CIRCULAR_CONSTRAINT;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = arg1;
        return self;
    }

    /** clear()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object clear(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o3 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o3)[i0];
                    switch (i0) {
                        case 1: block = 10; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 9; continue;
                        case 5: block = 8; continue;
                        case 6: block = 8; continue;
                        case 7: block = 7; continue;
                        case 8: block = 7; continue;
                        case 9: block = 6; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 5; continue;
                        case 13: block = 4; continue;
                        case 14: block = 3; continue;
                    }
                case 2:
                    block = 12; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularConstraint = o2;
                    block = 12; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline = o2;
                    block = 12; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone = i1;
                    block = 12; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone = i1;
                    block = 12; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone = i1;
                    block = 12; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone = i1;
                    block = 12; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone = i1;
                    block = 12; continue;
                case 10:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone = i1;
                    block = 12; continue;
                case 11:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToTop = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBottomToBottom = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mBaselineToBaseline = o2;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularConstraint = o2;
                    i0 = 0x3f000000;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalBias = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalBias = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone = i1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone = i1;
                case 12:
                    return self;
            }
        }
    }

    /** clearHorizontal()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object clearHorizontal(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).start();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).end();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).left();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).right();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        return self;
    }

    /** clearVertical()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object clearVertical(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).top();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).baseline();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).bottom();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).clear();
        return self;
    }

    /** createConstraintWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object createConstraintWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.constraintlayout.core.widgets.ConstraintWidget.$allocate();
        o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).getWidth();
        i1 = ((api.androidx.constraintlayout.core.state.Dimension) o1).getValue();
        o2 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).getHeight();
        i2 = ((api.androidx.constraintlayout.core.state.Dimension) o2).getValue();
        ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).$init(i1, i2);
        return o0;
    }

    /** end()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object end(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_START;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_END;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                case 3:
                    return self;
            }
        }
    }

    /** endToEnd(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object endToEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_END;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd = arg1;
        return self;
    }

    /** endToStart(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object endToStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.END_TO_START;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart = arg1;
        return self;
    }

    /** getAlpha()F */
    public static float getAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mAlpha);
        return Float.intBitsToFloat(i0);
    }

    /** getConstraintWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getConstraintWidget(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).createConstraintWidget();
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget = o0;
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mView;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setCompanionWidget(o1);
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    return o0;
            }
        }
    }

    /** getFacade()Landroidx/constraintlayout/core/state/helpers/Facade; */
    public static Object getFacade(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mFacade;
        return o0;
    }

    /** getHeight()Landroidx/constraintlayout/core/state/Dimension; */
    public static Object getHeight(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalDimension;
        return o0;
    }

    /** getHorizontalChainStyle()I */
    public static int getHorizontalChainStyle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalChainStyle;
        return i0;
    }

    /** getKey()Ljava/lang/Object; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).key;
        return o0;
    }

    /** getPivotX()F */
    public static float getPivotX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotX);
        return Float.intBitsToFloat(i0);
    }

    /** getPivotY()F */
    public static float getPivotY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotY);
        return Float.intBitsToFloat(i0);
    }

    /** getRotationX()F */
    public static float getRotationX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationX);
        return Float.intBitsToFloat(i0);
    }

    /** getRotationY()F */
    public static float getRotationY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationY);
        return Float.intBitsToFloat(i0);
    }

    /** getRotationZ()F */
    public static float getRotationZ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleX()F */
    public static float getScaleX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleX);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleY()F */
    public static float getScaleY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleY);
        return Float.intBitsToFloat(i0);
    }

    /** getTag()Ljava/lang/String; */
    public static Object getTag(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTag;
        return o0;
    }

    /** getTranslationX()F */
    public static float getTranslationX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationX);
        return Float.intBitsToFloat(i0);
    }

    /** getTranslationY()F */
    public static float getTranslationY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationY);
        return Float.intBitsToFloat(i0);
    }

    /** getTranslationZ()F */
    public static float getTranslationZ(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationZ);
        return Float.intBitsToFloat(i0);
    }

    /** getVerticalChainStyle(I)I */
    public static int getVerticalChainStyle(Object self, int arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalChainStyle;
        return arg1;
    }

    /** getView()Ljava/lang/Object; */
    public static Object getView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mView;
        return o0;
    }

    /** getWidth()Landroidx/constraintlayout/core/state/Dimension; */
    public static Object getWidth(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalDimension;
        return o0;
    }

    /** height(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object height(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).setHeight(arg1);
        return arg1;
    }

    /** horizontalBias(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object horizontalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalBias = Float.intBitsToFloat(bits1);
        return self;
    }

    /** left()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object left(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_LEFT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_RIGHT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                case 3:
                    return self;
            }
        }
    }

    /** leftToLeft(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object leftToLeft(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_LEFT;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft = arg1;
        return self;
    }

    /** leftToRight(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object leftToRight(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.LEFT_TO_RIGHT;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight = arg1;
        return self;
    }

    /** margin(I)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object margin(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o1 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 9; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 8; continue;
                        case 5: block = 7; continue;
                        case 6: block = 7; continue;
                        case 7: block = 6; continue;
                        case 8: block = 6; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 11: block = 4; continue;
                        case 12: block = 4; continue;
                        case 13: block = 2; continue;
                        case 14: block = 3; continue;
                    }
                case 2:
                    block = 11; continue;
                case 3:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mCircularDistance = Float.intBitsToFloat(arg1);
                    block = 11; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom = arg1;
                    block = 11; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop = arg1;
                    block = 11; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd = arg1;
                    block = 11; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart = arg1;
                    block = 11; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight = arg1;
                    block = 11; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft = arg1;
                    block = 11; continue;
                case 10:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeft = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRight = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStart = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEnd = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTop = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottom = arg1;
                case 11:
                    return self;
            }
        }
    }

    /** margin(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object margin$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mState;
        iA1 = ((api.androidx.constraintlayout.core.state.State) o0).convertDimension(arg1);
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).margin(iA1);
        return arg1;
    }

    /** marginGone(I)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object marginGone(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o1 = api.androidx.constraintlayout.core.state.ConstraintReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 8; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 6; continue;
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                        case 10: block = 4; continue;
                        case 11: block = 3; continue;
                        case 12: block = 3; continue;
                    }
                case 2:
                    block = 10; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone = arg1;
                    block = 10; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone = arg1;
                    block = 10; continue;
                case 5:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone = arg1;
                    block = 10; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone = arg1;
                    block = 10; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone = arg1;
                    block = 10; continue;
                case 8:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone = arg1;
                    block = 10; continue;
                case 9:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginLeftGone = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginRightGone = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginStartGone = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginEndGone = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginTopGone = arg1;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mMarginBottomGone = arg1;
                case 10:
                    return self;
            }
        }
    }

    /** pivotX(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object pivotX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotX = Float.intBitsToFloat(bits1);
        return self;
    }

    /** pivotY(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object pivotY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mPivotY = Float.intBitsToFloat(bits1);
        return self;
    }

    /** right()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object right(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_LEFT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_RIGHT;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                case 3:
                    return self;
            }
        }
    }

    /** rightToLeft(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object rightToLeft(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_LEFT;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft = arg1;
        return self;
    }

    /** rightToRight(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object rightToRight(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.RIGHT_TO_RIGHT;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight = arg1;
        return self;
    }

    /** rotationX(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object rotationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationX = Float.intBitsToFloat(bits1);
        return self;
    }

    /** rotationY(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object rotationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationY = Float.intBitsToFloat(bits1);
        return self;
    }

    /** rotationZ(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object rotationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRotationZ = Float.intBitsToFloat(bits1);
        return self;
    }

    /** scaleX(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object scaleX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleX = Float.intBitsToFloat(bits1);
        return self;
    }

    /** scaleY(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object scaleY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mScaleY = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setConstraintWidget(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)V */
    public static void setConstraintWidget(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget = arg1;
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mView;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).setCompanionWidget(o0);
                    return;
            }
        }
    }

    /** setFacade(Landroidx/constraintlayout/core/state/helpers/Facade;)V */
    public static void setFacade(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mFacade = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.state.helpers.Facade) arg1).getConstraintWidget();
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).setConstraintWidget(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setHeight(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object setHeight(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalDimension = arg1;
        return self;
    }

    /** setHorizontalChainStyle(I)V */
    public static void setHorizontalChainStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalChainStyle = arg1;
        return;
    }

    /** setKey(Ljava/lang/Object;)V */
    public static void setKey(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).key = arg1;
        return;
    }

    /** setTag(Ljava/lang/String;)V */
    public static void setTag(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTag = arg1;
        return;
    }

    /** setVerticalChainStyle(I)V */
    public static void setVerticalChainStyle(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalChainStyle = arg1;
        return;
    }

    /** setView(Ljava/lang/Object;)V */
    public static void setView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mView = arg1;
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mConstraintWidget;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).setCompanionWidget(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setWidth(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object setWidth(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mHorizontalDimension = arg1;
        return self;
    }

    /** start()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object start(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_START;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_END;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                case 3:
                    return self;
            }
        }
    }

    /** startToEnd(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object startToEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_END;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd = arg1;
        return self;
    }

    /** startToStart(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object startToStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.START_TO_START;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart = arg1;
        return self;
    }

    /** top()Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object top(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_TOP;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_BOTTOM;
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
                case 3:
                    return self;
            }
        }
    }

    /** topToBottom(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object topToBottom(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_BOTTOM;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToBottom = arg1;
        return self;
    }

    /** topToTop(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object topToTop(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.state.State$Constraint.TOP_TO_TOP;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLast = o0;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTopToTop = arg1;
        return self;
    }

    /** translationX(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object translationX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationX = Float.intBitsToFloat(bits1);
        return self;
    }

    /** translationY(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object translationY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationY = Float.intBitsToFloat(bits1);
        return self;
    }

    /** translationZ(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object translationZ(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mTranslationZ = Float.intBitsToFloat(bits1);
        return self;
    }

    /** validate()V */
    public static void validate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = "LeftToLeft and LeftToRight both defined";
                    ((api.java.util.ArrayList) o0).add(o1);
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = "RightToLeft and RightToRight both defined";
                    ((api.java.util.ArrayList) o0).add(o1);
                case 6:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart;
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o1 = "StartToStart and StartToEnd both defined";
                    ((api.java.util.ArrayList) o0).add(o1);
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart;
                    if (o1 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd;
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o1 = "EndToStart and EndToEnd both defined";
                    ((api.java.util.ArrayList) o0).add(o1);
                case 12:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToLeft;
                    if (o1 != null) { block = 16; continue; }
                case 13:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mLeftToRight;
                    if (o1 != null) { block = 16; continue; }
                case 14:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToLeft;
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mRightToRight;
                    if (o1 == null) { block = 21; continue; }
                case 16:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToStart;
                    if (o1 != null) { block = 20; continue; }
                case 17:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mStartToEnd;
                    if (o1 != null) { block = 20; continue; }
                case 18:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToStart;
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mEndToEnd;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o1 = "Both left/right and start/end constraints defined";
                    ((api.java.util.ArrayList) o0).add(o1);
                case 21:
                    i1 = ((api.java.util.ArrayList) o0).size();
                    if (i1 > 0) { block = 23; continue; }
                case 22:
                    return;
                case 23:
                    o1 = api.androidx.constraintlayout.core.state.ConstraintReference$IncorrectConstraintException.$allocate();
                    ((api.androidx.constraintlayout.core.state.ConstraintReference$IncorrectConstraintException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** verticalBias(F)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object verticalBias(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVerticalBias = Float.intBitsToFloat(bits1);
        return self;
    }

    /** visibility(I)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object visibility(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.state.ConstraintReference) self).mVisibility = arg1;
        return self;
    }

    /** width(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object width(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) self).setWidth(arg1);
        return arg1;
    }
}
