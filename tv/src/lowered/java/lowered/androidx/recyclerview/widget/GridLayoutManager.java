package lowered.androidx.recyclerview.widget;

/** GridLayoutManager.java (androidx.recyclerview.widget.GridLayoutManager) */
public final class GridLayoutManager {
    public static final boolean DEBUG = false;
    public static final int DEFAULT_SPAN_COUNT = -1;
    public static final String TAG = "GridLayoutManager";
    /** [I */
    public int[] mCachedBorders;
    /** Landroid/graphics/Rect; */
    public Object mDecorInsets;
    public boolean mPendingSpanCountChange;
    /** Landroid/util/SparseIntArray; */
    public Object mPreLayoutSpanIndexCache;
    /** Landroid/util/SparseIntArray; */
    public Object mPreLayoutSpanSizeCache;
    /** [Landroid/view/View; */
    public Object[] mSet;
    public int mSpanCount;
    /** Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup; */
    public Object mSpanSizeLookup;
    public boolean mUsingSpansToEstimateScrollBarDimensions;

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPendingSpanCountChange = iA1;
        iA1 = -1;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount = iA1;
        arg1 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanSizeCache = arg1;
        arg1 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanIndexCache = arg1;
        arg1 = api.androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup.$allocate();
        ((api.androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mDecorInsets = arg1;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).setSpanCount(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;IIZ)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$init(arg1, arg3, arg4);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPendingSpanCountChange = iA1;
        iA1 = -1;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount = iA1;
        arg1 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanSizeCache = arg1;
        arg1 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanIndexCache = arg1;
        arg1 = api.androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup.$allocate();
        ((api.androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mDecorInsets = arg1;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).setSpanCount(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$init(arg1, arg2, arg3, arg4);
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPendingSpanCountChange = i0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount = i0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanSizeCache = o0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanIndexCache = o0;
        o0 = api.androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup.$allocate();
        ((api.androidx.recyclerview.widget.GridLayoutManager$DefaultSpanSizeLookup) o0).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mDecorInsets = o0;
        arg1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getProperties(arg1, arg2, arg3, arg4);
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).spanCount;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).setSpanCount(iA1);
        return;
    }

    /** assignSpans(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;IZ)V */
    public static void assignSpans(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg4 = 1;
                    i1 = arg4;
                    arg4 = arg3;
                    arg3 = i0;
                    block = 3; continue;
                case 2:
                    arg3 = arg3 + -1;
                    arg4 = -1;
                    i1 = arg4;
                case 3:
                    if (arg3 == arg4) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSet;
                    o2 = ((Object[]) o2)[arg3];
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanSize(arg1, arg2, i2);
                    ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o3).mSpanSize = i2;
                    ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o3).mSpanIndex = i0;
                    i0 = i0 + i2;
                    arg3 = arg3 + i1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** cachePreLayoutSpanMapping()V */
    public static void cachePreLayoutSpanMapping(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o2).getViewLayoutPosition();
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanSizeCache;
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o2).getSpanSize();
                    ((api.android.util.SparseIntArray) o4).put(i3, i5);
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanIndexCache;
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o2).getSpanIndex();
                    ((api.android.util.SparseIntArray) o4).put(i3, i2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** calculateItemBorders(I)V */
    public static void calculateItemBorders(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders;
        i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
        oA1 = api.androidx.recyclerview.widget.GridLayoutManager.calculateItemBorders(o0, i1, arg1);
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders = oA1;
        return;
    }

    /** calculateItemBorders([III)[I */
    public static Object calculateItemBorders$2(Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = arg2 + 1;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i1 - i0;
                    i1 = ((int[]) arg1)[i1];
                    if (i1 == arg3) { block = 4; continue; }
                case 3:
                    iA0 = arg2 + 1;
                    arg1 = new int[iA0];
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((int[]) arg1)[i1] = i1;
                    i2 = arg3 / arg2;
                    arg3 = arg3 % arg2;
                    i3 = i1;
                case 5:
                    if (i0 > arg2) { block = 11; continue; }
                case 6:
                    i1 = i1 + arg3;
                    if (i1 <= 0) { block = 9; continue; }
                case 7:
                    i4 = arg2 - i1;
                    if (i4 >= arg3) { block = 9; continue; }
                case 8:
                    i4 = i2 + 1;
                    i1 = i1 - arg2;
                    block = 10; continue;
                case 9:
                    i4 = i2;
                case 10:
                    i3 = i3 + i4;
                    ((int[]) arg1)[i0] = i3;
                    i0 = i0 + 1;
                    block = 5; continue;
                case 11:
                    return arg1;
            }
        }
    }

    /** clearPreLayoutSpanMappingCache()V */
    public static void clearPreLayoutSpanMappingCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanSizeCache;
        ((api.android.util.SparseIntArray) o0).clear();
        o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanIndexCache;
        ((api.android.util.SparseIntArray) o0).clear();
        return;
    }

    /** computeScrollOffsetWithSpanInfo(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollOffsetWithSpanInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isSmoothScrollbarEnabled();
                    i2 = i0 ^ 1;
                    i3 = 1;
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToStart(i2, i3);
                    i4 = i0 ^ 1;
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToEnd(i4, i3);
                    if (o2 == null) { block = 12; continue; }
                case 4:
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    block = 12; continue;
                case 6:
                    o5 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    i7 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o5).getCachedSpanGroupIndex(i6, i7);
                    o6 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o4);
                    i8 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i6 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o6).getCachedSpanGroupIndex(i7, i8);
                    i7 = api.java.lang.Math.min(i5, i6);
                    i5 = api.java.lang.Math.max(i5, i6);
                    o6 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    iA1 = iA1 - i3;
                    i8 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o6).getCachedSpanGroupIndex(iA1, i8);
                    iA1 = iA1 + i3;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    iA1 = iA1 - i5;
                    iA1 = iA1 - i3;
                    iA1 = api.java.lang.Math.max(i1, iA1);
                    block = 9; continue;
                case 8:
                    iA1 = api.java.lang.Math.max(i1, i7);
                case 9:
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    return iA1;
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedEnd(o4);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedStart(o2);
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.abs(i0);
                    o1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    i6 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o1).getCachedSpanGroupIndex(i5, i6);
                    o5 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o4);
                    i6 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o5).getCachedSpanGroupIndex(i4, i6);
                    i4 = i4 - i1;
                    i4 = i4 + i3;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedStart(o2);
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    iA1 = api.java.lang.Math.round(Float.intBitsToFloat(iA1));
                    return iA1;
                case 12:
                    return i1;
            }
        }
    }

    /** computeScrollRangeWithSpanInfo(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollRangeWithSpanInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isSmoothScrollbarEnabled();
                    i2 = 1;
                    i0 = i0 ^ i2;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToStart(i0, i2);
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isSmoothScrollbarEnabled();
                    i3 = i3 ^ i2;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToEnd(i3, i2);
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isSmoothScrollbarEnabled();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    iA1 = iA1 - i2;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o0).getCachedSpanGroupIndex(iA1, i1);
                    iA1 = iA1 + i2;
                    return iA1;
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedEnd(o3);
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedStart(o0);
                    i1 = i1 - i4;
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o4).getCachedSpanGroupIndex(i0, i5);
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i3 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o4).getCachedSpanGroupIndex(i3, i5);
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    iA1 = iA1 - i2;
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o4).getCachedSpanGroupIndex(iA1, i5);
                    iA1 = iA1 + i2;
                    i3 = i3 - i0;
                    i3 = i3 + i2;
                    i0 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    return iA1;
                case 9:
                    return i1;
            }
        }
    }

    /** ensureAnchorIsInCorrectSpan(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;I)V */
    public static void ensureAnchorIsInCorrectSpan(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg4 != i0) { block = 2; continue; }
                case 1:
                    arg4 = i0;
                    block = 3; continue;
                case 2:
                    arg4 = 0;
                    oA4 = null;
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mPosition;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanIndex(arg1, arg2, i1);
                    if (arg4 == 0) { block = 7; continue; }
                case 4:
                    if (i1 <= 0) { block = 12; continue; }
                case 5:
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mPosition;
                    if (arg4 <= 0) { block = 12; continue; }
                case 6:
                    arg4 = arg4 + -1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mPosition = arg4;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanIndex(arg1, arg2, arg4);
                    block = 4; continue;
                case 7:
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    arg4 = arg4 - i0;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mPosition;
                case 8:
                    if (i0 >= arg4) { block = 11; continue; }
                case 9:
                    i2 = i0 + 1;
                    i3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanIndex(arg1, arg2, i2);
                    if (i3 <= i1) { block = 11; continue; }
                case 10:
                    i0 = i2;
                    i1 = i3;
                    block = 8; continue;
                case 11:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mPosition = i0;
                case 12:
                    return;
            }
        }
    }

    /** ensureViewSet()V */
    public static void ensureViewSet(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSet;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    o0 = new api.android.view.View[i0];
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSet = o0;
                case 3:
                    return;
            }
        }
    }

    /** getSpanGroupIndex(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;I)I */
    public static int getSpanGroupIndex(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).getCachedSpanGroupIndex(arg3, iA2);
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).convertPreLayoutPositionToPostLayout(arg3);
                    iA2 = -1;
                    if (iA1 != iA2) { block = 4; continue; }
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Cannot find span size for pre layout position. ";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "GridLayoutManager";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    arg3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg2).getCachedSpanGroupIndex(iA1, arg3);
                    return iA1;
            }
        }
    }

    /** getSpanIndex(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;I)I */
    public static int getSpanIndex(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).getCachedSpanIndex(arg3, iA2);
                    return iA1;
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanIndexCache;
                    i0 = -1;
                    iA2 = ((api.android.util.SparseIntArray) arg2).get(arg3, i0);
                    if (iA2 == i0) { block = 4; continue; }
                case 3:
                    return iA2;
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).convertPreLayoutPositionToPostLayout(arg3);
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "GridLayoutManager";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    arg3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg2).getCachedSpanIndex(iA1, arg3);
                    return iA1;
            }
        }
    }

    /** getSpanSize(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;I)I */
    public static int getSpanSize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).getSpanSize(arg3);
                    return iA1;
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPreLayoutSpanSizeCache;
                    i0 = -1;
                    iA2 = ((api.android.util.SparseIntArray) arg2).get(arg3, i0);
                    if (iA2 == i0) { block = 4; continue; }
                case 3:
                    return iA2;
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).convertPreLayoutPositionToPostLayout(arg3);
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "GridLayoutManager";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(arg2, arg1);
                    iA1 = 1;
                    return iA1;
                case 6:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg2).getSpanSize(iA1);
                    return iA1;
            }
        }
    }

    /** guessMeasurement(FI)V */
    public static void guessMeasurement(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
        i0 = Float.floatToRawIntBits((float) i0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = api.java.lang.Math.round(Float.intBitsToFloat(bits1));
        bits1 = api.java.lang.Math.max(bits1, arg2);
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).calculateItemBorders(bits1);
        return;
    }

    /** measureChild(Landroid/view/View;IZ)V */
    public static void measureChild(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
                    i2 = ((api.android.graphics.Rect) o1).top;
                    i3 = ((api.android.graphics.Rect) o1).bottom;
                    i2 = i2 + i3;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.graphics.Rect) o1).left;
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i3 = i3 + i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i3 = i3 + i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i3 = i3 + i1;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).mSpanIndex;
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).mSpanSize;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpaceForSpanRange(i1, i4);
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    if (i4 != i6) { block = 2; continue; }
                case 1:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, arg2, i3, i4, i5);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getTotalSpace();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    i0 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i3, i2, i0, i6);
                    block = 3; continue;
                case 2:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, arg2, i2, i4, i5);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getTotalSpace();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    i0 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i2, i3, i0, i6);
                    i7 = i0;
                    i0 = arg2;
                    arg2 = i7;
                case 3:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).measureChildWithDecorationsAndMargin(arg1, arg2, i0, arg3);
                    return;
            }
        }
    }

    /** measureChildWithDecorationsAndMargin(Landroid/view/View;IIZ)V */
    public static void measureChildWithDecorationsAndMargin(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).shouldReMeasureChild(arg1, arg2, arg3, o0);
                    block = 3; continue;
                case 2:
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).shouldMeasureChild(arg1, arg2, arg3, o0);
                case 3:
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) arg1).measure(arg2, arg3);
                case 5:
                    return;
            }
        }
    }

    /** updateMeasurements()V */
    public static void updateMeasurements(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getOrientation();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i0 = i0 - i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                case 2:
                    i0 = i0 - i1;
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i0 = i0 - i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    block = 2; continue;
                case 4:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).calculateItemBorders(i0);
                    return;
            }
        }
    }

    /** checkLayoutParams(Landroidx/recyclerview/widget/RecyclerView$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** collectPrefetchPositionsForLayoutState(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;Landroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectPrefetchPositionsForLayoutState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    if (i2 >= i3) { block = 5; continue; }
                case 2:
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).hasMore(arg1);
                    if (i3 == 0) { block = 5; continue; }
                case 3:
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mCurrentPosition;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset;
                    i4 = api.java.lang.Math.max(i1, i4);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry) arg3).addPosition(i3, i4);
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    i3 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o4).getSpanSize(i3);
                    i0 = i0 - i3;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mCurrentPosition;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mItemDirection;
                    i3 = i3 + i4;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mCurrentPosition = i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** computeHorizontalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollOffset(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mUsingSpansToEstimateScrollBarDimensions;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).computeScrollOffsetWithSpanInfo(arg1);
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeHorizontalScrollOffset(arg1);
                    return iA1;
            }
        }
    }

    /** computeHorizontalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollRange(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mUsingSpansToEstimateScrollBarDimensions;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).computeScrollRangeWithSpanInfo(arg1);
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeHorizontalScrollRange(arg1);
                    return iA1;
            }
        }
    }

    /** computeVerticalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollOffset(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mUsingSpansToEstimateScrollBarDimensions;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).computeScrollOffsetWithSpanInfo(arg1);
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeVerticalScrollOffset(arg1);
                    return iA1;
            }
        }
    }

    /** computeVerticalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollRange(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mUsingSpansToEstimateScrollBarDimensions;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).computeScrollRangeWithSpanInfo(arg1);
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeVerticalScrollRange(arg1);
                    return iA1;
            }
        }
    }

    /** findReferenceChild(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;III)Landroid/view/View; */
    public static Object findReferenceChild(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    if (arg4 <= arg3) { block = 2; continue; }
                case 1:
                    i2 = 1;
                    block = 3; continue;
                case 2:
                    i2 = -1;
                case 3:
                    i3 = 0;
                    o3 = null;
                    o4 = o3;
                case 4:
                    if (arg3 == arg4) { block = 19; continue; }
                case 5:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg3);
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o5);
                    if (i6 < 0) { block = 18; continue; }
                case 6:
                    if (i6 >= arg5) { block = 18; continue; }
                case 7:
                    i6 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanIndex(arg1, arg2, i6);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o6 = ((api.android.view.View) o5).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o6).isItemRemoved();
                    if (i6 == 0) { block = 12; continue; }
                case 10:
                    if (o4 != null) { block = 18; continue; }
                case 11:
                    o4 = o5;
                    block = 18; continue;
                case 12:
                    o6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getDecoratedStart(o5);
                    if (i6 >= i1) { block = 16; continue; }
                case 13:
                    o6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getDecoratedEnd(o5);
                    if (i6 >= i0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    return o5;
                case 16:
                    if (o3 != null) { block = 18; continue; }
                case 17:
                    o3 = o5;
                case 18:
                    arg3 = arg3 + i2;
                    block = 4; continue;
                case 19:
                    if (o3 == null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o3 = o4;
                case 22:
                    return o3;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i1 = -1;
                    i2 = -2;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).$init(i2, i1);
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).$init(i1, i2);
                    return o0;
            }
        }
    }

    /** generateLayoutParams(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.$allocate();
        ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).$init(arg1, arg2);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).$init(arg1);
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).$init$2(arg1);
                    return o0;
            }
        }
    }

    /** getColumnCountForAccessibility(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getColumnCountForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    return iA1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    i0 = i0 - i1;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanGroupIndex(arg1, arg2, i0);
                    iA1 = iA1 + i1;
                    return iA1;
            }
        }
    }

    /** getRowCountForAccessibility(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getRowCountForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    return iA1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    i1 = 1;
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    i0 = i0 - i1;
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanGroupIndex(arg1, arg2, i0);
                    iA1 = iA1 + i1;
                    return iA1;
            }
        }
    }

    /** getSpaceForSpanRange(II)I */
    public static int getSpaceForSpanRange(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders;
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    i2 = i1 - arg1;
                    i2 = ((int[]) o0)[i2];
                    i1 = i1 - arg1;
                    i1 = i1 - arg2;
                    arg1 = ((int[]) o0)[i1];
                    i2 = i2 - arg1;
                    return i2;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders;
                    arg2 = arg2 + arg1;
                    arg2 = ((int[]) o0)[arg2];
                    arg1 = ((int[]) o0)[arg1];
                    arg2 = arg2 - arg1;
                    return arg2;
            }
        }
    }

    /** getSpanCount()I */
    public static int getSpanCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
        return i0;
    }

    /** getSpanSizeLookup()Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup; */
    public static Object getSpanSizeLookup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        return o0;
    }

    /** isUsingSpansToEstimateScrollbarDimensions()Z */
    public static int isUsingSpansToEstimateScrollbarDimensions(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mUsingSpansToEstimateScrollBarDimensions;
        return i0;
    }

    /** layoutChunk(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutChunkResult;)V */
    public static void layoutChunk(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o7 = arg4;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getModeInOther();
                    i8 = 1;
                    i4 = 0;
                    o4 = null;
                    i5 = 0x40000000;
                    if (i3 == i5) { block = 2; continue; }
                case 1:
                    i9 = i8;
                    block = 3; continue;
                case 2:
                    i9 = i4;
                case 3:
                    i10 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i10 <= 0) { block = 5; continue; }
                case 4:
                    o10 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mCachedBorders;
                    i11 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSpanCount;
                    i10 = ((int[]) o10)[i11];
                    block = 6; continue;
                case 5:
                    i10 = i4;
                case 6:
                    if (i9 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).updateMeasurements();
                case 8:
                    i11 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mItemDirection;
                    if (i11 != i8) { block = 10; continue; }
                case 9:
                    i11 = i8;
                    block = 11; continue;
                case 10:
                    i11 = i4;
                case 11:
                    i12 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSpanCount;
                    if (i11 != 0) { block = 13; continue; }
                case 12:
                    i12 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mCurrentPosition;
                    i12 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).getSpanIndex(o0, o1, i12);
                    i13 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mCurrentPosition;
                    i13 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).getSpanSize(o0, o1, i13);
                    i12 = i12 + i13;
                case 13:
                    i13 = i4;
                case 14:
                    i14 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSpanCount;
                    if (i13 >= i14) { block = 24; continue; }
                case 15:
                    i14 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).hasMore(o1);
                    if (i14 == 0) { block = 24; continue; }
                case 16:
                    if (i12 <= 0) { block = 24; continue; }
                case 17:
                    i14 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mCurrentPosition;
                    i15 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).getSpanSize(o0, o1, i14);
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSpanCount;
                    if (i15 > i5) { block = 23; continue; }
                case 18:
                    i12 = i12 - i15;
                    if (i12 >= 0) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    o5 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).next(o0);
                    if (o5 != null) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    o14 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSet;
                    ((Object[]) o14)[i13] = o5;
                    i13 = i13 + 1;
                    i5 = 0x40000000;
                    block = 14; continue;
                case 23:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Item at position ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i14);
                    o2 = " requires ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i15);
                    o2 = " spans but GridLayoutManager has only ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSpanCount;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " spans.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 24:
                    if (i13 != 0) { block = 26; continue; }
                case 25:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o7).mFinished = i8;
                    return;
                case 26:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) o6).assignSpans(o0, o1, i13, i11);
                    i0 = 0;
                    o0 = null;
                    i1 = i4;
                    i5 = i1;
                case 27:
                    if (i1 >= i13) { block = 40; continue; }
                case 28:
                    o12 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSet;
                    o12 = ((Object[]) o12)[i1];
                    o14 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mScrapList;
                    if (o14 != null) { block = 32; continue; }
                case 29:
                    if (i11 == 0) { block = 31; continue; }
                case 30:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).addView(o12);
                    block = 35; continue;
                case 31:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).addView(o12, i4);
                    block = 35; continue;
                case 32:
                    if (i11 == 0) { block = 34; continue; }
                case 33:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).addDisappearingView(o12);
                    block = 35; continue;
                case 34:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).addDisappearingView(o12, i4);
                case 35:
                    o14 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mDecorInsets;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).calculateItemDecorationsForChild(o12, o14);
                    ((api.androidx.recyclerview.widget.GridLayoutManager) o6).measureChild(o12, i3, i4);
                    o14 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i14 = ((api.androidx.recyclerview.widget.OrientationHelper) o14).getDecoratedMeasurement(o12);
                    if (i14 <= i5) { block = 37; continue; }
                case 36:
                    i5 = i14;
                case 37:
                    o14 = ((api.android.view.View) o12).getLayoutParams();
                    o14 = bridge.Runtime.cast(o14, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    o15 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i12 = ((api.androidx.recyclerview.widget.OrientationHelper) o15).getDecoratedMeasurementInOther(o12);
                    i12 = Float.floatToRawIntBits((float) i12);
                    i15 = 0x3f800000;
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i15));
                    i14 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o14).mSpanSize;
                    i14 = Float.floatToRawIntBits((float) i14);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i14));
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i0));
                    if (i14 <= 0) { block = 39; continue; }
                case 38:
                    i0 = i12;
                case 39:
                    i1 = i1 + 1;
                    block = 27; continue;
                case 40:
                    if (i9 == 0) { block = 46; continue; }
                case 41:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) o6).guessMeasurement(Float.intBitsToFloat(i0), i10);
                    i0 = i4;
                    i5 = i0;
                case 42:
                    if (i0 >= i13) { block = 46; continue; }
                case 43:
                    o1 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSet;
                    o1 = ((Object[]) o1)[i0];
                    i3 = 0x40000000;
                    ((api.androidx.recyclerview.widget.GridLayoutManager) o6).measureChild(o1, i3, i8);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedMeasurement(o1);
                    if (i1 <= i5) { block = 45; continue; }
                case 44:
                    i5 = i1;
                case 45:
                    i0 = i0 + 1;
                    block = 42; continue;
                case 46:
                    i0 = i4;
                case 47:
                    if (i0 >= i13) { block = 55; continue; }
                case 48:
                    o1 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSet;
                    o1 = ((Object[]) o1)[i0];
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedMeasurement(o1);
                    if (i3 == i5) { block = 53; continue; }
                case 49:
                    o3 = ((api.android.view.View) o1).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o3).mDecorInsets;
                    i10 = ((api.android.graphics.Rect) o9).top;
                    i11 = ((api.android.graphics.Rect) o9).bottom;
                    i10 = i10 + i11;
                    i11 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).topMargin;
                    i10 = i10 + i11;
                    i11 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).bottomMargin;
                    i10 = i10 + i11;
                    i11 = ((api.android.graphics.Rect) o9).left;
                    i9 = ((api.android.graphics.Rect) o9).right;
                    i11 = i11 + i9;
                    i9 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).leftMargin;
                    i11 = i11 + i9;
                    i9 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).rightMargin;
                    i11 = i11 + i9;
                    i9 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o3).mSpanIndex;
                    i12 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o3).mSpanSize;
                    i9 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).getSpaceForSpanRange(i9, i12);
                    i12 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientation;
                    if (i12 != i8) { block = 51; continue; }
                case 50:
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).width;
                    i12 = 0x40000000;
                    i3 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i9, i12, i11, i3, i4);
                    i9 = i5 - i10;
                    i9 = api.android.view.View$MeasureSpec.makeMeasureSpec(i9, i12);
                    block = 52; continue;
                case 51:
                    i12 = 0x40000000;
                    i11 = i5 - i11;
                    i11 = api.android.view.View$MeasureSpec.makeMeasureSpec(i11, i12);
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).height;
                    i9 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i9, i12, i10, i3, i4);
                    i3 = i11;
                case 52:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) o6).measureChildWithDecorationsAndMargin(o1, i3, i9, i8);
                    block = 54; continue;
                case 53:
                    i12 = 0x40000000;
                case 54:
                    i0 = i0 + 1;
                    block = 47; continue;
                case 55:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o7).mConsumed = i5;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientation;
                    i1 = -1;
                    if (i0 != i8) { block = 60; continue; }
                case 56:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mLayoutDirection;
                    if (i0 != i1) { block = 59; continue; }
                case 57:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mOffset;
                    i1 = i0 - i5;
                case 58:
                    i2 = i1;
                    i1 = i4;
                    i3 = i1;
                    block = 64; continue;
                case 59:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mOffset;
                    i0 = i1 + i5;
                    block = 58; continue;
                case 60:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mLayoutDirection;
                    if (i0 != i1) { block = 63; continue; }
                case 61:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mOffset;
                    i1 = i0 - i5;
                case 62:
                    i3 = i1;
                    i2 = i4;
                    i1 = i0;
                    i0 = i2;
                    block = 64; continue;
                case 63:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mOffset;
                    i0 = i1 + i5;
                    block = 62; continue;
                case 64:
                    i9 = i4;
                case 65:
                    if (i9 >= i13) { block = 76; continue; }
                case 66:
                    o4 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSet;
                    o10 = ((Object[]) o4)[i9];
                    o4 = ((api.android.view.View) o10).getLayoutParams();
                    o11 = o4;
                    o11 = bridge.Runtime.cast(o11, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientation;
                    if (i4 != i8) { block = 71; continue; }
                case 67:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (i1 == 0) { block = 70; continue; }
                case 68:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    o3 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mCachedBorders;
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSpanCount;
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o11).mSpanIndex;
                    i4 = i4 - i5;
                    i3 = ((int[]) o3)[i4];
                    i1 = i1 + i3;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedMeasurementInOther(o10);
                    i3 = i1 - i3;
                    i12 = i0;
                    i14 = i1;
                    i15 = i2;
                case 69:
                    i16 = i3;
                    block = 72; continue;
                case 70:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    o3 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mCachedBorders;
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o11).mSpanIndex;
                    i3 = ((int[]) o3)[i4];
                    i1 = i1 + i3;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedMeasurementInOther(o10);
                    i3 = i3 + i1;
                    i12 = i0;
                    i16 = i1;
                    i15 = i2;
                    i14 = i3;
                    block = 72; continue;
                case 71:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    o2 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mCachedBorders;
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o11).mSpanIndex;
                    i2 = ((int[]) o2)[i4];
                    i0 = i0 + i2;
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o6).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedMeasurementInOther(o10);
                    i2 = i2 + i0;
                    i15 = i0;
                    i14 = i1;
                    i12 = i2;
                    block = 69; continue;
                case 72:
                    o0 = self;
                    o1 = o10;
                    i2 = i16;
                    i3 = i15;
                    i4 = i14;
                    i5 = i12;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).layoutDecoratedWithMargins(o1, i2, i3, i4, i5);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o11).isItemRemoved();
                    if (i0 != 0) { block = 74; continue; }
                case 73:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o11).isItemChanged();
                    if (i0 == 0) { block = 75; continue; }
                case 74:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o7).mIgnoreConsumed = i8;
                case 75:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o7).mFocusable;
                    i1 = ((api.android.view.View) o10).hasFocusable();
                    i0 = i0 | i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o7).mFocusable = i0;
                    i9 = i9 + 1;
                    i0 = i12;
                    i1 = i14;
                    i2 = i15;
                    i3 = i16;
                    block = 65; continue;
                case 76:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) o6).mSet;
                    i1 = 0;
                    o1 = null;
                    api.java.util.Arrays.fill(o0, o1);
                    return;
            }
        }
    }

    /** onAnchorReady(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;I)V */
    public static void onAnchorReady(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$onAnchorReady(arg1, arg2, arg3, arg4);
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).updateMeasurements();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).ensureAnchorIsInCorrectSpan(arg1, arg2, arg3, arg4);
                case 3:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).ensureViewSet();
                    return;
            }
        }
    }

    /** onFocusSearchFailed(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object onFocusSearchFailed(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o13 = null, o17 = null, o18 = null, o21 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).findContainingItemView(arg1);
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return o4;
                case 2:
                    o5 = ((api.android.view.View) o3).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    i6 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o5).mSpanIndex;
                    i5 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o5).mSpanSize;
                    i5 = i5 + i6;
                    o7 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$onFocusSearchFailed(arg1, arg2, arg3, arg4);
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    return o4;
                case 4:
                    i7 = arg2;
                    i7 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).convertFocusDirectionToLayoutDirection(i7);
                    i9 = 1;
                    if (i7 != i9) { block = 6; continue; }
                case 5:
                    i7 = i9;
                    block = 7; continue;
                case 6:
                    i7 = 0;
                    o7 = null;
                case 7:
                    i10 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).mShouldReverseLayout;
                    i11 = -1;
                    if (i7 == i10) { block = 9; continue; }
                case 8:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i7 = i7 - i9;
                    i10 = i11;
                    i12 = i10;
                    block = 10; continue;
                case 9:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i10 = i7;
                    i12 = i9;
                    i7 = 0;
                    o7 = null;
                case 10:
                    i13 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).mOrientation;
                    if (i13 != i9) { block = 13; continue; }
                case 11:
                    i13 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (i13 == 0) { block = 13; continue; }
                case 12:
                    i13 = i9;
                    block = 14; continue;
                case 13:
                    i13 = 0;
                    o13 = null;
                case 14:
                    i14 = ((api.androidx.recyclerview.widget.GridLayoutManager) o0).getSpanGroupIndex(o1, o2, i7);
                    i15 = i11;
                    i16 = i15;
                    i8 = 0;
                    o8 = null;
                    i17 = 0;
                    o17 = null;
                    i11 = i7;
                    o7 = o4;
                case 15:
                    if (i11 == i10) { block = 17; continue; }
                case 16:
                    i9 = ((api.androidx.recyclerview.widget.GridLayoutManager) o0).getSpanGroupIndex(o1, o2, i11);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildAt(i11);
                    if (o1 != o3) { block = 18; continue; }
                case 17:
                    o21 = o7;
                    block = 59; continue;
                case 18:
                    i18 = ((api.android.view.View) o1).hasFocusable();
                    if (i18 == 0) { block = 25; continue; }
                case 19:
                    if (i9 == i14) { block = 25; continue; }
                case 20:
                    if (o4 == null) { block = 22; continue; }
                case 21:
                    block = 17; continue;
                case 22:
                    o18 = o3;
                    o21 = o7;
                case 23:
                    i19 = i8;
                    i20 = i10;
                case 24:
                    i7 = i16;
                    i8 = i17;
                    block = 57; continue;
                case 25:
                    o9 = ((api.android.view.View) o1).getLayoutParams();
                    o9 = bridge.Runtime.cast(o9, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o9).mSpanIndex;
                    o18 = o3;
                    i3 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o9).mSpanSize;
                    i3 = i3 + i2;
                    i19 = ((api.android.view.View) o1).hasFocusable();
                    if (i19 == 0) { block = 29; continue; }
                case 26:
                    if (i2 != i6) { block = 29; continue; }
                case 27:
                    if (i3 != i5) { block = 29; continue; }
                case 28:
                    return o1;
                case 29:
                    i19 = ((api.android.view.View) o1).hasFocusable();
                    if (i19 == 0) { block = 31; continue; }
                case 30:
                    if (o4 == null) { block = 33; continue; }
                case 31:
                    i19 = ((api.android.view.View) o1).hasFocusable();
                    if (i19 != 0) { block = 35; continue; }
                case 32:
                    if (o7 != null) { block = 35; continue; }
                case 33:
                    o21 = o7;
                case 34:
                    i19 = i8;
                    i20 = i10;
                    i7 = i16;
                    i8 = i17;
                    block = 53; continue;
                case 35:
                    i19 = api.java.lang.Math.max(i2, i6);
                    i20 = api.java.lang.Math.min(i3, i5);
                    o21 = o7;
                    i7 = i20 - i19;
                    i19 = ((api.android.view.View) o1).hasFocusable();
                    if (i19 == 0) { block = 44; continue; }
                case 36:
                    if (i7 <= i8) { block = 38; continue; }
                case 37:
                    block = 34; continue;
                case 38:
                    if (i7 != i8) { block = 23; continue; }
                case 39:
                    if (i2 <= i15) { block = 41; continue; }
                case 40:
                    i7 = 1;
                    block = 42; continue;
                case 41:
                    i7 = 0;
                    o7 = null;
                case 42:
                    if (i13 != i7) { block = 23; continue; }
                case 43:
                    block = 37; continue;
                case 44:
                    if (o4 != null) { block = 23; continue; }
                case 45:
                    i19 = i8;
                    i20 = i10;
                    i8 = 0;
                    o8 = null;
                    i10 = 1;
                    i22 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).isViewPartiallyVisible(o1, i8, i10);
                    if (i22 == 0) { block = 24; continue; }
                case 46:
                    i8 = i17;
                    if (i7 <= i8) { block = 48; continue; }
                case 47:
                    i7 = i16;
                    block = 53; continue;
                case 48:
                    if (i7 != i8) { block = 56; continue; }
                case 49:
                    i7 = i16;
                    if (i2 <= i7) { block = 51; continue; }
                case 50:
                    block = 52; continue;
                case 51:
                    i10 = 0;
                    o10 = null;
                case 52:
                    if (i13 != i10) { block = 57; continue; }
                case 53:
                    i10 = ((api.android.view.View) o1).hasFocusable();
                    if (i10 == 0) { block = 55; continue; }
                case 54:
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o9).mSpanIndex;
                    i3 = api.java.lang.Math.min(i3, i5);
                    i2 = api.java.lang.Math.max(i2, i6);
                    i2 = i3 - i2;
                    i15 = i4;
                    i16 = i7;
                    i17 = i8;
                    o7 = o21;
                    o4 = o1;
                    i8 = i2;
                    block = 58; continue;
                case 55:
                    i7 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o9).mSpanIndex;
                    i3 = api.java.lang.Math.min(i3, i5);
                    i2 = api.java.lang.Math.max(i2, i6);
                    i17 = i3 - i2;
                    i16 = i7;
                    i8 = i19;
                    o7 = o1;
                    block = 58; continue;
                case 56:
                    i7 = i16;
                case 57:
                    i16 = i7;
                    i17 = i8;
                    i8 = i19;
                    o7 = o21;
                case 58:
                    i11 = i11 + i12;
                    o1 = arg3;
                    o2 = arg4;
                    o3 = o18;
                    i10 = i20;
                    i9 = 1;
                    block = 15; continue;
                case 59:
                    if (o4 == null) { block = 61; continue; }
                case 60:
                    block = 62; continue;
                case 61:
                    o4 = o21;
                case 62:
                    return o4;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfoForItem(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfoForItem(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg3).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams ? 1 : 0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onInitializeAccessibilityNodeInfoForItem(arg3, arg4);
                    return;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams.class);
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).getViewLayoutPosition();
                    iA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanGroupIndex(arg1, arg2, iA3);
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).getSpanIndex();
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).getSpanSize();
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = 1;
                    i3 = iA1;
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i1, i2, i3, i4, i5, i6);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg4).setCollectionItemInfo(arg1);
                    block = 5; continue;
                case 4:
                    i3 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).getSpanIndex();
                    i4 = ((api.androidx.recyclerview.widget.GridLayoutManager$LayoutParams) o0).getSpanSize();
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i2 = 1;
                    i1 = iA1;
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i1, i2, i3, i4, i5, i6);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg4).setCollectionItemInfo(arg1);
                case 5:
                    return;
            }
        }
    }

    /** onItemsAdded(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsAdded(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanIndexCache();
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanGroupIndexCache();
        return;
    }

    /** onItemsChanged(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onItemsChanged(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanIndexCache();
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanGroupIndexCache();
        return;
    }

    /** onItemsMoved(Landroidx/recyclerview/widget/RecyclerView;III)V */
    public static void onItemsMoved(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanIndexCache();
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanGroupIndexCache();
        return;
    }

    /** onItemsRemoved(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsRemoved(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanIndexCache();
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanGroupIndexCache();
        return;
    }

    /** onItemsUpdated(Landroidx/recyclerview/widget/RecyclerView;IILjava/lang/Object;)V */
    public static void onItemsUpdated(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanIndexCache();
        arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
        ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) arg1).invalidateSpanGroupIndexCache();
        return;
    }

    /** onLayoutChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutChildren(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).cachePreLayoutSpanMapping();
                case 2:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$onLayoutChildren(arg1, arg2);
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).clearPreLayoutSpanMappingCache();
                    return;
            }
        }
    }

    /** onLayoutCompleted(Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutCompleted(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$onLayoutCompleted(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPendingSpanCountChange = iA1;
        return;
    }

    /** scrollHorizontallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollHorizontallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).updateMeasurements();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).ensureViewSet();
        arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$scrollHorizontallyBy(arg1, arg2, arg3);
        return arg1;
    }

    /** scrollVerticallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollVerticallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).updateMeasurements();
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).ensureViewSet();
        arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$scrollVerticallyBy(arg1, arg2, arg3);
        return arg1;
    }

    /** setMeasuredDimension(Landroid/graphics/Rect;II)V */
    public static void setMeasuredDimension(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$setMeasuredDimension(arg1, arg2, arg3);
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i0 = i0 + i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i1 = i1 + i2;
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i3 = 1;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    iA1 = iA1 + i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumHeight();
                    iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg3, iA1, i1);
                    oA3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders;
                    i1 = java.lang.reflect.Array.getLength(oA3);
                    i1 = i1 - i3;
                    arg3 = ((int[]) oA3)[i1];
                    arg3 = arg3 + i0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumWidth();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg2, arg3, i0);
                    block = 5; continue;
                case 4:
                    iA1 = ((api.android.graphics.Rect) arg1).width();
                    iA1 = iA1 + i0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumWidth();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg2, iA1, i0);
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mCachedBorders;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - i3;
                    iA1 = ((int[]) arg1)[i0];
                    iA1 = iA1 + i1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumHeight();
                    iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg3, iA1, i0);
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).setMeasuredDimension(arg2, iA1);
                    return;
            }
        }
    }

    /** setSpanCount(I)V */
    public static void setSpanCount(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPendingSpanCountChange = i0;
                    if (arg1 < i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanCount = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup;
                    ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) oA1).invalidateSpanIndexCache();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Span count should be at least 1. Provided ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setSpanSizeLookup(Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;)V */
    public static void setSpanSizeLookup(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mSpanSizeLookup = arg1;
        return;
    }

    /** setStackFromEnd(Z)V */
    public static void setStackFromEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$setStackFromEnd(arg1);
                    return;
                case 2:
                    oA1 = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = "GridLayoutManager does not support stack from end. Consider using reverse layout";
                    ((api.java.lang.UnsupportedOperationException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setUsingSpansToEstimateScrollbarDimensions(Z)V */
    public static void setUsingSpansToEstimateScrollbarDimensions(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.GridLayoutManager) self).mUsingSpansToEstimateScrollBarDimensions = arg1;
        return;
    }

    /** supportsPredictiveItemAnimations()Z */
    public static int supportsPredictiveItemAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).mPendingSpanCountChange;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
