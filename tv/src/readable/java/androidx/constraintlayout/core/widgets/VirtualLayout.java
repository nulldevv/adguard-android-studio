package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measure;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure$Measurer;
import java.util.HashSet;

public class VirtualLayout extends HelperWidget {
    protected BasicMeasure$Measure mMeasure;
    private int mMeasuredHeight;
    private int mMeasuredWidth;
    BasicMeasure$Measurer mMeasurer;
    private boolean mNeedsCallFromSolver;
    private int mPaddingBottom;
    private int mPaddingEnd;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingStart;
    private int mPaddingTop = 0;
    private int mResolvedPaddingLeft;
    private int mResolvedPaddingRight;

    public VirtualLayout() {
        this.mPaddingBottom = 0;
        this.mPaddingLeft = 0;
        this.mPaddingRight = 0;
        this.mPaddingStart = 0;
        this.mPaddingEnd = 0;
        this.mResolvedPaddingLeft = 0;
        this.mResolvedPaddingRight = 0;
        this.mNeedsCallFromSolver = false;
        this.mMeasuredWidth = 0;
        this.mMeasuredHeight = 0;
        this.mMeasure = new BasicMeasure$Measure();
        this.mMeasurer = null;
    }

    public void applyRtl(boolean flag) {
        int mPaddingStart = this.mPaddingStart;
        if (mPaddingStart > 0 || this.mPaddingEnd > 0) {
            if (flag) {
                this.mResolvedPaddingLeft = this.mPaddingEnd;
                this.mResolvedPaddingRight = mPaddingStart;
            } else {
                this.mResolvedPaddingLeft = mPaddingStart;
                this.mResolvedPaddingRight = this.mPaddingEnd;
            }
        }
    }

    public void captureWidgets() {
        for (int index = 0; index < super.mWidgetsCount; index++) {
            ConstraintWidget constraintWidget = super.mWidgets[index];
            if (constraintWidget != null) {
                constraintWidget.setInVirtualLayout(true);
            }
        }
    }

    public boolean contains(HashSet hashSet) {
        for (int index = 0; index < super.mWidgetsCount; index++) {
            if (hashSet.contains(super.mWidgets[index])) {
                return true;
            }
        }

        return false;
    }

    public int getMeasuredHeight() {
        return this.mMeasuredHeight;
    }

    public int getMeasuredWidth() {
        return this.mMeasuredWidth;
    }

    public int getPaddingBottom() {
        return this.mPaddingBottom;
    }

    public int getPaddingLeft() {
        return this.mResolvedPaddingLeft;
    }

    public int getPaddingRight() {
        return this.mResolvedPaddingRight;
    }

    public int getPaddingTop() {
        return this.mPaddingTop;
    }

    public void measure(int number, int number2, int number3, int number4) {
    }

    public void measure(ConstraintWidget constraintWidget, ConstraintWidget$DimensionBehaviour dimensionBehaviour, int number, ConstraintWidget$DimensionBehaviour dimensionBehaviour2, int number2) {
        while (this.mMeasurer == null && this.getParent() != null) {
            this.mMeasurer = ((ConstraintWidgetContainer)this.getParent()).getMeasurer();
        }

        BasicMeasure$Measure mMeasure = this.mMeasure;
        mMeasure.horizontalBehavior = dimensionBehaviour;
        mMeasure.verticalBehavior = dimensionBehaviour2;
        mMeasure.horizontalDimension = number;
        mMeasure.verticalDimension = number2;
        this.mMeasurer.measure(constraintWidget, mMeasure);
        constraintWidget.setWidth(this.mMeasure.measuredWidth);
        constraintWidget.setHeight(this.mMeasure.measuredHeight);
        constraintWidget.setHasBaseline(this.mMeasure.measuredHasBaseline);
        constraintWidget.setBaselineDistance(this.mMeasure.measuredBaseline);
    }

    public boolean measureChildren() {
        ConstraintWidget constraintWidget = super.mParent;
        BasicMeasure$Measurer measurer;
        if (constraintWidget != null) {
            measurer = ((ConstraintWidgetContainer)constraintWidget).getMeasurer();
        } else {
            measurer = null;
        }

        if (measurer == null) {
            return false;
        } else {
            for (int index = 0; index < super.mWidgetsCount; index++) {
                ConstraintWidget constraintWidget2 = super.mWidgets[index];
                if (constraintWidget2 != null && !(constraintWidget2 instanceof Guideline)) {
                    ConstraintWidget$DimensionBehaviour dimensionBehaviour = constraintWidget2.getDimensionBehaviour(0);
                    ConstraintWidget$DimensionBehaviour dimensionBehaviour2 = constraintWidget2.getDimensionBehaviour(1);
                    ConstraintWidget$DimensionBehaviour dimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour != dimensionBehaviour3 || constraintWidget2.mMatchConstraintDefaultWidth == 1 || dimensionBehaviour2 != dimensionBehaviour3 || constraintWidget2.mMatchConstraintDefaultHeight == 1) {
                        ConstraintWidget$DimensionBehaviour dimensionBehaviour4 = dimensionBehaviour;
                        if (dimensionBehaviour == dimensionBehaviour3) {
                            dimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        }

                        dimensionBehaviour = dimensionBehaviour2;
                        if (dimensionBehaviour2 == dimensionBehaviour3) {
                            dimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        }

                        BasicMeasure$Measure mMeasure = this.mMeasure;
                        mMeasure.horizontalBehavior = dimensionBehaviour4;
                        mMeasure.verticalBehavior = dimensionBehaviour;
                        mMeasure.horizontalDimension = constraintWidget2.getWidth();
                        this.mMeasure.verticalDimension = constraintWidget2.getHeight();
                        measurer.measure(constraintWidget2, this.mMeasure);
                        constraintWidget2.setWidth(this.mMeasure.measuredWidth);
                        constraintWidget2.setHeight(this.mMeasure.measuredHeight);
                        constraintWidget2.setBaselineDistance(this.mMeasure.measuredBaseline);
                    }
                }
            }

            return true;
        }
    }

    public boolean needSolverPass() {
        return this.mNeedsCallFromSolver;
    }

    public void needsCallbackFromSolver(boolean mNeedsCallFromSolver) {
        this.mNeedsCallFromSolver = mNeedsCallFromSolver;
    }

    public void setMeasure(int mMeasuredWidth, int mMeasuredHeight) {
        this.mMeasuredWidth = mMeasuredWidth;
        this.mMeasuredHeight = mMeasuredHeight;
    }

    public void setPadding(int mPaddingLeft) {
        this.mPaddingLeft = mPaddingLeft;
        this.mPaddingTop = mPaddingLeft;
        this.mPaddingRight = mPaddingLeft;
        this.mPaddingBottom = mPaddingLeft;
        this.mPaddingStart = mPaddingLeft;
        this.mPaddingEnd = mPaddingLeft;
    }

    public void setPaddingBottom(int mPaddingBottom) {
        this.mPaddingBottom = mPaddingBottom;
    }

    public void setPaddingEnd(int mPaddingEnd) {
        this.mPaddingEnd = mPaddingEnd;
    }

    public void setPaddingLeft(int mPaddingLeft) {
        this.mPaddingLeft = mPaddingLeft;
        this.mResolvedPaddingLeft = mPaddingLeft;
    }

    public void setPaddingRight(int mPaddingRight) {
        this.mPaddingRight = mPaddingRight;
        this.mResolvedPaddingRight = mPaddingRight;
    }

    public void setPaddingStart(int mPaddingStart) {
        this.mPaddingStart = mPaddingStart;
        this.mResolvedPaddingLeft = mPaddingStart;
        this.mResolvedPaddingRight = mPaddingStart;
    }

    public void setPaddingTop(int mPaddingTop) {
        this.mPaddingTop = mPaddingTop;
    }

    public void updateConstraints(ConstraintWidgetContainer constraintWidgetContainer) {
        this.captureWidgets();
    }
}
