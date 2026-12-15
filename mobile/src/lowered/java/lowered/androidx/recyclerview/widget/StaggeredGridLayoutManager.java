package lowered.androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java (androidx.recyclerview.widget.StaggeredGridLayoutManager) */
public final class StaggeredGridLayoutManager {
    public static final boolean DEBUG = false;
    public static final int GAP_HANDLING_LAZY = 1;
    public static final int GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS = 2;
    public static final int GAP_HANDLING_NONE = 0;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = -2147483648;
    public static final float MAX_SCROLL_FACTOR = 0x1.5555560000000p-2f;
    public static final String TAG = "StaggeredGridLManager";
    public static final int VERTICAL = 1;
    /** Landroidx/recyclerview/widget/StaggeredGridLayoutManager$AnchorInfo; */
    public Object mAnchorInfo;
    /** Ljava/lang/Runnable; */
    public Object mCheckForGapsRunnable;
    public int mFullSizeSpec;
    public int mGapStrategy;
    public boolean mLaidOutInvalidFullSpan;
    public boolean mLastLayoutFromEnd;
    public boolean mLastLayoutRTL;
    /** Landroidx/recyclerview/widget/LayoutState; */
    public Object mLayoutState;
    /** Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LazySpanLookup; */
    public Object mLazySpanLookup;
    public int mOrientation;
    /** Landroidx/recyclerview/widget/StaggeredGridLayoutManager$SavedState; */
    public Object mPendingSavedState;
    public int mPendingScrollPosition;
    public int mPendingScrollPositionOffset;
    /** [I */
    public int[] mPrefetchDistances;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mPrimaryOrientation;
    /** Ljava/util/BitSet; */
    public Object mRemainingSpans;
    public boolean mReverseLayout;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mSecondaryOrientation;
    public boolean mShouldReverseLayout;
    public int mSizePerSpan;
    public boolean mSmoothScrollbarEnabled;
    public int mSpanCount;
    /** [Landroidx/recyclerview/widget/StaggeredGridLayoutManager$Span; */
    public Object[] mSpans;
    /** Landroid/graphics/Rect; */
    public Object mTmpRect;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$init();
        i0 = -1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout = i1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout = i1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = i0;
        i0 = -2147483648;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset = i0;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup = o0;
        i0 = 2;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy = i0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mTmpRect = o0;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).$init(self);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo = o0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLaidOutInvalidFullSpan = i1;
        i0 = 1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled = i0;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$1.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$1) o0).$init(self);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mCheckForGapsRunnable = o0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation = arg2;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setSpanCount(arg1);
        oA1 = api.androidx.recyclerview.widget.LayoutState.$allocate();
        ((api.androidx.recyclerview.widget.LayoutState) oA1).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState = oA1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).createOrientationHelpers();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$init();
        i0 = -1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout = i1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout = i1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = i0;
        i0 = -2147483648;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset = i0;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup = o0;
        i0 = 2;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy = i0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mTmpRect = o0;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).$init(self);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo = o0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLaidOutInvalidFullSpan = i1;
        i0 = 1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled = i0;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$1.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$1) o0).$init(self);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mCheckForGapsRunnable = o0;
        arg1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getProperties(arg1, arg2, arg3, arg4);
        iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).orientation;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setOrientation(iA2);
        iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).spanCount;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setSpanCount(iA2);
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).reverseLayout;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setReverseLayout(iA1);
        arg1 = api.androidx.recyclerview.widget.LayoutState.$allocate();
        ((api.androidx.recyclerview.widget.LayoutState) arg1).$init();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState = arg1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).createOrientationHelpers();
        return;
    }

    /** appendViewToAllSpans(Landroid/view/View;)V */
    public static void appendViewToAllSpans(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).appendToSpan(arg1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** applyPendingSavedState(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$AnchorInfo;)V */
    public static void applyPendingSavedState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanOffsetsSize;
                    if (i1 <= 0) { block = 11; continue; }
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 != i2) { block = 10; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 11; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).clear();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o1).mSpanOffsets;
                    i2 = ((int[]) o2)[i0];
                    i3 = -2147483648;
                    if (i2 == i3) { block = 9; continue; }
                case 5:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o1).mAnchorLayoutFromEnd;
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                case 7:
                    i2 = i2 + i1;
                    block = 9; continue;
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getStartAfterPadding();
                    block = 7; continue;
                case 9:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).setLine(i2);
                    i0 = i0 + 1;
                    block = 3; continue;
                case 10:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).invalidateSpanInfo();
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mVisibleAnchorPosition;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorPosition = i1;
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mLastLayoutRTL;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutRTL = i1;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setReverseLayout(i0);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).resolveShouldLayoutReverse();
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorPosition;
                    i2 = -1;
                    if (i1 == i2) { block = 13; continue; }
                case 12:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = i1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorLayoutFromEnd;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg1).mLayoutFromEnd = i1;
                    block = 14; continue;
                case 13:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg1).mLayoutFromEnd = i1;
                case 14:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanLookupSize;
                    i1 = 1;
                    if (iA1 <= i1) { block = 16; continue; }
                case 15:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) arg1).mData = o1;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mFullSpanItems;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) arg1).mFullSpanItems = o0;
                case 16:
                    return;
            }
        }
    }

    /** attachViewToSpans(Landroid/view/View;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LayoutParams;Landroidx/recyclerview/widget/LayoutState;)V */
    public static void attachViewToSpans(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.androidx.recyclerview.widget.LayoutState) arg3).mLayoutDirection;
                    i0 = 1;
                    if (iA3 != i0) { block = 4; continue; }
                case 1:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg2).mFullSpan;
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).appendViewToAllSpans(arg1);
                    block = 7; continue;
                case 3:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg2).mSpan;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg2).appendToSpan(arg1);
                    block = 7; continue;
                case 4:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg2).mFullSpan;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).prependViewToAllSpans(arg1);
                    block = 7; continue;
                case 6:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg2).mSpan;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg2).prependToSpan(arg1);
                case 7:
                    return;
            }
        }
    }

    /** calculateScrollDirectionForPosition(I)I */
    public static int calculateScrollDirectionForPosition(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = -1;
                    i2 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                    if (arg1 >= i0) { block = 6; continue; }
                case 5:
                    arg1 = i2;
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                case 7:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
            }
        }
    }

    /** checkSpanForGap(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$Span;)Z */
    public static int checkSpanForGap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getEndLine();
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getEndAfterPadding();
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).mViews;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getLayoutParams(o0);
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg1).mFullSpan;
                    iA1 = iA1 ^ 1;
                    return iA1;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getStartLine();
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getStartAfterPadding();
                    if (i0 <= i2) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).mViews;
                    o0 = ((api.java.util.ArrayList) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getLayoutParams(o0);
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg1).mFullSpan;
                    iA1 = iA1 ^ 1;
                    return iA1;
                case 5:
                    return i1;
            }
        }
    }

    /** computeScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollExtent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ 1;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToStart(i0);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ 1;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToEnd(i0);
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    o0 = arg1;
                    o4 = self;
                    iA1 = api.androidx.recyclerview.widget.ScrollbarHelper.computeScrollExtent(o0, o1, o2, o3, o4, i5);
                    return iA1;
            }
        }
    }

    /** computeScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollOffset(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ 1;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToStart(i0);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ 1;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToEnd(i0);
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    o0 = arg1;
                    o4 = self;
                    iA1 = api.androidx.recyclerview.widget.ScrollbarHelper.computeScrollOffset(o0, o1, o2, o3, o4, i5, i6);
                    return iA1;
            }
        }
    }

    /** computeScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollRange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ 1;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToStart(i0);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ 1;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToEnd(i0);
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSmoothScrollbarEnabled;
                    o0 = arg1;
                    o4 = self;
                    iA1 = api.androidx.recyclerview.widget.ScrollbarHelper.computeScrollRange(o0, o1, o2, o3, o4, i5);
                    return iA1;
            }
        }
    }

    /** convertFocusDirectionToLayoutDirection(I)I */
    public static int convertFocusDirectionToLayoutDirection(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 1;
                    if (arg1 == i1) { block = 28; continue; }
                case 1:
                    i2 = 2;
                    if (arg1 == i2) { block = 23; continue; }
                case 2:
                    i2 = 17;
                    i3 = -2147483648;
                    if (arg1 == i2) { block = 19; continue; }
                case 3:
                    i2 = 33;
                    if (arg1 == i2) { block = 15; continue; }
                case 4:
                    i0 = 66;
                    if (arg1 == i0) { block = 11; continue; }
                case 5:
                    i0 = 130;
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    return i3;
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i3;
                case 10:
                    return i1;
                case 11:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i3;
                case 14:
                    return i1;
                case 15:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i0 = i3;
                case 18:
                    return i0;
                case 19:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i0 = i3;
                case 22:
                    return i0;
                case 23:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 25; continue; }
                case 24:
                    return i1;
                case 25:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    if (arg1 == 0) { block = 27; continue; }
                case 26:
                    return i0;
                case 27:
                    return i1;
                case 28:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 30; continue; }
                case 29:
                    return i0;
                case 30:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    if (arg1 == 0) { block = 32; continue; }
                case 31:
                    return i1;
                case 32:
                    return i0;
            }
        }
    }

    /** createFullSpanItemFromEnd(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem; */
    public static Object createFullSpanItemFromEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).$init();
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    o1 = new int[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mGapPerSpan = o1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mGapPerSpan;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o3 = ((Object[]) o3)[i1];
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o3).getEndLine(arg1);
                    i3 = arg1 - i3;
                    ((int[]) o2)[i1] = i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** createFullSpanItemFromStart(I)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem; */
    public static Object createFullSpanItemFromStart(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).$init();
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    o1 = new int[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mGapPerSpan = o1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mGapPerSpan;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o3 = ((Object[]) o3)[i1];
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o3).getStartLine(arg1);
                    i3 = i3 - arg1;
                    ((int[]) o2)[i1] = i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** createOrientationHelpers()V */
    public static void createOrientationHelpers(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
        o0 = api.androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(self, i0);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation = o0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
        i0 = 1 - i0;
        o0 = api.androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(self, i0);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation = o0;
        return;
    }

    /** fill(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/LayoutState;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int fill(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    o8 = arg2;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mRemainingSpans;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSpanCount;
                    i9 = 0;
                    o9 = null;
                    i10 = 1;
                    ((api.java.util.BitSet) o0).set(i9, i1, i10);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o0).mInfinite;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o8).mLayoutDirection;
                    if (i0 != i10) { block = 4; continue; }
                case 2:
                    i0 = 0x7fffffff;
                case 3:
                    i11 = i0;
                    block = 8; continue;
                case 4:
                    i0 = -2147483648;
                    block = 3; continue;
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o8).mLayoutDirection;
                    if (i0 != i10) { block = 7; continue; }
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o8).mEndLine;
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o8).mAvailable;
                    i0 = i0 + i1;
                    block = 3; continue;
                case 7:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o8).mStartLine;
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o8).mAvailable;
                    i0 = i0 - i1;
                    block = 3; continue;
                case 8:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o8).mLayoutDirection;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).updateAllRemainingSpans(i0, i11);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mShouldReverseLayout;
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                case 10:
                    i12 = i0;
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    block = 10; continue;
                case 12:
                    i0 = i9;
                case 13:
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) arg2).hasMore(arg3);
                    i2 = -1;
                    if (i1 == 0) { block = 17; continue; }
                case 14:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o1).mInfinite;
                    if (i1 != 0) { block = 18; continue; }
                case 15:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mRemainingSpans;
                    i1 = ((api.java.util.BitSet) o1).isEmpty();
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i3 = i9;
                    block = 81; continue;
                case 18:
                    o13 = ((api.androidx.recyclerview.widget.LayoutState) o8).next(o7);
                    o0 = ((api.android.view.View) o13).getLayoutParams();
                    o14 = o0;
                    o14 = bridge.Runtime.cast(o14, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o14).getViewLayoutPosition();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLazySpanLookup;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o1).getSpan(i0);
                    if (i1 != i2) { block = 20; continue; }
                case 19:
                    i3 = i10;
                    block = 21; continue;
                case 20:
                    i3 = i9;
                case 21:
                    if (i3 == 0) { block = 27; continue; }
                case 22:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSpans;
                    o1 = ((Object[]) o1)[i9];
                    block = 25; continue;
                case 24:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).getNextSpan(o8);
                case 25:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o4).setSpan(i0, o1);
                case 26:
                    o15 = o1;
                    block = 28; continue;
                case 27:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSpans;
                    o1 = ((Object[]) o4)[i1];
                    block = 26; continue;
                case 28:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mSpan = o15;
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o8).mLayoutDirection;
                    if (i1 != i10) { block = 30; continue; }
                case 29:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).addView(o13);
                    block = 31; continue;
                case 30:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o6).addView(o13, i9);
                case 31:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).measureChildWithDecorationsAndMargin(o13, o14, i9);
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o8).mLayoutDirection;
                    if (i1 != i10) { block = 39; continue; }
                case 32:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).getMaxEnd(i12);
                    block = 35; continue;
                case 34:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o15).getEndLine(i12);
                case 35:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedMeasurement(o13);
                    i4 = i4 + i1;
                    if (i3 == 0) { block = 38; continue; }
                case 36:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i5 == 0) { block = 38; continue; }
                case 37:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).createFullSpanItemFromEnd(i1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o5).mGapDir = i2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o5).mPosition = i0;
                    o9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o9).addFullSpanItem(o5);
                case 38:
                    i5 = i4;
                    i4 = i1;
                    block = 46; continue;
                case 39:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i1 == 0) { block = 41; continue; }
                case 40:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).getMinStart(i12);
                    block = 42; continue;
                case 41:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o15).getStartLine(i12);
                case 42:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedMeasurement(o13);
                    i4 = i1 - i4;
                    if (i3 == 0) { block = 45; continue; }
                case 43:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i5 == 0) { block = 45; continue; }
                case 44:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).createFullSpanItemFromStart(i1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o5).mGapDir = i10;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o5).mPosition = i0;
                    o9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o9).addFullSpanItem(o5);
                case 45:
                    i5 = i1;
                case 46:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i1 == 0) { block = 58; continue; }
                case 47:
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o8).mItemDirection;
                    if (i1 != i2) { block = 58; continue; }
                case 48:
                    if (i3 == 0) { block = 50; continue; }
                case 49:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLaidOutInvalidFullSpan = i10;
                    block = 58; continue;
                case 50:
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o8).mLayoutDirection;
                    if (i1 != i10) { block = 53; continue; }
                case 51:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).areAllEndsEqual();
                case 52:
                    i1 = i1 ^ i10;
                    block = 54; continue;
                case 53:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).areAllStartsEqual();
                    block = 52; continue;
                case 54:
                    if (i1 == 0) { block = 58; continue; }
                case 55:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLazySpanLookup;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o1).getFullSpanItem(i0);
                    if (o0 == null) { block = 57; continue; }
                case 56:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mHasUnwantedGapAfter = i10;
                case 57:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLaidOutInvalidFullSpan = i10;
                case 58:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).attachViewToSpans(o13, o14, o8);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    if (i0 == 0) { block = 64; continue; }
                case 59:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mOrientation;
                    if (i0 != i10) { block = 64; continue; }
                case 60:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i0 == 0) { block = 62; continue; }
                case 61:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSecondaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    block = 63; continue;
                case 62:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSecondaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSpanCount;
                    i1 = i1 - i10;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o15).mIndex;
                    i1 = i1 - i2;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSizePerSpan;
                    i1 = i1 * i2;
                    i0 = i0 - i1;
                case 63:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSecondaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedMeasurement(o13);
                    i1 = i0 - i1;
                    i9 = i0;
                    i3 = i1;
                    block = 68; continue;
                case 64:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i0 == 0) { block = 66; continue; }
                case 65:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSecondaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    block = 67; continue;
                case 66:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o15).mIndex;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSizePerSpan;
                    i0 = i0 * i1;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSecondaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getStartAfterPadding();
                    i0 = i0 + i1;
                case 67:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mSecondaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedMeasurement(o13);
                    i1 = i1 + i0;
                    i3 = i0;
                    i9 = i1;
                case 68:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mOrientation;
                    if (i0 != i10) { block = 70; continue; }
                case 69:
                    o0 = self;
                    o1 = o13;
                    i2 = i3;
                    i3 = i4;
                    i4 = i9;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).layoutDecoratedWithMargins(o1, i2, i3, i4, i5);
                    block = 71; continue;
                case 70:
                    o0 = self;
                    o1 = o13;
                    i2 = i4;
                    i4 = i5;
                    i5 = i9;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).layoutDecoratedWithMargins(o1, i2, i3, i4, i5);
                case 71:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i0 == 0) { block = 73; continue; }
                case 72:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o0).mLayoutDirection;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).updateAllRemainingSpans(i0, i11);
                    block = 74; continue;
                case 73:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o0).mLayoutDirection;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).updateRemainingSpans(o15, i0, i11);
                case 74:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).recycle(o7, o0);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o0).mStopInFocusable;
                    if (i0 == 0) { block = 78; continue; }
                case 75:
                    i0 = ((api.android.view.View) o13).hasFocusable();
                    if (i0 == 0) { block = 78; continue; }
                case 76:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o14).mFullSpan;
                    if (i0 == 0) { block = 79; continue; }
                case 77:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mRemainingSpans;
                    ((api.java.util.BitSet) o0).clear();
                case 78:
                    i3 = 0;
                    o3 = null;
                    block = 80; continue;
                case 79:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mRemainingSpans;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o15).mIndex;
                    i3 = 0;
                    o3 = null;
                    ((api.java.util.BitSet) o0).set(i1, i3);
                case 80:
                    i9 = i3;
                    i0 = i10;
                    block = 13; continue;
                case 81:
                    if (i0 != 0) { block = 83; continue; }
                case 82:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).recycle(o7, o0);
                case 83:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o0).mLayoutDirection;
                    if (i0 != i2) { block = 85; continue; }
                case 84:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).getMinStart(i0);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getStartAfterPadding();
                    i1 = i1 - i0;
                    block = 86; continue;
                case 85:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).getMaxEnd(i0);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) o6).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    i1 = i0 - i1;
                case 86:
                    if (i1 <= 0) { block = 88; continue; }
                case 87:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o8).mAvailable;
                    i9 = api.java.lang.Math.min(i0, i1);
                    block = 89; continue;
                case 88:
                    i9 = i3;
                case 89:
                    return i9;
            }
        }
    }

    /** findFirstReferenceChildPosition(I)I */
    public static int findFirstReferenceChildPosition(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i2);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    if (i3 < 0) { block = 5; continue; }
                case 3:
                    if (i3 >= arg1) { block = 5; continue; }
                case 4:
                    return i3;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** findLastReferenceChildPosition(I)I */
    public static int findLastReferenceChildPosition(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    if (i1 < 0) { block = 5; continue; }
                case 3:
                    if (i1 >= arg1) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** fixEndGap(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Z)V */
    public static void fixEndGap(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2147483648;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getMaxEnd(i0);
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i0 = i0 - i1;
                    if (i0 <= 0) { block = 6; continue; }
                case 3:
                    i1 = -i0;
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).scrollBy(i1, arg1, arg2);
                    iA1 = -iA1;
                    i0 = i0 - iA1;
                    if (arg3 == 0) { block = 6; continue; }
                case 4:
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    ((api.androidx.recyclerview.widget.OrientationHelper) arg1).offsetChildren(i0);
                case 6:
                    return;
            }
        }
    }

    /** fixStartGap(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Z)V */
    public static void fixStartGap(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x7fffffff;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getMinStart(i0);
                    if (i1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    i1 = i1 - i0;
                    if (i1 <= 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).scrollBy(i1, arg1, arg2);
                    i1 = i1 - iA1;
                    if (arg3 == 0) { block = 6; continue; }
                case 4:
                    if (i1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA2 = -i1;
                    ((api.androidx.recyclerview.widget.OrientationHelper) arg1).offsetChildren(iA2);
                case 6:
                    return;
            }
        }
    }

    /** getMaxEnd(I)I */
    public static int getMaxEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getEndLine(arg1);
                    i1 = 1;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).getEndLine(arg1);
                    if (i2 <= i0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** getMaxStart(I)I */
    public static int getMaxStart(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getStartLine(arg1);
                    i1 = 1;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).getStartLine(arg1);
                    if (i2 <= i0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** getMinEnd(I)I */
    public static int getMinEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getEndLine(arg1);
                    i1 = 1;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).getEndLine(arg1);
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** getMinStart(I)I */
    public static int getMinStart(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getStartLine(arg1);
                    i1 = 1;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[i1];
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).getStartLine(arg1);
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** getNextSpan(Landroidx/recyclerview/widget/LayoutState;)Landroidx/recyclerview/widget/StaggeredGridLayoutManager$Span; */
    public static Object getNextSpan(Object self, Object arg1) throws Throwable {
        Object o0 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg1).mLayoutDirection;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).preferLastSpan(i0);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i0 = i0 - i1;
                    i2 = -1;
                    i3 = i2;
                    block = 3; continue;
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i0 = 0;
                    o0 = null;
                    i3 = i1;
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.LayoutState) arg1).mLayoutDirection;
                    i4 = 0;
                    o4 = null;
                    if (iA1 != i1) { block = 10; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                    i1 = 0x7fffffff;
                case 5:
                    if (i0 == i2) { block = 9; continue; }
                case 6:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i0];
                    i6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).getEndLine(iA1);
                    if (i6 >= i1) { block = 8; continue; }
                case 7:
                    o4 = o5;
                    i1 = i6;
                case 8:
                    i0 = i0 + i3;
                    block = 5; continue;
                case 9:
                    return o4;
                case 10:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    i1 = -2147483648;
                case 11:
                    if (i0 == i2) { block = 15; continue; }
                case 12:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i0];
                    i6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).getStartLine(iA1);
                    if (i6 <= i1) { block = 14; continue; }
                case 13:
                    o4 = o5;
                    i1 = i6;
                case 14:
                    i0 = i0 + i3;
                    block = 11; continue;
                case 15:
                    return o4;
            }
        }
    }

    /** handleUpdate(III)V */
    public static void handleUpdate(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o4 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                case 3:
                    i1 = 8;
                    if (arg3 != i1) { block = 8; continue; }
                case 4:
                    if (arg1 >= arg2) { block = 7; continue; }
                case 5:
                    i2 = arg2 + 1;
                case 6:
                    i3 = arg1;
                    block = 9; continue;
                case 7:
                    i2 = arg1 + 1;
                    i3 = arg2;
                    block = 9; continue;
                case 8:
                    i2 = arg1 + arg2;
                    block = 6; continue;
                case 9:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o4).invalidateAfter(i3);
                    i4 = 1;
                    if (arg3 == i4) { block = 15; continue; }
                case 10:
                    i5 = 2;
                    if (arg3 == i5) { block = 14; continue; }
                case 11:
                    if (arg3 == i1) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) oA3).offsetForRemoval(arg1, i4);
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) oA1).offsetForAddition(arg2, i4);
                    block = 16; continue;
                case 14:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) oA3).offsetForRemoval(arg1, arg2);
                    block = 16; continue;
                case 15:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) oA3).offsetForAddition(arg1, arg2);
                case 16:
                    if (i2 > i0) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                    block = 21; continue;
                case 20:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                case 21:
                    if (i3 > arg1) { block = 23; continue; }
                case 22:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                case 23:
                    return;
            }
        }
    }

    /** measureChildWithDecorationsAndMargin(Landroid/view/View;IIZ)V */
    public static void measureChildWithDecorationsAndMargin(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mTmpRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).calculateItemDecorationsForChild(arg1, o0);
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mTmpRect;
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i1 = i1 + i3;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i2 = ((api.android.graphics.Rect) o2).right;
                    i3 = i3 + i2;
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateSpecWithExtra(arg2, i1, i3);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mTmpRect;
                    i3 = ((api.android.graphics.Rect) o2).top;
                    i1 = i1 + i3;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i3 = i3 + i2;
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateSpecWithExtra(arg3, i1, i3);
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

    /** measureChildWithDecorationsAndMargin(Landroid/view/View;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$LayoutParams;Z)V */
    public static void measureChildWithDecorationsAndMargin$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg2).mFullSpan;
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mFullSizeSpec;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i4 = i4 + i5;
                    iA2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg2).height;
                    iA2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i2, i3, i4, iA2, i1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).measureChildWithDecorationsAndMargin(arg1, i0, iA2, arg3);
                    block = 7; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i3 = i3 + i4;
                    iA2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg2).width;
                    iA2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i0, i2, i3, iA2, i1);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mFullSizeSpec;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).measureChildWithDecorationsAndMargin(arg1, iA2, i0, arg3);
                    block = 7; continue;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg2).width;
                    i0 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i0, i3, i2, i4, i2);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i4 = i4 + i5;
                    iA2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg2).height;
                    iA2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i2, i3, i4, iA2, i1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).measureChildWithDecorationsAndMargin(arg1, i0, iA2, arg3);
                    block = 7; continue;
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i4 = i4 + i5;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) arg2).width;
                    i0 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i0, i3, i4, i5, i1);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    iA2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg2).height;
                    iA2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i3, i2, iA2, i2);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).measureChildWithDecorationsAndMargin(arg1, i0, iA2, arg3);
                case 7:
                    return;
            }
        }
    }

    /** onLayoutChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Z)V */
    public static void onLayoutChildren(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    i2 = -1;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    if (i1 == i2) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleAllViews(arg1);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).reset();
                    return;
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mValid;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    if (i1 != i2) { block = 9; continue; }
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i3;
                    block = 10; continue;
                case 9:
                    i1 = i4;
                case 10:
                    if (i1 == 0) { block = 15; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).reset();
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o5 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).applyPendingSavedState(o0);
                    block = 14; continue;
                case 13:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).resolveShouldLayoutReverse();
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mLayoutFromEnd = i5;
                case 14:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateAnchorInfoForLayout(arg2, o0);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mValid = i4;
                case 15:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o5 != null) { block = 20; continue; }
                case 16:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    if (i5 != i2) { block = 20; continue; }
                case 17:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mLayoutFromEnd;
                    i6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd;
                    if (i5 != i6) { block = 19; continue; }
                case 18:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    i6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutRTL;
                    if (i5 == i6) { block = 20; continue; }
                case 19:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o5).clear();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mInvalidateOffsets = i4;
                case 20:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i5 <= 0) { block = 39; continue; }
                case 21:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o5 == null) { block = 23; continue; }
                case 22:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o5).mSpanOffsetsSize;
                    if (i5 >= i4) { block = 39; continue; }
                case 23:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mInvalidateOffsets;
                    if (i5 == 0) { block = 29; continue; }
                case 24:
                    i1 = i3;
                case 25:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i5) { block = 39; continue; }
                case 26:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).clear();
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mOffset;
                    i6 = -2147483648;
                    if (i5 == i6) { block = 28; continue; }
                case 27:
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o6 = ((Object[]) o6)[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o6).setLine(i5);
                case 28:
                    i1 = i1 + 1;
                    block = 25; continue;
                case 29:
                    if (i1 != 0) { block = 35; continue; }
                case 30:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o1).mSpanReferenceLines;
                    if (o1 != null) { block = 32; continue; }
                case 31:
                    block = 35; continue;
                case 32:
                    i1 = i3;
                case 33:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i5) { block = 39; continue; }
                case 34:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).clear();
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o6).mSpanReferenceLines;
                    i6 = ((int[]) o6)[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).setLine(i6);
                    i1 = i1 + 1;
                    block = 33; continue;
                case 35:
                    i1 = i3;
                case 36:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i1 >= i5) { block = 38; continue; }
                case 37:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i1];
                    i6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    i7 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mOffset;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).cacheReferenceLineAndClear(i6, i7);
                    i1 = i1 + 1;
                    block = 36; continue;
                case 38:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o1).saveSpanReferenceLines(o5);
                case 39:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachAndScrapAttachedViews(arg1);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LayoutState) o1).mRecycle = i3;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLaidOutInvalidFullSpan = i3;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getTotalSpace();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateMeasureSpecs(i1);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mPosition;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateLayoutState(i1, arg2);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mLayoutFromEnd;
                    if (i1 == 0) { block = 41; continue; }
                case 40:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setLayoutStateDirection(i2);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fill(arg1, o1, arg2);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setLayoutStateDirection(i4);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mPosition;
                    i5 = ((api.androidx.recyclerview.widget.LayoutState) o1).mItemDirection;
                    i2 = i2 + i5;
                    ((api.androidx.recyclerview.widget.LayoutState) o1).mCurrentPosition = i2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fill(arg1, o1, arg2);
                    block = 42; continue;
                case 41:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setLayoutStateDirection(i4);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fill(arg1, o1, arg2);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setLayoutStateDirection(i2);
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mPosition;
                    i5 = ((api.androidx.recyclerview.widget.LayoutState) o1).mItemDirection;
                    i2 = i2 + i5;
                    ((api.androidx.recyclerview.widget.LayoutState) o1).mCurrentPosition = i2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fill(arg1, o1, arg2);
                case 42:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).repositionToWrapContentIfNecessary();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i1 <= 0) { block = 46; continue; }
                case 43:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (i1 == 0) { block = 45; continue; }
                case 44:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fixEndGap(arg1, arg2, i4);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fixStartGap(arg1, arg2, i3);
                    block = 46; continue;
                case 45:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fixStartGap(arg1, arg2, i4);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fixEndGap(arg1, arg2, i3);
                case 46:
                    if (arg3 == 0) { block = 54; continue; }
                case 47:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (arg3 != 0) { block = 54; continue; }
                case 48:
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy;
                    if (arg3 == 0) { block = 54; continue; }
                case 49:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (arg3 <= 0) { block = 54; continue; }
                case 50:
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLaidOutInvalidFullSpan;
                    if (arg3 != 0) { block = 52; continue; }
                case 51:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).hasGapsToFix();
                    if (oA3 == null) { block = 54; continue; }
                case 52:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mCheckForGapsRunnable;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeCallbacks(oA3);
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).checkForGaps();
                    if (arg3 == 0) { block = 54; continue; }
                case 53:
                    block = 55; continue;
                case 54:
                    i4 = i3;
                case 55:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (arg3 == 0) { block = 57; continue; }
                case 56:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) oA3).reset();
                case 57:
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) o0).mLayoutFromEnd;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd = arg3;
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutRTL = arg3;
                    if (i4 == 0) { block = 59; continue; }
                case 58:
                    oA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) oA3).reset();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).onLayoutChildren(arg1, arg2, i3);
                case 59:
                    return;
            }
        }
    }

    /** preferLastSpan(I)Z */
    public static int preferLastSpan(Object self, int arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = i3;
                    block = 4; continue;
                case 3:
                    arg1 = i2;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (arg1 == i0) { block = 6; continue; }
                case 5:
                    i2 = i3;
                case 6:
                    return i2;
                case 7:
                    if (arg1 != i1) { block = 9; continue; }
                case 8:
                    arg1 = i3;
                    block = 10; continue;
                case 9:
                    arg1 = i2;
                case 10:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (arg1 != i0) { block = 12; continue; }
                case 11:
                    arg1 = i3;
                    block = 13; continue;
                case 12:
                    arg1 = i2;
                case 13:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    if (arg1 != i0) { block = 15; continue; }
                case 14:
                    i2 = i3;
                case 15:
                    return i2;
            }
        }
    }

    /** prependViewToAllSpans(Landroid/view/View;)V */
    public static void prependViewToAllSpans(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).prependToSpan(arg1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** recycle(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/LayoutState;)V */
    public static void recycle(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mRecycle;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mInfinite;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mAvailable;
                    i1 = -1;
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mLayoutDirection;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    iA2 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mEndLine;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).recycleFromEnd(arg1, iA2);
                    block = 16; continue;
                case 6:
                    iA2 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mStartLine;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).recycleFromStart(arg1, iA2);
                    block = 16; continue;
                case 7:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mLayoutDirection;
                    if (i0 != i1) { block = 12; continue; }
                case 8:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mStartLine;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getMaxStart(i0);
                    i0 = i0 - i1;
                    if (i0 >= 0) { block = 10; continue; }
                case 9:
                    iA2 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mEndLine;
                    block = 11; continue;
                case 10:
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mEndLine;
                    iA2 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mAvailable;
                    iA2 = api.java.lang.Math.min(i0, iA2);
                    iA2 = i1 - iA2;
                case 11:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).recycleFromEnd(arg1, iA2);
                    block = 16; continue;
                case 12:
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mEndLine;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getMinEnd(i0);
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mEndLine;
                    i0 = i0 - i1;
                    if (i0 >= 0) { block = 14; continue; }
                case 13:
                    iA2 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mStartLine;
                    block = 15; continue;
                case 14:
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mStartLine;
                    iA2 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mAvailable;
                    iA2 = api.java.lang.Math.min(i0, iA2);
                    iA2 = iA2 + i1;
                case 15:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).recycleFromStart(arg1, iA2);
                case 16:
                    return;
            }
        }
    }

    /** recycleFromEnd(Landroidx/recyclerview/widget/RecyclerView$Recycler;I)V */
    public static void recycleFromEnd(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 16; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedStart(o2);
                    if (i3 < arg2) { block = 16; continue; }
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getTransformedStartWithDecoration(o2);
                    if (i3 < arg2) { block = 16; continue; }
                case 4:
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o3).mFullSpan;
                    if (i4 == 0) { block = 12; continue; }
                case 5:
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 6:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i4 >= i5) { block = 10; continue; }
                case 7:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i4];
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).mViews;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (i5 != i1) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    i4 = i4 + 1;
                    block = 6; continue;
                case 10:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i3 >= i4) { block = 15; continue; }
                case 11:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o4 = ((Object[]) o4)[i3];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o4).popEnd();
                    i3 = i3 + 1;
                    block = 10; continue;
                case 12:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o3).mSpan;
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o4).mViews;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    if (i4 != i1) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o3).mSpan;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o3).popEnd();
                case 15:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleView(o2, arg1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 16:
                    return;
            }
        }
    }

    /** recycleFromStart(Landroidx/recyclerview/widget/RecyclerView$Recycler;I)V */
    public static void recycleFromStart(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 <= 0) { block = 15; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedEnd(o1);
                    if (i2 > arg2) { block = 15; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getTransformedEndWithDecoration(o1);
                    if (i2 > arg2) { block = 15; continue; }
                case 3:
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o2).mFullSpan;
                    i4 = 1;
                    if (i3 == 0) { block = 11; continue; }
                case 4:
                    i2 = i0;
                case 5:
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i2 >= i3) { block = 9; continue; }
                case 6:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o3 = ((Object[]) o3)[i2];
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o3).mViews;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i2) { block = 14; continue; }
                case 10:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).popStart();
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o2).mSpan;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).mViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != i4) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o2).mSpan;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).popStart();
                case 14:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleView(o1, arg1);
                    block = 0; continue;
                case 15:
                    return;
            }
        }
    }

    /** repositionToWrapContentIfNecessary()V */
    public static void repositionToWrapContentIfNecessary(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getMode();
                    i1 = 0x40000000;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = i1;
                case 3:
                    if (i3 >= i0) { block = 10; continue; }
                case 4:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i3);
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
                    i5 = ((api.androidx.recyclerview.widget.OrientationHelper) o5).getDecoratedMeasurement(o4);
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    if (i6 >= 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    o4 = ((api.android.view.View) o4).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o4).isFullSpan();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    i4 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4));
                case 8:
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5)));
                case 9:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 10:
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getMode();
                    i5 = -2147483648;
                    if (i4 != i5) { block = 12; continue; }
                case 11:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getTotalSpace();
                    i2 = api.java.lang.Math.min(i2, i4);
                case 12:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateMeasureSpecs(i2);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    if (i2 != i3) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    if (i1 >= i0) { block = 24; continue; }
                case 15:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    o4 = ((api.android.view.View) o2).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o4).mFullSpan;
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    block = 23; continue;
                case 17:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    i6 = 1;
                    if (i5 == 0) { block = 20; continue; }
                case 18:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (i5 != i6) { block = 20; continue; }
                case 19:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i7 = i5 + -1;
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o4).mSpan;
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o4).mIndex;
                    i7 = i7 - i4;
                    i7 = -i7;
                    i8 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i7 = i7 * i8;
                    i5 = i5 - i6;
                    i5 = i5 - i4;
                    i4 = -i5;
                    i4 = i4 * i3;
                    i7 = i7 - i4;
                    ((api.android.view.View) o2).offsetLeftAndRight(i7);
                    block = 23; continue;
                case 20:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o4).mSpan;
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o4).mIndex;
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i5 = i5 * i4;
                    i4 = i4 * i3;
                    i7 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (i7 != i6) { block = 22; continue; }
                case 21:
                    i5 = i5 - i4;
                    ((api.android.view.View) o2).offsetLeftAndRight(i5);
                    block = 23; continue;
                case 22:
                    i5 = i5 - i4;
                    ((api.android.view.View) o2).offsetTopAndBottom(i5);
                case 23:
                    i1 = i1 + 1;
                    block = 14; continue;
                case 24:
                    return;
            }
        }
    }

    /** resolveShouldLayoutReverse()V */
    public static void resolveShouldLayoutReverse(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout;
                    i0 = i0 ^ i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout = i0;
                    block = 5; continue;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout = i0;
                case 5:
                    return;
            }
        }
    }

    /** setLayoutStateDirection(I)V */
    public static void setLayoutStateDirection(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LayoutState) o0).mLayoutDirection = arg1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    i2 = 1;
                    i3 = -1;
                    if (arg1 != i3) { block = 2; continue; }
                case 1:
                    arg1 = i2;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    if (i1 != arg1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i3;
                case 6:
                    ((api.androidx.recyclerview.widget.LayoutState) o0).mItemDirection = i2;
                    return;
            }
        }
    }

    /** updateAllRemainingSpans(II)V */
    public static void updateAllRemainingSpans(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 6; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).mViews;
                    i1 = ((api.java.util.ArrayList) o1).isEmpty();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateRemainingSpans(o1, arg1, arg2);
                case 5:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** updateAnchorFromChildren(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$AnchorInfo;)Z */
    public static int updateAnchorFromChildren(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findLastReferenceChildPosition(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstReferenceChildPosition(iA1);
                case 3:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mPosition = iA1;
                    iA1 = -2147483648;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = iA1;
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** updateLayoutState(ILandroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void updateLayoutState(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.LayoutState) o0).mAvailable = i1;
                    ((api.androidx.recyclerview.widget.LayoutState) o0).mCurrentPosition = arg1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).isSmoothScrolling();
                    i2 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getTargetScrollPosition();
                    i0 = -1;
                    if (iA2 == i0) { block = 8; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (iA2 >= arg1) { block = 4; continue; }
                case 3:
                    arg1 = i2;
                    block = 5; continue;
                case 4:
                    arg1 = i1;
                case 5:
                    if (i0 != arg1) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    arg1 = ((api.androidx.recyclerview.widget.OrientationHelper) oA1).getTotalSpace();
                    iA2 = i1;
                    block = 9; continue;
                case 7:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    arg1 = ((api.androidx.recyclerview.widget.OrientationHelper) oA1).getTotalSpace();
                    iA2 = arg1;
                    arg1 = i1;
                    block = 9; continue;
                case 8:
                    arg1 = i1;
                    iA2 = arg1;
                case 9:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getClipToPadding();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getStartAfterPadding();
                    i3 = i3 - iA2;
                    ((api.androidx.recyclerview.widget.LayoutState) o0).mStartLine = i3;
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i0 = i0 + arg1;
                    ((api.androidx.recyclerview.widget.LayoutState) arg2).mEndLine = i0;
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getEnd();
                    i3 = i3 + arg1;
                    ((api.androidx.recyclerview.widget.LayoutState) o0).mEndLine = i3;
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    iA2 = -iA2;
                    ((api.androidx.recyclerview.widget.LayoutState) oA1).mStartLine = iA2;
                case 12:
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LayoutState) oA1).mStopInFocusable = i1;
                    ((api.androidx.recyclerview.widget.LayoutState) oA1).mRecycle = i2;
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getMode();
                    if (iA2 != 0) { block = 15; continue; }
                case 13:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getEnd();
                    if (iA2 != 0) { block = 15; continue; }
                case 14:
                    i1 = i2;
                case 15:
                    ((api.androidx.recyclerview.widget.LayoutState) oA1).mInfinite = i1;
                    return;
            }
        }
    }

    /** updateRemainingSpans(Landroidx/recyclerview/widget/StaggeredGridLayoutManager$Span;II)V */
    public static void updateRemainingSpans(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getDeletedSize();
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (arg2 != i1) { block = 3; continue; }
                case 1:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getStartLine();
                    arg2 = arg2 + i0;
                    if (arg2 > arg3) { block = 5; continue; }
                case 2:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mRemainingSpans;
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).mIndex;
                    ((api.java.util.BitSet) oA2).set(iA1, i2);
                    block = 5; continue;
                case 3:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).getEndLine();
                    arg2 = arg2 - i0;
                    if (arg2 < arg3) { block = 5; continue; }
                case 4:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mRemainingSpans;
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg1).mIndex;
                    ((api.java.util.BitSet) oA2).set(iA1, i2);
                case 5:
                    return;
            }
        }
    }

    /** updateSpecWithExtra(III)I */
    public static int updateSpecWithExtra(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 3; continue; }
                case 1:
                    if (arg3 != 0) { block = 3; continue; }
                case 2:
                    return arg1;
                case 3:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = -2147483648;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    i1 = 0x40000000;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = arg1 - arg2;
                    arg1 = arg1 - arg3;
                    arg2 = 0;
                    oA2 = null;
                    arg1 = api.java.lang.Math.max(arg2, arg1);
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i0);
                    return arg1;
            }
        }
    }

    /** areAllEndsEqual()Z */
    public static int areAllEndsEqual(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    i2 = -2147483648;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getEndLine(i2);
                    i3 = 1;
                    i4 = i3;
                case 1:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i4 >= i5) { block = 5; continue; }
                case 2:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i4];
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).getEndLine(i2);
                    if (i5 == i0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** areAllStartsEqual()Z */
    public static int areAllStartsEqual(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    i2 = -2147483648;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getStartLine(i2);
                    i3 = 1;
                    i4 = i3;
                case 1:
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i4 >= i5) { block = 5; continue; }
                case 2:
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o5 = ((Object[]) o5)[i4];
                    i5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o5).getStartLine(i2);
                    if (i5 == i0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 5:
                    return i3;
            }
        }
    }

    /** assertNotInLayoutOrScroll(Ljava/lang/String;)V */
    public static void assertNotInLayoutOrScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$assertNotInLayoutOrScroll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** canScrollHorizontally()Z */
    public static int canScrollHorizontally(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** canScrollVertically()Z */
    public static int canScrollVertically(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** checkForGaps()Z */
    public static int checkForGaps(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 21; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy;
                    if (i0 == 0) { block = 21; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).isAttachedToWindow();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                    block = 7; continue;
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                case 7:
                    i3 = 1;
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).hasGapsToFix();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).clear();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestSimpleAnimationsInNextLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return i3;
                case 10:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLaidOutInvalidFullSpan;
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    i5 = -1;
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i4 = i5;
                    block = 15; continue;
                case 14:
                    i4 = i3;
                case 15:
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    i2 = i2 + i3;
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o6).getFirstFullSpanItemInRange(i0, i2, i4, i3);
                    if (o6 != null) { block = 17; continue; }
                case 16:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLaidOutInvalidFullSpan = i1;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).forceInvalidateAfter(i2);
                    return i1;
                case 17:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o6).mPosition;
                    i4 = i4 * i5;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o1).getFirstFullSpanItemInRange(i0, i2, i4, i3);
                    if (o0 != null) { block = 19; continue; }
                case 18:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o6).mPosition;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).forceInvalidateAfter(i1);
                    block = 20; continue;
                case 19:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) o0).mPosition;
                    i0 = i0 + i3;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o1).forceInvalidateAfter(i0);
                case 20:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestSimpleAnimationsInNextLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return i3;
                case 21:
                    return i1;
            }
        }
    }

    /** checkLayoutParams(Landroidx/recyclerview/widget/RecyclerView$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams ? 1 : 0);
        return iA1;
    }

    /** collectAdjacentPrefetchPositions(IILandroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectAdjacentPrefetchPositions(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (arg2 == 0) { block = 22; continue; }
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    block = 22; continue;
                case 6:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).prepareLayoutStateForDelta(arg1, arg3);
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrefetchDistances;
                    if (oA1 == null) { block = 8; continue; }
                case 7:
                    arg1 = java.lang.reflect.Array.getLength(oA1);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (arg1 >= arg2) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    oA1 = new int[arg1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrefetchDistances = oA1;
                case 9:
                    arg1 = 0;
                    oA1 = null;
                    arg2 = arg1;
                    i0 = arg2;
                case 10:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (arg2 >= i1) { block = 18; continue; }
                case 11:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i2 = ((api.androidx.recyclerview.widget.LayoutState) o1).mItemDirection;
                    i3 = -1;
                    if (i2 != i3) { block = 14; continue; }
                case 12:
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o1).mStartLine;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[arg2];
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).getStartLine(i1);
                case 13:
                    i1 = i1 - i2;
                    block = 15; continue;
                case 14:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o2 = ((Object[]) o2)[arg2];
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) o1).mEndLine;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o2).getEndLine(i1);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i2 = ((api.androidx.recyclerview.widget.LayoutState) o2).mEndLine;
                    block = 13; continue;
                case 15:
                    if (i1 < 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrefetchDistances;
                    ((int[]) o2)[i0] = i1;
                    i0 = i0 + 1;
                case 17:
                    arg2 = arg2 + 1;
                    block = 10; continue;
                case 18:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrefetchDistances;
                    api.java.util.Arrays.sort(oA2, arg1, i0);
                case 19:
                    if (arg1 >= i0) { block = 22; continue; }
                case 20:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    arg2 = ((api.androidx.recyclerview.widget.LayoutState) oA2).hasMore(arg3);
                    if (arg2 == 0) { block = 22; continue; }
                case 21:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    arg2 = ((api.androidx.recyclerview.widget.LayoutState) oA2).mCurrentPosition;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrefetchDistances;
                    i1 = ((int[]) o1)[arg1];
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry) arg4).addPosition(arg2, i1);
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LayoutState) oA2).mCurrentPosition;
                    i2 = ((api.androidx.recyclerview.widget.LayoutState) oA2).mItemDirection;
                    i1 = i1 + i2;
                    ((api.androidx.recyclerview.widget.LayoutState) oA2).mCurrentPosition = i1;
                    arg1 = arg1 + 1;
                    block = 19; continue;
                case 22:
                    return;
            }
        }
    }

    /** computeHorizontalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).computeScrollExtent(arg1);
        return iA1;
    }

    /** computeHorizontalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).computeScrollOffset(arg1);
        return iA1;
    }

    /** computeHorizontalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).computeScrollRange(arg1);
        return iA1;
    }

    /** computeScrollVectorForPosition(I)Landroid/graphics/PointF; */
    public static Object computeScrollVectorForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).calculateScrollDirectionForPosition(arg1);
                    o0 = api.android.graphics.PointF.$allocate();
                    ((api.android.graphics.PointF) o0).$init();
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.android.graphics.PointF) o0).x = Float.intBitsToFloat(arg1);
                    ((api.android.graphics.PointF) o0).y = Float.intBitsToFloat(i2);
                    block = 5; continue;
                case 4:
                    ((api.android.graphics.PointF) o0).x = Float.intBitsToFloat(i2);
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.android.graphics.PointF) o0).y = Float.intBitsToFloat(arg1);
                case 5:
                    return o0;
            }
        }
    }

    /** computeVerticalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).computeScrollExtent(arg1);
        return iA1;
    }

    /** computeVerticalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).computeScrollOffset(arg1);
        return iA1;
    }

    /** computeVerticalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).computeScrollRange(arg1);
        return iA1;
    }

    /** findFirstCompletelyVisibleItemPositions([I)[I */
    public static Object findFirstCompletelyVisibleItemPositions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    arg1 = new int[iA1];
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 < i1) { block = 7; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).findFirstCompletelyVisibleItemPosition();
                    ((int[]) arg1)[i0] = i1;
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return arg1;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Provided int[]\'s size must be more than or equal to span count. Expected:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ", array size:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** findFirstVisibleItemClosestToEnd(Z)Landroid/view/View; */
    public static Object findFirstVisibleItemClosestToEnd(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i2 = i2 + -1;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i2 < 0) { block = 12; continue; }
                case 2:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i2);
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i5 = ((api.androidx.recyclerview.widget.OrientationHelper) o5).getDecoratedStart(o4);
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getDecoratedEnd(o4);
                    if (i6 <= i0) { block = 11; continue; }
                case 3:
                    if (i5 < i1) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    if (i6 <= i1) { block = 10; continue; }
                case 6:
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    if (o3 != null) { block = 11; continue; }
                case 9:
                    o3 = o4;
                    block = 11; continue;
                case 10:
                    return o4;
                case 11:
                    i2 = i2 + -1;
                    block = 1; continue;
                case 12:
                    return o3;
            }
        }
    }

    /** findFirstVisibleItemClosestToStart(Z)Landroid/view/View; */
    public static Object findFirstVisibleItemClosestToStart(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                case 1:
                    if (i4 >= i2) { block = 12; continue; }
                case 2:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i4);
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getDecoratedStart(o5);
                    o7 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) o7).getDecoratedEnd(o5);
                    if (i7 <= i0) { block = 11; continue; }
                case 3:
                    if (i6 < i1) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    if (i6 >= i0) { block = 10; continue; }
                case 6:
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    if (o3 != null) { block = 11; continue; }
                case 9:
                    o3 = o5;
                    block = 11; continue;
                case 10:
                    return o5;
                case 11:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 12:
                    return o3;
            }
        }
    }

    /** findFirstVisibleItemPositionInt()I */
    public static int findFirstVisibleItemPositionInt(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToEnd(i1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToStart(i1);
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = -1;
                    block = 6; continue;
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 6:
                    return i0;
            }
        }
    }

    /** findFirstVisibleItemPositions([I)[I */
    public static Object findFirstVisibleItemPositions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    arg1 = new int[iA1];
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 < i1) { block = 7; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).findFirstVisibleItemPosition();
                    ((int[]) arg1)[i0] = i1;
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return arg1;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Provided int[]\'s size must be more than or equal to span count. Expected:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ", array size:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** findLastCompletelyVisibleItemPositions([I)[I */
    public static Object findLastCompletelyVisibleItemPositions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    arg1 = new int[iA1];
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 < i1) { block = 7; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).findLastCompletelyVisibleItemPosition();
                    ((int[]) arg1)[i0] = i1;
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return arg1;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Provided int[]\'s size must be more than or equal to span count. Expected:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ", array size:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** findLastVisibleItemPositions([I)[I */
    public static Object findLastVisibleItemPositions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    arg1 = new int[iA1];
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 < i1) { block = 7; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).findLastVisibleItemPosition();
                    ((int[]) arg1)[i0] = i1;
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return arg1;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Provided int[]\'s size must be more than or equal to span count. Expected:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ", array size:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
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
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i1 = -1;
                    i2 = -2;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).$init(i2, i1);
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).$init(i1, i2);
                    return o0;
            }
        }
    }

    /** generateLayoutParams(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.$allocate();
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).$init(arg1, arg2);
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
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).$init(arg1);
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).$init$2(arg1);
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
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$getColumnCountForAccessibility(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** getFirstChildPosition()I */
    public static int getFirstChildPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 3:
                    return i1;
            }
        }
    }

    /** getGapStrategy()I */
    public static int getGapStrategy(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy;
        return i0;
    }

    /** getLastChildPosition()I */
    public static int getLastChildPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = i0 + -1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 3:
                    return i0;
            }
        }
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
        return i0;
    }

    /** getReverseLayout()Z */
    public static int getReverseLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout;
        return i0;
    }

    /** getRowCountForAccessibility(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getRowCountForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$getRowCountForAccessibility(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** getSpanCount()I */
    public static int getSpanCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
        return i0;
    }

    /** hasGapsToFix()Landroid/view/View; */
    public static Object hasGapsToFix(Object self) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = i0 + -1;
                    o2 = api.java.util.BitSet.$allocate();
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.java.util.BitSet) o2).$init(i3);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    ((api.java.util.BitSet) o2).set(i4, i3, i5);
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i6 = -1;
                    if (i3 != i5) { block = 3; continue; }
                case 1:
                    i3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).isLayoutRTL();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i3 = i5;
                    block = 4; continue;
                case 3:
                    i3 = i6;
                case 4:
                    i7 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    i0 = i6;
                    block = 7; continue;
                case 6:
                    i1 = i4;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    i6 = i5;
                case 9:
                    if (i1 == i0) { block = 34; continue; }
                case 10:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    o8 = ((api.android.view.View) o7).getLayoutParams();
                    o8 = bridge.Runtime.cast(o8, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    o9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o8).mSpan;
                    i9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o9).mIndex;
                    i9 = ((api.java.util.BitSet) o2).get(i9);
                    if (i9 == 0) { block = 14; continue; }
                case 11:
                    o9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o8).mSpan;
                    i9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).checkSpanForGap(o9);
                    if (i9 == 0) { block = 13; continue; }
                case 12:
                    return o7;
                case 13:
                    o9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o8).mSpan;
                    i9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o9).mIndex;
                    ((api.java.util.BitSet) o2).clear(i9);
                case 14:
                    i9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o8).mFullSpan;
                    if (i9 == 0) { block = 16; continue; }
                case 15:
                    block = 33; continue;
                case 16:
                    i9 = i1 + i6;
                    if (i9 == i0) { block = 33; continue; }
                case 17:
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i9);
                    i10 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (i10 == 0) { block = 22; continue; }
                case 18:
                    o10 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i10 = ((api.androidx.recyclerview.widget.OrientationHelper) o10).getDecoratedEnd(o7);
                    o11 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i11 = ((api.androidx.recyclerview.widget.OrientationHelper) o11).getDecoratedEnd(o9);
                    if (i10 >= i11) { block = 20; continue; }
                case 19:
                    return o7;
                case 20:
                    if (i10 != i11) { block = 33; continue; }
                case 21:
                    block = 25; continue;
                case 22:
                    o10 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i10 = ((api.androidx.recyclerview.widget.OrientationHelper) o10).getDecoratedStart(o7);
                    o11 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i11 = ((api.androidx.recyclerview.widget.OrientationHelper) o11).getDecoratedStart(o9);
                    if (i10 <= i11) { block = 24; continue; }
                case 23:
                    return o7;
                case 24:
                    if (i10 != i11) { block = 33; continue; }
                case 25:
                    o9 = ((api.android.view.View) o9).getLayoutParams();
                    o9 = bridge.Runtime.cast(o9, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    o8 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o8).mSpan;
                    i8 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o8).mIndex;
                    o9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o9).mSpan;
                    i9 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o9).mIndex;
                    i8 = i8 - i9;
                    if (i8 >= 0) { block = 27; continue; }
                case 26:
                    i8 = i5;
                    block = 28; continue;
                case 27:
                    i8 = i4;
                case 28:
                    if (i3 >= 0) { block = 30; continue; }
                case 29:
                    i9 = i5;
                    block = 31; continue;
                case 30:
                    i9 = i4;
                case 31:
                    if (i8 == i9) { block = 33; continue; }
                case 32:
                    return o7;
                case 33:
                    i1 = i1 + i6;
                    block = 9; continue;
                case 34:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** invalidateSpanAssignments()V */
    public static void invalidateSpanAssignments(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o0).clear();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
        return;
    }

    /** isAutoMeasureEnabled()Z */
    public static int isAutoMeasureEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isLayoutRTL()Z */
    public static int isLayoutRTL(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getLayoutDirection();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** offsetChildrenHorizontal(I)V */
    public static void offsetChildrenHorizontal(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$offsetChildrenHorizontal(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).onOffset(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** offsetChildrenVertical(I)V */
    public static void offsetChildrenVertical(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$offsetChildrenVertical(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).onOffset(arg1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void onDetachedFromWindow(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onDetachedFromWindow(arg1, arg2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mCheckForGapsRunnable;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeCallbacks(arg2);
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (iA2 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o0 = ((Object[]) o0)[iA2];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).clear();
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).requestLayout();
                    return;
            }
        }
    }

    /** onFocusSearchFailed(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object onFocusSearchFailed(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).findContainingItemView(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).resolveShouldLayoutReverse();
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).convertFocusDirectionToLayoutDirection(arg2);
                    i0 = -2147483648;
                    if (arg2 != i0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).mFullSpan;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) o0).mSpan;
                    i3 = 1;
                    if (arg2 != i3) { block = 8; continue; }
                case 7:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                    block = 9; continue;
                case 8:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                case 9:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateLayoutState(i4, arg4);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setLayoutStateDirection(arg2);
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i6 = ((api.androidx.recyclerview.widget.LayoutState) o5).mItemDirection;
                    i6 = i6 + i4;
                    ((api.androidx.recyclerview.widget.LayoutState) o5).mCurrentPosition = i6;
                    o6 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getTotalSpace();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = 0x3eaaaaab;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    i6 = (int) Float.intBitsToFloat(i6);
                    ((api.androidx.recyclerview.widget.LayoutState) o5).mAvailable = i6;
                    o5 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LayoutState) o5).mStopInFocusable = i3;
                    i6 = 0;
                    o6 = null;
                    ((api.androidx.recyclerview.widget.LayoutState) o5).mRecycle = i6;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fill(arg3, o5, arg4);
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd = iA3;
                    if (i2 != 0) { block = 13; continue; }
                case 10:
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).getFocusableViewAfter(i4, arg2);
                    if (arg3 == null) { block = 13; continue; }
                case 11:
                    if (arg3 == arg1) { block = 13; continue; }
                case 12:
                    return arg3;
                case 13:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).preferLastSpan(arg2);
                    if (iA3 == 0) { block = 20; continue; }
                case 14:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    iA3 = iA3 - i3;
                case 15:
                    if (iA3 < 0) { block = 26; continue; }
                case 16:
                    arg4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    arg4 = ((Object[]) arg4)[iA3];
                    arg4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg4).getFocusableViewAfter(i4, arg2);
                    if (arg4 == null) { block = 19; continue; }
                case 17:
                    if (arg4 == arg1) { block = 19; continue; }
                case 18:
                    return arg4;
                case 19:
                    iA3 = iA3 + -1;
                    block = 15; continue;
                case 20:
                    iA3 = i6;
                case 21:
                    iA4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (iA3 >= iA4) { block = 26; continue; }
                case 22:
                    arg4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    arg4 = ((Object[]) arg4)[iA3];
                    arg4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg4).getFocusableViewAfter(i4, arg2);
                    if (arg4 == null) { block = 25; continue; }
                case 23:
                    if (arg4 == arg1) { block = 25; continue; }
                case 24:
                    return arg4;
                case 25:
                    iA3 = iA3 + 1;
                    block = 21; continue;
                case 26:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout;
                    iA3 = iA3 ^ i3;
                    iA4 = -1;
                    if (arg2 != iA4) { block = 28; continue; }
                case 27:
                    iA4 = i3;
                    block = 29; continue;
                case 28:
                    iA4 = i6;
                case 29:
                    if (iA3 != iA4) { block = 31; continue; }
                case 30:
                    iA3 = i3;
                    block = 32; continue;
                case 31:
                    iA3 = i6;
                case 32:
                    if (i2 != 0) { block = 39; continue; }
                case 33:
                    if (iA3 == 0) { block = 35; continue; }
                case 34:
                    iA4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).findFirstPartiallyVisibleItemPosition();
                    block = 36; continue;
                case 35:
                    iA4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).findLastPartiallyVisibleItemPosition();
                case 36:
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).findViewByPosition(iA4);
                    if (arg4 == null) { block = 39; continue; }
                case 37:
                    if (arg4 == arg1) { block = 39; continue; }
                case 38:
                    return arg4;
                case 39:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).preferLastSpan(arg2);
                    if (arg2 == 0) { block = 51; continue; }
                case 40:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    arg2 = arg2 - i3;
                case 41:
                    if (arg2 < 0) { block = 59; continue; }
                case 42:
                    iA4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o0).mIndex;
                    if (arg2 != iA4) { block = 44; continue; }
                case 43:
                    block = 50; continue;
                case 44:
                    if (iA3 == 0) { block = 46; continue; }
                case 45:
                    arg4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    arg4 = ((Object[]) arg4)[arg2];
                    iA4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg4).findFirstPartiallyVisibleItemPosition();
                    block = 47; continue;
                case 46:
                    arg4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    arg4 = ((Object[]) arg4)[arg2];
                    iA4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) arg4).findLastPartiallyVisibleItemPosition();
                case 47:
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).findViewByPosition(iA4);
                    if (arg4 == null) { block = 50; continue; }
                case 48:
                    if (arg4 == arg1) { block = 50; continue; }
                case 49:
                    return arg4;
                case 50:
                    arg2 = arg2 + -1;
                    block = 41; continue;
                case 51:
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i6 >= arg2) { block = 59; continue; }
                case 52:
                    if (iA3 == 0) { block = 54; continue; }
                case 53:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    oA2 = ((Object[]) oA2)[i6];
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) oA2).findFirstPartiallyVisibleItemPosition();
                    block = 55; continue;
                case 54:
                    oA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    oA2 = ((Object[]) oA2)[i6];
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) oA2).findLastPartiallyVisibleItemPosition();
                case 55:
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).findViewByPosition(arg2);
                    if (oA2 == null) { block = 58; continue; }
                case 56:
                    if (oA2 == arg1) { block = 58; continue; }
                case 57:
                    return oA2;
                case 58:
                    i6 = i6 + 1;
                    block = 51; continue;
                case 59:
                    return o1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onInitializeAccessibilityEvent(arg1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 <= 0) { block = 7; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToStart(i0);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemClosestToEnd(i0);
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    if (i1 >= i0) { block = 6; continue; }
                case 5:
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setFromIndex(i1);
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setToIndex(i0);
                    block = 7; continue;
                case 6:
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setFromIndex(i0);
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setToIndex(i1);
                case 7:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfoForItem(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfoForItem(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg3).getLayoutParams();
                    iA2 = (arg1 instanceof api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams ? 1 : 0);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onInitializeAccessibilityNodeInfoForItem(arg3, arg4);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams.class);
                    iA2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    iA3 = 1;
                    if (iA2 != 0) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg1).getSpanIndex();
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg1).mFullSpan;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                case 5:
                    i1 = iA3;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i2 = -1;
                    i3 = -1;
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i0, i1, i2, i3, i4, i5);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg4).setCollectionItemInfo(arg1);
                    block = 9; continue;
                case 6:
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg1).getSpanIndex();
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) arg1).mFullSpan;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                case 8:
                    i3 = iA3;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i0 = -1;
                    i1 = -1;
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i0, i1, i2, i3, i4, i5);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg4).setCollectionItemInfo(arg1);
                case 9:
                    return;
            }
        }
    }

    /** onItemsAdded(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsAdded(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).handleUpdate(arg2, arg3, iA1);
        return;
    }

    /** onItemsChanged(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onItemsChanged(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) arg1).clear();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
        return;
    }

    /** onItemsMoved(Landroidx/recyclerview/widget/RecyclerView;III)V */
    public static void onItemsMoved(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 8;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).handleUpdate(arg2, arg3, iA1);
        return;
    }

    /** onItemsRemoved(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsRemoved(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 2;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).handleUpdate(arg2, arg3, iA1);
        return;
    }

    /** onItemsUpdated(Landroidx/recyclerview/widget/RecyclerView;IILjava/lang/Object;)V */
    public static void onItemsUpdated(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 4;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).handleUpdate(arg2, arg3, iA1);
        return;
    }

    /** onLayoutChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutChildren$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).onLayoutChildren(arg1, arg2, i0);
        return;
    }

    /** onLayoutCompleted(Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutCompleted(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onLayoutCompleted(arg1);
        iA1 = -1;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = iA1;
        iA1 = -2147483648;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState = arg1;
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mAnchorInfo;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg1).reset();
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.class);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.$allocate();
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).$init();
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mReverseLayout = i1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorLayoutFromEnd = i1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutRTL;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mLastLayoutRTL = i1;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLazySpanLookup;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o1).mData;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanLookup = o3;
                    i3 = java.lang.reflect.Array.getLength(o3);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanLookupSize = i3;
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup) o1).mFullSpanItems;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mFullSpanItems = o1;
                    block = 6; continue;
                case 5:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanLookupSize = i2;
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i1 <= 0) { block = 19; continue; }
                case 7:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                    block = 10; continue;
                case 9:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                case 10:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorPosition = i1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).findFirstVisibleItemPositionInt();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mVisibleAnchorPosition = i1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanOffsetsSize = i1;
                    o1 = new int[i1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanOffsets = o1;
                case 11:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (i2 >= i1) { block = 20; continue; }
                case 12:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd;
                    i3 = -2147483648;
                    if (i1 == 0) { block = 16; continue; }
                case 13:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i2];
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).getEndLine(i3);
                    if (i1 == i3) { block = 18; continue; }
                case 14:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getEndAfterPadding();
                case 15:
                    i1 = i1 - i3;
                    block = 18; continue;
                case 16:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = ((Object[]) o1)[i2];
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).getStartLine(i3);
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getStartAfterPadding();
                    block = 15; continue;
                case 18:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanOffsets;
                    ((int[]) o3)[i2] = i1;
                    i2 = i2 + 1;
                    block = 11; continue;
                case 19:
                    i1 = -1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorPosition = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mVisibleAnchorPosition = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mSpanOffsetsSize = i2;
                case 20:
                    return o0;
            }
        }
    }

    /** onScrollStateChanged(I)V */
    public static void onScrollStateChanged(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).checkForGaps();
                case 2:
                    return;
            }
        }
    }

    /** prepareLayoutStateForDelta(ILandroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void prepareLayoutStateForDelta(Object self, int arg1, Object arg2) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                    i2 = i0;
                    block = 3; continue;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                    i2 = -1;
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LayoutState) o3).mRecycle = i0;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateLayoutState(i1, arg2);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).setLayoutStateDirection(i2);
                    arg2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) arg2).mItemDirection;
                    i1 = i1 + i0;
                    ((api.androidx.recyclerview.widget.LayoutState) arg2).mCurrentPosition = i1;
                    arg1 = api.java.lang.Math.abs(arg1);
                    ((api.androidx.recyclerview.widget.LayoutState) arg2).mAvailable = arg1;
                    return;
            }
        }
    }

    /** scrollBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).prepareLayoutStateForDelta(arg1, arg3);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).fill(arg2, o0, arg3);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LayoutState) o0).mAvailable;
                    if (i0 >= iA3) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    if (arg1 >= 0) { block = 7; continue; }
                case 6:
                    arg1 = -iA3;
                    block = 8; continue;
                case 7:
                    arg1 = iA3;
                case 8:
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i0 = -arg1;
                    ((api.androidx.recyclerview.widget.OrientationHelper) arg3).offsetChildren(i0);
                    iA3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLastLayoutFromEnd = iA3;
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LayoutState) arg3).mAvailable = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).recycle(arg2, arg3);
                    return arg1;
                case 9:
                    return i1;
            }
        }
    }

    /** scrollHorizontallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollHorizontallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).scrollBy(arg1, arg2, arg3);
        return arg1;
    }

    /** scrollToPosition(I)V */
    public static void scrollToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mAnchorPosition;
                    if (i1 == arg1) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).invalidateAnchorPositionInfo();
                case 3:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = arg1;
                    arg1 = -2147483648;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** scrollToPositionWithOffset(II)V */
    public static void scrollToPositionWithOffset(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).invalidateAnchorPositionInfo();
                case 2:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = arg1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset = arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** scrollVerticallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollVerticallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).scrollBy(arg1, arg2, arg3);
        return arg1;
    }

    /** setGapStrategy(I)V */
    public static void setGapStrategy(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    i0 = 2;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "invalid gap strategy. Must be GAP_HANDLING_NONE or GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 6:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mGapStrategy = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** setMeasuredDimension(Landroid/graphics/Rect;II)V */
    public static void setMeasuredDimension(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i0 = i0 + i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i1 = i1 + i2;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    i3 = 1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) arg1).height();
                    iA1 = iA1 + i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumHeight();
                    iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg3, iA1, i1);
                    arg3 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    arg3 = arg3 * i1;
                    arg3 = arg3 + i0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumWidth();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg2, arg3, i0);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.android.graphics.Rect) arg1).width();
                    iA1 = iA1 + i0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumWidth();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg2, iA1, i0);
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan;
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    iA1 = iA1 * i0;
                    iA1 = iA1 + i1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumHeight();
                    iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg3, iA1, i0);
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).setMeasuredDimension(arg2, iA1);
                    return;
            }
        }
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "invalid orientation.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mOrientation = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation = o0;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation = oA1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** setReverseLayout(Z)V */
    public static void setReverseLayout(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mReverseLayout;
                    if (i1 == arg1) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) o0).mReverseLayout = arg1;
                case 3:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mReverseLayout = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** setSpanCount(I)V */
    public static void setSpanCount(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).invalidateSpanAssignments();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount = arg1;
                    oA1 = api.java.util.BitSet.$allocate();
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    ((api.java.util.BitSet) oA1).$init(i0);
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mRemainingSpans = oA1;
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    oA1 = new api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span[arg1];
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans = oA1;
                    arg1 = 0;
                    oA1 = null;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
                    if (arg1 >= i0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpans;
                    o1 = api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span.$allocate();
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$Span) o1).$init(self, arg1);
                    ((Object[]) o0)[arg1] = o1;
                    arg1 = arg1 + 1;
                    block = 2; continue;
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                case 5:
                    return;
            }
        }
    }

    /** smoothScrollToPosition(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;I)V */
    public static void smoothScrollToPosition(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg2 = api.androidx.recyclerview.widget.LinearSmoothScroller.$allocate();
        arg1 = ((api.android.view.View) arg1).getContext();
        ((api.androidx.recyclerview.widget.LinearSmoothScroller) arg2).$init(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) arg2).setTargetPosition(arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).startSmoothScroll(arg2);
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
                    o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** updateAnchorFromPendingData(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$AnchorInfo;)Z */
    public static int updateAnchorFromPendingData(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).isPreLayout();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 38; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    i2 = -1;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 38; continue;
                case 3:
                    i3 = -2147483648;
                    if (i0 < 0) { block = 37; continue; }
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    if (i0 < iA1) { block = 6; continue; }
                case 5:
                    block = 37; continue;
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingSavedState;
                    i0 = 1;
                    if (arg1 == null) { block = 11; continue; }
                case 7:
                    i4 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mAnchorPosition;
                    if (i4 == i2) { block = 11; continue; }
                case 8:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState) arg1).mSpanOffsetsSize;
                    if (iA1 >= i0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = i3;
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mPosition = iA1;
                    block = 36; continue;
                case 11:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).findViewByPosition(iA1);
                    if (arg1 == null) { block = 30; continue; }
                case 12:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mShouldReverseLayout;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getLastChildPosition();
                    block = 15; continue;
                case 14:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).getFirstChildPosition();
                case 15:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mPosition = i1;
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset;
                    if (i1 == i3) { block = 20; continue; }
                case 16:
                    i1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mLayoutFromEnd;
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset;
                    i1 = i1 - i2;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedEnd(arg1);
                    i1 = i1 - iA1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = i1;
                    block = 19; continue;
                case 18:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getStartAfterPadding();
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset;
                    i1 = i1 + i2;
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedStart(arg1);
                    i1 = i1 - iA1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = i1;
                case 19:
                    return i0;
                case 20:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedMeasurement(arg1);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getTotalSpace();
                    if (i1 <= i2) { block = 25; continue; }
                case 21:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mLayoutFromEnd;
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    block = 24; continue;
                case 23:
                    arg1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                case 24:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = iA1;
                    return i0;
                case 25:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedStart(arg1);
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getStartAfterPadding();
                    i1 = i1 - i2;
                    if (i1 >= 0) { block = 27; continue; }
                case 26:
                    iA1 = -i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = iA1;
                    return i0;
                case 27:
                    o1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    o2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPrimaryOrientation;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedEnd(arg1);
                    i1 = i1 - iA1;
                    if (i1 >= 0) { block = 29; continue; }
                case 28:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = i1;
                    return i0;
                case 29:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mOffset = i3;
                    block = 36; continue;
                case 30:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mPosition = iA1;
                    i2 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset;
                    if (i2 != i3) { block = 34; continue; }
                case 31:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).calculateScrollDirectionForPosition(iA1);
                    if (iA1 != i0) { block = 33; continue; }
                case 32:
                    i1 = i0;
                case 33:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mLayoutFromEnd = i1;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).assignCoordinateFromPadding();
                    block = 35; continue;
                case 34:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).assignCoordinateFromPadding(i2);
                case 35:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mInvalidateOffsets = i0;
                case 36:
                    return i0;
                case 37:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPosition = i2;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mPendingScrollPositionOffset = i3;
                case 38:
                    return i1;
            }
        }
    }

    /** updateAnchorInfoForLayout(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/StaggeredGridLayoutManager$AnchorInfo;)V */
    public static void updateAnchorInfoForLayout(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateAnchorFromPendingData(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).updateAnchorFromChildren(arg1, arg2);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).assignCoordinateFromPadding();
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager$AnchorInfo) arg2).mPosition = iA1;
                    return;
            }
        }
    }

    /** updateMeasureSpecs(I)V */
    public static void updateMeasureSpecs(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSpanCount;
        i0 = arg1 / i0;
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSizePerSpan = i0;
        o0 = ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mSecondaryOrientation;
        i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getMode();
        arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i0);
        ((api.androidx.recyclerview.widget.StaggeredGridLayoutManager) self).mFullSizeSpec = arg1;
        return;
    }
}
