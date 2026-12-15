package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.customview.widget.ViewDragHelper;

final class RightSheetDelegate extends SheetDelegate {
    final SideSheetBehavior sheetBehavior;

    public RightSheetDelegate(SideSheetBehavior sheetBehavior) {
        this.sheetBehavior = sheetBehavior;
    }

    private boolean isReleasedCloseToOriginEdge(View view) {
        boolean flag = view.getLeft() > (this.getHiddenOffset() - this.getExpandedOffset()) / 2;

        return flag;
    }

    private boolean isSwipeSignificant(float amount, float amount2) {
        boolean flag = SheetUtils.isSwipeMostlyHorizontal(amount, amount2) && amount2 > this.sheetBehavior.getSignificantVelocityThreshold();

        return flag;
    }

    public int calculateInnerMargin(MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    public float calculateSlideOffset(int number) {
        float hiddenOffset = this.getHiddenOffset();
        float expandedOffset = this.getExpandedOffset();
        return (hiddenOffset - number) / (hiddenOffset - expandedOffset);
    }

    public int calculateTargetStateOnViewReleased(View view, float amount, float amount2) {
        byte octet = 3;
        if (!(amount < 0.0F)) {
            if (this.shouldHide(view, amount)) {
                if (!this.isSwipeSignificant(amount, amount2) && !this.isReleasedCloseToOriginEdge(view)) {
                    return octet;
                }
            } else if (amount == 0.0F || !SheetUtils.isSwipeMostlyHorizontal(amount, amount2)) {
                int left = view.getLeft();
                if (Math.abs(left - this.getExpandedOffset()) < Math.abs(left - this.getHiddenOffset())) {
                    return octet;
                }
            }

            octet = 5;
        }

        return octet;
    }

    public int getExpandedOffset() {
        return Math.max(0, this.getHiddenOffset() - this.sheetBehavior.getChildWidth() - this.sheetBehavior.getInnerMargin());
    }

    public int getHiddenOffset() {
        return this.sheetBehavior.getParentWidth();
    }

    public int getOuterEdge(View view) {
        return view.getLeft() - this.sheetBehavior.getInnerMargin();
    }

    public int getSheetEdge() {
        return 0;
    }

    public boolean isSettling(View view, int outerEdgeOffsetForState, boolean flag) {
        outerEdgeOffsetForState = this.sheetBehavior.getOuterEdgeOffsetForState(outerEdgeOffsetForState);
        ViewDragHelper viewDragHelper = this.sheetBehavior.getViewDragHelper();
        if (viewDragHelper == null || (flag ? !viewDragHelper.settleCapturedViewAt(outerEdgeOffsetForState, view.getTop()) : !viewDragHelper.smoothSlideViewTo(view, outerEdgeOffsetForState, view.getTop()))) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean shouldHide(View view, float amount) {
        boolean flag = Math.abs(view.getRight() + amount * this.sheetBehavior.getHideFriction()) > this.sheetBehavior.getHideThreshold();

        return flag;
    }

    public void updateCoplanarSiblingLayoutParams(MarginLayoutParams marginLayoutParams, int number, int parentWidth) {
        parentWidth = this.sheetBehavior.getParentWidth();
        if (number <= parentWidth) {
            marginLayoutParams.rightMargin = parentWidth - number;
        }
    }
}
