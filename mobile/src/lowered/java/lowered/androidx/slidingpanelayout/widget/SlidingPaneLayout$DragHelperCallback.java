package lowered.androidx.slidingpanelayout.widget;

/** androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback */
public final class SlidingPaneLayout$DragHelperCallback {
    /** Landroidx/slidingpanelayout/widget/SlidingPaneLayout; */
    public Object this$0;

    /** <init>(Landroidx/slidingpanelayout/widget/SlidingPaneLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0 = arg1;
        ((api.androidx.customview.widget.ViewDragHelper$Callback) self).$init();
        return;
    }

    /** isDraggable()Z */
    public static int isDraggable(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).mIsUnableToDrag;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).getLockMode();
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isOpen();
                    i1 = 1;
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).getLockMode();
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isOpen();
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).getLockMode();
                    i3 = 2;
                    if (i0 != i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i1;
            }
        }
    }

    /** clampViewPositionHorizontal(Landroid/view/View;II)I */
    public static int clampViewPositionHorizontal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).mSlideableView;
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    oA3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    arg3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA3).isLayoutRtlSupport();
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    arg3 = ((api.android.view.View) oA3).getWidth();
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                    iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
                    i0 = i0 + iA1;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).mSlideableView;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    i0 = i0 + iA1;
                    arg3 = arg3 - i0;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).mSlideRange;
                    iA1 = arg3 - iA1;
                    arg2 = api.java.lang.Math.min(arg2, arg3);
                    iA1 = api.java.lang.Math.max(arg2, iA1);
                    block = 3; continue;
                case 2:
                    oA3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    arg3 = ((api.android.view.View) oA3).getPaddingLeft();
                    iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
                    arg3 = arg3 + iA1;
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).mSlideRange;
                    iA1 = iA1 + arg3;
                    arg2 = api.java.lang.Math.max(arg2, arg3);
                    iA1 = api.java.lang.Math.min(arg2, iA1);
                case 3:
                    return iA1;
            }
        }
    }

    /** clampViewPositionVertical(Landroid/view/View;II)I */
    public static int clampViewPositionVertical(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.View) arg1).getTop();
        return iA1;
    }

    /** getViewHorizontalDragRange(Landroid/view/View;)I */
    public static int getViewHorizontalDragRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
        iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).mSlideRange;
        return iA1;
    }

    /** onEdgeDragStarted(II)V */
    public static void onEdgeDragStarted(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).isDraggable();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mDragHelper;
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mSlideableView;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).captureChildView(oA1, arg2);
                    return;
            }
        }
    }

    /** onEdgeTouched(II)V */
    public static void onEdgeTouched(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).isDraggable();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mDragHelper;
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mSlideableView;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).captureChildView(oA1, arg2);
                    return;
            }
        }
    }

    /** onViewCaptured(Landroid/view/View;I)V */
    public static void onViewCaptured(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).setAllChildrenVisible();
        return;
    }

    /** onViewDragStateChanged(I)V */
    public static void onViewDragStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mDragHelper;
                    arg1 = ((api.androidx.customview.widget.ViewDragHelper) oA1).getViewDragState();
                    if (arg1 != 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mSlideOffset);
                    i1 = 0x3f800000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mSlideableView;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).updateObscuredViewsVisibility(o0);
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mSlideableView;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).dispatchOnPanelClosed(o0);
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mPreservedOpenState = i0;
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mSlideableView;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).dispatchOnPanelOpened(o0);
                    oA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = 1;
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA1).mPreservedOpenState = i0;
                case 4:
                    return;
            }
        }
    }

    /** onViewPositionChanged(Landroid/view/View;IIII)V */
    public static void onViewPositionChanged(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) arg1).onPanelDragged(arg2);
        arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
        ((api.android.view.View) arg1).invalidate();
        return;
    }

    /** onViewReleased(Landroid/view/View;FF)V */
    public static void onViewReleased(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.android.view.View) arg1).getLayoutParams();
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isLayoutRtlSupport();
                    i1 = 0x3f000000;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                    bits3 = ((api.android.view.ViewGroup$MarginLayoutParams) oA3).rightMargin;
                    i0 = i0 + bits3;
                    bits3 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i2));
                    if (bits3 < 0) { block = 4; continue; }
                case 2:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i2));
                    if (bits2 != 0) { block = 5; continue; }
                case 3:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    bits2 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA2).mSlideOffset);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 <= 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    bits2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA2).mSlideRange;
                    i0 = i0 + bits2;
                case 5:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA2).mSlideableView;
                    bits2 = ((api.android.view.View) oA2).getWidth();
                    oA3 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    bits3 = ((api.android.view.View) oA3).getWidth();
                    bits3 = bits3 - i0;
                    bits3 = bits3 - bits2;
                    block = 10; continue;
                case 6:
                    o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    i0 = ((api.android.view.View) o0).getPaddingLeft();
                    bits3 = ((api.android.view.ViewGroup$MarginLayoutParams) oA3).leftMargin;
                    bits3 = bits3 + i0;
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i2));
                    if (bits2 > 0) { block = 9; continue; }
                case 7:
                    if (bits2 != 0) { block = 10; continue; }
                case 8:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    bits2 = Float.floatToRawIntBits(((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA2).mSlideOffset);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits2 <= 0) { block = 10; continue; }
                case 9:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    bits2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA2).mSlideRange;
                    bits3 = bits3 + bits2;
                case 10:
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    oA2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) oA2).mDragHelper;
                    iA1 = ((api.android.view.View) arg1).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) oA2).settleCapturedViewAt(bits3, iA1);
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).this$0;
                    ((api.android.view.View) arg1).invalidate();
                    return;
            }
        }
    }

    /** tryCaptureView(Landroid/view/View;I)Z */
    public static int tryCaptureView(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$DragHelperCallback) self).isDraggable();
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams.class);
                    iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams) arg1).slideable;
                    return iA1;
            }
        }
    }
}
