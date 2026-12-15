package lowered.androidx.drawerlayout.widget;

/** DrawerLayout.java (androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) */
public final class DrawerLayout$ViewDragCallback {
    public int mAbsGravity;
    /** Landroidx/customview/widget/ViewDragHelper; */
    public Object mDragger;
    /** Ljava/lang/Runnable; */
    public Object mPeekRunnable;
    /** Landroidx/drawerlayout/widget/DrawerLayout; */
    public Object this$0;

    /** <init>(Landroidx/drawerlayout/widget/DrawerLayout;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0 = arg1;
        ((api.androidx.customview.widget.ViewDragHelper$Callback) self).$init();
        arg1 = api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback$1.$allocate();
        ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback$1) arg1).$init(self);
        ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mPeekRunnable = arg1;
        ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mAbsGravity = arg2;
        return;
    }

    /** closeOtherDrawer()V */
    public static void closeOtherDrawer(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mAbsGravity;
                    i1 = 3;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i1 = 5;
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).findDrawerWithGravity(i1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o1).closeDrawer(o0);
                case 4:
                    return;
            }
        }
    }

    /** clampViewPositionHorizontal(Landroid/view/View;II)I */
    public static int clampViewPositionHorizontal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = 3;
                    arg3 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA3).checkDrawerViewAbsoluteGravity(arg1, i0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    iA1 = -iA1;
                    arg3 = 0;
                    oA3 = null;
                    arg2 = api.java.lang.Math.min(arg2, arg3);
                    iA1 = api.java.lang.Math.max(iA1, arg2);
                    return iA1;
                case 2:
                    oA3 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    arg3 = ((api.android.view.View) oA3).getWidth();
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    iA1 = arg3 - iA1;
                    arg2 = api.java.lang.Math.min(arg2, arg3);
                    iA1 = api.java.lang.Math.max(iA1, arg2);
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
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).isDrawerView(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** onEdgeDragStarted(II)V */
    public static void onEdgeDragStarted(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    arg1 = arg1 & i0;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = 3;
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA1).findDrawerWithGravity(i0);
                    block = 3; continue;
                case 2:
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = 5;
                    oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA1).findDrawerWithGravity(i0);
                case 3:
                    if (oA1 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).getDrawerLockMode(oA1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mDragger;
                    ((api.androidx.customview.widget.ViewDragHelper) o0).captureChildView(oA1, arg2);
                case 6:
                    return;
            }
        }
    }

    /** onEdgeLock(I)Z */
    public static int onEdgeLock(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** onEdgeTouched(II)V */
    public static void onEdgeTouched(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        long l0 = 0L;
        oA1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
        oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mPeekRunnable;
        l0 = 160L;
        ((api.android.view.View) oA1).postDelayed(oA2, l0);
        return;
    }

    /** onViewCaptured(Landroid/view/View;I)V */
    public static void onViewCaptured(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
        arg2 = 0;
        oA2 = null;
        ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) arg1).isPeeking = arg2;
        ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).closeOtherDrawer();
        return;
    }

    /** onViewDragStateChanged(I)V */
    public static void onViewDragStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
        o1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mDragger;
        o1 = ((api.androidx.customview.widget.ViewDragHelper) o1).getCapturedView();
        ((api.androidx.drawerlayout.widget.DrawerLayout) o0).updateDrawerState(arg1, o1);
        return;
    }

    /** onViewPositionChanged(Landroid/view/View;IIII)V */
    public static void onViewPositionChanged(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA2 = null, oA3 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.android.view.View) arg1).getWidth();
                    oA4 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    arg5 = 3;
                    arg4 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA4).checkDrawerViewAbsoluteGravity(arg1, arg5);
                    if (arg4 == 0) { block = 3; continue; }
                case 1:
                    arg2 = arg2 + arg3;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                case 2:
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg3));
                    block = 4; continue;
                case 3:
                    oA4 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    arg4 = ((api.android.view.View) oA4).getWidth();
                    arg4 = arg4 - arg2;
                    arg2 = Float.floatToRawIntBits((float) arg4);
                    block = 2; continue;
                case 4:
                    oA3 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) oA3).setDrawerViewOffset(arg1, Float.intBitsToFloat(arg2));
                    arg3 = 0;
                    oA3 = null;
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
                    if (arg2 != 0) { block = 6; continue; }
                case 5:
                    arg2 = 4;
                    block = 7; continue;
                case 6:
                    arg2 = 0;
                    oA2 = null;
                case 7:
                    ((api.android.view.View) arg1).setVisibility(arg2);
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    ((api.android.view.View) arg1).invalidate();
                    return;
            }
        }
    }

    /** onViewReleased(Landroid/view/View;FF)V */
    public static void onViewReleased(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, o3 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    bits3 = Float.floatToRawIntBits(((api.androidx.drawerlayout.widget.DrawerLayout) oA3).getDrawerViewOffset(arg1));
                    i0 = ((api.android.view.View) arg1).getWidth();
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i2 = 3;
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout) o1).checkDrawerViewAbsoluteGravity(arg1, i2);
                    i2 = 0x3f000000;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i3));
                    if (bits2 > 0) { block = 6; continue; }
                case 2:
                    if (bits2 != 0) { block = 5; continue; }
                case 3:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i2));
                    if (bits2 <= 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    bits2 = -i0;
                    block = 13; continue;
                case 6:
                    bits2 = 0;
                    oA2 = null;
                    block = 13; continue;
                case 7:
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i1 = ((api.android.view.View) o1).getWidth();
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i3));
                    if (i4 < 0) { block = 12; continue; }
                case 8:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i3));
                    if (bits2 != 0) { block = 11; continue; }
                case 9:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i2));
                    if (bits2 <= 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    bits2 = i1;
                    block = 13; continue;
                case 12:
                    i1 = i1 - i0;
                    block = 11; continue;
                case 13:
                    oA3 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mDragger;
                    iA1 = ((api.android.view.View) arg1).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) oA3).settleCapturedViewAt(bits2, iA1);
                    arg1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    ((api.android.view.View) arg1).invalidate();
                    return;
            }
        }
    }

    /** peekDrawer()V */
    public static void peekDrawer(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mDragger;
                    i0 = ((api.androidx.customview.widget.ViewDragHelper) o0).getEdgeSize();
                    i1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mAbsGravity;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 3;
                    if (i1 != i4) { block = 2; continue; }
                case 1:
                    i1 = i3;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o5 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    o4 = ((api.androidx.drawerlayout.widget.DrawerLayout) o5).findDrawerWithGravity(i4);
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    i2 = ((api.android.view.View) o4).getWidth();
                    i2 = -i2;
                case 6:
                    i2 = i2 + i0;
                    block = 8; continue;
                case 7:
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i4 = 5;
                    o4 = ((api.androidx.drawerlayout.widget.DrawerLayout) o2).findDrawerWithGravity(i4);
                    o2 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i2 = ((api.android.view.View) o2).getWidth();
                    i2 = i2 - i0;
                case 8:
                    if (o4 == null) { block = 15; continue; }
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i0 = ((api.android.view.View) o4).getLeft();
                    if (i0 < i2) { block = 13; continue; }
                case 11:
                    if (i1 != 0) { block = 15; continue; }
                case 12:
                    i0 = ((api.android.view.View) o4).getLeft();
                    if (i0 <= i2) { block = 15; continue; }
                case 13:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).getDrawerLockMode(o4);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.android.view.View) o4).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams.class);
                    o1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mDragger;
                    i5 = ((api.android.view.View) o4).getTop();
                    ((api.androidx.customview.widget.ViewDragHelper) o1).smoothSlideViewTo(o4, i2, i5);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$LayoutParams) o0).isPeeking = i3;
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    ((api.android.view.View) o0).invalidate();
                    ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).closeOtherDrawer();
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    ((api.androidx.drawerlayout.widget.DrawerLayout) o0).cancelChildViewTouch();
                case 15:
                    return;
            }
        }
    }

    /** removeCallbacks()V */
    public static void removeCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
        o1 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mPeekRunnable;
        ((api.android.view.View) o0).removeCallbacks(o1);
        return;
    }

    /** setDragger(Landroidx/customview/widget/ViewDragHelper;)V */
    public static void setDragger(Object self, Object arg1) throws Throwable {
        ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mDragger = arg1;
        return;
    }

    /** tryCaptureView(Landroid/view/View;I)Z */
    public static int tryCaptureView(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA2).isDrawerView(arg1);
                    if (arg2 == 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    i0 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).mAbsGravity;
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA2).checkDrawerViewAbsoluteGravity(arg1, i0);
                    if (arg2 == 0) { block = 4; continue; }
                case 2:
                    oA2 = ((api.androidx.drawerlayout.widget.DrawerLayout$ViewDragCallback) self).this$0;
                    iA1 = ((api.androidx.drawerlayout.widget.DrawerLayout) oA2).getDrawerLockMode(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }
}
