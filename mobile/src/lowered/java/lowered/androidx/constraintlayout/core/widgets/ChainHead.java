package lowered.androidx.constraintlayout.core.widgets;

/** androidx.constraintlayout.core.widgets.ChainHead */
public final class ChainHead {
    public boolean mDefined;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mFirst;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mFirstMatchConstraintWidget;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mFirstVisibleWidget;
    public boolean mHasComplexMatchWeights;
    public boolean mHasDefinedWeights;
    public boolean mHasRatio;
    public boolean mHasUndefinedWeights;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mHead;
    public boolean mIsRtl;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mLast;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mLastMatchConstraintWidget;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mLastVisibleWidget;
    public boolean mOptimizable;
    public int mOrientation;
    public int mTotalMargins;
    public int mTotalSize;
    public float mTotalWeight;
    public int mVisibleWidgets;
    /** Ljava/util/ArrayList; */
    public Object mWeightedMatchConstraintsWidgets;
    public int mWidgetsCount;
    public int mWidgetsMatchCount;

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;IZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalWeight = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirst = arg1;
        ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation = arg2;
        ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mIsRtl = arg3;
        return;
    }

    /** defineChainProperties()V */
    public static void defineChainProperties(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    i1 = 2;
                    i0 = i0 * i1;
                    o2 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirst;
                    i3 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOptimizable = i3;
                    i4 = 0;
                    o4 = null;
                    o5 = o2;
                    i6 = i4;
                case 1:
                    if (i6 != 0) { block = 49; continue; }
                case 2:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWidgetsCount;
                    i7 = i7 + i3;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWidgetsCount = i7;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mNextChainWidget;
                    i8 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    i9 = 0;
                    o9 = null;
                    ((Object[]) o7)[i8] = o9;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListNextMatchConstraintsWidget;
                    ((Object[]) o7)[i8] = o9;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getVisibility();
                    i8 = 8;
                    if (i7 == i8) { block = 38; continue; }
                case 3:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mVisibleWidgets;
                    i7 = i7 + i3;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mVisibleWidgets = i7;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getDimensionBehaviour(i7);
                    o8 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o7 == o8) { block = 5; continue; }
                case 4:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getLength(i10);
                    i7 = i7 + i10;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize = i7;
                case 5:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o10 = ((Object[]) o10)[i0];
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i7 = i7 + i10;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize = i7;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    i11 = i0 + 1;
                    o10 = ((Object[]) o10)[i11];
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i7 = i7 + i10;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize = i7;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalMargins;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o10 = ((Object[]) o10)[i0];
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i7 = i7 + i10;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalMargins = i7;
                    o10 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    o10 = ((Object[]) o10)[i11];
                    i10 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o10).getMargin();
                    i7 = i7 + i10;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalMargins = i7;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstVisibleWidget;
                    if (o7 != null) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstVisibleWidget = o2;
                case 7:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLastVisibleWidget = o2;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListDimensionBehaviors;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    o7 = ((Object[]) o7)[i10];
                    if (o7 != o8) { block = 38; continue; }
                case 8:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mResolvedMatchConstraintDefault;
                    i7 = ((int[]) o7)[i10];
                    i8 = 0;
                    o8 = null;
                    if (i7 == 0) { block = 11; continue; }
                case 9:
                    i11 = 3;
                    if (i7 == i11) { block = 11; continue; }
                case 10:
                    if (i7 != i1) { block = 25; continue; }
                case 11:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWidgetsMatchCount;
                    i7 = i7 + i3;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWidgetsMatchCount = i7;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mWeight;
                    i7 = Float.floatToRawIntBits(((float[]) o7)[i10]);
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i11 <= 0) { block = 13; continue; }
                case 12:
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalWeight);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i7));
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalWeight = Float.intBitsToFloat(i11);
                case 13:
                    i10 = api.androidx.constraintlayout.core.widgets.ChainHead.isMatchConstraintEqualityCandidate(o2, i10);
                    if (i10 == 0) { block = 20; continue; }
                case 14:
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i7 >= 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHasUndefinedWeights = i3;
                    block = 17; continue;
                case 16:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHasDefinedWeights = i3;
                case 17:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWeightedMatchConstraintsWidgets;
                    if (o7 != null) { block = 19; continue; }
                case 18:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWeightedMatchConstraintsWidgets = o7;
                case 19:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mWeightedMatchConstraintsWidgets;
                    ((api.java.util.ArrayList) o7).add(o2);
                case 20:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstMatchConstraintWidget;
                    if (o7 != null) { block = 22; continue; }
                case 21:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstMatchConstraintWidget = o2;
                case 22:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLastMatchConstraintWidget;
                    if (o7 == null) { block = 24; continue; }
                case 23:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o7).mListNextMatchConstraintsWidget;
                    i10 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    ((Object[]) o7)[i10] = o2;
                case 24:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLastMatchConstraintWidget = o2;
                case 25:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    if (i7 != 0) { block = 31; continue; }
                case 26:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultWidth;
                    if (i7 == 0) { block = 28; continue; }
                case 27:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOptimizable = i4;
                    block = 36; continue;
                case 28:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintMinWidth;
                    if (i7 != 0) { block = 30; continue; }
                case 29:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintMaxWidth;
                    if (i7 == 0) { block = 36; continue; }
                case 30:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOptimizable = i4;
                    block = 36; continue;
                case 31:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintDefaultHeight;
                    if (i7 == 0) { block = 33; continue; }
                case 32:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOptimizable = i4;
                    block = 36; continue;
                case 33:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintMinHeight;
                    if (i7 != 0) { block = 35; continue; }
                case 34:
                    i7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mMatchConstraintMaxHeight;
                    if (i7 == 0) { block = 36; continue; }
                case 35:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOptimizable = i4;
                case 36:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mDimensionRatio);
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i7 == 0) { block = 38; continue; }
                case 37:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOptimizable = i4;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHasRatio = i3;
                case 38:
                    if (o5 == o2) { block = 40; continue; }
                case 39:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mNextChainWidget;
                    i7 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    ((Object[]) o5)[i7] = o2;
                case 40:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).mListAnchors;
                    i7 = i0 + 1;
                    o5 = ((Object[]) o5)[i7];
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mTarget;
                    if (o5 == null) { block = 45; continue; }
                case 41:
                    o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o5).mOwner;
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o5).mListAnchors;
                    o7 = ((Object[]) o7)[i0];
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mTarget;
                    if (o7 == null) { block = 45; continue; }
                case 42:
                    o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o7).mOwner;
                    if (o7 == o2) { block = 44; continue; }
                case 43:
                    block = 45; continue;
                case 44:
                    o9 = o5;
                case 45:
                    if (o9 == null) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    o9 = o2;
                    i6 = i3;
                case 48:
                    o5 = o2;
                    o2 = o9;
                    block = 1; continue;
                case 49:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstVisibleWidget;
                    if (o1 == null) { block = 51; continue; }
                case 50:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).getMargin();
                    i5 = i5 - i1;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize = i5;
                case 51:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLastVisibleWidget;
                    if (o1 == null) { block = 53; continue; }
                case 52:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).mListAnchors;
                    i0 = i0 + i3;
                    o0 = ((Object[]) o1)[i0];
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getMargin();
                    i5 = i5 - i0;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalSize = i5;
                case 53:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLast = o2;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mOrientation;
                    if (i0 != 0) { block = 56; continue; }
                case 54:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mIsRtl;
                    if (i0 == 0) { block = 56; continue; }
                case 55:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHead = o2;
                    block = 57; continue;
                case 56:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirst;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHead = o0;
                case 57:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHasDefinedWeights;
                    if (i0 == 0) { block = 60; continue; }
                case 58:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHasUndefinedWeights;
                    if (i0 == 0) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    i3 = i4;
                case 61:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHasComplexMatchWeights = i3;
                    return;
            }
        }
    }

    /** isMatchConstraintEqualityCandidate(Landroidx/constraintlayout/core/widgets/ConstraintWidget;I)Z */
    public static int isMatchConstraintEqualityCandidate(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getVisibility();
                    i1 = 8;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mListDimensionBehaviors;
                    o0 = ((Object[]) o0)[arg2];
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (o0 != o1) { block = 5; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).mResolvedMatchConstraintDefault;
                    iA0 = ((int[]) arg1)[arg2];
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg2 = 3;
                    if (iA0 != arg2) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** define()V */
    public static void define(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mDefined;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).defineChainProperties();
                case 2:
                    i0 = 1;
                    ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mDefined = i0;
                    return;
            }
        }
    }

    /** getFirst()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getFirst(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirst;
        return o0;
    }

    /** getFirstMatchConstraintWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getFirstMatchConstraintWidget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstMatchConstraintWidget;
        return o0;
    }

    /** getFirstVisibleWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getFirstVisibleWidget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mFirstVisibleWidget;
        return o0;
    }

    /** getHead()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getHead(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mHead;
        return o0;
    }

    /** getLast()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getLast(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLast;
        return o0;
    }

    /** getLastMatchConstraintWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getLastMatchConstraintWidget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLastMatchConstraintWidget;
        return o0;
    }

    /** getLastVisibleWidget()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getLastVisibleWidget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ChainHead) self).mLastVisibleWidget;
        return o0;
    }

    /** getTotalWeight()F */
    public static float getTotalWeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.widgets.ChainHead) self).mTotalWeight);
        return Float.intBitsToFloat(i0);
    }
}
