package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.StaggeredGridLayoutManager$Span */
public final class StaggeredGridLayoutManager$Span {
    public static final int INVALID_LINE = -2147483648;
    public int mCachedEnd;
    public int mCachedStart;
    public int mDeletedSize;
    public int mIndex;
    /** Ljava/util/ArrayList; */
    public Object mViews;
    /** Landroidx/recyclerview/widget/StaggeredGridLayoutManager; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/StaggeredGridLayoutManager;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews = arg1;
        iA1 = -2147483648;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = iA1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize = iA1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mIndex = arg2;
        return;
    }

    /** appendToSpan(Landroid/view/View;)V */
    public static void appendToSpan(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getLayoutParams(arg1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).mSpan = self;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    ((api.java.util.ArrayList) o1).add(arg1);
                    i1 = -2147483648;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i1;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i1;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).isItemRemoved();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).isItemChanged();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o1).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedMeasurement(arg1);
                    i0 = i0 + iA1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize = i0;
                case 5:
                    return;
            }
        }
    }

    /** cacheReferenceLineAndClear(ZI)V */
    public static void cacheReferenceLineAndClear(Object self, int arg1, int arg2) throws Throwable {
        Object o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getEndLine(i0);
                    block = 3; continue;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getStartLine(i0);
                case 3:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).clear();
                    if (i1 != i0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o2).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getEndAfterPadding();
                    if (i1 < i2) { block = 9; continue; }
                case 7:
                    if (arg1 != 0) { block = 10; continue; }
                case 8:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) oA1).mPrimaryOrientation;
                    arg1 = ((api.androidx.recyclerview.widget.OrientationHelper) oA1).getStartAfterPadding();
                    if (i1 <= arg1) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    if (arg2 == i0) { block = 12; continue; }
                case 11:
                    i1 = i1 + arg2;
                case 12:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i1;
                    return;
            }
        }
    }

    /** calculateCachedEnd()V */
    public static void calculateCachedEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getLayoutParams(o0);
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o3).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedEnd(o0);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o1).mFullSpan;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mLazySpanLookup;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o1).getViewLayoutPosition();
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).getFullSpanItem(i1);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mGapDir;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mIndex;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).getGapForSpan(i2);
                    i1 = i1 + i0;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i1;
                case 4:
                    return;
            }
        }
    }

    /** calculateCachedStart()V */
    public static void calculateCachedStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getLayoutParams(o0);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o2).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedStart(o0);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o1).mFullSpan;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mLazySpanLookup;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o1).getViewLayoutPosition();
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).getFullSpanItem(i1);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mGapDir;
                    i2 = -1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mIndex;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).getGapForSpan(i2);
                    i1 = i1 - i0;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i1;
                case 4:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
        ((api.java.util.ArrayList) o0).clear();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).invalidateCache();
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize = i0;
        return;
    }

    /** findFirstCompletelyVisibleItemPosition()I */
    public static int findFirstCompletelyVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mReverseLayout;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 - i1;
                    i2 = -1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i0, i2, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i2, i0, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** findFirstPartiallyVisibleItemPosition()I */
    public static int findFirstPartiallyVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mReverseLayout;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 - i1;
                    i2 = -1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOnePartiallyVisibleChild(i0, i2, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOnePartiallyVisibleChild(i2, i0, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** findFirstVisibleItemPosition()I */
    public static int findFirstVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mReverseLayout;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                    i2 = -1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i0, i2, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i1, i0, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** findLastCompletelyVisibleItemPosition()I */
    public static int findLastCompletelyVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mReverseLayout;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i2, i0, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 - i1;
                    i2 = -1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i0, i2, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** findLastPartiallyVisibleItemPosition()I */
    public static int findLastPartiallyVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mReverseLayout;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = 0;
                    o2 = null;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOnePartiallyVisibleChild(i2, i0, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 - i1;
                    i2 = -1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOnePartiallyVisibleChild(i0, i2, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** findLastVisibleItemPosition()I */
    public static int findLastVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mReverseLayout;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i1, i0, i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                    i2 = -1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).findOneVisibleChild(i0, i2, i1);
                case 3:
                    return i0;
            }
        }
    }

    /** findOnePartiallyOrCompletelyVisibleChild(IIZZZ)I */
    public static int findOnePartiallyOrCompletelyVisibleChild(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o0).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o1).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    i2 = -1;
                    i3 = 1;
                    if (arg2 <= arg1) { block = 2; continue; }
                case 1:
                    i4 = i3;
                    block = 3; continue;
                case 2:
                    i4 = i2;
                case 3:
                    if (arg1 == arg2) { block = 28; continue; }
                case 4:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    o5 = ((api.java.util.ArrayList) o5).get(arg1);
                    o5 = bridge.Runtime.cast(o5, api.android.view.View.class);
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getDecoratedStart(o5);
                    o7 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o7 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o7).mPrimaryOrientation;
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) o7).getDecoratedEnd(o5);
                    i8 = 0;
                    o8 = null;
                    if (arg5 == 0) { block = 8; continue; }
                case 5:
                    if (i6 > i1) { block = 7; continue; }
                case 6:
                    i9 = i3;
                    block = 10; continue;
                case 7:
                    i9 = i8;
                    block = 10; continue;
                case 8:
                    if (i6 >= i1) { block = 7; continue; }
                case 9:
                    block = 6; continue;
                case 10:
                    if (arg5 == 0) { block = 13; continue; }
                case 11:
                    if (i7 < i0) { block = 15; continue; }
                case 12:
                    i8 = i3;
                    block = 15; continue;
                case 13:
                    if (i7 <= i0) { block = 15; continue; }
                case 14:
                    block = 12; continue;
                case 15:
                    if (i9 == 0) { block = 27; continue; }
                case 16:
                    if (i8 == 0) { block = 27; continue; }
                case 17:
                    if (arg3 == 0) { block = 22; continue; }
                case 18:
                    if (arg4 == 0) { block = 22; continue; }
                case 19:
                    if (i6 < i0) { block = 27; continue; }
                case 20:
                    if (i7 > i1) { block = 27; continue; }
                case 21:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA1).getPosition(o5);
                    return arg1;
                case 22:
                    if (arg4 == 0) { block = 24; continue; }
                case 23:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA1).getPosition(o5);
                    return arg1;
                case 24:
                    if (i6 < i0) { block = 26; continue; }
                case 25:
                    if (i7 <= i1) { block = 27; continue; }
                case 26:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA1).getPosition(o5);
                    return arg1;
                case 27:
                    arg1 = arg1 + i4;
                    block = 3; continue;
                case 28:
                    return i2;
            }
        }
    }

    /** findOnePartiallyVisibleChild(IIZ)I */
    public static int findOnePartiallyVisibleChild(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        i5 = arg3;
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).findOnePartiallyOrCompletelyVisibleChild(i1, i2, i3, i4, i5);
        return arg1;
    }

    /** findOneVisibleChild(IIZ)I */
    public static int findOneVisibleChild(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 1;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).findOnePartiallyOrCompletelyVisibleChild(i1, i2, i3, i4, i5);
        return arg1;
    }

    /** getDeletedSize()I */
    public static int getDeletedSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize;
        return i0;
    }

    /** getEndLine()I */
    public static int getEndLine(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).calculateCachedEnd();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd;
                    return i0;
            }
        }
    }

    /** getEndLine(I)I */
    public static int getEndLine$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).calculateCachedEnd();
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd;
                    return arg1;
            }
        }
    }

    /** getFocusableViewAfter(II)Landroid/view/View; */
    public static Object getFocusableViewAfter(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                    if (arg2 != i0) { block = 10; continue; }
                case 1:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    arg2 = ((api.java.util.ArrayList) oA2).size();
                    i0 = 0;
                    o0 = null;
                case 2:
                    if (i0 >= arg2) { block = 19; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o3).mReverseLayout;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).getPosition(o2);
                    if (i3 <= arg1) { block = 19; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o3).mReverseLayout;
                    if (i4 != 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).getPosition(o2);
                    if (i3 < arg1) { block = 8; continue; }
                case 7:
                    block = 19; continue;
                case 8:
                    i3 = ((api.android.view.View) o2).hasFocusable();
                    if (i3 == 0) { block = 19; continue; }
                case 9:
                    i0 = i0 + 1;
                    o1 = o2;
                    block = 2; continue;
                case 10:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    arg2 = ((api.java.util.ArrayList) oA2).size();
                    arg2 = arg2 + -1;
                case 11:
                    if (arg2 < 0) { block = 19; continue; }
                case 12:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    o0 = ((api.java.util.ArrayList) o0).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o2).mReverseLayout;
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o2).getPosition(o0);
                    if (i2 >= arg1) { block = 19; continue; }
                case 14:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o2).mReverseLayout;
                    if (i3 != 0) { block = 17; continue; }
                case 15:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o2).getPosition(o0);
                    if (i2 > arg1) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    i2 = ((api.android.view.View) o0).hasFocusable();
                    if (i2 == 0) { block = 19; continue; }
                case 18:
                    arg2 = arg2 + -1;
                    o1 = o0;
                    block = 11; continue;
                case 19:
                    return o1;
            }
        }
    }

    /** getLayoutParams(Landroid/view/View;)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LayoutParams; */
    public static Object getLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
        return arg1;
    }

    /** getStartLine()I */
    public static int getStartLine(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).calculateCachedStart();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart;
                    return i0;
            }
        }
    }

    /** getStartLine(I)I */
    public static int getStartLine$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).calculateCachedStart();
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart;
                    return arg1;
            }
        }
    }

    /** invalidateCache()V */
    public static void invalidateCache(Object self) throws Throwable {
        int i0 = 0;
        i0 = -2147483648;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i0;
        return;
    }

    /** onOffset(I)V */
    public static void onOffset(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart;
                    i1 = -2147483648;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = i0 + arg1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i0;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i0 = i0 + arg1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i0;
                case 4:
                    return;
            }
        }
    }

    /** popEnd()V */
    public static void popEnd(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i2 = i0 + -1;
                    o1 = ((api.java.util.ArrayList) o1).remove(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getLayoutParams(o1);
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o2).mSpan = o3;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o2).isItemRemoved();
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o2).isItemChanged();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o3).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedMeasurement(o1);
                    i2 = i2 - i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize = i2;
                case 3:
                    i1 = -2147483648;
                    i2 = 1;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i1;
                case 5:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i1;
                    return;
            }
        }
    }

    /** popStart()V */
    public static void popStart(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.ArrayList) o0).remove(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getLayoutParams(o0);
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o1).mSpan = o2;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = -2147483648;
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i3;
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o1).isItemRemoved();
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o1).isItemChanged();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o2).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedMeasurement(o0);
                    i1 = i1 - i0;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize = i1;
                case 5:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i3;
                    return;
            }
        }
    }

    /** prependToSpan(Landroid/view/View;)V */
    public static void prependToSpan(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).getLayoutParams(arg1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).mSpan = self;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i2 = 0;
                    o2 = null;
                    ((api.java.util.ArrayList) o1).add(i2, arg1);
                    i1 = -2147483648;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = i1;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mViews;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = i1;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).isItemRemoved();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).isItemChanged();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o1).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedMeasurement(arg1);
                    i0 = i0 + iA1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mDeletedSize = i0;
                case 5:
                    return;
            }
        }
    }

    /** setLine(I)V */
    public static void setLine(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedStart = arg1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) self).mCachedEnd = arg1;
        return;
    }
}
