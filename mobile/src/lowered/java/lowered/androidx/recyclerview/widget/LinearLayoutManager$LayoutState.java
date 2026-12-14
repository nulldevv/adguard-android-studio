package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.LinearLayoutManager$LayoutState */
public final class LinearLayoutManager$LayoutState {
    public static final int INVALID_LAYOUT = -2147483648;
    public static final int ITEM_DIRECTION_HEAD = -1;
    public static final int ITEM_DIRECTION_TAIL = 1;
    public static final int LAYOUT_END = 1;
    public static final int LAYOUT_START = -1;
    public static final int SCROLLING_OFFSET_NaN = -2147483648;
    public static final String TAG = "LLM#LayoutState";
    public int mAvailable;
    public int mCurrentPosition;
    public int mExtraFillSpace;
    public boolean mInfinite;
    public boolean mIsPreLayout;
    public int mItemDirection;
    public int mLastScrollDelta;
    public int mLayoutDirection;
    public int mNoRecycleSpace;
    public int mOffset;
    public boolean mRecycle;
    /** Ljava/util/List; */
    public Object mScrapList;
    public int mScrollingOffset;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mRecycle = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mExtraFillSpace = i0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mNoRecycleSpace = i0;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mIsPreLayout = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mScrapList = o0;
        return;
    }

    /** nextViewFromScrapList()Landroid/view/View; */
    public static Object nextViewFromScrapList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mScrapList;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mScrapList;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o3).isItemRemoved();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o3).getViewLayoutPosition();
                    if (i4 != i3) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).assignPositionFromScrapList(o2);
                    return o2;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** assignPositionFromScrapList()V */
    public static void assignPositionFromScrapList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).assignPositionFromScrapList(o0);
        return;
    }

    /** assignPositionFromScrapList(Landroid/view/View;)V */
    public static void assignPositionFromScrapList$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).nextViewInLimitedList(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition = iA1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).getViewLayoutPosition();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition = iA1;
                case 3:
                    return;
            }
        }
    }

    /** hasMore(Landroidx/recyclerview/widget/RecyclerView$State;)Z */
    public static int hasMore(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition;
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** log()V */
    public static void log(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "avail:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mAvailable;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", ind:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", dir:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mItemDirection;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", offset:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mOffset;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", layoutDir:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mLayoutDirection;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o1 = "LLM#LayoutState";
        api.android.util.Log.d(o1, o0);
        return;
    }

    /** next(Landroidx/recyclerview/widget/RecyclerView$Recycler;)Landroid/view/View; */
    public static Object next(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mScrapList;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).nextViewFromScrapList();
                    return arg1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).getViewForPosition(i0);
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition;
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mItemDirection;
                    i0 = i0 + i1;
                    ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition = i0;
                    return arg1;
            }
        }
    }

    /** nextViewInLimitedList(Landroid/view/View;)Landroid/view/View; */
    public static Object nextViewInLimitedList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mScrapList;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0x7fffffff;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 12; continue; }
                case 2:
                    o4 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mScrapList;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).itemView;
                    o5 = ((api.android.view.View) o4).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    if (o4 == arg1) { block = 11; continue; }
                case 3:
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o5).isItemRemoved();
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o5).getViewLayoutPosition();
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mCurrentPosition;
                    i5 = i5 - i6;
                    i6 = ((api.androidx.recyclerview.widget.LinearLayoutManager$LayoutState) self).mItemDirection;
                    i5 = i5 * i6;
                    if (i5 >= 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    if (i5 >= i2) { block = 11; continue; }
                case 8:
                    o1 = o4;
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i2 = i5;
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    return o1;
            }
        }
    }
}
