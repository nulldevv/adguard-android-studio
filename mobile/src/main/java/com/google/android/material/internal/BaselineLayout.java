package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public class BaselineLayout extends ViewGroup {
    private int baseline = -1;

    public BaselineLayout(Context context) {
        super(context, null, 0);
    }

    public BaselineLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public BaselineLayout(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
    }

    public int getBaseline() {
        return this.baseline;
    }

    public void onLayout(boolean flag, int number, int number2, int number3, int number4) {
        int childCount = this.getChildCount();
        int paddingLeft = this.getPaddingLeft();
        int paddingRight = this.getPaddingRight();
        int paddingTop = this.getPaddingTop();

        for (int index = 0; index < childCount; index++) {
            View childAt = this.getChildAt(index);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int number5 = (number3 - number - paddingRight - paddingLeft - measuredWidth) / 2 + paddingLeft;
                if (this.baseline != -1 && childAt.getBaseline() != -1) {
                    number4 = this.baseline + paddingTop - childAt.getBaseline();
                } else {
                    number4 = paddingTop;
                }

                childAt.layout(number5, number4, measuredWidth + number5, measuredHeight + number4);
            }
        }
    }

    public void onMeasure(int number, int number2) {
        int childCount = this.getChildCount();
        int number3 = 0;
        int number4 = 0;
        int number5 = 0;
        int number6 = number5;
        int number7 = -1;

        int number8;
        for (number8 = -1; number3 < childCount; number3++) {
            View childAt = this.getChildAt(number3);
            if (childAt.getVisibility() != 8) {
                this.measureChild(childAt, number, number2);
                int baseline = childAt.getBaseline();
                int number9 = number7;
                int number10 = number8;
                if (baseline != -1) {
                    number9 = Math.max(number7, baseline);
                    number10 = Math.max(number8, childAt.getMeasuredHeight() - baseline);
                }

                number5 = Math.max(number5, childAt.getMeasuredWidth());
                number4 = Math.max(number4, childAt.getMeasuredHeight());
                number6 = View.combineMeasuredStates(number6, childAt.getMeasuredState());
                number8 = number10;
                number7 = number9;
            }
        }

        int number11 = number4;
        if (number7 != -1) {
            number11 = Math.max(number4, Math.max(number8, this.getPaddingBottom()) + number7);
            this.baseline = number7;
        }

        number8 = Math.max(number11, this.getSuggestedMinimumHeight());
        this.setMeasuredDimension(
            View.resolveSizeAndState(Math.max(number5, this.getSuggestedMinimumWidth()), number, number6), View.resolveSizeAndState(number8, number2, number6 << 16)
        );
    }
}
