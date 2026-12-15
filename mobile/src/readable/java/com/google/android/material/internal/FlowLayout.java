package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.id;
import com.google.android.material.R.styleable;

public class FlowLayout extends ViewGroup {
    private int itemSpacing;
    private int lineSpacing;
    private int rowCount;
    private boolean singleLine = false;

    public FlowLayout(Context context) {
        this(context, null);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.loadFromAttributes(context, attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int number, int number2) {
        super(context, attributeSet, number, number2);
        this.loadFromAttributes(context, attributeSet);
    }

    private static int getMeasuredDimension(int number, int number2, int number3) {
        if (number2 != Integer.MIN_VALUE) {
            return number2 != 1073741824 ? number3 : number;
        } else {
            return Math.min(number3, number);
        }
    }

    private void loadFromAttributes(Context context, AttributeSet attributeSet) {
        TypedArray theme = context.getTheme().obtainStyledAttributes(attributeSet, styleable.FlowLayout, 0, 0);
        this.lineSpacing = theme.getDimensionPixelSize(styleable.FlowLayout_lineSpacing, 0);
        this.itemSpacing = theme.getDimensionPixelSize(styleable.FlowLayout_itemSpacing, 0);
        theme.recycle();
    }

    public int getItemSpacing() {
        return this.itemSpacing;
    }

    public int getLineSpacing() {
        return this.lineSpacing;
    }

    public int getRowCount() {
        return this.rowCount;
    }

    public int getRowIndex(View view) {
        Object tag = view.getTag(id.row_index_key);
        return !(tag instanceof Integer) ? -1 : (Integer)tag;
    }

    public boolean isSingleLine() {
        return this.singleLine;
    }

    public void onLayout(boolean flag, int number, int paddingRight, int measuredWidth, int paddingLeft) {
        if (this.getChildCount() == 0) {
            this.rowCount = 0;
        } else {
            this.rowCount = 1;
            boolean flag2 = ViewCompat.getLayoutDirection(this) == 1;

            if (flag2) {
                paddingRight = this.getPaddingRight();
            } else {
                paddingRight = this.getPaddingLeft();
            }

            if (flag2) {
                paddingLeft = this.getPaddingLeft();
            } else {
                paddingLeft = this.getPaddingRight();
            }

            int paddingTop = this.getPaddingTop();
            int number2 = measuredWidth - number - paddingLeft;
            int number3 = 0;
            measuredWidth = paddingRight;

            for (number = paddingTop; number3 < this.getChildCount(); number3++) {
                View childAt = this.getChildAt(number3);
                if (childAt.getVisibility() == 8) {
                    childAt.setTag(id.row_index_key, -1);
                } else {
                    LayoutParams layoutParams = childAt.getLayoutParams();
                    int marginEnd;
                    int marginStart;
                    if (layoutParams instanceof MarginLayoutParams) {
                        MarginLayoutParams marginLayoutParams = (MarginLayoutParams)layoutParams;
                        marginStart = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams);
                        marginEnd = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
                    } else {
                        marginEnd = 0;
                        marginStart = 0;
                    }

                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int number4 = measuredWidth;
                    paddingLeft = number;
                    if (!this.singleLine) {
                        number4 = measuredWidth;
                        paddingLeft = number;
                        if (measuredWidth + marginStart + measuredWidth2 > number2) {
                            paddingLeft = this.lineSpacing + paddingTop;
                            this.rowCount++;
                            number4 = paddingRight;
                        }
                    }

                    childAt.setTag(id.row_index_key, this.rowCount - 1);
                    number = number4 + marginStart;
                    measuredWidth = childAt.getMeasuredWidth() + number;
                    paddingTop = childAt.getMeasuredHeight() + paddingLeft;
                    if (flag2) {
                        childAt.layout(number2 - measuredWidth, paddingLeft, number2 - number4 - marginStart, paddingTop);
                    } else {
                        childAt.layout(number, paddingLeft, measuredWidth, paddingTop);
                    }

                    measuredWidth = number4 + marginStart + marginEnd + childAt.getMeasuredWidth() + this.itemSpacing;
                    number = paddingLeft;
                }
            }
        }
    }

    public void onMeasure(int paddingRight, int paddingBottom) {
        int size = MeasureSpec.getSize(paddingRight);
        int mode = MeasureSpec.getMode(paddingRight);
        int size2 = MeasureSpec.getSize(paddingBottom);
        int mode2 = MeasureSpec.getMode(paddingBottom);
        int number;
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            number = Integer.MAX_VALUE;
        } else {
            number = size;
        }

        int paddingLeft = this.getPaddingLeft();
        int paddingTop = this.getPaddingTop();
        int paddingRight2 = this.getPaddingRight();
        int number2 = paddingTop;
        int number3 = 0;

        int number4;
        for (number4 = 0; number3 < this.getChildCount(); number3++) {
            View childAt = this.getChildAt(number3);
            if (childAt.getVisibility() != 8) {
                this.measureChild(childAt, paddingRight, paddingBottom);
                LayoutParams layoutParams = childAt.getLayoutParams();
                int number5;
                int number6;
                if (layoutParams instanceof MarginLayoutParams) {
                    MarginLayoutParams marginLayoutParams = (MarginLayoutParams)layoutParams;
                    number6 = marginLayoutParams.leftMargin;
                    number5 = marginLayoutParams.rightMargin;
                } else {
                    number6 = 0;
                    number5 = 0;
                }

                if (paddingLeft + number6 + childAt.getMeasuredWidth() > number - paddingRight2 && !this.isSingleLine()) {
                    paddingLeft = this.getPaddingLeft();
                    number2 = this.lineSpacing + paddingTop;
                    paddingTop = paddingLeft;
                } else {
                    paddingTop = paddingLeft;
                }

                int number7 = paddingTop + number6 + childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                paddingLeft = number4;
                if (number7 > number4) {
                    paddingLeft = number7;
                }

                number6 = paddingTop + number6 + number5 + childAt.getMeasuredWidth() + this.itemSpacing;
                number4 = paddingLeft;
                if (number3 == this.getChildCount() - 1) {
                    number4 = paddingLeft + number5;
                }

                paddingTop = number2 + measuredHeight;
                paddingLeft = number6;
            }
        }

        paddingRight = this.getPaddingRight();
        paddingBottom = this.getPaddingBottom();
        this.setMeasuredDimension(getMeasuredDimension(size, mode, number4 + paddingRight), getMeasuredDimension(size2, mode2, paddingTop + paddingBottom));
    }

    public void setItemSpacing(int itemSpacing) {
        this.itemSpacing = itemSpacing;
    }

    public void setLineSpacing(int lineSpacing) {
        this.lineSpacing = lineSpacing;
    }

    public void setSingleLine(boolean singleLine) {
        this.singleLine = singleLine;
    }
}
