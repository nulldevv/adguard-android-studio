package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.ConstraintLayout$LayoutParams;
import androidx.constraintlayout.widget.ConstraintSet$Constraint;
import androidx.constraintlayout.widget.R.styleable;

public class Flow extends VirtualLayout {
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static final int HORIZONTAL = 0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    private static final String TAG = "Flow";
    public static final int VERTICAL = 1;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_NONE = 0;
    private androidx.constraintlayout.core.widgets.Flow mFlow;

    public Flow(Context context) {
        super(context);
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
    }

    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mFlow = new androidx.constraintlayout.core.widgets.Flow();
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_Layout);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.ConstraintLayout_Layout_android_orientation) {
                    this.mFlow.setOrientation(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_padding) {
                    this.mFlow.setPadding(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.mFlow.setPaddingStart(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.mFlow.setPaddingEnd(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.mFlow.setPaddingLeft(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.mFlow.setPaddingTop(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.mFlow.setPaddingRight(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.mFlow.setPaddingBottom(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.mFlow.setWrapMode(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.mFlow.setHorizontalStyle(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.mFlow.setVerticalStyle(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.mFlow.setFirstHorizontalStyle(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.mFlow.setLastHorizontalStyle(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.mFlow.setFirstVerticalStyle(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.mFlow.setLastVerticalStyle(context.getInt(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.mFlow.setHorizontalBias(context.getFloat(index2, 0.5F));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.mFlow.setFirstHorizontalBias(context.getFloat(index2, 0.5F));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.mFlow.setLastHorizontalBias(context.getFloat(index2, 0.5F));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.mFlow.setFirstVerticalBias(context.getFloat(index2, 0.5F));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.mFlow.setLastVerticalBias(context.getFloat(index2, 0.5F));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.mFlow.setVerticalBias(context.getFloat(index2, 0.5F));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.mFlow.setHorizontalAlign(context.getInt(index2, 2));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.mFlow.setVerticalAlign(context.getInt(index2, 2));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.mFlow.setHorizontalGap(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.mFlow.setVerticalGap(context.getDimensionPixelSize(index2, 0));
                } else if (index2 == styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.mFlow.setMaxElementsWrap(context.getInt(index2, -1));
                }
            }

            context.recycle();
        }

        super.mHelperWidget = this.mFlow;
        this.validateParams();
    }

    public void loadParameters(ConstraintSet$Constraint constraint, HelperWidget helperWidget, ConstraintLayout$LayoutParams layoutParams, SparseArray sparseArray) {
        super.loadParameters(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.core.widgets.Flow) {
            androidx.constraintlayout.core.widgets.Flow flow = (androidx.constraintlayout.core.widgets.Flow)helperWidget;
            int number = layoutParams.orientation;
            if (number != -1) {
                flow.setOrientation(number);
            }
        }
    }

    public void onMeasure(int number, int number2) {
        this.onMeasure(this.mFlow, number, number2);
    }

    public void onMeasure(androidx.constraintlayout.core.widgets.VirtualLayout virtualLayout, int size, int size2) {
        int mode = MeasureSpec.getMode(size);
        size = MeasureSpec.getSize(size);
        int mode2 = MeasureSpec.getMode(size2);
        size2 = MeasureSpec.getSize(size2);
        if (virtualLayout != null) {
            virtualLayout.measure(mode, size, mode2, size2);
            this.setMeasuredDimension(virtualLayout.getMeasuredWidth(), virtualLayout.getMeasuredHeight());
        } else {
            this.setMeasuredDimension(0, 0);
        }
    }

    public void resolveRtl(ConstraintWidget constraintWidget, boolean flag) {
        this.mFlow.applyRtl(flag);
    }

    public void setFirstHorizontalBias(float amount) {
        this.mFlow.setFirstHorizontalBias(amount);
        this.requestLayout();
    }

    public void setFirstHorizontalStyle(int number) {
        this.mFlow.setFirstHorizontalStyle(number);
        this.requestLayout();
    }

    public void setFirstVerticalBias(float amount) {
        this.mFlow.setFirstVerticalBias(amount);
        this.requestLayout();
    }

    public void setFirstVerticalStyle(int number) {
        this.mFlow.setFirstVerticalStyle(number);
        this.requestLayout();
    }

    public void setHorizontalAlign(int number) {
        this.mFlow.setHorizontalAlign(number);
        this.requestLayout();
    }

    public void setHorizontalBias(float amount) {
        this.mFlow.setHorizontalBias(amount);
        this.requestLayout();
    }

    public void setHorizontalGap(int number) {
        this.mFlow.setHorizontalGap(number);
        this.requestLayout();
    }

    public void setHorizontalStyle(int number) {
        this.mFlow.setHorizontalStyle(number);
        this.requestLayout();
    }

    public void setMaxElementsWrap(int number) {
        this.mFlow.setMaxElementsWrap(number);
        this.requestLayout();
    }

    public void setOrientation(int number) {
        this.mFlow.setOrientation(number);
        this.requestLayout();
    }

    public void setPadding(int number) {
        this.mFlow.setPadding(number);
        this.requestLayout();
    }

    public void setPaddingBottom(int number) {
        this.mFlow.setPaddingBottom(number);
        this.requestLayout();
    }

    public void setPaddingLeft(int number) {
        this.mFlow.setPaddingLeft(number);
        this.requestLayout();
    }

    public void setPaddingRight(int number) {
        this.mFlow.setPaddingRight(number);
        this.requestLayout();
    }

    public void setPaddingTop(int number) {
        this.mFlow.setPaddingTop(number);
        this.requestLayout();
    }

    public void setVerticalAlign(int number) {
        this.mFlow.setVerticalAlign(number);
        this.requestLayout();
    }

    public void setVerticalBias(float amount) {
        this.mFlow.setVerticalBias(amount);
        this.requestLayout();
    }

    public void setVerticalGap(int number) {
        this.mFlow.setVerticalGap(number);
        this.requestLayout();
    }

    public void setVerticalStyle(int number) {
        this.mFlow.setVerticalStyle(number);
        this.requestLayout();
    }

    public void setWrapMode(int number) {
        this.mFlow.setWrapMode(number);
        this.requestLayout();
    }
}
