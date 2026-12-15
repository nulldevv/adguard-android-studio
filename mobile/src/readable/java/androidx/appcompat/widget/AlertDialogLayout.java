package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.appcompat.R.id;
import androidx.appcompat.widget.LinearLayoutCompat$LayoutParams;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

public class AlertDialogLayout extends LinearLayoutCompat {
    public AlertDialogLayout(Context context) {
        super(context);
    }

    public AlertDialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void forceUniformWidth(int number, int number2) {
        int number3 = MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 1073741824);

        for (int index = 0; index < number; index++) {
            View childAt = this.getChildAt(index);
            if (childAt.getVisibility() != 8) {
                LinearLayoutCompat$LayoutParams layoutParams = (LinearLayoutCompat$LayoutParams)childAt.getLayoutParams();
                if (layoutParams.width == -1) {
                    int number4 = layoutParams.height;
                    layoutParams.height = childAt.getMeasuredHeight();
                    this.measureChildWithMargins(childAt, number3, 0, number2, 0);
                    layoutParams.height = number4;
                }
            }
        }
    }

    private static int resolveMinimumHeight(View view) {
        int minimumHeight = ViewCompat.getMinimumHeight(view);
        if (minimumHeight > 0) {
            return minimumHeight;
        } else {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup)view;
                if (viewGroup.getChildCount() == 1) {
                    return resolveMinimumHeight(viewGroup.getChildAt(0));
                }
            }

            return 0;
        }
    }

    private void setChildFrame(View view, int number, int number2, int number3, int number4) {
        view.layout(number, number2, number3 + number, number4 + number2);
    }

    private boolean tryOnMeasure(int number, int number2) {
        int childCount = this.getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;

        for (int index = 0; index < childCount; index++) {
            View childAt = this.getChildAt(index);
            if (childAt.getVisibility() != 8) {
                int id2 = childAt.getId();
                if (id2 == id.topPanel) {
                    view = childAt;
                } else if (id2 == id.buttonPanel) {
                    view2 = childAt;
                } else {
                    if (id2 != id.contentPanel && id2 != id.customPanel) {
                        return false;
                    }

                    if (view3 != null) {
                        return false;
                    }

                    view3 = childAt;
                }
            }
        }

        int mode = MeasureSpec.getMode(number2);
        int size = MeasureSpec.getSize(number2);
        int mode2 = MeasureSpec.getMode(number);
        int paddingTop = this.getPaddingTop() + this.getPaddingBottom();
        int number3;
        if (view != null) {
            view.measure(number, 0);
            paddingTop += view.getMeasuredHeight();
            number3 = View.combineMeasuredStates(0, view.getMeasuredState());
        } else {
            number3 = 0;
        }

        int measuredHeight;
        int number4;
        if (view2 != null) {
            view2.measure(number, 0);
            number4 = resolveMinimumHeight(view2);
            measuredHeight = view2.getMeasuredHeight() - number4;
            paddingTop += number4;
            number3 = View.combineMeasuredStates(number3, view2.getMeasuredState());
        } else {
            number4 = 0;
            measuredHeight = 0;
        }

        int measuredHeight2;
        if (view3 != null) {
            int number5;
            if (mode == 0) {
                number5 = 0;
            } else {
                number5 = MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingTop), mode);
            }

            view3.measure(number, number5);
            measuredHeight2 = view3.getMeasuredHeight();
            paddingTop += measuredHeight2;
            number3 = View.combineMeasuredStates(number3, view3.getMeasuredState());
        } else {
            measuredHeight2 = 0;
        }

        int number6 = size - paddingTop;
        size = number3;
        int number7 = number6;
        int number8 = paddingTop;
        if (view2 != null) {
            measuredHeight = Math.min(number6, measuredHeight);
            size = number6;
            number8 = number4;
            if (measuredHeight > 0) {
                size = number6 - measuredHeight;
                number8 = number4 + measuredHeight;
            }

            view2.measure(number, MeasureSpec.makeMeasureSpec(number8, 1073741824));
            number8 = paddingTop - number4 + view2.getMeasuredHeight();
            number4 = View.combineMeasuredStates(number3, view2.getMeasuredState());
            number7 = size;
            size = number4;
        }

        number3 = size;
        number4 = number8;
        if (view3 != null) {
            number3 = size;
            number4 = number8;
            if (number7 > 0) {
                view3.measure(number, MeasureSpec.makeMeasureSpec(measuredHeight2 + number7, mode));
                number4 = number8 - measuredHeight2 + view3.getMeasuredHeight();
                number3 = View.combineMeasuredStates(size, view3.getMeasuredState());
            }
        }

        paddingTop = 0;
        size = 0;

        while (paddingTop < childCount) {
            View childAt2 = this.getChildAt(paddingTop);
            number8 = size;
            if (childAt2.getVisibility() != 8) {
                number8 = Math.max(size, childAt2.getMeasuredWidth());
            }

            paddingTop++;
            size = number8;
        }

        this.setMeasuredDimension(
            View.resolveSizeAndState(size + this.getPaddingLeft() + this.getPaddingRight(), number, number3), View.resolveSizeAndState(number4, number2, 0)
        );
        if (mode2 != 1073741824) {
            this.forceUniformWidth(childCount, number2);
        }

        return true;
    }

    public void onLayout(boolean flag, int measuredHeight, int intrinsicHeight, int number, int absoluteGravity) {
        int paddingLeft = this.getPaddingLeft();
        int number2 = number - measuredHeight;
        int paddingRight = this.getPaddingRight();
        int paddingRight2 = this.getPaddingRight();
        measuredHeight = this.getMeasuredHeight();
        int childCount = this.getChildCount();
        int gravity = this.getGravity();
        number = gravity & 112;
        if (number != 16) {
            if (number != 80) {
                measuredHeight = this.getPaddingTop();
            } else {
                measuredHeight = this.getPaddingTop() + absoluteGravity - intrinsicHeight - measuredHeight;
            }
        } else {
            measuredHeight = this.getPaddingTop() + (absoluteGravity - intrinsicHeight - measuredHeight) / 2;
        }

        Drawable dividerDrawable = this.getDividerDrawable();
        if (dividerDrawable == null) {
            intrinsicHeight = 0;
        } else {
            intrinsicHeight = dividerDrawable.getIntrinsicHeight();
        }

        number = 0;

        while (number < childCount) {
            View childAt = this.getChildAt(number);
            absoluteGravity = measuredHeight;
            if (childAt != null) {
                absoluteGravity = measuredHeight;
                if (childAt.getVisibility() != 8) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    LinearLayoutCompat$LayoutParams layoutParams = (LinearLayoutCompat$LayoutParams)childAt.getLayoutParams();
                    int number3 = layoutParams.gravity;
                    absoluteGravity = number3;
                    if (number3 < 0) {
                        absoluteGravity = gravity & 8388615;
                    }

                    label43: {
                        absoluteGravity = GravityCompat.getAbsoluteGravity(absoluteGravity, this.getLayoutDirection()) & 7;
                        if (absoluteGravity != 1) {
                            if (absoluteGravity != 5) {
                                absoluteGravity = layoutParams.leftMargin + paddingLeft;
                                break label43;
                            }

                            number3 = number2 - paddingRight - measuredWidth;
                            absoluteGravity = layoutParams.rightMargin;
                        } else {
                            number3 = (number2 - paddingLeft - paddingRight2 - measuredWidth) / 2 + paddingLeft + layoutParams.leftMargin;
                            absoluteGravity = layoutParams.rightMargin;
                        }

                        absoluteGravity = number3 - absoluteGravity;
                    }

                    number3 = measuredHeight;
                    if (this.hasDividerBeforeChildAt(number)) {
                        number3 = measuredHeight + intrinsicHeight;
                    }

                    measuredHeight = number3 + layoutParams.topMargin;
                    this.setChildFrame(childAt, absoluteGravity, measuredHeight, measuredWidth, measuredHeight2);
                    absoluteGravity = measuredHeight + measuredHeight2 + layoutParams.bottomMargin;
                }
            }

            number++;
            measuredHeight = absoluteGravity;
        }
    }

    public void onMeasure(int number, int number2) {
        if (!this.tryOnMeasure(number, number2)) {
            super.onMeasure(number, number2);
        }
    }
}
