package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.math.MathUtils;
import androidx.customview.widget.ViewDragHelper$Callback;
import java.lang.ref.WeakReference;

/** BottomSheetBehavior.java */
class BottomSheetBehavior$4 extends ViewDragHelper$Callback {
    final BottomSheetBehavior this$0;
    private long viewCapturedMillis;

    public BottomSheetBehavior$4(BottomSheetBehavior this$0) {
        this.this$0 = this$0;
    }

    private boolean releasedLow(View view) {
        int top = view.getTop();
        BottomSheetBehavior bottomSheetBehavior = this.this$0;
        boolean flag = top > (bottomSheetBehavior.parentHeight + bottomSheetBehavior.getExpandedOffset()) / 2;

        return flag;
    }

    public int clampViewPositionHorizontal(View view, int number, int number2) {
        return view.getLeft();
    }

    public int clampViewPositionVertical(View view, int number, int number2) {
        return MathUtils.clamp(number, this.this$0.getExpandedOffset(), this.getViewVerticalDragRange(view));
    }

    public int getViewVerticalDragRange(View view) {
        return BottomSheetBehavior.access$1600(this.this$0) ? this.this$0.parentHeight : this.this$0.collapsedOffset;
    }

    public void onViewDragStateChanged(int number) {
        if (number == 1 && BottomSheetBehavior.access$1300(this.this$0)) {
            this.this$0.setStateInternal(1);
        }
    }

    public void onViewPositionChanged(View view, int number, int number2, int number3, int number4) {
        this.this$0.dispatchOnSlide(number2);
    }

    public void onViewReleased(View view, float amount, float amount2) {
        byte octet;
        label78: {
            label77: {
                octet = 6;
                if (amount2 < 0.0F) {
                    if (BottomSheetBehavior.access$1400(this.this$0)) {
                        break label77;
                    }

                    int top = view.getTop();
                    long number = System.currentTimeMillis();
                    long viewCapturedMillis = this.viewCapturedMillis;
                    if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                        if (top > this.this$0.halfExpandedOffset) {
                            break label78;
                        }
                        break label77;
                    }

                    amount = top;
                    BottomSheetBehavior bottomSheetBehavior = this.this$0;
                    if (bottomSheetBehavior.shouldExpandOnUpwardDrag(number - viewCapturedMillis, amount * 100.0F / bottomSheetBehavior.parentHeight)) {
                        break label77;
                    }
                } else {
                    BottomSheetBehavior bottomSheetBehavior2 = this.this$0;
                    if (bottomSheetBehavior2.hideable && bottomSheetBehavior2.shouldHide(view, amount2)) {
                        if ((!(Math.abs(amount) < Math.abs(amount2)) || !(amount2 > BottomSheetBehavior.access$1500(this.this$0))) && !this.releasedLow(view)) {
                            if (!BottomSheetBehavior.access$1400(this.this$0)
                                && Math.abs(view.getTop() - this.this$0.getExpandedOffset()) >= Math.abs(view.getTop() - this.this$0.halfExpandedOffset)) {
                                break label78;
                            }
                            break label77;
                        }

                        octet = 5;
                        break label78;
                    }

                    if (amount2 == 0.0F || Math.abs(amount) > Math.abs(amount2)) {
                        int top2 = view.getTop();
                        if (BottomSheetBehavior.access$1400(this.this$0)) {
                            if (Math.abs(top2 - this.this$0.fitToContentsOffset) < Math.abs(top2 - this.this$0.collapsedOffset)) {
                                break label77;
                            }
                        } else {
                            bottomSheetBehavior2 = this.this$0;
                            int number2 = bottomSheetBehavior2.halfExpandedOffset;
                            if (top2 < number2) {
                                if (top2 < Math.abs(top2 - bottomSheetBehavior2.collapsedOffset)) {
                                    break label77;
                                }

                                if (!this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                                    break label78;
                                }
                            } else if (Math.abs(top2 - number2) < Math.abs(top2 - this.this$0.collapsedOffset)
                                && !this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                                break label78;
                            }
                        }
                    } else if (!BottomSheetBehavior.access$1400(this.this$0)) {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - this.this$0.halfExpandedOffset) < Math.abs(top3 - this.this$0.collapsedOffset)
                            && !this.this$0.shouldSkipHalfExpandedStateWhenDragging()) {
                            break label78;
                        }
                    }
                }

                octet = 4;
                break label78;
            }

            octet = 3;
        }

        BottomSheetBehavior bottomSheetBehavior3 = this.this$0;
        BottomSheetBehavior.access$100(bottomSheetBehavior3, view, octet, bottomSheetBehavior3.shouldSkipSmoothAnimation());
    }

    public boolean tryCaptureView(View view, int number) {
        BottomSheetBehavior bottomSheetBehavior = this.this$0;
        int number2 = bottomSheetBehavior.state;
        boolean flag = false;
        if (number2 == 1) {
            return false;
        } else if (bottomSheetBehavior.touchingScrollingChild) {
            return false;
        } else {
            if (number2 == 3 && bottomSheetBehavior.activePointerId == number) {
                WeakReference weakReference = bottomSheetBehavior.nestedScrollingChildRef;
                View view2;
                if (weakReference != null) {
                    view2 = (View)weakReference.get();
                } else {
                    view2 = null;
                }

                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }

            this.viewCapturedMillis = System.currentTimeMillis();
            WeakReference weakReference2 = this.this$0.viewRef;
            boolean flag2 = flag;
            if (weakReference2 != null) {
                flag2 = flag;
                if (weakReference2.get() == view) {
                    flag2 = true;
                }
            }

            return flag2;
        }
    }
}
