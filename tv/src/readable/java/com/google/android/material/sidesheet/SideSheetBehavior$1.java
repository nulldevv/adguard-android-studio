package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.core.math.MathUtils;
import androidx.customview.widget.ViewDragHelper$Callback;

/** SideSheetBehavior.java */
class SideSheetBehavior$1 extends ViewDragHelper$Callback {
    final SideSheetBehavior this$0;

    public SideSheetBehavior$1(SideSheetBehavior this$0) {
        this.this$0 = this$0;
    }

    public int clampViewPositionHorizontal(View view, int number, int number2) {
        return MathUtils.clamp(number, this.this$0.getExpandedOffset(), SideSheetBehavior.access$600(this.this$0));
    }

    public int clampViewPositionVertical(View view, int number, int number2) {
        return view.getTop();
    }

    public int getViewHorizontalDragRange(View view) {
        return SideSheetBehavior.access$600(this.this$0);
    }

    public void onViewDragStateChanged(int number) {
        if (number == 1 && SideSheetBehavior.access$400(this.this$0)) {
            this.this$0.setStateInternal(1);
        }
    }

    public void onViewPositionChanged(View view, int number, int number2, int number3, int number4) {
        View coplanarSiblingView = this.this$0.getCoplanarSiblingView();
        if (coplanarSiblingView != null) {
            MarginLayoutParams marginLayoutParams = (MarginLayoutParams)coplanarSiblingView.getLayoutParams();
            if (marginLayoutParams != null) {
                SideSheetBehavior.access$200(this.this$0).updateCoplanarSiblingLayoutParams(marginLayoutParams, view.getLeft(), view.getRight());
                coplanarSiblingView.setLayoutParams(marginLayoutParams);
            }
        }

        SideSheetBehavior.access$300(this.this$0, view, number);
    }

    public void onViewReleased(View view, float amount, float amount2) {
        int number = SideSheetBehavior.access$200(this.this$0).calculateTargetStateOnViewReleased(view, amount, amount2);
        SideSheetBehavior sideSheetBehavior = this.this$0;
        SideSheetBehavior.access$500(sideSheetBehavior, view, number, sideSheetBehavior.shouldSkipSmoothAnimation());
    }

    public boolean tryCaptureView(View view, int number) {
        number = SideSheetBehavior.access$000(this.this$0);
        boolean flag = false;
        if (number == 1) {
            return false;
        } else {
            boolean flag2 = flag;
            if (SideSheetBehavior.access$100(this.this$0) != null) {
                flag2 = flag;
                if (SideSheetBehavior.access$100(this.this$0).get() == view) {
                    flag2 = true;
                }
            }

            return flag2;
        }
    }
}
