package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat;
import com.google.android.material.R.styleable;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;
import java.util.List;

/** AppBarLayout.java */
public class AppBarLayout$ScrollingViewBehavior extends HeaderScrollingViewBehavior {
    public AppBarLayout$ScrollingViewBehavior() {
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.ScrollingViewBehavior_Layout);
        this.setOverlayTop(typedArray.getDimensionPixelSize(styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
        typedArray.recycle();
    }

    private static int getAppBarLayoutOffset(AppBarLayout appBarLayout) {
        CoordinatorLayout$Behavior behavior = ((CoordinatorLayout$LayoutParams)appBarLayout.getLayoutParams()).getBehavior();
        return behavior instanceof AppBarLayout$BaseBehavior ? ((AppBarLayout$BaseBehavior)behavior).getTopBottomOffsetForScrollingSibling() : 0;
    }

    private void offsetChildAsNeeded(View view, View view2) {
        CoordinatorLayout$Behavior behavior = ((CoordinatorLayout$LayoutParams)view2.getLayoutParams()).getBehavior();
        if (behavior instanceof AppBarLayout$BaseBehavior) {
            AppBarLayout$BaseBehavior baseBehavior = (AppBarLayout$BaseBehavior)behavior;
            ViewCompat.offsetTopAndBottom(
                view, view2.getBottom() - view.getTop() + AppBarLayout$BaseBehavior.access$100(baseBehavior) + this.getVerticalLayoutGap() - this.getOverlapPixelsForOffset(view2)
            );
        }
    }

    private void updateLiftedStateIfNeeded(View view, View view2) {
        if (view2 instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout)view2;
            if (appBarLayout.isLiftOnScroll()) {
                appBarLayout.setLiftedState(appBarLayout.shouldLift(view));
            }
        }
    }

    public AppBarLayout findFirstDependency(List list) {
        int number = list.size();

        for (int index = 0; index < number; index++) {
            View view = (View)list.get(index);
            if (view instanceof AppBarLayout) {
                return (AppBarLayout)view;
            }
        }

        return null;
    }

    public int getLeftAndRightOffset() {
        return super.getLeftAndRightOffset();
    }

    public float getOverlapRatioForOffset(View view) {
        if (view instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout)view;
            int totalScrollRange = appBarLayout.getTotalScrollRange();
            int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
            int number = getAppBarLayoutOffset(appBarLayout);
            if (downNestedPreScrollRange != 0 && totalScrollRange + number <= downNestedPreScrollRange) {
                return 0.0F;
            }

            downNestedPreScrollRange = totalScrollRange - downNestedPreScrollRange;
            if (downNestedPreScrollRange != 0) {
                return (float)number / downNestedPreScrollRange + 1.0F;
            }
        }

        return 0.0F;
    }

    public int getScrollRange(View view) {
        return view instanceof AppBarLayout ? ((AppBarLayout)view).getTotalScrollRange() : super.getScrollRange(view);
    }

    public int getTopAndBottomOffset() {
        return super.getTopAndBottomOffset();
    }

    public boolean isHorizontalOffsetEnabled() {
        return super.isHorizontalOffsetEnabled();
    }

    public boolean isVerticalOffsetEnabled() {
        return super.isVerticalOffsetEnabled();
    }

    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof AppBarLayout;
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        this.offsetChildAsNeeded(view, view2);
        this.updateLiftedStateIfNeeded(view, view2);
        return false;
    }

    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view2 instanceof AppBarLayout) {
            ViewCompat.removeAccessibilityAction(coordinatorLayout, AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD.getId());
            ViewCompat.removeAccessibilityAction(coordinatorLayout, AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD.getId());
            ViewCompat.setAccessibilityDelegate(coordinatorLayout, null);
        }
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int number) {
        return super.onLayoutChild(coordinatorLayout, view, number);
    }

    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int number, int number2, int number3, int number4) {
        return super.onMeasureChild(coordinatorLayout, view, number, number2, number3, number4);
    }

    public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean flag) {
        AppBarLayout appBarLayout = this.findFirstDependency(coordinatorLayout.getDependencies(view));
        if (appBarLayout != null) {
            rect = new Rect(rect);
            rect.offset(view.getLeft(), view.getTop());
            Rect rect2 = super.tempRect1;
            rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
            if (!rect2.contains(rect)) {
                appBarLayout.setExpanded(false, flag ^ true);
                return true;
            }
        }

        return false;
    }

    public void setHorizontalOffsetEnabled(boolean flag) {
        super.setHorizontalOffsetEnabled(flag);
    }

    public boolean setLeftAndRightOffset(int number) {
        return super.setLeftAndRightOffset(number);
    }

    public boolean setTopAndBottomOffset(int number) {
        return super.setTopAndBottomOffset(number);
    }

    public void setVerticalOffsetEnabled(boolean flag) {
        super.setVerticalOffsetEnabled(flag);
    }
}
