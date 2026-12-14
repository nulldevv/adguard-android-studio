package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.LinearSnapHelper */
public final class LinearSnapHelper {
    public static final float INVALID_DISTANCE = 0x1.0000000000000p+0f;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mHorizontalHelper;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mVerticalHelper;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.recyclerview.widget.SnapHelper) self).$init();
        return;
    }

    /** computeDistancePerChild(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroidx/recyclerview/widget/OrientationHelper;)F */
    public static float computeDistancePerChild(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getChildCount();
                    i1 = 0x3f800000;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i1);
                case 2:
                    i2 = 0;
                    o2 = null;
                    i3 = 0x7fffffff;
                    i4 = -2147483648;
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                    i5 = i4;
                    i4 = i3;
                    o3 = o2;
                case 3:
                    if (i6 >= i0) { block = 11; continue; }
                case 4:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getChildAt(i6);
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getPosition(o7);
                    i9 = -1;
                    if (i8 != i9) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    if (i8 >= i4) { block = 8; continue; }
                case 7:
                    o2 = o7;
                    i4 = i8;
                case 8:
                    if (i8 <= i5) { block = 10; continue; }
                case 9:
                    o3 = o7;
                    i5 = i8;
                case 10:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 11:
                    if (o2 == null) { block = 17; continue; }
                case 12:
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    block = 17; continue;
                case 14:
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedStart(o2);
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedStart(o3);
                    iA1 = api.java.lang.Math.min(iA1, i0);
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedEnd(o2);
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedEnd(o3);
                    iA2 = api.java.lang.Math.max(i0, iA2);
                    iA2 = iA2 - iA1;
                    if (iA2 != 0) { block = 16; continue; }
                case 15:
                    return Float.intBitsToFloat(i1);
                case 16:
                    iA1 = Float.floatToRawIntBits((float) iA2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    i5 = i5 - i4;
                    i5 = i5 + 1;
                    iA2 = Float.floatToRawIntBits((float) i5);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
                    return Float.intBitsToFloat(iA1);
                case 17:
                    return Float.intBitsToFloat(i1);
            }
        }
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

    /** estimateNextPositionDiffForFling(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;Landroidx/recyclerview/widget/OrientationHelper;II)I */
    public static int estimateNextPositionDiffForFling(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.recyclerview.widget.SnapHelper) self).calculateScrollDistance(arg3, arg4);
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.LinearSnapHelper) self).computeDistancePerChild(arg1, arg2));
                    iA2 = 0;
                    arg2 = null;
                    iA2 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2));
                    arg4 = 0;
                    oA4 = null;
                    if (iA2 > 0) { block = 2; continue; }
                case 1:
                    return arg4;
                case 2:
                    iA2 = ((int[]) oA3)[arg4];
                    iA2 = api.java.lang.Math.abs(iA2);
                    i0 = 1;
                    i1 = ((int[]) oA3)[i0];
                    i1 = api.java.lang.Math.abs(i1);
                    if (iA2 <= i1) { block = 4; continue; }
                case 3:
                    iA2 = ((int[]) oA3)[arg4];
                    block = 5; continue;
                case 4:
                    iA2 = ((int[]) oA3)[i0];
                case 5:
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(iA1));
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA2));
                    return iA1;
            }
        }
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
                    o0 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).mHorizontalHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).mLayoutManager;
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.recyclerview.widget.OrientationHelper.createHorizontalHelper(arg1);
                    ((api.androidx.recyclerview.widget.LinearSnapHelper) self).mHorizontalHelper = arg1;
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).mHorizontalHelper;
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
                    o0 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).mVerticalHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).mLayoutManager;
                    if (o0 == arg1) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.recyclerview.widget.OrientationHelper.createVerticalHelper(arg1);
                    ((api.androidx.recyclerview.widget.LinearSnapHelper) self).mVerticalHelper = arg1;
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).mVerticalHelper;
                    return arg1;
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
                    o1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).getHorizontalHelper(arg1);
                    i1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).distanceToCenter(arg1, arg2, o1);
                    ((int[]) o0)[i2] = i1;
                    block = 3; continue;
                case 2:
                    ((int[]) o0)[i2] = i2;
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollVertically();
                    i3 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).getVerticalHelper(arg1);
                    iA1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).distanceToCenter(arg1, arg2, o1);
                    ((int[]) o0)[i3] = iA1;
                    block = 6; continue;
                case 5:
                    ((int[]) o0)[i3] = i2;
                case 6:
                    return o0;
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
                    o0 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).getVerticalHelper(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).findCenterView(arg1, o0);
                    return arg1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollHorizontally();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).getHorizontalHelper(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).findCenterView(arg1, o0);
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
        Object o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider ? 1 : 0);
                    i1 = -1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getItemCount();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).findSnapView(arg1);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getPosition(o2);
                    if (i2 != i1) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider.class);
                    i4 = i0 + -1;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$ScrollVectorProvider) o3).computeScrollVectorForPosition(i4);
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollHorizontally();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    if (i5 == 0) { block = 13; continue; }
                case 11:
                    o5 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).getHorizontalHelper(arg1);
                    arg2 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).estimateNextPositionDiffForFling(arg1, o5, arg2, i7);
                    i5 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).x);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i5 >= 0) { block = 14; continue; }
                case 12:
                    arg2 = -arg2;
                    block = 14; continue;
                case 13:
                    arg2 = i7;
                case 14:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollVertically();
                    if (i5 == 0) { block = 17; continue; }
                case 15:
                    o5 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).getVerticalHelper(arg1);
                    arg3 = ((api.androidx.recyclerview.widget.LinearSnapHelper) self).estimateNextPositionDiffForFling(arg1, o5, i7, arg3);
                    i3 = Float.floatToRawIntBits(((api.android.graphics.PointF) o3).y);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6));
                    if (i3 >= 0) { block = 18; continue; }
                case 16:
                    arg3 = -arg3;
                    block = 18; continue;
                case 17:
                    arg3 = i7;
                case 18:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).canScrollVertically();
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg2 = arg3;
                case 20:
                    if (arg2 != 0) { block = 22; continue; }
                case 21:
                    return i1;
                case 22:
                    i2 = i2 + arg2;
                    if (i2 >= 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i7 = i2;
                case 25:
                    if (i7 < i0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    i4 = i7;
                case 28:
                    return i4;
            }
        }
    }
}
