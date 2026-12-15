package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams;
import androidx.core.math.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior {
    private int overlayTop;
    final Rect tempRect1 = new Rect();
    final Rect tempRect2 = new Rect();
    private int verticalLayoutGap = 0;

    public HeaderScrollingViewBehavior() {
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static int resolveGravity(int number) {
        int number2 = number;
        if (number == 0) {
            number2 = 8388659;
        }

        return number2;
    }

    public abstract View findFirstDependency(List list);

    public final int getOverlapPixelsForOffset(View view) {
        int overlayTop = this.overlayTop;
        int overlayTop2 = 0;
        if (overlayTop != 0) {
            float overlapRatioForOffset = this.getOverlapRatioForOffset(view);
            overlayTop2 = this.overlayTop;
            overlayTop2 = MathUtils.clamp((int)(overlapRatioForOffset * overlayTop2), 0, overlayTop2);
        }

        return overlayTop2;
    }

    public float getOverlapRatioForOffset(View view) {
        return 1.0F;
    }

    public final int getOverlayTop() {
        return this.overlayTop;
    }

    public int getScrollRange(View view) {
        return view.getMeasuredHeight();
    }

    public final int getVerticalLayoutGap() {
        return this.verticalLayoutGap;
    }

    public void layoutChild(CoordinatorLayout coordinatorLayout, View view, int overlapPixelsForOffset) {
        View view2 = this.findFirstDependency(coordinatorLayout.getDependencies(view));
        if (view2 != null) {
            CoordinatorLayout$LayoutParams layoutParams = (CoordinatorLayout$LayoutParams)view.getLayoutParams();
            Rect tempRect1 = this.tempRect1;
            tempRect1.set(
                coordinatorLayout.getPaddingLeft() + layoutParams.leftMargin,
                view2.getBottom() + layoutParams.topMargin,
                coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight() - layoutParams.rightMargin,
                coordinatorLayout.getHeight() + view2.getBottom() - coordinatorLayout.getPaddingBottom() - layoutParams.bottomMargin
            );
            WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(view)) {
                tempRect1.left = tempRect1.left + lastWindowInsets.getSystemWindowInsetLeft();
                tempRect1.right = tempRect1.right - lastWindowInsets.getSystemWindowInsetRight();
            }

            Rect tempRect2 = this.tempRect2;
            GravityCompat.apply(resolveGravity(layoutParams.gravity), view.getMeasuredWidth(), view.getMeasuredHeight(), tempRect1, tempRect2, overlapPixelsForOffset);
            overlapPixelsForOffset = this.getOverlapPixelsForOffset(view2);
            view.layout(tempRect2.left, tempRect2.top - overlapPixelsForOffset, tempRect2.right, tempRect2.bottom - overlapPixelsForOffset);
            this.verticalLayoutGap = tempRect2.top - view2.getBottom();
        } else {
            super.layoutChild(coordinatorLayout, view, overlapPixelsForOffset);
            this.verticalLayoutGap = 0;
        }
    }

    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int number, int number2, int height, int number3) {
        int layoutParams = view.getLayoutParams().height;
        if (layoutParams == -1 || layoutParams == -2) {
            View view2 = this.findFirstDependency(coordinatorLayout.getDependencies(view));
            if (view2 != null) {
                int size = MeasureSpec.getSize(height);
                if (size > 0) {
                    height = size;
                    if (ViewCompat.getFitsSystemWindows(view2)) {
                        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
                        height = size;
                        if (lastWindowInsets != null) {
                            height = size + lastWindowInsets.getSystemWindowInsetTop() + lastWindowInsets.getSystemWindowInsetBottom();
                        }
                    }
                } else {
                    height = coordinatorLayout.getHeight();
                }

                height += this.getScrollRange(view2);
                size = view2.getMeasuredHeight();
                if (this.shouldHeaderOverlapScrollingChild()) {
                    view.setTranslationY(-size);
                } else {
                    view.setTranslationY(0.0F);
                    height -= size;
                }

                if (layoutParams == -1) {
                    size = 1073741824;
                } else {
                    size = Integer.MIN_VALUE;
                }

                coordinatorLayout.onMeasureChild(view, number, number2, MeasureSpec.makeMeasureSpec(height, size), number3);
                return true;
            }
        }

        return false;
    }

    public final void setOverlayTop(int overlayTop) {
        this.overlayTop = overlayTop;
    }

    public boolean shouldHeaderOverlapScrollingChild() {
        return false;
    }
}
