package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

public class ChainHead {
    private boolean mDefined;
    protected ConstraintWidget mFirst;
    protected ConstraintWidget mFirstMatchConstraintWidget;
    protected ConstraintWidget mFirstVisibleWidget;
    protected boolean mHasComplexMatchWeights;
    protected boolean mHasDefinedWeights;
    protected boolean mHasRatio;
    protected boolean mHasUndefinedWeights;
    protected ConstraintWidget mHead;
    private boolean mIsRtl;
    protected ConstraintWidget mLast;
    protected ConstraintWidget mLastMatchConstraintWidget;
    protected ConstraintWidget mLastVisibleWidget;
    boolean mOptimizable;
    private int mOrientation;
    int mTotalMargins;
    int mTotalSize;
    protected float mTotalWeight = 0.0F;
    int mVisibleWidgets;
    protected ArrayList mWeightedMatchConstraintsWidgets;
    protected int mWidgetsCount;
    protected int mWidgetsMatchCount;

    public ChainHead(ConstraintWidget mFirst, int mOrientation, boolean mIsRtl) {
        this.mFirst = mFirst;
        this.mOrientation = mOrientation;
        this.mIsRtl = mIsRtl;
    }

    private void defineChainProperties() {
        int number = this.mOrientation * 2;
        ConstraintWidget mFirst = this.mFirst;
        boolean flag = true;
        this.mOptimizable = true;
        ConstraintWidget mFirstVisibleWidget = mFirst;
        boolean flag2 = false;

        while (!flag2) {
            this.mWidgetsCount++;
            ConstraintWidget[] values = mFirst.mNextChainWidget;
            int mOrientation = this.mOrientation;
            Object value = null;
            values[mOrientation] = null;
            mFirst.mListNextMatchConstraintsWidget[mOrientation] = null;
            if (mFirst.getVisibility() != 8) {
                this.mVisibleWidgets++;
                ConstraintWidget$DimensionBehaviour dimensionBehaviour = mFirst.getDimensionBehaviour(this.mOrientation);
                ConstraintWidget$DimensionBehaviour dimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour != dimensionBehaviour2) {
                    this.mTotalSize = this.mTotalSize + mFirst.getLength(this.mOrientation);
                }

                int mOrientation2 = this.mTotalSize + mFirst.mListAnchors[number].getMargin();
                this.mTotalSize = mOrientation2;
                ConstraintAnchor[] values2 = mFirst.mListAnchors;
                mOrientation = number + 1;
                this.mTotalSize = mOrientation2 + values2[mOrientation].getMargin();
                mOrientation2 = this.mTotalMargins + mFirst.mListAnchors[number].getMargin();
                this.mTotalMargins = mOrientation2;
                this.mTotalMargins = mOrientation2 + mFirst.mListAnchors[mOrientation].getMargin();
                if (this.mFirstVisibleWidget == null) {
                    this.mFirstVisibleWidget = mFirst;
                }

                this.mLastVisibleWidget = mFirst;
                ConstraintWidget$DimensionBehaviour[] values3 = mFirst.mListDimensionBehaviors;
                mOrientation2 = this.mOrientation;
                if (values3[mOrientation2] == dimensionBehaviour2) {
                    mOrientation = mFirst.mResolvedMatchConstraintDefault[mOrientation2];
                    if (mOrientation == 0 || mOrientation == 3 || mOrientation == 2) {
                        this.mWidgetsMatchCount++;
                        float amount = mFirst.mWeight[mOrientation2];
                        if (amount > 0.0F) {
                            this.mTotalWeight += amount;
                        }

                        if (isMatchConstraintEqualityCandidate(mFirst, mOrientation2)) {
                            if (amount < 0.0F) {
                                this.mHasUndefinedWeights = true;
                            } else {
                                this.mHasDefinedWeights = true;
                            }

                            if (this.mWeightedMatchConstraintsWidgets == null) {
                                this.mWeightedMatchConstraintsWidgets = new ArrayList();
                            }

                            this.mWeightedMatchConstraintsWidgets.add(mFirst);
                        }

                        if (this.mFirstMatchConstraintWidget == null) {
                            this.mFirstMatchConstraintWidget = mFirst;
                        }

                        ConstraintWidget mLastMatchConstraintWidget = this.mLastMatchConstraintWidget;
                        if (mLastMatchConstraintWidget != null) {
                            mLastMatchConstraintWidget.mListNextMatchConstraintsWidget[this.mOrientation] = mFirst;
                        }

                        this.mLastMatchConstraintWidget = mFirst;
                    }

                    if (this.mOrientation == 0) {
                        if (mFirst.mMatchConstraintDefaultWidth != 0) {
                            this.mOptimizable = false;
                        } else if (mFirst.mMatchConstraintMinWidth != 0 || mFirst.mMatchConstraintMaxWidth != 0) {
                            this.mOptimizable = false;
                        }
                    } else if (mFirst.mMatchConstraintDefaultHeight != 0) {
                        this.mOptimizable = false;
                    } else if (mFirst.mMatchConstraintMinHeight != 0 || mFirst.mMatchConstraintMaxHeight != 0) {
                        this.mOptimizable = false;
                    }

                    if (mFirst.mDimensionRatio != 0.0F) {
                        this.mOptimizable = false;
                        this.mHasRatio = true;
                    }
                }
            }

            if (mFirstVisibleWidget != mFirst) {
                mFirstVisibleWidget.mNextChainWidget[this.mOrientation] = mFirst;
            }

            ConstraintAnchor constraintAnchor = mFirst.mListAnchors[number + 1].mTarget;
            mFirstVisibleWidget = (ConstraintWidget)value;
            if (constraintAnchor != null) {
                ConstraintWidget constraintWidget = constraintAnchor.mOwner;
                ConstraintAnchor constraintAnchor2 = constraintWidget.mListAnchors[number].mTarget;
                mFirstVisibleWidget = (ConstraintWidget)value;
                if (constraintAnchor2 != null) {
                    if (constraintAnchor2.mOwner != mFirst) {
                        mFirstVisibleWidget = (ConstraintWidget)value;
                    } else {
                        mFirstVisibleWidget = constraintWidget;
                    }
                }
            }

            if (mFirstVisibleWidget == null) {
                mFirstVisibleWidget = mFirst;
                flag2 = true;
            }

            value = mFirst;
            mFirst = mFirstVisibleWidget;
            mFirstVisibleWidget = (ConstraintWidget)value;
        }

        mFirstVisibleWidget = this.mFirstVisibleWidget;
        if (mFirstVisibleWidget != null) {
            this.mTotalSize = this.mTotalSize - mFirstVisibleWidget.mListAnchors[number].getMargin();
        }

        mFirstVisibleWidget = this.mLastVisibleWidget;
        if (mFirstVisibleWidget != null) {
            this.mTotalSize = this.mTotalSize - mFirstVisibleWidget.mListAnchors[number + 1].getMargin();
        }

        this.mLast = mFirst;
        if (this.mOrientation == 0 && this.mIsRtl) {
            this.mHead = mFirst;
        } else {
            this.mHead = this.mFirst;
        }

        if (!this.mHasDefinedWeights || !this.mHasUndefinedWeights) {
            flag = false;
        }

        this.mHasComplexMatchWeights = flag;
    }

    private static boolean isMatchConstraintEqualityCandidate(ConstraintWidget constraintWidget, int number) {
        if (constraintWidget.getVisibility() != 8 && constraintWidget.mListDimensionBehaviors[number] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            number = constraintWidget.mResolvedMatchConstraintDefault[number];
            if (number == 0 || number == 3) {
                return true;
            }
        }

        return false;
    }

    public void define() {
        if (!this.mDefined) {
            this.defineChainProperties();
        }

        this.mDefined = true;
    }

    public ConstraintWidget getFirst() {
        return this.mFirst;
    }

    public ConstraintWidget getFirstMatchConstraintWidget() {
        return this.mFirstMatchConstraintWidget;
    }

    public ConstraintWidget getFirstVisibleWidget() {
        return this.mFirstVisibleWidget;
    }

    public ConstraintWidget getHead() {
        return this.mHead;
    }

    public ConstraintWidget getLast() {
        return this.mLast;
    }

    public ConstraintWidget getLastMatchConstraintWidget() {
        return this.mLastMatchConstraintWidget;
    }

    public ConstraintWidget getLastVisibleWidget() {
        return this.mLastVisibleWidget;
    }

    public float getTotalWeight() {
        return this.mTotalWeight;
    }
}
