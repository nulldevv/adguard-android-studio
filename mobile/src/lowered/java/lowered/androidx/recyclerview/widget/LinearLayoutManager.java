package lowered.androidx.recyclerview.widget;

/** LinearLayoutManager.java (androidx.recyclerview.widget.LinearLayoutManager) */
public final class LinearLayoutManager {
    public static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = -2147483648;
    public static final float MAX_SCROLL_FACTOR = 0x1.5555560000000p-2f;
    public static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    /** Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo; */
    public Object mAnchorInfo;
    public int mInitialPrefetchItemCount;
    public boolean mLastStackFromEnd;
    /** Landroidx/recyclerview/widget/LinearLayoutManager$LayoutChunkResult; */
    public Object mLayoutChunkResult;
    /** Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState; */
    public Object mLayoutState;
    public int mOrientation;
    /** Landroidx/recyclerview/widget/OrientationHelper; */
    public Object mOrientationHelper;
    /** Landroidx/recyclerview/widget/LinearLayoutManager$SavedState; */
    public Object mPendingSavedState;
    public int mPendingScrollPosition;
    public int mPendingScrollPositionOffset;
    public boolean mRecycleChildrenOnDetach;
    /** [I */
    public int[] mReusableIntPair;
    public boolean mReverseLayout;
    public boolean mShouldReverseLayout;
    public boolean mSmoothScrollbarEnabled;
    public boolean mStackFromEnd;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$init(arg1, i0, i1);
        return;
    }

    /** <init>(Landroid/content/Context;IZ)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$init();
        iA1 = 1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation = iA1;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout = i0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout = i0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd = i0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled = iA1;
        iA1 = -1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = iA1;
        iA1 = -2147483648;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState = arg1;
        arg1 = api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.$allocate();
        ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).$init();
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo = arg1;
        arg1 = api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult.$allocate();
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg1).$init();
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutChunkResult = arg1;
        iA1 = 2;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mInitialPrefetchItemCount = iA1;
        arg1 = new int[iA1];
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair = arg1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).setOrientation(arg2);
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).setReverseLayout(arg3);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$init();
        i0 = 1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout = i1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout = i1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd = i1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled = i0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = i0;
        i0 = -2147483648;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState = o0;
        o0 = api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo.$allocate();
        ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o0).$init();
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo = o0;
        o0 = api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult.$allocate();
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o0).$init();
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutChunkResult = o0;
        i0 = 2;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mInitialPrefetchItemCount = i0;
        o0 = new int[i0];
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair = o0;
        arg1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getProperties(arg1, arg2, arg3, arg4);
        iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).orientation;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).setOrientation(iA2);
        iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).reverseLayout;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).setReverseLayout(iA2);
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) arg1).stackFromEnd;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).setStackFromEnd(iA1);
        return;
    }

    /** computeScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollExtent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i5 = 0, iA1 = 0;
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
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i2 = 1;
                    i0 = i0 ^ i2;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToStart(i0, i2);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ i2;
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToEnd(i0, i2);
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    o0 = arg1;
                    o2 = o3;
                    o3 = o4;
                    o4 = self;
                    iA1 = api.androidx.recyclerview.widget.ScrollbarHelper.computeScrollExtent(o0, o1, o2, o3, o4, i5);
                    return iA1;
            }
        }
    }

    /** computeScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollOffset(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0, iA1 = 0;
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
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i2 = 1;
                    i0 = i0 ^ i2;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToStart(i0, i2);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ i2;
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToEnd(i0, i2);
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    o0 = arg1;
                    o2 = o3;
                    o3 = o4;
                    o4 = self;
                    iA1 = api.androidx.recyclerview.widget.ScrollbarHelper.computeScrollOffset(o0, o1, o2, o3, o4, i5, i6);
                    return iA1;
            }
        }
    }

    /** computeScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeScrollRange(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i5 = 0, iA1 = 0;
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
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i2 = 1;
                    i0 = i0 ^ i2;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToStart(i0, i2);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    i0 = i0 ^ i2;
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleChildClosestToEnd(i0, i2);
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
                    o0 = arg1;
                    o2 = o3;
                    o3 = o4;
                    o4 = self;
                    iA1 = api.androidx.recyclerview.widget.ScrollbarHelper.computeScrollRange(o0, o1, o2, o3, o4, i5);
                    return iA1;
            }
        }
    }

    /** findFirstPartiallyOrCompletelyInvisibleChild()Landroid/view/View; */
    public static Object findFirstPartiallyOrCompletelyInvisibleChild(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
        o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOnePartiallyOrCompletelyInvisibleChild(i0, i1);
        return o0;
    }

    /** findFirstReferenceChild(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object findFirstReferenceChild(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
        i5 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).findReferenceChild(o1, o2, i3, i4, i5);
        return arg1;
    }

    /** findLastPartiallyOrCompletelyInvisibleChild()Landroid/view/View; */
    public static Object findLastPartiallyOrCompletelyInvisibleChild(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
        i0 = i0 + -1;
        i1 = -1;
        o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOnePartiallyOrCompletelyInvisibleChild(i0, i1);
        return o0;
    }

    /** findLastReferenceChild(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object findLastReferenceChild(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
        i4 = i0 + -1;
        i6 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
        i5 = -1;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o1).findReferenceChild(o2, o3, i4, i5, i6);
        return arg1;
    }

    /** findPartiallyOrCompletelyInvisibleChildClosestToEnd()Landroid/view/View; */
    public static Object findPartiallyOrCompletelyInvisibleChildClosestToEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstPartiallyOrCompletelyInvisibleChild();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findLastPartiallyOrCompletelyInvisibleChild();
                case 3:
                    return o0;
            }
        }
    }

    /** findPartiallyOrCompletelyInvisibleChildClosestToStart()Landroid/view/View; */
    public static Object findPartiallyOrCompletelyInvisibleChildClosestToStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findLastPartiallyOrCompletelyInvisibleChild();
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstPartiallyOrCompletelyInvisibleChild();
                case 3:
                    return o0;
            }
        }
    }

    /** findReferenceChildClosestToEnd(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object findReferenceChildClosestToEnd(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstReferenceChild(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findLastReferenceChild(arg1, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** findReferenceChildClosestToStart(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object findReferenceChildClosestToStart(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findLastReferenceChild(arg1, arg2);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstReferenceChild(arg1, arg2);
                case 3:
                    return arg1;
            }
        }
    }

    /** fixLayoutEndGap(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Z)I */
    public static int fixLayoutEndGap(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i0 = i0 - arg1;
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    i0 = -i0;
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollBy(i0, arg2, arg3);
                    iA2 = -iA2;
                    arg1 = arg1 + iA2;
                    if (arg4 == 0) { block = 4; continue; }
                case 2:
                    arg3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA3 = ((api.androidx.recyclerview.widget.OrientationHelper) arg3).getEndAfterPadding();
                    iA3 = iA3 - arg1;
                    if (iA3 <= 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    ((api.androidx.recyclerview.widget.OrientationHelper) oA1).offsetChildren(iA3);
                    iA3 = iA3 + iA2;
                    return iA3;
                case 4:
                    return iA2;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** fixLayoutStartGap(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Z)I */
    public static int fixLayoutStartGap(Object self, int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    i0 = arg1 - i0;
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollBy(i0, arg2, arg3);
                    iA2 = -iA2;
                    arg1 = arg1 + iA2;
                    if (arg4 == 0) { block = 4; continue; }
                case 2:
                    arg3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA3 = ((api.androidx.recyclerview.widget.OrientationHelper) arg3).getStartAfterPadding();
                    arg1 = arg1 - iA3;
                    if (arg1 <= 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    arg4 = -arg1;
                    ((api.androidx.recyclerview.widget.OrientationHelper) arg3).offsetChildren(arg4);
                    iA2 = iA2 - arg1;
                case 4:
                    return iA2;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** getChildClosestToEnd()Landroid/view/View; */
    public static Object getChildClosestToEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    return o0;
            }
        }
    }

    /** getChildClosestToStart()Landroid/view/View; */
    public static Object getChildClosestToStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    return o0;
            }
        }
    }

    /** layoutForPredictiveAnimations(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;II)V */
    public static void layoutForPredictiveAnimations(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).willRunPredictiveAnimations();
                    if (i0 == 0) { block = 21; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 == 0) { block = 21; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (i0 != 0) { block = 21; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).supportsPredictiveItemAnimations();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 21; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).getScrapList();
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i2);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    i4 = i2;
                    i5 = i4;
                    i6 = i5;
                case 6:
                    if (i4 >= i1) { block = 16; continue; }
                case 7:
                    o7 = ((api.java.util.List) o0).get(i4);
                    o7 = bridge.Runtime.cast(o7, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).isRemoved();
                    if (i8 == 0) { block = 9; continue; }
                case 8:
                    block = 15; continue;
                case 9:
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).getLayoutPosition();
                    if (i8 >= i3) { block = 11; continue; }
                case 10:
                    i8 = 1;
                    block = 12; continue;
                case 11:
                    i8 = i2;
                case 12:
                    i9 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i8 == i9) { block = 14; continue; }
                case 13:
                    o8 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).itemView;
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) o8).getDecoratedMeasurement(o7);
                    i5 = i5 + i7;
                    block = 15; continue;
                case 14:
                    o8 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).itemView;
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) o8).getDecoratedMeasurement(o7);
                    i6 = i6 + i7;
                case 15:
                    i4 = i4 + 1;
                    block = 6; continue;
                case 16:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mScrapList = o0;
                    if (i5 <= 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToStart();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillStart(i0, arg3);
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA3).mExtraFillSpace = i5;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA3).mAvailable = i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA3).assignPositionFromScrapList();
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, oA3, arg2, i2);
                case 18:
                    if (i6 <= 0) { block = 20; continue; }
                case 19:
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToEnd();
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(oA3);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillEnd(arg3, arg4);
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA3).mExtraFillSpace = i6;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA3).mAvailable = i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA3).assignPositionFromScrapList();
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, oA3, arg2, i2);
                case 20:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg1).mScrapList = arg2;
                case 21:
                    return;
            }
        }
    }

    /** logChildren()V */
    public static void logChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "internal representation of views on the screen";
                    o1 = "LinearLayoutManager";
                    api.android.util.Log.d(o1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "item ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = ", coord:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedStart(o2);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.android.util.Log.d(o1, o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = "==============";
                    api.android.util.Log.d(o1, o0);
                    return;
            }
        }
    }

    /** recycleByLayoutState(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;)V */
    public static void recycleByLayoutState(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mRecycle;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mInfinite;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mNoRecycleSpace;
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mLayoutDirection;
                    i2 = -1;
                    if (iA2 != i2) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleViewsFromEnd(arg1, i0, i1);
                    block = 6; continue;
                case 5:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleViewsFromStart(arg1, i0, i1);
                case 6:
                    return;
            }
        }
    }

    /** recycleChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;II)V */
    public static void recycleChildren(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != arg3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg3 <= arg2) { block = 6; continue; }
                case 3:
                    arg3 = arg3 + -1;
                case 4:
                    if (arg3 < arg2) { block = 8; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleViewAt(arg3, arg1);
                    arg3 = arg3 + -1;
                    block = 4; continue;
                case 6:
                    if (arg2 <= arg3) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleViewAt(arg2, arg1);
                    arg2 = arg2 + -1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** recycleViewsFromEnd(Landroidx/recyclerview/widget/RecyclerView$Recycler;II)V */
    public static void recycleViewsFromEnd(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEnd();
                    i1 = i1 - arg2;
                    i1 = i1 + arg3;
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (arg2 == 0) { block = 10; continue; }
                case 3:
                    arg2 = 0;
                    oA2 = null;
                    arg3 = arg2;
                case 4:
                    if (arg3 >= i0) { block = 17; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg3);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedStart(o2);
                    if (i3 < i1) { block = 9; continue; }
                case 6:
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getTransformedStartWithDecoration(o2);
                    if (i2 >= i1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg3 = arg3 + 1;
                    block = 4; continue;
                case 9:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleChildren(arg1, arg2, arg3);
                    return;
                case 10:
                    i0 = i0 + -1;
                    arg2 = i0;
                case 11:
                    if (arg2 < 0) { block = 17; continue; }
                case 12:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg2);
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedStart(oA3);
                    if (i2 < i1) { block = 16; continue; }
                case 13:
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    arg3 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getTransformedStartWithDecoration(oA3);
                    if (arg3 >= i1) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg2 = arg2 + -1;
                    block = 11; continue;
                case 16:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleChildren(arg1, i0, arg2);
                case 17:
                    return;
            }
        }
    }

    /** recycleViewsFromStart(Landroidx/recyclerview/widget/RecyclerView$Recycler;II)V */
    public static void recycleViewsFromStart(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = arg2 - arg3;
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    arg3 = arg3 + -1;
                    i0 = arg3;
                case 4:
                    if (i0 < 0) { block = 17; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedEnd(o1);
                    if (i2 > arg2) { block = 9; continue; }
                case 6:
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getTransformedEndWithDecoration(o1);
                    if (i1 <= arg2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i0 + -1;
                    block = 4; continue;
                case 9:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleChildren(arg1, arg3, i0);
                    return;
                case 10:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 11:
                    if (i1 >= arg3) { block = 17; continue; }
                case 12:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedEnd(o2);
                    if (i3 > arg2) { block = 16; continue; }
                case 13:
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getTransformedEndWithDecoration(o2);
                    if (i2 <= arg2) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = i1 + 1;
                    block = 11; continue;
                case 16:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleChildren(arg1, i0, i1);
                case 17:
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
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout;
                    i0 = i0 ^ i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout = i0;
                    block = 5; continue;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout = i0;
                case 5:
                    return;
            }
        }
    }

    /** updateAnchorFromChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;)Z */
    public static int updateAnchorFromChildren(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getFocusedChild();
                    i2 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).isViewValidAsAnchor(o0, arg2);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).assignFromViewAndKeepVisibleRect(o0, iA1);
                    return i2;
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLastStackFromEnd;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    if (i0 == i3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mLayoutFromEnd;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findReferenceChildClosestToEnd(arg1, arg2);
                    block = 10; continue;
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findReferenceChildClosestToStart(arg1, arg2);
                case 10:
                    if (arg1 == null) { block = 20; continue; }
                case 11:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).assignFromView(arg1, i0);
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (iA2 != 0) { block = 19; continue; }
                case 12:
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).supportsPredictiveItemAnimations();
                    if (iA2 == 0) { block = 19; continue; }
                case 13:
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedStart(arg1);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    if (iA2 >= i0) { block = 15; continue; }
                case 14:
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getDecoratedEnd(arg1);
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getStartAfterPadding();
                    if (iA1 >= iA2) { block = 19; continue; }
                case 15:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mLayoutFromEnd;
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    block = 18; continue;
                case 17:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                case 18:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mCoordinate = iA1;
                case 19:
                    return i2;
                case 20:
                    return i1;
            }
        }
    }

    /** updateAnchorFromPendingData(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;)Z */
    public static int updateAnchorFromPendingData(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).isPreLayout();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 38; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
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
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mPosition = iA1;
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i0 = 1;
                    if (arg1 == null) { block = 12; continue; }
                case 7:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) arg1).hasValidAnchor();
                    if (iA1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) arg1).mAnchorLayoutFromEnd;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mLayoutFromEnd = iA1;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o1).mAnchorOffset;
                    iA1 = iA1 - i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                    block = 11; continue;
                case 10:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o1).mAnchorOffset;
                    iA1 = iA1 + i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                case 11:
                    return i0;
                case 12:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset;
                    if (iA1 != i3) { block = 33; continue; }
                case 13:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findViewByPosition(iA1);
                    if (arg1 == null) { block = 24; continue; }
                case 14:
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedMeasurement(arg1);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getTotalSpace();
                    if (i2 <= i3) { block = 16; continue; }
                case 15:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).assignCoordinateFromPadding();
                    return i0;
                case 16:
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedStart(arg1);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getStartAfterPadding();
                    i2 = i2 - i3;
                    if (i2 >= 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mLayoutFromEnd = i1;
                    return i0;
                case 18:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedEnd(arg1);
                    i1 = i1 - i2;
                    if (i1 >= 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mLayoutFromEnd = i0;
                    return i0;
                case 20:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mLayoutFromEnd;
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedEnd(arg1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getTotalSpaceChange();
                    iA1 = iA1 + i1;
                    block = 23; continue;
                case 22:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getDecoratedStart(arg1);
                case 23:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                    block = 32; continue;
                case 24:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (iA1 <= 0) { block = 31; continue; }
                case 25:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg1);
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    if (i2 >= iA1) { block = 27; continue; }
                case 26:
                    iA1 = i0;
                    block = 28; continue;
                case 27:
                    iA1 = i1;
                case 28:
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (iA1 != i2) { block = 30; continue; }
                case 29:
                    i1 = i0;
                case 30:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mLayoutFromEnd = i1;
                case 31:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).assignCoordinateFromPadding();
                case 32:
                    return i0;
                case 33:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mLayoutFromEnd = iA1;
                    if (iA1 == 0) { block = 35; continue; }
                case 34:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset;
                    iA1 = iA1 - i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                    block = 36; continue;
                case 35:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset;
                    iA1 = iA1 + i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg2).mCoordinate = iA1;
                case 36:
                    return i0;
                case 37:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset = i3;
                case 38:
                    return i1;
            }
        }
    }

    /** updateAnchorInfoForLayout(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;)V */
    public static void updateAnchorInfoForLayout(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateAnchorFromPendingData(arg2, arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateAnchorFromChildren(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).assignCoordinateFromPadding();
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    iA1 = iA1 + -1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg3).mPosition = iA1;
                    return;
            }
        }
    }

    /** updateLayoutState(IIZLandroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void updateLayoutState(Object self, int arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).resolveIsInfinite();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mInfinite = i1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mLayoutDirection = arg1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = i1;
                    i2 = 1;
                    ((int[]) o0)[i2] = i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).calculateExtraLayoutSpace(arg4, o0);
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair;
                    iA4 = ((int[]) arg4)[i1];
                    iA4 = api.java.lang.Math.max(i1, iA4);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair;
                    i0 = ((int[]) o0)[i2];
                    i0 = api.java.lang.Math.max(i1, i0);
                    if (arg1 != i2) { block = 2; continue; }
                case 1:
                    i1 = i2;
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i3 = i0;
                    block = 5; continue;
                case 4:
                    i3 = iA4;
                case 5:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA1).mExtraFillSpace = i3;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA4 = i0;
                case 8:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA1).mNoRecycleSpace = iA4;
                    iA4 = -1;
                    if (i1 == 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndPadding();
                    i3 = i3 + i0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) oA1).mExtraFillSpace = i3;
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToEnd();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i2 = iA4;
                case 11:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mItemDirection = i2;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(oA1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mItemDirection;
                    iA4 = iA4 + i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition = iA4;
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA4 = ((api.androidx.recyclerview.widget.OrientationHelper) arg4).getDecoratedEnd(oA1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mOffset = iA4;
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    arg1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg4).getDecoratedEnd(oA1);
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA4 = ((api.androidx.recyclerview.widget.OrientationHelper) arg4).getEndAfterPadding();
                    arg1 = arg1 - iA4;
                    block = 16; continue;
                case 12:
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToStart();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mExtraFillSpace;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getStartAfterPadding();
                    i1 = i1 + i3;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mExtraFillSpace = i1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = iA4;
                case 15:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mItemDirection = i2;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(oA1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mItemDirection;
                    iA4 = iA4 + i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition = iA4;
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA4 = ((api.androidx.recyclerview.widget.OrientationHelper) arg4).getDecoratedStart(oA1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mOffset = iA4;
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    arg1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg4).getDecoratedStart(oA1);
                    arg1 = -arg1;
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA4 = ((api.androidx.recyclerview.widget.OrientationHelper) arg4).getStartAfterPadding();
                    arg1 = arg1 + iA4;
                case 16:
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg4).mAvailable = arg2;
                    if (arg3 == 0) { block = 18; continue; }
                case 17:
                    arg2 = arg2 - arg1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg4).mAvailable = arg2;
                case 18:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg4).mScrollingOffset = arg1;
                    return;
            }
        }
    }

    /** updateLayoutStateToFillEnd(II)V */
    public static void updateLayoutStateToFillEnd(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getEndAfterPadding();
                    i1 = i1 - arg2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mAvailable = i1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mItemDirection = i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition = arg1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mLayoutDirection = i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset = arg2;
                    arg1 = -2147483648;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mScrollingOffset = arg1;
                    return;
            }
        }
    }

    /** updateLayoutStateToFillEnd(Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;)V */
    public static void updateLayoutStateToFillEnd$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).mPosition;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).mCoordinate;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillEnd(i0, iA1);
        return;
    }

    /** updateLayoutStateToFillStart(II)V */
    public static void updateLayoutStateToFillStart(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getStartAfterPadding();
                    i1 = arg2 - i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mAvailable = i1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition = arg1;
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i1 = -1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = i1;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mItemDirection = arg1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mLayoutDirection = i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset = arg2;
                    arg1 = -2147483648;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mScrollingOffset = arg1;
                    return;
            }
        }
    }

    /** updateLayoutStateToFillStart(Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;)V */
    public static void updateLayoutStateToFillStart$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).mPosition;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).mCoordinate;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillStart(i0, iA1);
        return;
    }

    /** assertNotInLayoutOrScroll(Ljava/lang/String;)V */
    public static void assertNotInLayoutOrScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$assertNotInLayoutOrScroll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** calculateExtraLayoutSpace(Landroidx/recyclerview/widget/RecyclerView$State;[I)V */
    public static void calculateExtraLayoutSpace(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getExtraLayoutSpace(arg1);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mLayoutDirection;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = iA1;
                    iA1 = i2;
                case 3:
                    ((int[]) arg2)[i2] = iA1;
                    iA1 = 1;
                    ((int[]) arg2)[iA1] = i0;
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
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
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
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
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

    /** collectAdjacentPrefetchPositions(IILandroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectAdjacentPrefetchPositions(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg2;
                case 3:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (arg2 == 0) { block = 10; continue; }
                case 4:
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    arg2 = 1;
                    if (arg1 <= 0) { block = 8; continue; }
                case 7:
                    i0 = arg2;
                    block = 9; continue;
                case 8:
                    i0 = -1;
                case 9:
                    arg1 = api.java.lang.Math.abs(arg1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutState(i0, arg1, arg2, arg3);
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).collectPrefetchPositionsForLayoutState(arg3, oA1, arg4);
                case 10:
                    return;
            }
        }
    }

    /** collectInitialPrefetchPositions(ILandroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectInitialPrefetchPositions(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).hasValidAnchor();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorLayoutFromEnd;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorPosition;
                    block = 7; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).resolveShouldLayoutReverse();
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    if (i0 != i1) { block = 7; continue; }
                case 4:
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i0 = arg1 + -1;
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 1;
                case 10:
                    i3 = i2;
                case 11:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mInitialPrefetchItemCount;
                    if (i3 >= i4) { block = 15; continue; }
                case 12:
                    if (i0 < 0) { block = 15; continue; }
                case 13:
                    if (i0 >= arg1) { block = 15; continue; }
                case 14:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry) arg2).addPosition(i0, i2);
                    i0 = i0 + i1;
                    i3 = i3 + 1;
                    block = 11; continue;
                case 15:
                    return;
            }
        }
    }

    /** collectPrefetchPositionsForLayoutState(Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;Landroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectPrefetchPositionsForLayoutState(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mCurrentPosition;
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset;
                    iA1 = api.java.lang.Math.max(iA1, iA2);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry) arg3).addPosition(i0, iA1);
                case 3:
                    return;
            }
        }
    }

    /** computeHorizontalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).computeScrollExtent(arg1);
        return iA1;
    }

    /** computeHorizontalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).computeScrollOffset(arg1);
        return iA1;
    }

    /** computeHorizontalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).computeScrollRange(arg1);
        return iA1;
    }

    /** computeScrollVectorForPosition(I)Landroid/graphics/PointF; */
    public static Object computeScrollVectorForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    i2 = 1;
                    if (arg1 >= i1) { block = 4; continue; }
                case 3:
                    i0 = i2;
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == arg1) { block = 6; continue; }
                case 5:
                    i2 = -1;
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.PointF.$allocate();
                    i1 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.PointF) oA1).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    return oA1;
                case 8:
                    oA1 = api.android.graphics.PointF.$allocate();
                    i1 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.PointF) oA1).$init(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    return oA1;
            }
        }
    }

    /** computeVerticalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).computeScrollExtent(arg1);
        return iA1;
    }

    /** computeVerticalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).computeScrollOffset(arg1);
        return iA1;
    }

    /** computeVerticalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).computeScrollRange(arg1);
        return iA1;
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
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = i3;
                case 10:
                    return i1;
                case 11:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i1 = i3;
                case 14:
                    return i1;
                case 15:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i0 = i3;
                case 18:
                    return i0;
                case 19:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i0 = i3;
                case 22:
                    return i0;
                case 23:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 25; continue; }
                case 24:
                    return i1;
                case 25:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (arg1 == 0) { block = 27; continue; }
                case 26:
                    return i0;
                case 27:
                    return i1;
                case 28:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != i1) { block = 30; continue; }
                case 29:
                    return i0;
                case 30:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (arg1 == 0) { block = 32; continue; }
                case 31:
                    return i1;
                case 32:
                    return i0;
            }
        }
    }

    /** createLayoutState()Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState; */
    public static Object createLayoutState(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState.$allocate();
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).$init();
        return o0;
    }

    /** ensureLayoutState()V */
    public static void ensureLayoutState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).createLayoutState();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState = o0;
                case 2:
                    return;
            }
        }
    }

    /** fill(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;Landroidx/recyclerview/widget/RecyclerView$State;Z)I */
    public static int fill(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mAvailable;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset;
                    i2 = -2147483648;
                    if (i1 == i2) { block = 4; continue; }
                case 1:
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    i1 = i1 + i0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset = i1;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleByLayoutState(arg1, arg2);
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mAvailable;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mExtraFillSpace;
                    i1 = i1 + i3;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutChunkResult;
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mInfinite;
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    if (i1 <= 0) { block = 20; continue; }
                case 7:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).hasMore(arg3);
                    if (i4 == 0) { block = 20; continue; }
                case 8:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).resetInternal();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).layoutChunk(arg1, arg3, arg2, o3);
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).mFinished;
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    block = 20; continue;
                case 10:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mOffset;
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).mConsumed;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mLayoutDirection;
                    i5 = i5 * i6;
                    i4 = i4 + i5;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mOffset = i4;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).mIgnoreConsumed;
                    if (i4 == 0) { block = 13; continue; }
                case 11:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrapList;
                    if (o4 != null) { block = 13; continue; }
                case 12:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg3).isPreLayout();
                    if (i4 != 0) { block = 14; continue; }
                case 13:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mAvailable;
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).mConsumed;
                    i4 = i4 - i5;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mAvailable = i4;
                    i1 = i1 - i5;
                case 14:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset;
                    if (i4 == i2) { block = 18; continue; }
                case 15:
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).mConsumed;
                    i4 = i4 + i5;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset = i4;
                    i5 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mAvailable;
                    if (i5 >= 0) { block = 17; continue; }
                case 16:
                    i4 = i4 + i5;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mScrollingOffset = i4;
                case 17:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).recycleByLayoutState(arg1, arg2);
                case 18:
                    if (arg4 == 0) { block = 5; continue; }
                case 19:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) o3).mFocusable;
                    if (i4 == 0) { block = 5; continue; }
                case 20:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mAvailable;
                    i0 = i0 - iA1;
                    return i0;
            }
        }
    }

    /** findFirstCompletelyVisibleItemPosition()I */
    public static int findFirstCompletelyVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i2, i0, i1, i2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 3:
                    return i0;
            }
        }
    }

    /** findFirstVisibleChildClosestToEnd(ZZ)Landroid/view/View; */
    public static Object findFirstVisibleChildClosestToEnd(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i0, i1, arg1, arg2);
                    return oA1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                    i1 = -1;
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i0, i1, arg1, arg2);
                    return oA1;
            }
        }
    }

    /** findFirstVisibleChildClosestToStart(ZZ)Landroid/view/View; */
    public static Object findFirstVisibleChildClosestToStart(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                    i1 = -1;
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i0, i1, arg1, arg2);
                    return oA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i0, i1, arg1, arg2);
                    return oA1;
            }
        }
    }

    /** findFirstVisibleItemPosition()I */
    public static int findFirstVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i2, i0, i2, i1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 3:
                    return i0;
            }
        }
    }

    /** findLastCompletelyVisibleItemPosition()I */
    public static int findLastCompletelyVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i0, i3, i1, i2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 3:
                    return i3;
            }
        }
    }

    /** findLastVisibleItemPosition()I */
    public static int findLastVisibleItemPosition(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findOneVisibleChild(i0, i3, i2, i1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                case 3:
                    return i3;
            }
        }
    }

    /** findOnePartiallyOrCompletelyInvisibleChild(II)Landroid/view/View; */
    public static Object findOnePartiallyOrCompletelyInvisibleChild(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    if (arg2 <= arg1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    if (arg2 >= arg1) { block = 10; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedStart(o1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getStartAfterPadding();
                    if (i0 >= i1) { block = 5; continue; }
                case 4:
                    i0 = 16644;
                    i1 = 16388;
                    block = 6; continue;
                case 5:
                    i0 = 4161;
                    i1 = 4097;
                case 6:
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHorizontalBoundCheck;
                    oA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) o2).findOneViewWithinBoundFlags(arg1, arg2, i0, i1);
                    block = 9; continue;
                case 8:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mVerticalBoundCheck;
                    oA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) o2).findOneViewWithinBoundFlags(arg1, arg2, i0, i1);
                case 9:
                    return oA1;
                case 10:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
                    return oA1;
            }
        }
    }

    /** findOneVisibleChild(IIZZ)Landroid/view/View; */
    public static Object findOneVisibleChild(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    i0 = 320;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 24579;
                    block = 3; continue;
                case 2:
                    arg3 = i0;
                case 3:
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    arg4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg4 != 0) { block = 8; continue; }
                case 7:
                    oA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHorizontalBoundCheck;
                    oA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) oA4).findOneViewWithinBoundFlags(arg1, arg2, arg3, i0);
                    block = 9; continue;
                case 8:
                    oA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mVerticalBoundCheck;
                    oA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) oA4).findOneViewWithinBoundFlags(arg1, arg2, arg3, i0);
                case 9:
                    return oA1;
            }
        }
    }

    /** findReferenceChild(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;III)Landroid/view/View; */
    public static Object findReferenceChild(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getStartAfterPadding();
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) arg2).getEndAfterPadding();
                    if (arg4 <= arg3) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = -1;
                case 3:
                    i1 = 0;
                    o1 = null;
                    o2 = o1;
                case 4:
                    if (arg3 == arg4) { block = 17; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg3);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    if (i4 < 0) { block = 16; continue; }
                case 6:
                    if (i4 >= arg5) { block = 16; continue; }
                case 7:
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o4).isItemRemoved();
                    if (i4 == 0) { block = 10; continue; }
                case 8:
                    if (o2 != null) { block = 16; continue; }
                case 9:
                    o2 = o3;
                    block = 16; continue;
                case 10:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedStart(o3);
                    if (i4 >= iA2) { block = 14; continue; }
                case 11:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedEnd(o3);
                    if (i4 >= iA1) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    return o3;
                case 14:
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    o1 = o3;
                case 16:
                    arg3 = arg3 + i0;
                    block = 4; continue;
                case 17:
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o1 = o2;
                case 20:
                    return o1;
            }
        }
    }

    /** findViewByPosition(I)Landroid/view/View; */
    public static Object findViewByPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    i1 = arg1 - i1;
                    if (i1 < 0) { block = 6; continue; }
                case 3:
                    if (i1 >= i0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    if (i1 != arg1) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$findViewByPosition(arg1);
                    return oA1;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** getExtraLayoutSpace(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getExtraLayoutSpace(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).hasTargetScrollPosition();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getTotalSpace();
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getInitialPrefetchItemCount()I */
    public static int getInitialPrefetchItemCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mInitialPrefetchItemCount;
        return i0;
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
        return i0;
    }

    /** getRecycleChildrenOnDetach()Z */
    public static int getRecycleChildrenOnDetach(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mRecycleChildrenOnDetach;
        return i0;
    }

    /** getReverseLayout()Z */
    public static int getReverseLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout;
        return i0;
    }

    /** getStackFromEnd()Z */
    public static int getStackFromEnd(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
        return i0;
    }

    /** isAutoMeasureEnabled()Z */
    public static int isAutoMeasureEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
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

    /** isSmoothScrollbarEnabled()Z */
    public static int isSmoothScrollbarEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled;
        return i0;
    }

    /** layoutChunk(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutState;Landroidx/recyclerview/widget/LinearLayoutManager$LayoutChunkResult;)V */
    public static void layoutChunk(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).next(arg1);
                    iA2 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mFinished = iA2;
                    return;
                case 2:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o6 = o0;
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mScrapList;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 9; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mLayoutDirection;
                    if (i3 != i1) { block = 5; continue; }
                case 4:
                    i3 = iA2;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    if (i0 != i3) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addView(arg1);
                    block = 15; continue;
                case 8:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addView(arg1, i2);
                    block = 15; continue;
                case 9:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mLayoutDirection;
                    if (i3 != i1) { block = 11; continue; }
                case 10:
                    i3 = iA2;
                    block = 12; continue;
                case 11:
                    i3 = i2;
                case 12:
                    if (i0 != i3) { block = 14; continue; }
                case 13:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addDisappearingView(arg1);
                    block = 15; continue;
                case 14:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addDisappearingView(arg1, i2);
                case 15:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).measureChildWithMargins(arg1, i2, i2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedMeasurement(arg1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mConsumed = i0;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (i0 != iA2) { block = 22; continue; }
                case 16:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).isLayoutRTL();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i0 = i0 - i2;
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedMeasurementInOther(arg1);
                    i2 = i0 - i2;
                    block = 19; continue;
                case 18:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedMeasurementInOther(arg1);
                    i0 = i0 + i2;
                case 19:
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mLayoutDirection;
                    if (i3 != i1) { block = 21; continue; }
                case 20:
                    iA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mOffset;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mConsumed;
                    i1 = iA3 - i1;
                    i5 = iA3;
                    i4 = i0;
                    i3 = i1;
                    block = 25; continue;
                case 21:
                    iA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mOffset;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mConsumed;
                    i1 = i1 + iA3;
                    i3 = iA3;
                    i4 = i0;
                    i5 = i1;
                    block = 25; continue;
                case 22:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedMeasurementInOther(arg1);
                    i2 = i2 + i0;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mLayoutDirection;
                    if (i3 != i1) { block = 24; continue; }
                case 23:
                    iA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mOffset;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mConsumed;
                    i1 = iA3 - i1;
                    i4 = iA3;
                    i3 = i0;
                    i5 = i2;
                    i2 = i1;
                    block = 25; continue;
                case 24:
                    iA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg3).mOffset;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mConsumed;
                    i1 = i1 + iA3;
                    i3 = i0;
                    i4 = i1;
                    i5 = i2;
                    i2 = iA3;
                case 25:
                    o0 = self;
                    o1 = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).layoutDecoratedWithMargins(o1, i2, i3, i4, i5);
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o6).isItemRemoved();
                    if (iA3 != 0) { block = 27; continue; }
                case 26:
                    iA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o6).isItemChanged();
                    if (iA3 == 0) { block = 28; continue; }
                case 27:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mIgnoreConsumed = iA2;
                case 28:
                    iA1 = ((api.android.view.View) arg1).hasFocusable();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutChunkResult) arg4).mFocusable = iA1;
                    return;
            }
        }
    }

    /** onAnchorReady(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/LinearLayoutManager$AnchorInfo;I)V */
    public static void onAnchorReady(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        return;
    }

    /** onDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void onDetachedFromWindow(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onDetachedFromWindow(arg1, arg2);
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mRecycleChildrenOnDetach;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleAllViews(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg2).clear();
                case 2:
                    return;
            }
        }
    }

    /** onFocusSearchFailed(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object onFocusSearchFailed(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).resolveShouldLayoutReverse();
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).convertFocusDirectionToLayoutDirection(arg2);
                    arg2 = -2147483648;
                    if (iA1 != arg2) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o1).getTotalSpace();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x3eaaaaab;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutState(iA1, i1, i2, arg4);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mScrollingOffset = arg2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mRecycle = i2;
                    arg2 = 1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg3, o1, arg4, arg2);
                    arg2 = -1;
                    if (iA1 != arg2) { block = 6; continue; }
                case 5:
                    arg3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findPartiallyOrCompletelyInvisibleChildClosestToStart();
                    block = 7; continue;
                case 6:
                    arg3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findPartiallyOrCompletelyInvisibleChildClosestToEnd();
                case 7:
                    if (iA1 != arg2) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToStart();
                    block = 10; continue;
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToEnd();
                case 10:
                    arg2 = ((api.android.view.View) arg1).hasFocusable();
                    if (arg2 == 0) { block = 14; continue; }
                case 11:
                    if (arg3 != null) { block = 13; continue; }
                case 12:
                    return o0;
                case 13:
                    return arg1;
                case 14:
                    return arg3;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onInitializeAccessibilityEvent(arg1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findFirstVisibleItemPosition();
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setFromIndex(i0);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findLastVisibleItemPosition();
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setToIndex(i0);
                case 2:
                    return;
            }
        }
    }

    /** onLayoutChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutChildren(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i1 = -1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleAllViews(arg1);
                    return;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).hasValidAnchor();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorPosition;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = i0;
                case 7:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mRecycle = i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).resolveShouldLayoutReverse();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getFocusedChild();
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o3).mValid;
                    i5 = 1;
                    if (i4 == 0) { block = 15; continue; }
                case 8:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    if (i4 != i1) { block = 15; continue; }
                case 9:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    if (o0 == null) { block = 16; continue; }
                case 12:
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedStart(o0);
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getEndAfterPadding();
                    if (i3 >= i4) { block = 14; continue; }
                case 13:
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedEnd(o0);
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getStartAfterPadding();
                    if (i3 > i4) { block = 16; continue; }
                case 14:
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o3).assignFromViewAndKeepVisibleRect(o0, i4);
                    block = 16; continue;
                case 15:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o3).reset();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    i3 = i3 ^ i4;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o0).mLayoutFromEnd = i3;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateAnchorInfoForLayout(arg1, arg2, o0);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o0).mValid = i5;
                case 16:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mLastScrollDelta;
                    if (i3 < 0) { block = 18; continue; }
                case 17:
                    i3 = i5;
                    block = 19; continue;
                case 18:
                    i3 = i1;
                case 19:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mLayoutDirection = i3;
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair;
                    ((int[]) o0)[i2] = i2;
                    ((int[]) o0)[i5] = i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).calculateExtraLayoutSpace(arg2, o0);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair;
                    i0 = ((int[]) o0)[i2];
                    i0 = api.java.lang.Math.max(i2, i0);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getStartAfterPadding();
                    i0 = i0 + i3;
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReusableIntPair;
                    i3 = ((int[]) o3)[i5];
                    i3 = api.java.lang.Math.max(i2, i3);
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getEndPadding();
                    i3 = i3 + i4;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (i4 == 0) { block = 30; continue; }
                case 20:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition;
                    if (i4 == i1) { block = 30; continue; }
                case 21:
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset;
                    i7 = -2147483648;
                    if (i6 == i7) { block = 30; continue; }
                case 22:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findViewByPosition(i4);
                    if (o4 == null) { block = 30; continue; }
                case 23:
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i6 == 0) { block = 26; continue; }
                case 24:
                    o6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getEndAfterPadding();
                    o7 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o7).getDecoratedEnd(o4);
                    i6 = i6 - i4;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset;
                case 25:
                    i6 = i6 - i4;
                    block = 27; continue;
                case 26:
                    o6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i4 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getDecoratedStart(o4);
                    o6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o6).getStartAfterPadding();
                    i4 = i4 - i6;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset;
                    block = 25; continue;
                case 27:
                    if (i6 <= 0) { block = 29; continue; }
                case 28:
                    i0 = i0 + i6;
                    block = 30; continue;
                case 29:
                    i3 = i3 - i6;
                case 30:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o4).mLayoutFromEnd;
                    if (i6 == 0) { block = 33; continue; }
                case 31:
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i6 == 0) { block = 34; continue; }
                case 32:
                    i1 = i5;
                    block = 34; continue;
                case 33:
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i6 == 0) { block = 32; continue; }
                case 34:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).onAnchorReady(arg1, arg2, o4, i1);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachAndScrapAttachedViews(arg1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).resolveIsInfinite();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mInfinite = i4;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mIsPreLayout = i4;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mNoRecycleSpace = i2;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o1).mLayoutFromEnd;
                    if (i4 == 0) { block = 39; continue; }
                case 35:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillStart(o1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mExtraFillSpace = i0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, o1, arg2, i2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mAvailable;
                    if (i0 <= 0) { block = 37; continue; }
                case 36:
                    i3 = i3 + i0;
                case 37:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillEnd(o0);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mExtraFillSpace = i3;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mItemDirection;
                    i3 = i3 + i6;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mCurrentPosition = i3;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, o0, arg2, i2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mAvailable;
                    if (i0 <= 0) { block = 43; continue; }
                case 38:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillStart(i4, i1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mExtraFillSpace = i0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, o1, arg2, i2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset;
                    block = 43; continue;
                case 39:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillEnd(o1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mExtraFillSpace = i3;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, o1, arg2, i2);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mOffset;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mCurrentPosition;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mAvailable;
                    if (i1 <= 0) { block = 41; continue; }
                case 40:
                    i0 = i0 + i1;
                case 41:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillStart(o1);
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mExtraFillSpace = i0;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mCurrentPosition;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mItemDirection;
                    i0 = i0 + i6;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o1).mCurrentPosition = i0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, o1, arg2, i2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mAvailable;
                    if (i0 <= 0) { block = 43; continue; }
                case 42:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutStateToFillEnd(i4, i3);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o3).mExtraFillSpace = i0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg1, o3, arg2, i2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mOffset;
                case 43:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 <= 0) { block = 48; continue; }
                case 44:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    i0 = i0 ^ i4;
                    if (i0 == 0) { block = 47; continue; }
                case 45:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fixLayoutEndGap(i3, arg1, arg2, i5);
                    i1 = i1 + i0;
                    i3 = i3 + i0;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fixLayoutStartGap(i1, arg1, arg2, i2);
                case 46:
                    i1 = i1 + i0;
                    i3 = i3 + i0;
                    block = 48; continue;
                case 47:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fixLayoutStartGap(i1, arg1, arg2, i5);
                    i1 = i1 + i0;
                    i3 = i3 + i0;
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fixLayoutEndGap(i3, arg1, arg2, i2);
                    block = 46; continue;
                case 48:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).layoutForPredictiveAnimations(arg1, arg2, i1, i3);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).isPreLayout();
                    if (iA1 != 0) { block = 50; continue; }
                case 49:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    ((api.androidx.recyclerview.widget.OrientationHelper) arg1).onLayoutComplete();
                    block = 51; continue;
                case 50:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).reset();
                case 51:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLastStackFromEnd = iA1;
                    return;
            }
        }
    }

    /** onLayoutCompleted(Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutCompleted(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onLayoutCompleted(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState = arg1;
        iA1 = -1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = iA1;
        iA1 = -2147483648;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset = iA1;
        arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) arg1).reset();
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.LinearLayoutManager$SavedState ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.LinearLayoutManager$SavedState.class);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState = arg1;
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
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.LinearLayoutManager$SavedState.$allocate();
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).$init(o1);
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.LinearLayoutManager$SavedState.$allocate();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).$init();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i1 <= 0) { block = 6; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLastStackFromEnd;
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    i1 = i1 ^ i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorLayoutFromEnd = i1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToEnd();
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getEndAfterPadding();
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedEnd(o1);
                    i2 = i2 - i3;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorOffset = i2;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorPosition = i1;
                    block = 7; continue;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getChildClosestToStart();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorPosition = i2;
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getDecoratedStart(o1);
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o2).getStartAfterPadding();
                    i1 = i1 - i2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).mAnchorOffset = i1;
                    block = 7; continue;
                case 6:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) o0).invalidateAnchor();
                case 7:
                    return o0;
            }
        }
    }

    /** prepareForDrop(Landroid/view/View;Landroid/view/View;II)V */
    public static void prepareForDrop(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "Cannot drop a view during a scroll or layout calculation";
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).assertNotInLayoutOrScroll(oA3);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).resolveShouldLayoutReverse();
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg1);
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg2);
                    i0 = -1;
                    i1 = 1;
                    if (arg3 >= arg4) { block = 2; continue; }
                case 1:
                    arg3 = i1;
                    block = 3; continue;
                case 2:
                    arg3 = i0;
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    if (arg3 != i1) { block = 6; continue; }
                case 5:
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    arg3 = ((api.androidx.recyclerview.widget.OrientationHelper) oA3).getEndAfterPadding();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedStart(arg2);
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedMeasurement(arg1);
                    iA2 = iA2 + iA1;
                    arg3 = arg3 - iA2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollToPositionWithOffset(arg4, arg3);
                    block = 10; continue;
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getEndAfterPadding();
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) oA3).getDecoratedEnd(arg2);
                    iA1 = iA1 - iA2;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollToPositionWithOffset(arg4, iA1);
                    block = 10; continue;
                case 7:
                    if (arg3 != i0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) arg1).getDecoratedStart(arg2);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollToPositionWithOffset(arg4, iA1);
                    block = 10; continue;
                case 9:
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA2 = ((api.androidx.recyclerview.widget.OrientationHelper) oA3).getDecoratedEnd(arg2);
                    oA3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA1 = ((api.androidx.recyclerview.widget.OrientationHelper) oA3).getDecoratedMeasurement(arg1);
                    iA2 = iA2 - iA1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollToPositionWithOffset(arg4, iA2);
                case 10:
                    return;
            }
        }
    }

    /** resolveIsInfinite()Z */
    public static int resolveIsInfinite(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getMode();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEnd();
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

    /** scrollBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).ensureLayoutState();
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i2 = 1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o0).mRecycle = i2;
                    if (arg1 <= 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = -1;
                case 6:
                    i3 = api.java.lang.Math.abs(arg1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).updateLayoutState(i0, i3, i2, arg3);
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) o2).mScrollingOffset;
                    iA2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).fill(arg2, o2, arg3, i1);
                    i4 = i4 + iA2;
                    if (i4 >= 0) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    if (i3 <= i4) { block = 10; continue; }
                case 9:
                    arg1 = i0 * i4;
                case 10:
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    iA3 = -arg1;
                    ((api.androidx.recyclerview.widget.OrientationHelper) arg2).offsetChildren(iA3);
                    arg2 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLayoutState;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) arg2).mLastScrollDelta = arg1;
                    return arg1;
                case 11:
                    return i1;
            }
        }
    }

    /** scrollHorizontallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollHorizontallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollBy(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** scrollToPosition(I)V */
    public static void scrollToPosition(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = arg1;
                    arg1 = -2147483648;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) oA1).invalidateAnchor();
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** scrollToPositionWithOffset(II)V */
    public static void scrollToPositionWithOffset(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPosition = arg1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingScrollPositionOffset = arg2;
                    oA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$SavedState) oA1).invalidateAnchor();
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** scrollVerticallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollVerticallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).scrollBy(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** setInitialPrefetchItemCount(I)V */
    public static void setInitialPrefetchItemCount(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mInitialPrefetchItemCount = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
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
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid orientation:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.androidx.recyclerview.widget.OrientationHelper.createOrientationHelper(self, arg1);
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper = o0;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mAnchorInfo;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$AnchorInfo) o1).mOrientationHelper = o0;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientation = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                case 7:
                    return;
            }
        }
    }

    /** setRecycleChildrenOnDetach(Z)V */
    public static void setRecycleChildrenOnDetach(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mRecycleChildrenOnDetach = arg1;
        return;
    }

    /** setReverseLayout(Z)V */
    public static void setReverseLayout(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mReverseLayout = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** setSmoothScrollbarEnabled(Z)V */
    public static void setSmoothScrollbarEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mSmoothScrollbarEnabled = arg1;
        return;
    }

    /** setStackFromEnd(Z)V */
    public static void setStackFromEnd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).assertNotInLayoutOrScroll(o0);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** shouldMeasureTwice()Z */
    public static int shouldMeasureTwice(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i1 = 0x40000000;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).hasFlexibleChildInBothOrientations();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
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
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mPendingSavedState;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mLastStackFromEnd;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mStackFromEnd;
                    if (i0 != i1) { block = 3; continue; }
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

    /** validateChildOrder()V */
    public static void validateChildOrder(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "validating child count ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "LinearLayoutManager";
                    api.android.util.Log.d(o1, o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    o3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i3 = ((api.androidx.recyclerview.widget.OrientationHelper) o3).getDecoratedStart(o4);
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mShouldReverseLayout;
                    o5 = "detected invalid location";
                    o6 = "detected invalid position. loc invalid? ";
                    if (i4 == 0) { block = 13; continue; }
                case 3:
                    i4 = i1;
                case 4:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i4 >= i7) { block = 23; continue; }
                case 5:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i4);
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o7);
                    o9 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) o9).getDecoratedStart(o7);
                    if (i8 >= i2) { block = 10; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).logChildren();
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    if (i7 >= i3) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i0;
                case 9:
                    ((api.java.lang.StringBuilder) o4).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.RuntimeException) o2).$init(o0);
                    throw (Throwable) o2;
                case 10:
                    if (i7 > i3) { block = 12; continue; }
                case 11:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 12:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).logChildren();
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init(o5);
                    throw (Throwable) o0;
                case 13:
                    i4 = i1;
                case 14:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i4 >= i7) { block = 23; continue; }
                case 15:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i4);
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o7);
                    o9 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).mOrientationHelper;
                    i7 = ((api.androidx.recyclerview.widget.OrientationHelper) o9).getDecoratedStart(o7);
                    if (i8 >= i2) { block = 20; continue; }
                case 16:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).logChildren();
                    o2 = api.java.lang.RuntimeException.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    if (i7 >= i3) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i1 = i0;
                case 19:
                    ((api.java.lang.StringBuilder) o4).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.lang.RuntimeException) o2).$init(o0);
                    throw (Throwable) o2;
                case 20:
                    if (i7 < i3) { block = 22; continue; }
                case 21:
                    i4 = i4 + 1;
                    block = 14; continue;
                case 22:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).logChildren();
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init(o5);
                    throw (Throwable) o0;
                case 23:
                    return;
            }
        }
    }
}
