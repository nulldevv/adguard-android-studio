package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;
import androidx.constraintlayout.widget.ConstraintSet$Constraint;
import androidx.constraintlayout.widget.R.styleable;

public class Barrier extends ConstraintHelper {
    public static final int BOTTOM = 3;
    public static final int END = 6;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static final int START = 5;
    public static final int TOP = 2;
    private androidx.constraintlayout.core.widgets.Barrier mBarrier;
    private int mIndicatedType;
    private int mResolvedType;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        super.setVisibility(8);
    }

    private void updateType(ConstraintWidget constraintWidget, int mResolvedType, boolean flag) {
        this.mResolvedType = mResolvedType;
        if (flag) {
            mResolvedType = this.mIndicatedType;
            if (mResolvedType == 5) {
                this.mResolvedType = 1;
            } else if (mResolvedType == 6) {
                this.mResolvedType = 0;
            }
        } else {
            mResolvedType = this.mIndicatedType;
            if (mResolvedType == 5) {
                this.mResolvedType = 0;
            } else if (mResolvedType == 6) {
                this.mResolvedType = 1;
            }
        }

        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
            ((androidx.constraintlayout.core.widgets.Barrier)constraintWidget).setBarrierType(this.mResolvedType);
        }
    }

    public boolean allowsGoneWidget() {
        return this.mBarrier.getAllowsGoneWidget();
    }

    public boolean getAllowsGoneWidget() {
        return this.mBarrier.getAllowsGoneWidget();
    }

    public int getMargin() {
        return this.mBarrier.getMargin();
    }

    public int getType() {
        return this.mIndicatedType;
    }

    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mBarrier = new androidx.constraintlayout.core.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_Layout);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.ConstraintLayout_Layout_barrierDirection) {
                    this.setType(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.mBarrier.setAllowsGoneWidget(context.getBoolean(index2, true));
                } else if (index2 == styleable.ConstraintLayout_Layout_barrierMargin) {
                    index2 = context.getDimensionPixelSize(index2, 0);
                    this.mBarrier.setMargin(index2);
                }
            }

            context.recycle();
        }

        super.mHelperWidget = this.mBarrier;
        this.validateParams();
    }

    public void loadParameters(ConstraintSet$Constraint constraint, HelperWidget helperWidget, ConstraintLayout$LayoutParams layoutParams, SparseArray sparseArray) {
        super.loadParameters(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
            androidx.constraintlayout.core.widgets.Barrier barrier = (androidx.constraintlayout.core.widgets.Barrier)helperWidget;
            boolean flag = ((ConstraintWidgetContainer)helperWidget.getParent()).isRtl();
            this.updateType(barrier, constraint.layout.mBarrierDirection, flag);
            barrier.setAllowsGoneWidget(constraint.layout.mBarrierAllowsGoneWidgets);
            barrier.setMargin(constraint.layout.mBarrierMargin);
        }
    }

    public void resolveRtl(ConstraintWidget constraintWidget, boolean flag) {
        this.updateType(constraintWidget, this.mIndicatedType, flag);
    }

    public void setAllowsGoneWidget(boolean flag) {
        this.mBarrier.setAllowsGoneWidget(flag);
    }

    public void setDpMargin(int number) {
        float resources = this.getResources().getDisplayMetrics().density;
        number = (int)(number * resources + 0.5F);
        this.mBarrier.setMargin(number);
    }

    public void setMargin(int number) {
        this.mBarrier.setMargin(number);
    }

    public void setType(int mIndicatedType) {
        this.mIndicatedType = mIndicatedType;
    }
}
