package lowered.androidx.recyclerview.widget;

/** PagerSnapHelper.java (androidx.recyclerview.widget.PagerSnapHelper) */
public final class PagerSnapHelper {
    public static final int MAX_SCROLL_ON_FLING_DURATION = 100;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mHorizontalHelper;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mVerticalHelper;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.recyclerview.widget.SnapHelper) self).$init();
        return;
    }

    /** distanceToCenter(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;Landroidx/recyclerview/widget/OrientationHelper;)I */
    public static int distanceToCenter(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0, iA3 = 0;
        iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg3).getDecoratedStart(arg2);
        iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg3).getDecoratedMeasurement(arg2);
        iA2 = iA2 / 2;
        iA1 = iA1 + iA2;
        iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg3).getStartAfterPadding();
        iA3 = ((api.androidx.recyclerview.widget.OrientationHelper) arg3).getTotalSpace();
        iA3 = iA3 / 2;
        iA2 = iA2 + iA3;
        iA1 = iA1 - iA2;
        return iA1;
    }

    /** findCenterView(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroidx/recyclerview/widget/OrientationHelper;)Landroid/view/View; */
    public static Object findCenterView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getStartAfterPadding();
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getTotalSpace();
                    i3 = i3 / 2;
                    i2 = i2 + i3;
                    i3 = 0x7fffffff;
                    i4 = 0;
                    o4 = null;
                case 3:
                    if (i4 >= i0) { block = 7; continue; }
                case 4:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getChildAt(i4);
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedStart(o5);
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedMeasurement(o5);
                    i7 = i7 / 2;
                    i6 = i6 + i7;
                    i6 = i6 - i2;
                    i6 = api.java.lang.Math.abs(i6);
                    if (i6 >= i3) { block = 6; continue; }
                case 5:
                    o1 = o5;
                    i3 = i6;
                case 6:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** getHorizontalHelper(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/OrientationHelper; */
    public static Object getHorizontalHelper(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).mHorizontalHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).mLayoutManager;
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper(arg1);
                    ((api.androidx.recyclerview.widget.PagerSnapHelper) self).mHorizontalHelper = arg1;
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).mHorizontalHelper;
                    return arg1;
            }
        }
    }

    /** getOrientationHelper(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/OrientationHelper; */
    public static Object getOrientationHelper(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollVertically();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getVerticalHelper(arg1);
                    return arg1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollHorizontally();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getHorizontalHelper(arg1);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getVerticalHelper(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/OrientationHelper; */
    public static Object getVerticalHelper(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).mVerticalHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).mLayoutManager;
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.recyclerview.widget.OrientationHelper.createVerticalHelper(arg1);
                    ((api.androidx.recyclerview.widget.PagerSnapHelper) self).mVerticalHelper = arg1;
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).mVerticalHelper;
                    return arg1;
            }
        }
    }

    /** isForwardFling(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)Z */
    public static int isForwardFling(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollHorizontally();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 == 0) { block = 4; continue; }
                case 1:
                    if (arg2 <= 0) { block = 3; continue; }
                case 2:
                    i0 = i1;
                case 3:
                    return i0;
                case 4:
                    if (arg3 <= 0) { block = 6; continue; }
                case 5:
                    i0 = i1;
                case 6:
                    return i0;
            }
        }
    }

    /** isReverseLayout(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Z */
    public static int isReverseLayout(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getItemCount();
                    i1 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.class);
                    i1 = 1;
                    i0 = i0 - i1;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) arg1).computeScrollVectorForPosition(i0);
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).x);
                    i3 = 0;
                    o3 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.PointF) arg1).y);
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i3));
                    if (iA1 >= 0) { block = 5; continue; }
                case 4:
                    i2 = i1;
                case 5:
                    return i2;
            }
        }
    }

    /** calculateDistanceToFinalSnap(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroid/view/View;)[I */
    public static Object calculateDistanceToFinalSnap(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new int[i0];
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollHorizontally();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getHorizontalHelper(arg1);
                    i1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).distanceToCenter(arg1, arg2, o1);
                    ((int[]) o0)[i2] = i1;
                    block = 3; continue;
                case 2:
                    ((int[]) o0)[i2] = i2;
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollVertically();
                    i3 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getVerticalHelper(arg1);
                    iA1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).distanceToCenter(arg1, arg2, o1);
                    ((int[]) o0)[i3] = iA1;
                    block = 6; continue;
                case 5:
                    ((int[]) o0)[i3] = i2;
                case 6:
                    return o0;
            }
        }
    }

    /** createSnapScroller(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroidx/recyclerview/widget/LinearSmoothScroller; */
    public static Object createSnapScroller(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider ? 1 : 0);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = api.androidx.recyclerview.widget.PagerSnapHelper$1.$allocate();
                    o0 = ((api.androidx.recyclerview.widget.SnapHelper) self).mRecyclerView;
                    o0 = ((api.android.view.View) o0).getContext();
                    ((api.androidx.recyclerview.widget.PagerSnapHelper$1) arg1).$init(self, o0);
                    return arg1;
            }
        }
    }

    /** findSnapView(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View; */
    public static Object findSnapView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollVertically();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getVerticalHelper(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).findCenterView(arg1, o0);
                    return arg1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollHorizontally();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getHorizontalHelper(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).findCenterView(arg1, o0);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findTargetSnapPosition(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;II)I */
    public static int findTargetSnapPosition(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getItemCount();
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).getOrientationHelper(arg1);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getChildCount();
                    i4 = 0;
                    o4 = null;
                    i5 = -2147483648;
                    i6 = 0x7fffffff;
                    i7 = 0;
                    o7 = null;
                    i8 = i7;
                    i7 = i6;
                    i6 = i5;
                    o5 = o4;
                case 5:
                    if (i8 >= i3) { block = 15; continue; }
                case 6:
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getChildAt(i8);
                    if (o9 != null) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    i10 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).distanceToCenter(arg1, o9, o2);
                    if (i10 > 0) { block = 11; continue; }
                case 9:
                    if (i10 <= i6) { block = 11; continue; }
                case 10:
                    o5 = o9;
                    i6 = i10;
                case 11:
                    if (i10 < 0) { block = 14; continue; }
                case 12:
                    if (i10 >= i7) { block = 14; continue; }
                case 13:
                    o4 = o9;
                    i7 = i10;
                case 14:
                    i8 = i8 + 1;
                    block = 5; continue;
                case 15:
                    arg2 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).isForwardFling(arg1, arg2, arg3);
                    if (arg2 == 0) { block = 18; continue; }
                case 16:
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getPosition(o4);
                    return iA1;
                case 18:
                    if (arg2 != 0) { block = 21; continue; }
                case 19:
                    if (o5 == null) { block = 21; continue; }
                case 20:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getPosition(o5);
                    return iA1;
                case 21:
                    if (arg2 == 0) { block = 23; continue; }
                case 22:
                    o4 = o5;
                case 23:
                    if (o4 != null) { block = 25; continue; }
                case 24:
                    return i1;
                case 25:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getPosition(o4);
                    iA1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).isReverseLayout(arg1);
                    if (iA1 != arg2) { block = 27; continue; }
                case 26:
                    iA1 = i1;
                    block = 28; continue;
                case 27:
                    iA1 = 1;
                case 28:
                    arg3 = arg3 + iA1;
                    if (arg3 < 0) { block = 32; continue; }
                case 29:
                    if (arg3 < i0) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    return arg3;
                case 32:
                    return i1;
            }
        }
    }
}
