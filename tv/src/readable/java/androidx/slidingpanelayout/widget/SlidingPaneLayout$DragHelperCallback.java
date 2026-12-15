package androidx.slidingpanelayout.widget;

import android.view.View;
import androidx.customview.widget.ViewDragHelper$Callback;
import androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams;

/** SlidingPaneLayout.java */
class SlidingPaneLayout$DragHelperCallback extends ViewDragHelper$Callback {
    final SlidingPaneLayout this$0;

    public SlidingPaneLayout$DragHelperCallback(SlidingPaneLayout this$0) {
        this.this$0 = this$0;
    }

    private boolean isDraggable() {
        SlidingPaneLayout slidingPaneLayout = this.this$0;
        if (slidingPaneLayout.mIsUnableToDrag) {
            return false;
        } else if (slidingPaneLayout.getLockMode() == 3) {
            return false;
        } else {
            return this.this$0.isOpen() && this.this$0.getLockMode() == 1 ? false : this.this$0.isOpen() || this.this$0.getLockMode() != 2;
        }
    }

    public int clampViewPositionHorizontal(View view, int number, int width) {
        SlidingPaneLayout$LayoutParams layoutParams = (SlidingPaneLayout$LayoutParams)this.this$0.mSlideableView.getLayoutParams();
        if (this.this$0.isLayoutRtlSupport()) {
            width = this.this$0.getWidth() - (this.this$0.getPaddingRight() + layoutParams.rightMargin + this.this$0.mSlideableView.getWidth());
            int number2 = this.this$0.mSlideRange;
            number = Math.max(Math.min(number, width), width - number2);
        } else {
            int paddingLeft = this.this$0.getPaddingLeft() + layoutParams.leftMargin;
            width = this.this$0.mSlideRange;
            number = Math.min(Math.max(number, paddingLeft), width + paddingLeft);
        }

        return number;
    }

    public int clampViewPositionVertical(View view, int number, int number2) {
        return view.getTop();
    }

    public int getViewHorizontalDragRange(View view) {
        return this.this$0.mSlideRange;
    }

    public void onEdgeDragStarted(int number, int number2) {
        if (this.isDraggable()) {
            SlidingPaneLayout slidingPaneLayout = this.this$0;
            slidingPaneLayout.mDragHelper.captureChildView(slidingPaneLayout.mSlideableView, number2);
        }
    }

    public void onEdgeTouched(int number, int number2) {
        if (this.isDraggable()) {
            SlidingPaneLayout slidingPaneLayout = this.this$0;
            slidingPaneLayout.mDragHelper.captureChildView(slidingPaneLayout.mSlideableView, number2);
        }
    }

    public void onViewCaptured(View view, int number) {
        this.this$0.setAllChildrenVisible();
    }

    public void onViewDragStateChanged(int number) {
        if (this.this$0.mDragHelper.getViewDragState() == 0) {
            SlidingPaneLayout slidingPaneLayout = this.this$0;
            if (slidingPaneLayout.mSlideOffset == 1.0F) {
                slidingPaneLayout.updateObscuredViewsVisibility(slidingPaneLayout.mSlideableView);
                slidingPaneLayout = this.this$0;
                slidingPaneLayout.dispatchOnPanelClosed(slidingPaneLayout.mSlideableView);
                this.this$0.mPreservedOpenState = false;
            } else {
                slidingPaneLayout.dispatchOnPanelOpened(slidingPaneLayout.mSlideableView);
                this.this$0.mPreservedOpenState = true;
            }
        }
    }

    public void onViewPositionChanged(View view, int number, int number2, int number3, int number4) {
        this.this$0.onPanelDragged(number);
        this.this$0.invalidate();
    }

    public void onViewReleased(View view, float amount, float amount2) {
        SlidingPaneLayout$LayoutParams layoutParams = (SlidingPaneLayout$LayoutParams)view.getLayoutParams();
        int width;
        if (this.this$0.isLayoutRtlSupport()) {
            label26: {
                int paddingRight = this.this$0.getPaddingRight() + layoutParams.rightMargin;
                if (!(amount < 0.0F)) {
                    width = paddingRight;
                    if (amount != 0.0F) {
                        break label26;
                    }

                    width = paddingRight;
                    if (!(this.this$0.mSlideOffset > 0.5F)) {
                        break label26;
                    }
                }

                width = paddingRight + this.this$0.mSlideRange;
            }

            int width2 = this.this$0.mSlideableView.getWidth();
            width = this.this$0.getWidth() - width - width2;
        } else {
            label20: {
                width = this.this$0.getPaddingLeft();
                int number = layoutParams.leftMargin + width;
                float amount3;
                int number2 = (amount3 = amount - 0.0F) == 0.0F ? 0 : (amount3 < 0.0F ? -1 : 1);
                if (number2 <= 0) {
                    width = number;
                    if (number2 != 0) {
                        break label20;
                    }

                    width = number;
                    if (!(this.this$0.mSlideOffset > 0.5F)) {
                        break label20;
                    }
                }

                width = number + this.this$0.mSlideRange;
            }
        }

        this.this$0.mDragHelper.settleCapturedViewAt(width, view.getTop());
        this.this$0.invalidate();
    }

    public boolean tryCaptureView(View view, int number) {
        return !this.isDraggable() ? false : ((SlidingPaneLayout$LayoutParams)view.getLayoutParams()).slideable;
    }
}
