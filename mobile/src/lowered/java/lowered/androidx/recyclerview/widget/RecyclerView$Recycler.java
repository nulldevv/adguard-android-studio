package lowered.androidx.recyclerview.widget;

/** RecyclerView.java (androidx.recyclerview.widget.RecyclerView$Recycler) */
public final class RecyclerView$Recycler {
    public static final int DEFAULT_CACHE_SIZE = 2;
    /** Ljava/util/ArrayList; */
    public Object mAttachedScrap;
    /** Ljava/util/ArrayList; */
    public Object mCachedViews;
    /** Ljava/util/ArrayList; */
    public Object mChangedScrap;
    /** Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool; */
    public Object mRecyclerPool;
    public int mRequestedCacheMax;
    /** Ljava/util/List; */
    public Object mUnmodifiableAttachedScrap;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewCacheExtension; */
    public Object mViewCacheExtension;
    public int mViewCacheMax;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews = o0;
        arg1 = api.java.util.Collections.unmodifiableList(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mUnmodifiableAttachedScrap = arg1;
        iA1 = 2;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRequestedCacheMax = iA1;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mViewCacheMax = iA1;
        return;
    }

    /** attachAccessibilityDelegateOnBind(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void attachAccessibilityDelegateOnBind(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).isAccessibilityEnabled();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, i0);
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAccessibilityDelegate;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) o0).getItemDelegate();
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate.class);
                    ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate) o1).saveOriginalDelegate(arg1);
                case 7:
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(arg1, o0);
                case 8:
                    return;
            }
        }
    }

    /** invalidateDisplayListInt(Landroid/view/ViewGroup;Z)V */
    public static void invalidateDisplayListInt(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).invalidateDisplayListInt(o2, i1);
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    if (arg2 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    arg2 = ((api.android.view.View) arg1).getVisibility();
                    i0 = 4;
                    if (arg2 != i0) { block = 9; continue; }
                case 8:
                    arg2 = 0;
                    oA2 = null;
                    ((api.android.view.View) arg1).setVisibility(arg2);
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 10; continue;
                case 9:
                    arg2 = ((api.android.view.View) arg1).getVisibility();
                    ((api.android.view.View) arg1).setVisibility(i0);
                    ((api.android.view.View) arg1).setVisibility(arg2);
                case 10:
                    return;
            }
        }
    }

    /** invalidateDisplayListInt(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void invalidateDisplayListInt$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).invalidateDisplayListInt(arg1, i0);
                case 2:
                    return;
            }
        }
    }

    /** tryBindViewHolderByDeadline(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIJ)Z */
    public static int tryBindViewHolderByDeadline(Object self, Object arg1, int arg2, int arg3, long arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA4 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA4 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mOwnerRecyclerView = o0;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemViewType();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    l7 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getNanoTime();
                    l0 = 9223372036854775807L;
                    i0 = Long.compare(arg4, l0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool;
                    l3 = l7;
                    l5 = arg4;
                    iA4 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o1).willBindInTime(i2, l3, l5);
                    if (iA4 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    oA4 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA4 = ((api.androidx.recyclerview.widget.RecyclerView) oA4).mAdapter;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) oA4).bindViewHolder(arg1, arg2);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg4 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).getNanoTime();
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemViewType();
                    arg4 = arg4 - l7;
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) oA2).factorInBindTime(i0, arg4);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).attachAccessibilityDelegateOnBind(arg1);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).mState;
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$State) oA2).isPreLayout();
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPreLayoutPosition = arg3;
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** addViewHolderToRecycledViewPool(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Z)V */
    public static void addViewHolderToRecycledViewPool(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.recyclerview.widget.RecyclerView.clearNestedRecyclerViewIfNotNested(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mAccessibilityDelegate;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) o1).getItemDelegate();
                    i3 = (o1 instanceof api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate ? 1 : 0);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate.class);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate$ItemDelegate) o1).getAndRemoveOriginalDelegateForItem(o0);
                    block = 4; continue;
                case 3:
                    o1 = o2;
                case 4:
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(o0, o1);
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).dispatchViewRecycled(arg1);
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mOwnerRecyclerView = o2;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).getRecycledViewPool();
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) oA2).putRecycledView(arg1);
                    return;
            }
        }
    }

    /** bindViewToPosition(Landroid/view/View;I)V */
    public static void bindViewToPosition(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).findPositionOffset(arg2);
                    if (i2 < 0) { block = 12; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    if (i2 >= i0) { block = 12; continue; }
                case 3:
                    l4 = 9223372036854775807L;
                    o0 = self;
                    o1 = arg1;
                    i3 = arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).tryBindViewHolderByDeadline(o1, i2, i3, l4);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    oA2 = ((api.android.view.View) oA2).getLayoutParams();
                    if (oA2 != null) { block = 5; continue; }
                case 4:
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).generateDefaultLayoutParams();
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.android.view.View) o0).setLayoutParams(oA2);
                    block = 8; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).checkLayoutParams(oA2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) o0).generateLayoutParams(oA2);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.android.view.View) o0).setLayoutParams(oA2);
                    block = 8; continue;
                case 7:
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                case 8:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA2).mInsetsDirty = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA2).mViewHolder = arg1;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) oA2).mPendingInvalidate = i0;
                    return;
                case 12:
                    arg1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Inconsistency detected. Invalid item position ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = "(offset:";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    oA2 = ").state:";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).mState;
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$State) oA2).getItemCount();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).exceptionLabel();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
        ((api.java.util.ArrayList) o0).clear();
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleAndClearCachedViews();
        return;
    }

    /** clearOldPositions()V */
    public static void clearOldPositions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).clearOldPosition();
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i2 = i1;
                case 4:
                    if (i2 >= i0) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).clearOldPosition();
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    if (o0 == null) { block = 10; continue; }
                case 7:
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 8:
                    if (i1 >= i0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).clearOldPosition();
                    i1 = i1 + 1;
                    block = 8; continue;
                case 10:
                    return;
            }
        }
    }

    /** clearScrap()V */
    public static void clearScrap(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).clear();
                case 2:
                    return;
            }
        }
    }

    /** convertPreLayoutPositionToPostLayout(I)I */
    public static int convertPreLayoutPositionToPostLayout(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).getItemCount();
                    if (arg1 >= i0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).isPreLayout();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).findPositionOffset(arg1);
                    return arg1;
                case 5:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "invalid position ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ". State item count is ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).mState;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$State) oA1).getItemCount();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(oA1);
                    throw (Throwable) o0;
            }
        }
    }

    /** dispatchViewRecycled(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void dispatchViewRecycled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mRecyclerListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecyclerListener) o0).onViewRecycled(arg1);
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).onViewRecycled(arg1);
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).removeViewHolder(arg1);
                case 6:
                    return;
            }
        }
    }

    /** getChangedScrapViewForPosition(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getChangedScrapViewForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 18; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 18; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 4:
                    i4 = 32;
                    if (i3 >= i0) { block = 9; continue; }
                case 5:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    o5 = ((api.java.util.ArrayList) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o5).wasReturnedFromScrap();
                    if (i6 != 0) { block = 8; continue; }
                case 6:
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o5).getLayoutPosition();
                    if (i6 != arg1) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o5).addFlags(i4);
                    return o5;
                case 8:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 9:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).mAdapter;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o3).hasStableIds();
                    if (i3 == 0) { block = 18; continue; }
                case 10:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).mAdapterHelper;
                    arg1 = ((api.androidx.recyclerview.widget.AdapterHelper) o3).findPositionOffset(arg1);
                    if (arg1 <= 0) { block = 18; continue; }
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).mAdapter;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o3).getItemCount();
                    if (arg1 >= i3) { block = 18; continue; }
                case 12:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).mAdapter;
                    l5 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o3).getItemId(arg1);
                case 13:
                    if (i2 >= i0) { block = 18; continue; }
                case 14:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    oA1 = ((api.java.util.ArrayList) oA1).get(i2);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA1).wasReturnedFromScrap();
                    if (i3 != 0) { block = 17; continue; }
                case 15:
                    l7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA1).getItemId();
                    i3 = Long.compare(l7, l5);
                    if (i3 != 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA1).addFlags(i4);
                    return oA1;
                case 17:
                    i2 = i2 + 1;
                    block = 13; continue;
                case 18:
                    return o1;
            }
        }
    }

    /** getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool; */
    public static Object getRecycledViewPool(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool = o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool;
                    return o0;
            }
        }
    }

    /** getScrapCount()I */
    public static int getScrapCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** getScrapList()Ljava/util/List; */
    public static Object getScrapList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mUnmodifiableAttachedScrap;
        return o0;
    }

    /** getScrapOrCachedViewForId(JIZ)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getScrapOrCachedViewForId(Object self, long arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 12; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    l2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getItemId();
                    i2 = Long.compare(l2, arg1);
                    if (i2 != 0) { block = 11; continue; }
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).wasReturnedFromScrap();
                    if (i2 != 0) { block = 11; continue; }
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getItemViewType();
                    if (arg2 != i2) { block = 9; continue; }
                case 5:
                    iA1 = 32;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).addFlags(iA1);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).isRemoved();
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).mState;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) oA1).isPreLayout();
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    iA1 = 2;
                    iA2 = 14;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).setFlags(iA1, iA2);
                case 8:
                    return o1;
                case 9:
                    if (arg3 != 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    ((api.java.util.ArrayList) o2).remove(i0);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o2).removeDetachedView(o3, i4);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).quickRecycleScrapView(o1);
                case 11:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 12:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 13:
                    i1 = 0;
                    o1 = null;
                    if (i0 < 0) { block = 23; continue; }
                case 14:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    l3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).getItemId();
                    i3 = Long.compare(l3, arg1);
                    if (i3 != 0) { block = 22; continue; }
                case 15:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).isAttachedToTransitionOverlay();
                    if (i3 != 0) { block = 22; continue; }
                case 16:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).getItemViewType();
                    if (arg2 != i3) { block = 20; continue; }
                case 17:
                    if (arg3 != 0) { block = 19; continue; }
                case 18:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    ((api.java.util.ArrayList) oA1).remove(i0);
                case 19:
                    return o2;
                case 20:
                    if (arg3 != 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleCachedViewAt(i0);
                    return o1;
                case 22:
                    i0 = i0 + -1;
                    block = 13; continue;
                case 23:
                    return o1;
            }
        }
    }

    /** getScrapOrHiddenOrCachedHolderForPosition(IZ)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getScrapOrHiddenOrCachedHolderForPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).wasReturnedFromScrap();
                    if (i4 != 0) { block = 8; continue; }
                case 3:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).getLayoutPosition();
                    if (i4 != arg1) { block = 8; continue; }
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isInvalid();
                    if (i4 != 0) { block = 8; continue; }
                case 5:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mState;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) o4).mInPreLayout;
                    if (i4 != 0) { block = 7; continue; }
                case 6:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    arg1 = 32;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).addFlags(arg1);
                    return o3;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    if (arg2 != 0) { block = 14; continue; }
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mChildHelper;
                    o0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).findHiddenNonRemovedView(arg1);
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    oA1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o0);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) oA2).unhide(o0);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) oA2).mChildHelper;
                    arg2 = ((api.androidx.recyclerview.widget.ChildHelper) oA2).indexOfChild(o0);
                    i1 = -1;
                    if (arg2 == i1) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) o1).detachViewFromParent(arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).scrapView(o0);
                    arg2 = 8224;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA1).addFlags(arg2);
                    return oA1;
                case 13:
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "layout index should not be -1 after unhiding a view:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(oA1);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(oA1);
                    throw (Throwable) oA2;
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 15:
                    if (i1 >= i0) { block = 23; continue; }
                case 16:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).isInvalid();
                    if (i3 != 0) { block = 22; continue; }
                case 17:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).getLayoutPosition();
                    if (i3 != arg1) { block = 22; continue; }
                case 18:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).isAttachedToTransitionOverlay();
                    if (i3 != 0) { block = 22; continue; }
                case 19:
                    if (arg2 != 0) { block = 21; continue; }
                case 20:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    ((api.java.util.ArrayList) oA1).remove(i1);
                case 21:
                    return o2;
                case 22:
                    i1 = i1 + 1;
                    block = 15; continue;
                case 23:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getScrapViewAt(I)Landroid/view/View; */
    public static Object getScrapViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA1).itemView;
        return oA1;
    }

    /** getViewForPosition(I)Landroid/view/View; */
    public static Object getViewForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).getViewForPosition(arg1, i0);
        return oA1;
    }

    /** getViewForPosition(IZ)Landroid/view/View; */
    public static Object getViewForPosition$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        long l0 = 0L;
        l0 = 9223372036854775807L;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).tryGetViewHolderForPositionByDeadline(arg1, arg2, l0);
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA1).itemView;
        return oA1;
    }

    /** markItemDecorInsetsDirty()V */
    public static void markItemDecorInsetsDirty(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i3 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o2).mInsetsDirty = i3;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** markKnownViewsInvalid()V */
    public static void markKnownViewsInvalid(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i3 = 6;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).addFlags(i3);
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).addChangePayload(o3);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleAndClearCachedViews();
                case 8:
                    return;
            }
        }
    }

    /** offsetPositionRecordsForInsert(II)V */
    public static void offsetPositionRecordsForInsert(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).mPosition;
                    if (i3 < arg1) { block = 5; continue; }
                case 4:
                    i3 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).offsetPosition(arg2, i3);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** offsetPositionRecordsForMove(II)V */
    public static void offsetPositionRecordsForMove(Object self, int arg1, int arg2) throws Throwable {
        Object o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    i1 = arg1;
                    i2 = arg2;
                    block = 3; continue;
                case 2:
                    i0 = 1;
                    i2 = arg1;
                    i1 = arg2;
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 4:
                    if (i5 >= i3) { block = 13; continue; }
                case 5:
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o6 = ((api.java.util.ArrayList) o6).get(i5);
                    o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    if (o6 == null) { block = 12; continue; }
                case 6:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).mPosition;
                    if (i7 < i1) { block = 12; continue; }
                case 7:
                    if (i7 <= i2) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    if (i7 != arg1) { block = 11; continue; }
                case 10:
                    i7 = arg2 - arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).offsetPosition(i7, i4);
                    block = 12; continue;
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).offsetPosition(i0, i4);
                case 12:
                    i5 = i5 + 1;
                    block = 4; continue;
                case 13:
                    return;
            }
        }
    }

    /** offsetPositionRecordsForRemove(IIZ)V */
    public static void offsetPositionRecordsForRemove(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 + arg2;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i1 = i1 + -1;
                case 1:
                    if (i1 < 0) { block = 8; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    if (o2 == null) { block = 7; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).mPosition;
                    if (i3 < i0) { block = 5; continue; }
                case 4:
                    i3 = -arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).offsetPosition(i3, arg3);
                    block = 7; continue;
                case 5:
                    if (i3 < arg1) { block = 7; continue; }
                case 6:
                    i3 = 8;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).addFlags(i3);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleCachedViewAt(i1);
                case 7:
                    i1 = i1 + -1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** onAdapterChanged(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroidx/recyclerview/widget/RecyclerView$Adapter;Z)V */
    public static void onAdapterChanged(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).clear();
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).getRecycledViewPool();
        ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o0).onAdapterChanged(arg1, arg2, arg3);
        return;
    }

    /** quickRecycleScrapView(Landroid/view/View;)V */
    public static void quickRecycleScrapView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mScrapContainer = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mInChangeScrap = i0;
        ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).clearReturnedFromScrapFlag();
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleViewHolderInternal(arg1);
        return;
    }

    /** recycleAndClearCachedViews()V */
    public static void recycleAndClearCachedViews(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleCachedViewAt(i0);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    ((api.java.util.ArrayList) o0).clear();
                    i0 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mPrefetchRegistry;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o0).clearPrefetchPositions();
                case 5:
                    return;
            }
        }
    }

    /** recycleCachedViewAt(I)V */
    public static void recycleCachedViewAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
        o0 = ((api.java.util.ArrayList) o0).get(arg1);
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
        i1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).addViewHolderToRecycledViewPool(o0, i1);
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** recycleView(Landroid/view/View;)V */
    public static void recycleView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isTmpDetached();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).removeDetachedView(arg1, i2);
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isScrap();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).unScrap();
                    block = 6; continue;
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).wasReturnedFromScrap();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).clearReturnedFromScrapFlag();
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleViewHolderInternal(o0);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mItemAnimator;
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isRecyclable();
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mItemAnimator;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) arg1).endAnimation(o0);
                case 9:
                    return;
            }
        }
    }

    /** recycleViewHolderInternal(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void recycleViewHolderInternal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isScrap();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != 0) { block = 41; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 41; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isTmpDetached();
                    if (i0 != 0) { block = 40; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).shouldIgnore();
                    if (i0 != 0) { block = 39; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).doesTransientStatePreventRecycling();
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).mAdapter;
                    if (o3 == null) { block = 9; continue; }
                case 6:
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o3).onFailedToRecycleView(arg1);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    i3 = i2;
                    block = 10; continue;
                case 9:
                    i3 = i1;
                case 10:
                    if (i3 != 0) { block = 14; continue; }
                case 11:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isRecyclable();
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = i1;
                    block = 34; continue;
                case 14:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mViewCacheMax;
                    if (i3 <= 0) { block = 29; continue; }
                case 15:
                    i3 = 526;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).hasAnyOfTheFlags(i3);
                    if (i3 != 0) { block = 29; continue; }
                case 16:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mViewCacheMax;
                    if (i3 < i4) { block = 19; continue; }
                case 17:
                    if (i3 <= 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleCachedViewAt(i1);
                    i3 = i3 + -1;
                case 19:
                    i4 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i4 == 0) { block = 28; continue; }
                case 20:
                    if (i3 <= 0) { block = 28; continue; }
                case 21:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mPrefetchRegistry;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition;
                    i4 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o4).lastPrefetchIncludedPosition(i5);
                    if (i4 != 0) { block = 28; continue; }
                case 22:
                    i3 = i3 + -1;
                case 23:
                    if (i3 < 0) { block = 27; continue; }
                case 24:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).mPosition;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o5).mPrefetchRegistry;
                    i4 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o5).lastPrefetchIncludedPosition(i4);
                    if (i4 != 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i3 = i3 + -1;
                    block = 23; continue;
                case 27:
                    i3 = i3 + i2;
                case 28:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    ((api.java.util.ArrayList) o4).add(i3, arg1);
                    i3 = i2;
                    block = 30; continue;
                case 29:
                    i3 = i1;
                case 30:
                    if (i3 != 0) { block = 33; continue; }
                case 31:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).addViewHolderToRecycledViewPool(arg1, i2);
                case 32:
                    i1 = i3;
                    block = 34; continue;
                case 33:
                    i2 = i1;
                    block = 32; continue;
                case 34:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o3).removeViewHolder(arg1);
                    if (i1 != 0) { block = 38; continue; }
                case 35:
                    if (i2 != 0) { block = 38; continue; }
                case 36:
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mOwnerRecyclerView = o0;
                case 38:
                    return;
                case 39:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 40:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Tmp detached view should be removed from RecyclerView before it can be recycled: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 41:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Scrapped or attached views may not be recycled. isScrap:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isScrap();
                    ((api.java.lang.StringBuilder) o3).append$2(i4);
                    o4 = " isAttached:";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    if (arg1 == null) { block = 43; continue; }
                case 42:
                    i1 = i2;
                case 43:
                    ((api.java.lang.StringBuilder) o3).append$2(i1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** scrapView(Landroid/view/View;)V */
    public static void scrapView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    i0 = 12;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).hasAnyOfTheFlags(i0);
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isUpdated();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).canReuseUpdatedViewHolder(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap = o0;
                case 6:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setScrapContainer(self, i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    block = 13; continue;
                case 7:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isInvalid();
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isRemoved();
                    if (i0 != 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setScrapContainer(self, i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 13:
                    return;
            }
        }
    }

    /** setRecycledViewPool(Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V */
    public static void setRecycledViewPool(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o0).detach();
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getAdapter();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRecyclerPool;
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) arg1).attach();
                case 5:
                    return;
            }
        }
    }

    /** setViewCacheExtension(Landroidx/recyclerview/widget/RecyclerView$ViewCacheExtension;)V */
    public static void setViewCacheExtension(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mViewCacheExtension = arg1;
        return;
    }

    /** setViewCacheSize(I)V */
    public static void setViewCacheSize(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRequestedCacheMax = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).updateViewCacheSize();
        return;
    }

    /** tryGetViewHolderForPositionByDeadline(IZJ)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object tryGetViewHolderForPositionByDeadline(Object self, int arg1, int arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l0 = 0L, l4 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i3 = arg1;
                    i0 = arg2;
                    if (i3 < 0) { block = 72; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) o1).getItemCount();
                    if (i3 >= i1) { block = 72; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) o1).isPreLayout();
                    i2 = 0;
                    o2 = null;
                    i7 = 1;
                    i8 = 0;
                    o8 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).getChangedScrapViewForPosition(arg1);
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i4 = i7;
                    block = 7; continue;
                case 5:
                    o1 = o2;
                case 6:
                    i4 = i8;
                case 7:
                    if (o1 != null) { block = 18; continue; }
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).getScrapOrHiddenOrCachedHolderForPosition(arg1, arg2);
                    if (o1 == null) { block = 18; continue; }
                case 9:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).validateViewHolderForOffsetPosition(o1);
                    if (i5 != 0) { block = 17; continue; }
                case 10:
                    if (i0 != 0) { block = 16; continue; }
                case 11:
                    i5 = 4;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).addFlags(i5);
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).isScrap();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o5).removeDetachedView(o9, i8);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).unScrap();
                    block = 15; continue;
                case 13:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).wasReturnedFromScrap();
                    if (i5 == 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).clearReturnedFromScrapFlag();
                case 15:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).recycleViewHolderInternal(o1);
                case 16:
                    o1 = o2;
                    block = 18; continue;
                case 17:
                    i4 = i7;
                case 18:
                    if (o1 != null) { block = 46; continue; }
                case 19:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o5).mAdapterHelper;
                    i5 = ((api.androidx.recyclerview.widget.AdapterHelper) o5).findPositionOffset(i3);
                    if (i5 < 0) { block = 47; continue; }
                case 20:
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView) o9).mAdapter;
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o9).getItemCount();
                    if (i5 >= i9) { block = 47; continue; }
                case 21:
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView) o9).mAdapter;
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o9).getItemViewType(i5);
                    o10 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o10 = ((api.androidx.recyclerview.widget.RecyclerView) o10).mAdapter;
                    i10 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o10).hasStableIds();
                    if (i10 == 0) { block = 24; continue; }
                case 22:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mAdapter;
                    l10 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).getItemId(i5);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).getScrapOrCachedViewForId(l10, i9, i0);
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).mPosition = i5;
                    i4 = i7;
                case 24:
                    if (o1 != null) { block = 32; continue; }
                case 25:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).mViewCacheExtension;
                    if (o0 == null) { block = 32; continue; }
                case 26:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewCacheExtension) o0).getViewForPositionAndType(o6, i3, i9);
                    if (o0 == null) { block = 32; continue; }
                case 27:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getChildViewHolder(o0);
                    if (o1 == null) { block = 31; continue; }
                case 28:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).shouldIgnore();
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    block = 32; continue;
                case 30:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view.";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 31:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "getViewForPositionAndType returned a view which does not have a ViewHolder";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 32:
                    if (o1 != null) { block = 37; continue; }
                case 33:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).getRecycledViewPool();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o0).getRecycledView(i9);
                    if (o0 == null) { block = 36; continue; }
                case 34:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).resetInternal();
                    i1 = api.androidx.recyclerview.widget.RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST;
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).invalidateDisplayListInt(o0);
                case 36:
                    o1 = o0;
                case 37:
                    if (o1 != null) { block = 46; continue; }
                case 38:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getNanoTime();
                    l10 = 9223372036854775807L;
                    i5 = Long.compare(arg3, l10);
                    if (i5 == 0) { block = 41; continue; }
                case 39:
                    o10 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).mRecyclerPool;
                    i11 = i9;
                    l12 = l0;
                    l14 = arg3;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o10).willCreateInTime(i11, l12, l14);
                    if (i5 != 0) { block = 41; continue; }
                case 40:
                    return o2;
                case 41:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o2).mAdapter;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o5).createViewHolder(o2, i9);
                    i5 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i5 == 0) { block = 44; continue; }
                case 42:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    o5 = api.androidx.recyclerview.widget.RecyclerView.findNestedRecyclerView(o5);
                    if (o5 == null) { block = 44; continue; }
                case 43:
                    o10 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o10).$init(o5);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).mNestedRecyclerView = o10;
                case 44:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    l10 = ((api.androidx.recyclerview.widget.RecyclerView) o5).getNanoTime();
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).mRecyclerPool;
                    l10 = l10 - l0;
                    ((api.androidx.recyclerview.widget.RecyclerView$RecycledViewPool) o5).factorInCreateTime(i9, l10);
                    o9 = o2;
                case 45:
                    i10 = i4;
                    block = 48; continue;
                case 46:
                    o9 = o1;
                    block = 45; continue;
                case 47:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistency detected. Invalid item position ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o2 = "(offset:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i5);
                    o2 = ").state:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).mState;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$State) o2).getItemCount();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(o1);
                    throw (Throwable) o0;
                case 48:
                    if (i10 == 0) { block = 53; continue; }
                case 49:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).isPreLayout();
                    if (i0 != 0) { block = 53; continue; }
                case 50:
                    i0 = 8192;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).hasAnyOfTheFlags(i0);
                    if (i1 == 0) { block = 53; continue; }
                case 51:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).setFlags(i8, i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations;
                    if (i0 == 0) { block = 53; continue; }
                case 52:
                    i0 = api.androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations(o9);
                    i0 = i0 | 4096;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mItemAnimator;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mState;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).getUnmodifiedPayloads();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o2).recordPreLayoutInformation(o1, o9, i0, o4);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).recordAnimationInfoIfBouncedHiddenView(o9, o0);
                case 53:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).isPreLayout();
                    if (i0 == 0) { block = 56; continue; }
                case 54:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).isBound();
                    if (i0 == 0) { block = 56; continue; }
                case 55:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).mPreLayoutPosition = i3;
                    block = 60; continue;
                case 56:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).isBound();
                    if (i0 == 0) { block = 61; continue; }
                case 57:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).needsUpdate();
                    if (i0 != 0) { block = 61; continue; }
                case 58:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).isInvalid();
                    if (i0 == 0) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    i0 = i8;
                    block = 62; continue;
                case 61:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapterHelper;
                    i2 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).findPositionOffset(i3);
                    o0 = self;
                    o1 = o9;
                    i3 = arg1;
                    l4 = arg3;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).tryBindViewHolderByDeadline(o1, i2, i3, l4);
                case 62:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).itemView;
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    if (o1 != null) { block = 64; continue; }
                case 63:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).generateDefaultLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).itemView;
                    ((api.android.view.View) o2).setLayoutParams(o1);
                    block = 67; continue;
                case 64:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).checkLayoutParams(o1);
                    if (i2 != 0) { block = 66; continue; }
                case 65:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o2).generateLayoutParams(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).itemView;
                    ((api.android.view.View) o2).setLayoutParams(o1);
                    block = 67; continue;
                case 66:
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                case 67:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o1).mViewHolder = o9;
                    if (i10 == 0) { block = 70; continue; }
                case 68:
                    if (i0 == 0) { block = 70; continue; }
                case 69:
                    block = 71; continue;
                case 70:
                    i7 = i8;
                case 71:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o1).mPendingInvalidate = i7;
                    return o9;
                case 72:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Invalid item position ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o2 = "(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    o2 = "). Item count:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).mState;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$State) o2).getItemCount();
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o6).this$0;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** unscrapView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void unscrapView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mInChangeScrap;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mChangedScrap;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mAttachedScrap;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mScrapContainer = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mInChangeScrap = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).clearReturnedFromScrapFlag();
                    return;
            }
        }
    }

    /** updateViewCacheSize()V */
    public static void updateViewCacheSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxCountObserved;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mRequestedCacheMax;
                    i1 = i1 + i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mViewCacheMax = i1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 4:
                    if (i0 < 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mViewCacheMax;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleCachedViewAt(i0);
                    i0 = i0 + -1;
                    block = 4; continue;
                case 7:
                    return;
            }
        }
    }

    /** validateViewHolderForOffsetPosition(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int validateViewHolderForOffsetPosition(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isRemoved();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mState;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).isPreLayout();
                    return iA1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition;
                    if (i0 < 0) { block = 12; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).mAdapter;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).getItemCount();
                    if (i0 >= i1) { block = 12; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).isPreLayout();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemViewType(i2);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemViewType();
                    if (i0 == i2) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    i2 = 1;
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    l3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemId();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).mAdapter;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition;
                    l5 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemId(iA1);
                    iA1 = Long.compare(l3, l5);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    i1 = i2;
                case 10:
                    return i1;
                case 11:
                    return i2;
                case 12:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Inconsistency detected. Invalid view holder adapter position";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** viewRangeUpdate(II)V */
    public static void viewRangeUpdate(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 + arg1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).mCachedViews;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).mPosition;
                    if (i2 < arg1) { block = 7; continue; }
                case 5:
                    if (i2 >= arg2) { block = 7; continue; }
                case 6:
                    i2 = 2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).addFlags(i2);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) self).recycleCachedViewAt(i0);
                case 7:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }
}
