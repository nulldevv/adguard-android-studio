package lowered.androidx.viewpager2.widget;

/** ScrollEventAdapter.java (androidx.viewpager2.widget.ScrollEventAdapter) */
public final class ScrollEventAdapter {
    public static final int NO_POSITION = -1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_IN_PROGRESS_FAKE_DRAG = 4;
    public static final int STATE_IN_PROGRESS_IMMEDIATE_SCROLL = 3;
    public static final int STATE_IN_PROGRESS_MANUAL_DRAG = 1;
    public static final int STATE_IN_PROGRESS_SMOOTH_SCROLL = 2;
    public int mAdapterState;
    /** Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback; */
    public Object mCallback;
    public boolean mDataSetChangeHappened;
    public boolean mDispatchSelected;
    public int mDragStartPosition;
    public boolean mFakeDragging;
    /** Landroidx/recyclerview/widget/LinearLayoutManager; */
    public Object mLayoutManager;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    public boolean mScrollHappened;
    public int mScrollState;
    /** Landroidx/viewpager2/widget/ScrollEventAdapter$ScrollEventValues; */
    public Object mScrollValues;
    public int mTarget;
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object mViewPager;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) self).$init();
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mViewPager = arg1;
        arg1 = ((api.androidx.viewpager2.widget.ViewPager2) arg1).mRecyclerView;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mRecyclerView = arg1;
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getLayoutManager();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.LinearLayoutManager.class);
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager = arg1;
        arg1 = api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues.$allocate();
        ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) arg1).$init();
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues = arg1;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).resetState();
        return;
    }

    /** dispatchScrolled(IFI)V */
    public static void dispatchScrolled(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) o0).onPageScrolled(arg1, Float.intBitsToFloat(bits2), arg3);
                case 2:
                    return;
            }
        }
    }

    /** dispatchSelected(I)V */
    public static void dispatchSelected(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) o0).onPageSelected(arg1);
                case 2:
                    return;
            }
        }
    }

    /** dispatchStateChanged(I)V */
    public static void dispatchStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState;
                    i1 = 3;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
                    if (i0 != arg1) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState = arg1;
                    o0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mCallback;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) o0).onPageScrollStateChanged(arg1);
                case 7:
                    return;
            }
        }
    }

    /** getPosition()I */
    public static int getPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).findFirstVisibleItemPosition();
        return i0;
    }

    /** isInAnyDraggingState()Z */
    public static int isInAnyDraggingState(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 4;
                    if (i0 != i2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** resetState()V */
    public static void resetState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState = i0;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState = i0;
        o1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o1).reset();
        i1 = -1;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition = i1;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget = i1;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDispatchSelected = i0;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollHappened = i0;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mFakeDragging = i0;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDataSetChangeHappened = i0;
        return;
    }

    /** startDrag(Z)V */
    public static void startDrag(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mFakeDragging = arg1;
                    i0 = 1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 4;
                    block = 3; continue;
                case 2:
                    arg1 = i0;
                case 3:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState = arg1;
                    arg1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget;
                    i1 = -1;
                    if (arg1 == i1) { block = 5; continue; }
                case 4:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition = arg1;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget = i1;
                    block = 7; continue;
                case 5:
                    arg1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition;
                    if (arg1 != i1) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).getPosition();
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition = arg1;
                case 7:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i0);
                    return;
            }
        }
    }

    /** updateScrollEventValues()V */
    public static void updateScrollEventValues(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    o1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o1).findFirstVisibleItemPosition();
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).mPosition = i1;
                    i2 = -1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).reset();
                    return;
                case 2:
                    o2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    o1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o2).findViewByPosition(i1);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).reset();
                    return;
                case 4:
                    o2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o2).getLeftDecorationWidth(o1);
                    o3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).getRightDecorationWidth(o1);
                    o4 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o4).getTopDecorationHeight(o1);
                    o5 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o5).getBottomDecorationHeight(o1);
                    o6 = ((api.android.view.View) o1).getLayoutParams();
                    i7 = (o6 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    o6 = bridge.Runtime.cast(o6, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).leftMargin;
                    i2 = i2 + i7;
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).rightMargin;
                    i3 = i3 + i7;
                    i7 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).topMargin;
                    i4 = i4 + i7;
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o6).bottomMargin;
                    i5 = i5 + i6;
                case 6:
                    i6 = ((api.android.view.View) o1).getHeight();
                    i6 = i6 + i4;
                    i6 = i6 + i5;
                    i5 = ((api.android.view.View) o1).getWidth();
                    i5 = i5 + i2;
                    i5 = i5 + i3;
                    o3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    i3 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o3).getOrientation();
                    if (i3 != 0) { block = 10; continue; }
                case 7:
                    i1 = ((api.android.view.View) o1).getLeft();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mRecyclerView;
                    i2 = ((api.android.view.View) o2).getPaddingLeft();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mViewPager;
                    i2 = ((api.androidx.viewpager2.widget.ViewPager2) o2).isRtl();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i1 = -i1;
                case 9:
                    i6 = i5;
                    block = 11; continue;
                case 10:
                    i1 = ((api.android.view.View) o1).getTop();
                    i1 = i1 - i4;
                    o2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mRecyclerView;
                    i2 = ((api.android.view.View) o2).getPaddingTop();
                    i1 = i1 - i2;
                case 11:
                    i1 = -i1;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).mOffsetPx = i1;
                    if (i1 >= 0) { block = 15; continue; }
                case 12:
                    o1 = api.androidx.viewpager2.widget.AnimateLayoutChangeDetector.$allocate();
                    o2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mLayoutManager;
                    ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) o1).$init(o2);
                    i1 = ((api.androidx.viewpager2.widget.AnimateLayoutChangeDetector) o1).mayHaveInterferingAnimations();
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o2 = api.java.util.Locale.US;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).mOffsetPx;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o3 = "Page can only be offset by a positive amount, not by %d";
                    o0 = api.java.lang.String.format(o2, o3, o0);
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 15:
                    if (i6 != 0) { block = 17; continue; }
                case 16:
                    i1 = 0;
                    o1 = null;
                    block = 18; continue;
                case 17:
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i6);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                case 18:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).mOffset = Float.intBitsToFloat(i1);
                    return;
            }
        }
    }

    /** getRelativeScrollPosition()D */
    public static double getRelativeScrollPosition(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).updateScrollEventValues();
        o0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
        i1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).mPosition;
        l1 = Double.doubleToRawLongBits((double) i1);
        i0 = Float.floatToRawIntBits(((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o0).mOffset);
        l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l3));
        return Double.longBitsToDouble(l1);
    }

    /** getScrollState()I */
    public static int getScrollState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
        return i0;
    }

    /** isDragging()Z */
    public static int isDragging(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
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

    /** isFakeDragging()Z */
    public static int isFakeDragging(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mFakeDragging;
        return i0;
    }

    /** isIdle()Z */
    public static int isIdle(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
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

    /** notifyBeginFakeDrag()V */
    public static void notifyBeginFakeDrag(Object self) throws Throwable {
        int i0 = 0;
        i0 = 4;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState = i0;
        i0 = 1;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).startDrag(i0);
        return;
    }

    /** notifyDataSetChangeHappened()V */
    public static void notifyDataSetChangeHappened(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDataSetChangeHappened = i0;
        return;
    }

    /** notifyEndFakeDrag()V */
    public static void notifyEndFakeDrag(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).isDragging();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mFakeDragging;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mFakeDragging = i0;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).updateScrollEventValues();
                    o1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    i2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o1).mOffsetPx;
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    i1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) o1).mPosition;
                    i2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchSelected(i1);
                case 6:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i0);
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).resetState();
                    block = 8; continue;
                case 7:
                    i0 = 2;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i0);
                case 8:
                    return;
            }
        }
    }

    /** notifyProgrammaticScroll(IZ)V */
    public static void notifyProgrammaticScroll(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = i0;
                    block = 3; continue;
                case 2:
                    arg2 = 3;
                case 3:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState = arg2;
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mFakeDragging = arg2;
                    i1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget;
                    if (i1 == arg1) { block = 5; continue; }
                case 4:
                    arg2 = 1;
                case 5:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget = arg1;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i0);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchSelected(arg1);
                case 7:
                    return;
            }
        }
    }

    /** onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V */
    public static void onScrollStateChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA1 != i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
                    if (iA1 == i1) { block = 4; continue; }
                case 2:
                    if (arg2 != i1) { block = 4; continue; }
                case 3:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).startDrag(i0);
                    return;
                case 4:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).isInAnyDraggingState();
                    i2 = 2;
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    if (arg2 != i2) { block = 9; continue; }
                case 6:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollHappened;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i2);
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDispatchSelected = i1;
                case 8:
                    return;
                case 9:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).isInAnyDraggingState();
                    i1 = -1;
                    if (iA1 == 0) { block = 18; continue; }
                case 10:
                    if (arg2 != 0) { block = 18; continue; }
                case 11:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).updateScrollEventValues();
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollHappened;
                    if (iA1 != 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) arg1).mPosition;
                    if (iA1 == i1) { block = 17; continue; }
                case 13:
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchScrolled(iA1, Float.intBitsToFloat(i3), i0);
                    block = 17; continue;
                case 14:
                    arg1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    i3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) arg1).mOffsetPx;
                    if (i3 != 0) { block = 18; continue; }
                case 15:
                    i3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition;
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) arg1).mPosition;
                    if (i3 == iA1) { block = 17; continue; }
                case 16:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchSelected(iA1);
                case 17:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i0);
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).resetState();
                case 18:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState;
                    if (iA1 != i2) { block = 27; continue; }
                case 19:
                    if (arg2 != 0) { block = 27; continue; }
                case 20:
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDataSetChangeHappened;
                    if (iA1 == 0) { block = 27; continue; }
                case 21:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).updateScrollEventValues();
                    arg1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) arg1).mOffsetPx;
                    if (arg2 != 0) { block = 27; continue; }
                case 22:
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget;
                    iA1 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) arg1).mPosition;
                    if (arg2 == iA1) { block = 26; continue; }
                case 23:
                    if (iA1 != i1) { block = 25; continue; }
                case 24:
                    iA1 = i0;
                case 25:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchSelected(iA1);
                case 26:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i0);
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).resetState();
                case 27:
                    return;
            }
        }
    }

    /** onScrolled(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onScrolled(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollHappened = iA1;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).updateScrollEventValues();
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDispatchSelected;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDispatchSelected = i2;
                    if (arg3 > 0) { block = 7; continue; }
                case 2:
                    if (arg3 != 0) { block = 9; continue; }
                case 3:
                    if (arg2 >= 0) { block = 5; continue; }
                case 4:
                    arg2 = iA1;
                    block = 6; continue;
                case 5:
                    arg2 = i2;
                case 6:
                    oA3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mViewPager;
                    arg3 = ((api.androidx.viewpager2.widget.ViewPager2) oA3).isRtl();
                    if (arg2 != arg3) { block = 9; continue; }
                case 7:
                    oA2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    arg3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mOffsetPx;
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mPosition;
                    arg2 = arg2 + iA1;
                    block = 10; continue;
                case 9:
                    oA2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mPosition;
                case 10:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget = arg2;
                    arg3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mDragStartPosition;
                    if (arg3 == arg2) { block = 16; continue; }
                case 11:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchSelected(arg2);
                    block = 16; continue;
                case 12:
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mAdapterState;
                    if (arg2 != 0) { block = 16; continue; }
                case 13:
                    oA2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mPosition;
                    if (arg2 != i1) { block = 15; continue; }
                case 14:
                    arg2 = i2;
                case 15:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchSelected(arg2);
                case 16:
                    oA2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    arg3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mPosition;
                    if (arg3 != i1) { block = 18; continue; }
                case 17:
                    arg3 = i2;
                case 18:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mOffset);
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mOffsetPx;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchScrolled(arg3, Float.intBitsToFloat(i0), arg2);
                    oA2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollValues;
                    arg3 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mPosition;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mTarget;
                    if (arg3 == i0) { block = 20; continue; }
                case 19:
                    if (i0 != i1) { block = 23; continue; }
                case 20:
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues) oA2).mOffsetPx;
                    if (arg2 != 0) { block = 23; continue; }
                case 21:
                    arg2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mScrollState;
                    if (arg2 == iA1) { block = 23; continue; }
                case 22:
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).dispatchStateChanged(i2);
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).resetState();
                case 23:
                    return;
            }
        }
    }

    /** setOnPageChangeCallback(Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;)V */
    public static void setOnPageChangeCallback(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) self).mCallback = arg1;
        return;
    }
}
