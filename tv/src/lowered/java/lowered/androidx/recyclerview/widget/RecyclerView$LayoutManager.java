package lowered.androidx.recyclerview.widget;

/** RecyclerView.java (androidx.recyclerview.widget.RecyclerView$LayoutManager) */
public abstract class RecyclerView$LayoutManager {
    public boolean mAutoMeasure;
    /** Landroidx/recyclerview/widget/ChildHelper; */
    public Object mChildHelper;
    public int mHeight;
    public int mHeightMode;
    /** Landroidx/recyclerview/widget/ViewBoundsCheck; */
    public Object mHorizontalBoundCheck;
    /** Landroidx/recyclerview/widget/ViewBoundsCheck$Callback; */
    public Object mHorizontalBoundCheckCallback;
    public boolean mIsAttachedToWindow;
    public boolean mItemPrefetchEnabled;
    public boolean mMeasurementCacheEnabled;
    public int mPrefetchMaxCountObserved;
    public boolean mPrefetchMaxObservedInInitialPrefetch;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    public boolean mRequestedSimpleAnimations;
    /** Landroidx/recyclerview/widget/RecyclerView$SmoothScroller; */
    public Object mSmoothScroller;
    /** Landroidx/recyclerview/widget/ViewBoundsCheck; */
    public Object mVerticalBoundCheck;
    /** Landroidx/recyclerview/widget/ViewBoundsCheck$Callback; */
    public Object mVerticalBoundCheckCallback;
    public int mWidth;
    public int mWidthMode;

    /** generateDefaultLayoutParams()Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public abstract Object generateDefaultLayoutParams();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager$1.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$1) o0).$init(self);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHorizontalBoundCheckCallback = o0;
        o1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager$2.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$2) o1).$init(self);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mVerticalBoundCheckCallback = o1;
        o2 = api.androidx.recyclerview.widget.ViewBoundsCheck.$allocate();
        ((api.androidx.recyclerview.widget.ViewBoundsCheck) o2).$init(o0);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHorizontalBoundCheck = o2;
        o0 = api.androidx.recyclerview.widget.ViewBoundsCheck.$allocate();
        ((api.androidx.recyclerview.widget.ViewBoundsCheck) o0).$init(o1);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mVerticalBoundCheck = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRequestedSimpleAnimations = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mIsAttachedToWindow = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mAutoMeasure = i0;
        i0 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mMeasurementCacheEnabled = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mItemPrefetchEnabled = i0;
        return;
    }

    /** addViewInt(Landroid/view/View;IZ)V */
    public static void addViewInt(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg3 != 0) { block = 4; continue; }
                case 1:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isRemoved();
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView) oA3).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) oA3).removeFromDisappearedInLayout(o0);
                    block = 5; continue;
                case 4:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView) oA3).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) oA3).addToDisappearedInLayout(o0);
                case 5:
                    oA3 = ((api.android.view.View) arg1).getLayoutParams();
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).wasReturnedFromScrap();
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 18; continue; }
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isScrap();
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 18; continue;
                case 8:
                    o1 = ((api.android.view.View) arg1).getParent();
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o1 != o3) { block = 15; continue; }
                case 9:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).indexOfChild(arg1);
                    i3 = -1;
                    if (arg2 != i3) { block = 11; continue; }
                case 10:
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    arg2 = ((api.androidx.recyclerview.widget.ChildHelper) oA2).getChildCount();
                case 11:
                    if (i1 == i3) { block = 14; continue; }
                case 12:
                    if (i1 == arg2) { block = 22; continue; }
                case 13:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).moveView(i1, arg2);
                    block = 22; continue;
                case 14:
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Added View has RecyclerView as parent but view is not a real child. Unfiltered index:";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    iA1 = ((api.android.view.ViewGroup) o0).indexOfChild(arg1);
                    ((api.java.lang.StringBuilder) oA3).append(iA1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).exceptionLabel();
                    ((api.java.lang.StringBuilder) oA3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 15:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) o1).addView(arg1, arg2, i2);
                    arg2 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA3).mInsetsDirty = arg2;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    if (oA2 == null) { block = 22; continue; }
                case 16:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) oA2).isRunning();
                    if (arg2 == 0) { block = 22; continue; }
                case 17:
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) oA2).onChildAttachedToWindow(arg1);
                    block = 22; continue;
                case 18:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isScrap();
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).unScrap();
                    block = 21; continue;
                case 20:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).clearReturnedFromScrapFlag();
                case 21:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    o3 = ((api.android.view.View) arg1).getLayoutParams();
                    ((api.androidx.recyclerview.widget.ChildHelper) o1).attachViewToParent(arg1, arg2, o3, i2);
                case 22:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA3).mPendingInvalidate;
                    if (iA1 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    ((api.android.view.View) arg1).invalidate();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA3).mPendingInvalidate = i2;
                case 24:
                    return;
            }
        }
    }

    /** chooseSize(III)I */
    public static int chooseSize(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = -2147483648;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 0x40000000;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.Math.max(arg2, arg3);
                case 3:
                    return arg1;
                case 4:
                    arg2 = api.java.lang.Math.max(arg2, arg3);
                    arg1 = api.java.lang.Math.min(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** detachViewInternal(ILandroid/view/View;)V */
    public static void detachViewInternal(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
        ((api.androidx.recyclerview.widget.ChildHelper) arg2).detachViewFromParent(arg1);
        return;
    }

    /** getChildMeasureSpec(IIIIZ)I */
    public static int getChildMeasureSpec(int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 - arg3;
                    arg3 = 0;
                    oA2 = null;
                    arg1 = api.java.lang.Math.max(arg3, arg1);
                    i0 = -2;
                    i1 = -1;
                    i2 = -2147483648;
                    i3 = 0x40000000;
                    if (arg5 == 0) { block = 8; continue; }
                case 1:
                    if (arg4 < 0) { block = 3; continue; }
                case 2:
                    arg2 = i3;
                    block = 18; continue;
                case 3:
                    if (arg4 != i1) { block = 7; continue; }
                case 4:
                    if (arg2 == i2) { block = 11; continue; }
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    if (arg2 == i3) { block = 11; continue; }
                case 7:
                    arg2 = arg3;
                    arg4 = arg2;
                    block = 18; continue;
                case 8:
                    if (arg4 < 0) { block = 10; continue; }
                case 9:
                    block = 2; continue;
                case 10:
                    if (arg4 != i1) { block = 12; continue; }
                case 11:
                    arg4 = arg1;
                    block = 18; continue;
                case 12:
                    if (arg4 != i0) { block = 7; continue; }
                case 13:
                    if (arg2 == i2) { block = 17; continue; }
                case 14:
                    if (arg2 != i3) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    arg4 = arg1;
                    arg2 = arg3;
                    block = 18; continue;
                case 17:
                    arg4 = arg1;
                    arg2 = i2;
                case 18:
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg4, arg2);
                    return arg1;
            }
        }
    }

    /** getChildMeasureSpec(IIIZ)I */
    public static int getChildMeasureSpec$2(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 - arg2;
                    arg2 = 0;
                    oA1 = null;
                    arg1 = api.java.lang.Math.max(arg2, arg1);
                    i0 = 0x40000000;
                    if (arg4 == 0) { block = 4; continue; }
                case 1:
                    if (arg3 < 0) { block = 3; continue; }
                case 2:
                    arg2 = i0;
                    block = 10; continue;
                case 3:
                    arg3 = arg2;
                    block = 10; continue;
                case 4:
                    if (arg3 < 0) { block = 6; continue; }
                case 5:
                    block = 2; continue;
                case 6:
                    arg4 = -1;
                    if (arg3 != arg4) { block = 8; continue; }
                case 7:
                    arg3 = arg1;
                    block = 2; continue;
                case 8:
                    arg4 = -2;
                    if (arg3 != arg4) { block = 3; continue; }
                case 9:
                    arg2 = -2147483648;
                    arg3 = arg1;
                case 10:
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg3, arg2);
                    return arg1;
            }
        }
    }

    /** getChildRectangleOnScreenScrollAmount(Landroid/view/View;Landroid/graphics/Rect;)[I */
    public static Object getChildRectangleOnScreenScrollAmount(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i2 = i2 - i3;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i3 = i3 - i4;
                    i4 = ((api.android.view.View) arg1).getLeft();
                    i5 = ((api.android.graphics.Rect) arg2).left;
                    i4 = i4 + i5;
                    i5 = ((api.android.view.View) arg1).getScrollX();
                    i4 = i4 - i5;
                    i5 = ((api.android.view.View) arg1).getTop();
                    i6 = ((api.android.graphics.Rect) arg2).top;
                    i5 = i5 + i6;
                    iA1 = ((api.android.view.View) arg1).getScrollY();
                    i5 = i5 - iA1;
                    iA1 = ((api.android.graphics.Rect) arg2).width();
                    iA1 = iA1 + i4;
                    iA2 = ((api.android.graphics.Rect) arg2).height();
                    iA2 = iA2 + i5;
                    i4 = i4 - i0;
                    i0 = 0;
                    o0 = null;
                    i6 = api.java.lang.Math.min(i0, i4);
                    i5 = i5 - i1;
                    i1 = api.java.lang.Math.min(i0, i5);
                    iA1 = iA1 - i2;
                    i2 = api.java.lang.Math.max(i0, iA1);
                    iA2 = iA2 - i3;
                    iA2 = api.java.lang.Math.max(i0, iA2);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getLayoutDirection();
                    i3 = 1;
                    if (i0 != i3) { block = 4; continue; }
                case 1:
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i2 = api.java.lang.Math.max(i6, iA1);
                    block = 8; continue;
                case 4:
                    if (i6 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i6 = api.java.lang.Math.min(i4, i2);
                case 7:
                    i2 = i6;
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = api.java.lang.Math.min(i5, iA2);
                case 11:
                    arg1 = new int[] {i2, i1};
                    return arg1;
            }
        }
    }

    /** getProperties(Landroid/content/Context;Landroid/util/AttributeSet;II)Landroidx/recyclerview/widget/RecyclerView$LayoutManager$Properties; */
    public static Object getProperties(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) o0).$init();
        o1 = api.androidx.recyclerview.R$styleable.RecyclerView;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, arg4);
        iA1 = api.androidx.recyclerview.R$styleable.RecyclerView_android_orientation;
        arg3 = 1;
        iA1 = ((api.android.content.res.TypedArray) arg1).getInt(iA1, arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) o0).orientation = iA1;
        iA1 = api.androidx.recyclerview.R$styleable.RecyclerView_spanCount;
        iA1 = ((api.android.content.res.TypedArray) arg1).getInt(iA1, arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) o0).spanCount = iA1;
        iA1 = api.androidx.recyclerview.R$styleable.RecyclerView_reverseLayout;
        arg3 = 0;
        oA2 = null;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA1, arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) o0).reverseLayout = iA1;
        iA1 = api.androidx.recyclerview.R$styleable.RecyclerView_stackFromEnd;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA1, arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties) o0).stackFromEnd = iA1;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return o0;
    }

    /** isFocusedChildVisibleAfterScrolling(Landroidx/recyclerview/widget/RecyclerView;II)Z */
    public static int isFocusedChildVisibleAfterScrolling(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.ViewGroup) arg1).getFocusedChild();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i3 = i3 - i4;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i4 = i4 - i5;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o5).mTempRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getDecoratedBoundsWithMargins(arg1, o5);
                    iA1 = ((api.android.graphics.Rect) o5).left;
                    iA1 = iA1 - arg2;
                    if (iA1 >= i3) { block = 8; continue; }
                case 3:
                    iA1 = ((api.android.graphics.Rect) o5).right;
                    iA1 = iA1 - arg2;
                    if (iA1 <= i1) { block = 8; continue; }
                case 4:
                    iA1 = ((api.android.graphics.Rect) o5).top;
                    iA1 = iA1 - arg3;
                    if (iA1 >= i4) { block = 8; continue; }
                case 5:
                    iA1 = ((api.android.graphics.Rect) o5).bottom;
                    iA1 = iA1 - arg3;
                    if (iA1 > i2) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                    return iA1;
                case 8:
                    return i0;
            }
        }
    }

    /** isMeasurementUpToDate(III)Z */
    public static int isMeasurementUpToDate(int arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i1 = 0;
                    o1 = null;
                    if (arg3 <= 0) { block = 3; continue; }
                case 1:
                    if (arg1 == arg3) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    arg3 = -2147483648;
                    i2 = 1;
                    if (i0 == arg3) { block = 11; continue; }
                case 4:
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    arg3 = 0x40000000;
                    if (i0 == arg3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    if (arg2 != arg1) { block = 9; continue; }
                case 8:
                    i1 = i2;
                case 9:
                    return i1;
                case 10:
                    return i2;
                case 11:
                    if (arg2 < arg1) { block = 13; continue; }
                case 12:
                    i1 = i2;
                case 13:
                    return i1;
            }
        }
    }

    /** scrapOrRecycleView(Landroidx/recyclerview/widget/RecyclerView$Recycler;ILandroid/view/View;)V */
    public static void scrapOrRecycleView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg3);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).shouldIgnore();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isInvalid();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isRemoved();
                    if (i1 != 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mAdapter;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).hasStableIds();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeViewAt(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).recycleViewHolderInternal(o0);
                    block = 7; continue;
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachViewAt(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).scrapView(arg3);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) arg1).onViewDetached(o0);
                case 7:
                    return;
            }
        }
    }

    /** addDisappearingView(Landroid/view/View;)V */
    public static void addDisappearingView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addDisappearingView(arg1, i0);
        return;
    }

    /** addDisappearingView(Landroid/view/View;I)V */
    public static void addDisappearingView$2(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addViewInt(arg1, arg2, i0);
        return;
    }

    /** addView(Landroid/view/View;)V */
    public static void addView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addView(arg1, i0);
        return;
    }

    /** addView(Landroid/view/View;I)V */
    public static void addView$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addViewInt(arg1, arg2, i0);
        return;
    }

    /** assertInLayoutOrScroll(Ljava/lang/String;)V */
    public static void assertInLayoutOrScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertInLayoutOrScroll(arg1);
                case 2:
                    return;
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
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).assertNotInLayoutOrScroll(arg1);
                case 2:
                    return;
            }
        }
    }

    /** attachView(Landroid/view/View;)V */
    public static void attachView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).attachView(arg1, i0);
        return;
    }

    /** attachView(Landroid/view/View;I)V */
    public static void attachView$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).attachView(arg1, arg2, o0);
        return;
    }

    /** attachView(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$LayoutParams;)V */
    public static void attachView$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isRemoved();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o1).addToDisappearedInLayout(o0);
                    block = 3; continue;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o1).removeFromDisappearedInLayout(o0);
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isRemoved();
                    ((api.androidx.recyclerview.widget.ChildHelper) o1).attachViewToParent(arg1, arg2, arg3, i0);
                    return;
            }
        }
    }

    /** calculateItemDecorationsForChild(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void calculateItemDecorationsForChild(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.graphics.Rect) arg2).set(iA1, iA1, iA1, iA1);
                    return;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getItemDecorInsetsForChild(arg1);
                    ((api.android.graphics.Rect) arg2).set(arg1);
                    return;
            }
        }
    }

    /** canScrollHorizontally()Z */
    public static int canScrollHorizontally(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** canScrollVertically()Z */
    public static int canScrollVertically(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** checkLayoutParams(Landroidx/recyclerview/widget/RecyclerView$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** collectAdjacentPrefetchPositions(IILandroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectAdjacentPrefetchPositions(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        return;
    }

    /** collectInitialPrefetchPositions(ILandroidx/recyclerview/widget/RecyclerView$LayoutManager$LayoutPrefetchRegistry;)V */
    public static void collectInitialPrefetchPositions(Object self, int arg1, Object arg2) throws Throwable {
        return;
    }

    /** computeHorizontalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** computeHorizontalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** computeHorizontalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** computeVerticalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** computeVerticalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** computeVerticalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollRange(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** detachAndScrapAttachedViews(Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void detachAndScrapAttachedViews(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).scrapOrRecycleView(arg1, i0, o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** detachAndScrapView(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void detachAndScrapView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
        i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).indexOfChild(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).scrapOrRecycleView(arg2, i0, arg1);
        return;
    }

    /** detachAndScrapViewAt(ILandroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void detachAndScrapViewAt(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).scrapOrRecycleView(arg2, arg1, o0);
        return;
    }

    /** detachView(Landroid/view/View;)V */
    public static void detachView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).indexOfChild(arg1);
                    if (i0 < 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachViewInternal(i0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** detachViewAt(I)V */
    public static void detachViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachViewInternal(arg1, o0);
        return;
    }

    /** dispatchAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void dispatchAttachedToWindow(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mIsAttachedToWindow = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onAttachedToWindow(arg1);
        return;
    }

    /** dispatchDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void dispatchDetachedFromWindow(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mIsAttachedToWindow = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onDetachedFromWindow(arg1, arg2);
        return;
    }

    /** endAnimation(Landroid/view/View;)V */
    public static void endAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mItemAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).endAnimation(arg1);
                case 2:
                    return;
            }
        }
    }

    /** findContainingItemView(Landroid/view/View;)Landroid/view/View; */
    public static Object findContainingItemView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).findContainingItemView(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).isHidden(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    return arg1;
            }
        }
    }

    /** findViewByPosition(I)Landroid/view/View; */
    public static Object findViewByPosition(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).getLayoutPosition();
                    if (i4 != arg1) { block = 9; continue; }
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 != 0) { block = 9; continue; }
                case 6:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mState;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) o4).isPreLayout();
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** generateLayoutParams(Landroid/content/Context;Landroid/util/AttributeSet;)Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).$init(arg1, arg2);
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
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).$init(arg1);
                    return o0;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).$init$2(arg1);
                    return o0;
                case 4:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).$init$3(arg1);
                    return o0;
            }
        }
    }

    /** getBaseline()I */
    public static int getBaseline(Object self) throws Throwable {
        int i0 = 0;
        i0 = -1;
        return i0;
    }

    /** getBottomDecorationHeight(Landroid/view/View;)I */
    public static int getBottomDecorationHeight(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).mDecorInsets;
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        return iA1;
    }

    /** getChildAt(I)Landroid/view/View; */
    public static Object getChildAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildAt(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return oA1;
            }
        }
    }

    /** getChildCount()I */
    public static int getChildCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getClipToPadding()Z */
    public static int getClipToPadding(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mClipToPadding;
                    if (i0 == 0) { block = 3; continue; }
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

    /** getColumnCountForAccessibility(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getColumnCountForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    iA2 = 1;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollHorizontally();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).getItemCount();
                case 5:
                    return iA2;
            }
        }
    }

    /** getDecoratedBottom(Landroid/view/View;)I */
    public static int getDecoratedBottom(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getBottom();
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getBottomDecorationHeight(arg1);
        i0 = i0 + iA1;
        return i0;
    }

    /** getDecoratedBoundsWithMargins(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getDecoratedBoundsWithMargins(Object self, Object arg1, Object arg2) throws Throwable {
        api.androidx.recyclerview.widget.RecyclerView.getDecoratedBoundsWithMarginsInt(arg1, arg2);
        return;
    }

    /** getDecoratedLeft(Landroid/view/View;)I */
    public static int getDecoratedLeft(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getLeft();
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getLeftDecorationWidth(arg1);
        i0 = i0 - iA1;
        return i0;
    }

    /** getDecoratedMeasuredHeight(Landroid/view/View;)I */
    public static int getDecoratedMeasuredHeight(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
        iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
        i1 = ((api.android.graphics.Rect) o0).top;
        iA1 = iA1 + i1;
        i0 = ((api.android.graphics.Rect) o0).bottom;
        iA1 = iA1 + i0;
        return iA1;
    }

    /** getDecoratedMeasuredWidth(Landroid/view/View;)I */
    public static int getDecoratedMeasuredWidth(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
        iA1 = ((api.android.view.View) arg1).getMeasuredWidth();
        i1 = ((api.android.graphics.Rect) o0).left;
        iA1 = iA1 + i1;
        i0 = ((api.android.graphics.Rect) o0).right;
        iA1 = iA1 + i0;
        return iA1;
    }

    /** getDecoratedRight(Landroid/view/View;)I */
    public static int getDecoratedRight(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getRight();
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getRightDecorationWidth(arg1);
        i0 = i0 + iA1;
        return i0;
    }

    /** getDecoratedTop(Landroid/view/View;)I */
    public static int getDecoratedTop(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getTop();
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getTopDecorationHeight(arg1);
        i0 = i0 - iA1;
        return i0;
    }

    /** getFocusedChild()Landroid/view/View; */
    public static Object getFocusedChild(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.android.view.ViewGroup) o0).getFocusedChild();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    i2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).isHidden(o0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    return o0;
                case 6:
                    return o1;
            }
        }
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeight;
        return i0;
    }

    /** getHeightMode()I */
    public static int getHeightMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeightMode;
        return i0;
    }

    /** getItemCount()I */
    public static int getItemCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** getItemViewType(Landroid/view/View;)I */
    public static int getItemViewType(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemViewType();
        return iA1;
    }

    /** getLayoutDirection()I */
    public static int getLayoutDirection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(o0);
        return i0;
    }

    /** getLeftDecorationWidth(Landroid/view/View;)I */
    public static int getLeftDecorationWidth(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).mDecorInsets;
        iA1 = ((api.android.graphics.Rect) arg1).left;
        return iA1;
    }

    /** getMinimumHeight()I */
    public static int getMinimumHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        i0 = api.androidx.core.view.ViewCompat.getMinimumHeight(o0);
        return i0;
    }

    /** getMinimumWidth()I */
    public static int getMinimumWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        i0 = api.androidx.core.view.ViewCompat.getMinimumWidth(o0);
        return i0;
    }

    /** getPaddingBottom()I */
    public static int getPaddingBottom(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getPaddingBottom();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPaddingEnd()I */
    public static int getPaddingEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getPaddingEnd(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPaddingLeft()I */
    public static int getPaddingLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getPaddingLeft();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPaddingRight()I */
    public static int getPaddingRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPaddingStart()I */
    public static int getPaddingStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.core.view.ViewCompat.getPaddingStart(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPaddingTop()I */
    public static int getPaddingTop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).getPaddingTop();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getPosition(Landroid/view/View;)I */
    public static int getPosition(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).getViewLayoutPosition();
        return iA1;
    }

    /** getRightDecorationWidth(Landroid/view/View;)I */
    public static int getRightDecorationWidth(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).mDecorInsets;
        iA1 = ((api.android.graphics.Rect) arg1).right;
        return iA1;
    }

    /** getRowCountForAccessibility(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getRowCountForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    iA2 = 1;
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollVertically();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).getItemCount();
                case 5:
                    return iA2;
            }
        }
    }

    /** getSelectionModeForAccessibility(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int getSelectionModeForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** getTopDecorationHeight(Landroid/view/View;)I */
    public static int getTopDecorationHeight(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).mDecorInsets;
        iA1 = ((api.android.graphics.Rect) arg1).top;
        return iA1;
    }

    /** getTransformedBoundingBox(Landroid/view/View;ZLandroid/graphics/Rect;)V */
    public static void getTransformedBoundingBox(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.android.view.View) arg1).getLayoutParams();
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA2).mDecorInsets;
                    i0 = ((api.android.graphics.Rect) oA2).left;
                    i0 = -i0;
                    i1 = ((api.android.graphics.Rect) oA2).top;
                    i1 = -i1;
                    i2 = ((api.android.view.View) arg1).getWidth();
                    i3 = ((api.android.graphics.Rect) oA2).right;
                    i2 = i2 + i3;
                    i3 = ((api.android.view.View) arg1).getHeight();
                    arg2 = ((api.android.graphics.Rect) oA2).bottom;
                    i3 = i3 + arg2;
                    ((api.android.graphics.Rect) arg3).set(i0, i1, i2, i3);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.android.view.View) arg1).getWidth();
                    i0 = ((api.android.view.View) arg1).getHeight();
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Rect) arg3).set(i1, i1, arg2, i0);
                case 3:
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (oA2 == null) { block = 7; continue; }
                case 4:
                    oA2 = ((api.android.view.View) arg1).getMatrix();
                    if (oA2 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.android.graphics.Matrix) oA2).isIdentity();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mTempRectF;
                    ((api.android.graphics.RectF) o0).set$2(arg3);
                    ((api.android.graphics.Matrix) oA2).mapRect(o0);
                    arg2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).left);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(arg2));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l1)));
                    arg2 = (int) Double.longBitsToDouble(l1);
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).top);
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l1)));
                    i1 = (int) Double.longBitsToDouble(l1);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).right);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
                    i2 = (int) Double.longBitsToDouble(l2);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) o0).bottom);
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l3)));
                    i0 = (int) Double.longBitsToDouble(l3);
                    ((api.android.graphics.Rect) arg3).set(arg2, i1, i2, i0);
                case 7:
                    arg2 = ((api.android.view.View) arg1).getLeft();
                    iA1 = ((api.android.view.View) arg1).getTop();
                    ((api.android.graphics.Rect) arg3).offset(arg2, iA1);
                    return;
            }
        }
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidth;
        return i0;
    }

    /** getWidthMode()I */
    public static int getWidthMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidthMode;
        return i0;
    }

    /** hasFlexibleChildInBothOrientations()Z */
    public static int hasFlexibleChildInBothOrientations(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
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
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    i4 = ((api.android.view.ViewGroup$LayoutParams) o3).width;
                    if (i4 >= 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.android.view.ViewGroup$LayoutParams) o3).height;
                    if (i3 >= 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** hasFocus()Z */
    public static int hasFocus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 == 0) { block = 3; continue; }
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

    /** ignoreView(Landroid/view/View;)V */
    public static void ignoreView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.ViewGroup) o1).indexOfChild(arg1);
                    i1 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    i0 = 128;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).addFlags(i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).removeViewHolder(arg1);
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "View should be fully attached to be ignored";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isAttachedToWindow()Z */
    public static int isAttachedToWindow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mIsAttachedToWindow;
        return i0;
    }

    /** isAutoMeasureEnabled()Z */
    public static int isAutoMeasureEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mAutoMeasure;
        return i0;
    }

    /** isFocused()Z */
    public static int isFocused(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).isFocused();
                    if (i0 == 0) { block = 3; continue; }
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

    /** isItemPrefetchEnabled()Z */
    public static int isItemPrefetchEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mItemPrefetchEnabled;
        return i0;
    }

    /** isLayoutHierarchical(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Z */
    public static int isLayoutHierarchical(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** isMeasurementCacheEnabled()Z */
    public static int isMeasurementCacheEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mMeasurementCacheEnabled;
        return i0;
    }

    /** isSmoothScrolling()Z */
    public static int isSmoothScrolling(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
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

    /** isViewPartiallyVisible(Landroid/view/View;ZZ)Z */
    public static int isViewPartiallyVisible(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHorizontalBoundCheck;
                    i0 = 24579;
                    arg3 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) oA3).isViewWithinBoundFlags(arg1, i0);
                    i1 = 1;
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mVerticalBoundCheck;
                    iA1 = ((api.androidx.recyclerview.widget.ViewBoundsCheck) oA3).isViewWithinBoundFlags(arg1, i0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = i1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    if (arg2 == 0) { block = 6; continue; }
                case 5:
                    return iA1;
                case 6:
                    iA1 = iA1 ^ i1;
                    return iA1;
            }
        }
    }

    /** layoutDecorated(Landroid/view/View;IIII)V */
    public static void layoutDecorated(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
        i1 = ((api.android.graphics.Rect) o0).left;
        arg2 = arg2 + i1;
        i1 = ((api.android.graphics.Rect) o0).top;
        arg3 = arg3 + i1;
        i1 = ((api.android.graphics.Rect) o0).right;
        arg4 = arg4 - i1;
        i0 = ((api.android.graphics.Rect) o0).bottom;
        arg5 = arg5 - i0;
        ((api.android.view.View) arg1).layout(arg2, arg3, arg4, arg5);
        return;
    }

    /** layoutDecoratedWithMargins(Landroid/view/View;IIII)V */
    public static void layoutDecoratedWithMargins(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
        i2 = ((api.android.graphics.Rect) o1).left;
        arg2 = arg2 + i2;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        arg2 = arg2 + i2;
        i2 = ((api.android.graphics.Rect) o1).top;
        arg3 = arg3 + i2;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
        arg3 = arg3 + i2;
        i2 = ((api.android.graphics.Rect) o1).right;
        arg4 = arg4 - i2;
        i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        arg4 = arg4 - i2;
        i1 = ((api.android.graphics.Rect) o1).bottom;
        arg5 = arg5 - i1;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
        arg5 = arg5 - i0;
        ((api.android.view.View) arg1).layout(arg2, arg3, arg4, arg5);
        return;
    }

    /** measureChild(Landroid/view/View;II)V */
    public static void measureChild(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getItemDecorInsetsForChild(arg1);
                    i2 = ((api.android.graphics.Rect) o1).left;
                    i3 = ((api.android.graphics.Rect) o1).right;
                    i2 = i2 + i3;
                    arg2 = arg2 + i2;
                    i2 = ((api.android.graphics.Rect) o1).top;
                    i1 = ((api.android.graphics.Rect) o1).bottom;
                    i2 = i2 + i1;
                    arg3 = arg3 + i2;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i3 = i3 + i4;
                    i3 = i3 + arg2;
                    arg2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollHorizontally();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i2, i3, arg2, i4);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i3 = i3 + i4;
                    i3 = i3 + arg3;
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollVertically();
                    arg3 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i2, i3, arg3, i4);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).shouldMeasureChild(arg1, arg2, arg3, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).measure(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** measureChildWithMargins(Landroid/view/View;II)V */
    public static void measureChildWithMargins(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getItemDecorInsetsForChild(arg1);
                    i2 = ((api.android.graphics.Rect) o1).left;
                    i3 = ((api.android.graphics.Rect) o1).right;
                    i2 = i2 + i3;
                    arg2 = arg2 + i2;
                    i2 = ((api.android.graphics.Rect) o1).top;
                    i1 = ((api.android.graphics.Rect) o1).bottom;
                    i2 = i2 + i1;
                    arg3 = arg3 + i2;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i3 = i3 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i3 = i3 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i3 = i3 + i4;
                    i3 = i3 + arg2;
                    arg2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollHorizontally();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i2, i3, arg2, i4);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i3 = i3 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i3 = i3 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i3 = i3 + i4;
                    i3 = i3 + arg3;
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollVertically();
                    arg3 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i2, i3, arg3, i4);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).shouldMeasureChild(arg1, arg2, arg3, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg1).measure(arg2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** moveView(II)V */
    public static void moveView(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachViewAt(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).attachView(o0, arg2);
                    return;
                case 2:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot move a child from non-existing index:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** offsetChildrenHorizontal(I)V */
    public static void offsetChildrenHorizontal(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).offsetChildrenHorizontal(arg1);
                case 2:
                    return;
            }
        }
    }

    /** offsetChildrenVertical(I)V */
    public static void offsetChildrenVertical(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).offsetChildrenVertical(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onAdapterChanged(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void onAdapterChanged(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** onAddFocusables(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/ArrayList;II)Z */
    public static int onAddFocusables(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onAttachedToWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onDetachedFromWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void onDetachedFromWindow$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onDetachedFromWindow(arg1);
        return;
    }

    /** onFocusSearchFailed(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object onFocusSearchFailed(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mRecycler;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onInitializeAccessibilityEvent(o1, o0, arg1);
        return;
    }

    /** onInitializeAccessibilityEvent(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    iA2 = 1;
                    iA1 = ((api.android.view.View) arg1).canScrollVertically(iA2);
                    if (iA1 != 0) { block = 9; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i0 = -1;
                    iA1 = ((api.android.view.View) arg1).canScrollVertically(i0);
                    if (iA1 != 0) { block = 9; continue; }
                case 5:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    iA1 = ((api.android.view.View) arg1).canScrollHorizontally(i0);
                    if (iA1 != 0) { block = 9; continue; }
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    iA1 = ((api.android.view.View) arg1).canScrollHorizontally(iA2);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    iA2 = 0;
                    arg2 = null;
                case 9:
                    ((api.android.view.accessibility.AccessibilityRecord) arg3).setScrollable(iA2);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).getItemCount();
                    ((api.android.view.accessibility.AccessibilityRecord) arg3).setItemCount(iA1);
                case 11:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mRecycler;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onInitializeAccessibilityNodeInfo(o1, o0, arg1);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i1 = -1;
                    i0 = ((api.android.view.View) o0).canScrollVertically(i1);
                    i2 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i0 = ((api.android.view.View) o0).canScrollHorizontally(i1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 8192;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg3).addAction(i0);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg3).setScrollable(i2);
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i0 = ((api.android.view.View) o0).canScrollVertically(i2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i0 = ((api.android.view.View) o0).canScrollHorizontally(i2);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 4096;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg3).addAction(i0);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg3).setScrollable(i2);
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getRowCountForAccessibility(arg1, arg2);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getColumnCountForAccessibility(arg1, arg2);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).isLayoutHierarchical(arg1, arg2);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getSelectionModeForAccessibility(arg1, arg2);
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(i0, i1, i2, iA1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg3).setCollectionInfo(arg1);
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfoForItem(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfoForItem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isRemoved();
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o1).isHidden(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mRecycler;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onInitializeAccessibilityNodeInfoForItem(o1, o0, arg1, arg2);
                case 4:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfoForItem(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfoForItem$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollVertically();
                    iA2 = 0;
                    arg2 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg3);
                    i0 = iA1;
                    block = 3; continue;
                case 2:
                    i0 = iA2;
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollHorizontally();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg3);
                case 5:
                    i2 = iA2;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i1 = 1;
                    i3 = 1;
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(i0, i1, i2, i3, i4, i5);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg4).setCollectionItemInfo(arg1);
                    return;
            }
        }
    }

    /** onInterceptFocusSearch(Landroid/view/View;I)Landroid/view/View; */
    public static Object onInterceptFocusSearch(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onItemsAdded(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsAdded(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        return;
    }

    /** onItemsChanged(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onItemsChanged(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onItemsMoved(Landroidx/recyclerview/widget/RecyclerView;III)V */
    public static void onItemsMoved(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** onItemsRemoved(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsRemoved(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        return;
    }

    /** onItemsUpdated(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void onItemsUpdated(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        return;
    }

    /** onItemsUpdated(Landroidx/recyclerview/widget/RecyclerView;IILjava/lang/Object;)V */
    public static void onItemsUpdated$2(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onItemsUpdated(arg1, arg2, arg3);
        return;
    }

    /** onLayoutChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutChildren(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = "RecyclerView";
        arg2 = "You must override onLayoutChildren(Recycler recycler, State state) ";
        api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
        return;
    }

    /** onLayoutCompleted(Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutCompleted(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onMeasure(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;II)V */
    public static void onMeasure(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) arg1).defaultOnMeasure(arg3, arg4);
        return;
    }

    /** onRequestChildFocus(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/view/View;)Z */
    public static int onRequestChildFocus(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).isSmoothScrolling();
                    if (iA2 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).isComputingLayout();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** onRequestChildFocus(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;Landroid/view/View;Landroid/view/View;)Z */
    public static int onRequestChildFocus$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).onRequestChildFocus(arg1, arg3, arg4);
        return iA1;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** onScrollStateChanged(I)V */
    public static void onScrollStateChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onSmoothScrollerStopped(Landroidx/recyclerview/widget/RecyclerView$SmoothScroller;)V */
    public static void onSmoothScrollerStopped(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller = arg1;
                case 2:
                    return;
            }
        }
    }

    /** performAccessibilityAction(ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mRecycler;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).performAccessibilityAction(o1, o0, arg1, arg2);
        return arg1;
    }

    /** performAccessibilityAction(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null, o4 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    iA2 = 0;
                    arg2 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return iA2;
                case 2:
                    iA4 = 4096;
                    i0 = 1;
                    if (arg3 == iA4) { block = 12; continue; }
                case 3:
                    iA4 = 8192;
                    if (arg3 == iA4) { block = 5; continue; }
                case 4:
                    i2 = iA2;
                    i3 = i2;
                    block = 17; continue;
                case 5:
                    arg3 = -1;
                    iA1 = ((api.android.view.View) arg1).canScrollVertically(arg3);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    iA1 = iA1 - iA4;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    iA1 = iA1 - iA4;
                    iA1 = -iA1;
                    block = 8; continue;
                case 7:
                    iA1 = iA2;
                case 8:
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg3 = ((api.android.view.View) arg4).canScrollHorizontally(arg3);
                    if (arg3 == 0) { block = 11; continue; }
                case 9:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    arg3 = arg3 - iA4;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    arg3 = arg3 - iA4;
                    arg3 = -arg3;
                case 10:
                    i3 = iA1;
                    i2 = arg3;
                    block = 17; continue;
                case 11:
                    i3 = iA1;
                    i2 = iA2;
                    block = 17; continue;
                case 12:
                    iA1 = ((api.android.view.View) arg1).canScrollVertically(i0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    iA1 = iA1 - arg3;
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    iA1 = iA1 - arg3;
                    block = 15; continue;
                case 14:
                    iA1 = iA2;
                case 15:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    arg3 = ((api.android.view.View) oA3).canScrollHorizontally(i0);
                    if (arg3 == 0) { block = 11; continue; }
                case 16:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    arg3 = arg3 - iA4;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    arg3 = arg3 - iA4;
                    block = 10; continue;
                case 17:
                    if (i3 != 0) { block = 20; continue; }
                case 18:
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    return iA2;
                case 20:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    i5 = -2147483648;
                    i6 = 1;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).smoothScrollBy(i2, i3, o4, i5, i6);
                    return i0;
            }
        }
    }

    /** performAccessibilityActionForItem(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityActionForItem(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0, iA1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        o2 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mRecycler;
        o3 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
        o1 = self;
        o4 = arg1;
        i5 = arg2;
        o6 = arg3;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).performAccessibilityActionForItem(o2, o3, o4, i5, o6);
        return iA1;
    }

    /** performAccessibilityActionForItem(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityActionForItem$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** postOnAnimation(Ljava/lang/Runnable;)V */
    public static void postOnAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.postOnAnimation(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** removeAllViews()V */
    public static void removeAllViews(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) o1).removeViewAt(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** removeAndRecycleAllViews(Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void removeAndRecycleAllViews(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    o1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).shouldIgnore();
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleViewAt(i0, arg1);
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** removeAndRecycleScrapInt(Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void removeAndRecycleScrapInt(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).getScrapCount();
                    i1 = i0 + -1;
                case 1:
                    if (i1 < 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).getScrapViewAt(i1);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).setIsRecyclable(i4);
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isTmpDetached();
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o5).removeDetachedView(o2, i4);
                case 6:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mItemAnimator;
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o4).endAnimation(o3);
                case 8:
                    i4 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).setIsRecyclable(i4);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).quickRecycleScrapView(o2);
                case 9:
                    i1 = i1 + -1;
                    block = 1; continue;
                case 10:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).clearScrap();
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    ((api.android.view.View) arg1).invalidate();
                case 12:
                    return;
            }
        }
    }

    /** removeAndRecycleView(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void removeAndRecycleView(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeView(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg2).recycleView(arg1);
        return;
    }

    /** removeAndRecycleViewAt(ILandroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void removeAndRecycleViewAt(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeViewAt(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg2).recycleView(o0);
        return;
    }

    /** removeCallbacks(Ljava/lang/Runnable;)Z */
    public static int removeCallbacks(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) o0).removeCallbacks(arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** removeDetachedView(Landroid/view/View;)V */
    public static void removeDetachedView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        i1 = 0;
        o1 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).removeDetachedView(arg1, i1);
        return;
    }

    /** removeView(Landroid/view/View;)V */
    public static void removeView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
        ((api.androidx.recyclerview.widget.ChildHelper) o0).removeView(arg1);
        return;
    }

    /** removeViewAt(I)V */
    public static void removeViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) o0).removeViewAt(arg1);
                case 2:
                    return;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;Z)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        i4 = arg4;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).requestChildRectangleOnScreen(o1, o2, o3, i4, i5);
        return iA1;
    }

    /** requestChildRectangleOnScreen(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z */
    public static int requestChildRectangleOnScreen$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildRectangleOnScreenScrollAmount(arg2, arg3);
                    iA3 = 0;
                    arg3 = null;
                    i0 = ((int[]) arg2)[iA3];
                    i1 = 1;
                    iA2 = ((int[]) arg2)[i1];
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).isFocusedChildVisibleAfterScrolling(arg1, i0, iA2);
                    if (arg5 == 0) { block = 5; continue; }
                case 2:
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    return iA3;
                case 6:
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollBy(i0, iA2);
                    block = 9; continue;
                case 8:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).smoothScrollBy(i0, iA2);
                case 9:
                    return i1;
            }
        }
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).requestLayout();
                case 2:
                    return;
            }
        }
    }

    /** requestSimpleAnimationsInNextLayout()V */
    public static void requestSimpleAnimationsInNextLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRequestedSimpleAnimations = i0;
        return;
    }

    /** scrollHorizontallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollHorizontallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** scrollToPosition(I)V */
    public static void scrollToPosition(Object self, int arg1) throws Throwable {
        return;
    }

    /** scrollVerticallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollVerticallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** setAutoMeasureEnabled(Z)V */
    public static void setAutoMeasureEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mAutoMeasure = arg1;
        return;
    }

    /** setExactMeasureSpecsFrom(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void setExactMeasureSpecsFrom(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getWidth();
        i1 = 0x40000000;
        i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i1);
        iA1 = ((api.android.view.View) arg1).getHeight();
        iA1 = api.android.view.View$MeasureSpec.makeMeasureSpec(iA1, i1);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).setMeasureSpecs(i0, iA1);
        return;
    }

    /** setItemPrefetchEnabled(Z)V */
    public static void setItemPrefetchEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mItemPrefetchEnabled;
                    if (arg1 == i0) { block = 3; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mItemPrefetchEnabled = arg1;
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mPrefetchMaxCountObserved = arg1;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) oA1).updateViewCacheSize();
                case 3:
                    return;
            }
        }
    }

    /** setMeasureSpecs(II)V */
    public static void setMeasureSpecs(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getSize(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidth = i0;
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidthMode = arg1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 3; continue; }
                case 1:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidth = i0;
                case 3:
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeight = arg1;
                    arg1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeightMode = arg1;
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC;
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeight = i0;
                case 6:
                    return;
            }
        }
    }

    /** setMeasuredDimension(II)V */
    public static void setMeasuredDimension(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
        api.androidx.recyclerview.widget.RecyclerView.access$300(o0, arg1, arg2);
        return;
    }

    /** setMeasuredDimension(Landroid/graphics/Rect;II)V */
    public static void setMeasuredDimension$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Rect) arg1).width();
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
        i0 = i0 + i1;
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
        i0 = i0 + i1;
        iA1 = ((api.android.graphics.Rect) arg1).height();
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
        iA1 = iA1 + i1;
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
        iA1 = iA1 + i1;
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumWidth();
        arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg2, i0, i1);
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getMinimumHeight();
        iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg3, iA1, i0);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).setMeasuredDimension(arg2, iA1);
        return;
    }

    /** setMeasuredDimensionFromChildren(II)V */
    public static void setMeasuredDimensionFromChildren(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).defaultOnMeasure(arg1, arg2);
                    return;
                case 2:
                    i1 = -2147483648;
                    i2 = 0x7fffffff;
                    i3 = 0;
                    o3 = null;
                    i4 = i2;
                    i5 = i3;
                    i2 = i1;
                    i3 = i4;
                case 3:
                    if (i5 >= i0) { block = 13; continue; }
                case 4:
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i5);
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) o7).mTempRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getDecoratedBoundsWithMargins(o6, o7);
                    i6 = ((api.android.graphics.Rect) o7).left;
                    if (i6 >= i3) { block = 6; continue; }
                case 5:
                    i3 = i6;
                case 6:
                    i6 = ((api.android.graphics.Rect) o7).right;
                    if (i6 <= i1) { block = 8; continue; }
                case 7:
                    i1 = i6;
                case 8:
                    i6 = ((api.android.graphics.Rect) o7).top;
                    if (i6 >= i4) { block = 10; continue; }
                case 9:
                    i4 = i6;
                case 10:
                    i6 = ((api.android.graphics.Rect) o7).bottom;
                    if (i6 <= i2) { block = 12; continue; }
                case 11:
                    i2 = i6;
                case 12:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 13:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mTempRect;
                    ((api.android.graphics.Rect) o0).set(i3, i4, i1, i2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mTempRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).setMeasuredDimension(o0, arg1, arg2);
                    return;
            }
        }
    }

    /** setMeasurementCacheEnabled(Z)V */
    public static void setMeasurementCacheEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mMeasurementCacheEnabled = arg1;
        return;
    }

    /** setRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void setRecyclerView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidth = iA1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeight = iA1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView = arg1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mChildHelper;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mChildHelper = o0;
                    i0 = ((api.android.view.View) arg1).getWidth();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidth = i0;
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeight = iA1;
                case 3:
                    iA1 = 0x40000000;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mWidthMode = iA1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mHeightMode = iA1;
                    return;
            }
        }
    }

    /** shouldMeasureChild(Landroid/view/View;IILandroidx/recyclerview/widget/RecyclerView$LayoutParams;)Z */
    public static int shouldMeasureChild(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isLayoutRequested();
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mMeasurementCacheEnabled;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg4).width;
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.isMeasurementUpToDate(i0, arg2, i1);
                    if (arg2 == 0) { block = 6; continue; }
                case 3:
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    arg2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg4).height;
                    iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.isMeasurementUpToDate(iA1, arg3, arg2);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** shouldMeasureTwice()Z */
    public static int shouldMeasureTwice(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** shouldReMeasureChild(Landroid/view/View;IILandroidx/recyclerview/widget/RecyclerView$LayoutParams;)Z */
    public static int shouldReMeasureChild(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mMeasurementCacheEnabled;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg4).width;
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.isMeasurementUpToDate(i0, arg2, i1);
                    if (arg2 == 0) { block = 5; continue; }
                case 2:
                    iA1 = ((api.android.view.View) arg1).getMeasuredHeight();
                    arg2 = ((api.android.view.ViewGroup$MarginLayoutParams) arg4).height;
                    iA1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.isMeasurementUpToDate(iA1, arg3, arg2);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** smoothScrollToPosition(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;I)V */
    public static void smoothScrollToPosition(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = "RecyclerView";
        arg2 = "You must override smoothScrollToPosition to support smooth scrolling";
        api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, arg2);
        return;
    }

    /** startSmoothScroll(Landroidx/recyclerview/widget/RecyclerView$SmoothScroller;)V */
    public static void startSmoothScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 == o0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o0).isRunning();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o0).stop();
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller = arg1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) arg1).start(o0, self);
                    return;
            }
        }
    }

    /** stopIgnoringView(Landroid/view/View;)V */
    public static void stopIgnoringView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).stopIgnoring();
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).resetInternal();
        i0 = 4;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).addFlags(i0);
        return;
    }

    /** stopSmoothScroller()V */
    public static void stopSmoothScroller(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).mSmoothScroller;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) o0).stop();
                case 2:
                    return;
            }
        }
    }

    /** supportsPredictiveItemAnimations()Z */
    public static int supportsPredictiveItemAnimations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
