package lowered.androidx.recyclerview.widget;

/** GapWorker.java (androidx.recyclerview.widget.GapWorker) */
public final class GapWorker {
    /** Ljava/lang/ThreadLocal; */
    public static Object sGapWorker;
    /** Ljava/util/Comparator; */
    public static Object sTaskComparator;
    public long mFrameIntervalNs;
    public long mPostTimeNs;
    /** Ljava/util/ArrayList; */
    public Object mRecyclerViews;
    /** Ljava/util/ArrayList; */
    public Object mTasks;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.recyclerview.widget.GapWorker.sGapWorker = o0;
        o0 = api.androidx.recyclerview.widget.GapWorker$1.$allocate();
        ((api.androidx.recyclerview.widget.GapWorker$1) o0).$init();
        api.androidx.recyclerview.widget.GapWorker.sTaskComparator = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.GapWorker) self).mTasks = o0;
        return;
    }

    /** buildTaskList()V */
    public static void buildTaskList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
                    o4 = ((api.java.util.ArrayList) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView.class);
                    i5 = ((api.android.view.View) o4).getWindowVisibility();
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mPrefetchRegistry;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o5).collectPrefetchPositionsFromView(o4, i1);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mPrefetchRegistry;
                    i4 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o4).mCount;
                    i3 = i3 + i4;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    ((api.java.util.ArrayList) o2).ensureCapacity(i3);
                    i2 = i1;
                    i3 = i2;
                case 6:
                    if (i2 >= i0) { block = 19; continue; }
                case 7:
                    o4 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
                    o4 = ((api.java.util.ArrayList) o4).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView.class);
                    i5 = ((api.android.view.View) o4).getWindowVisibility();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o4).mPrefetchRegistry;
                    i6 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o5).mPrefetchDx;
                    i6 = api.java.lang.Math.abs(i6);
                    i7 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o5).mPrefetchDy;
                    i7 = api.java.lang.Math.abs(i7);
                    i6 = i6 + i7;
                    i7 = i1;
                case 10:
                    i8 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o5).mCount;
                    i8 = i8 * 2;
                    if (i7 >= i8) { block = 18; continue; }
                case 11:
                    o8 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    i8 = ((api.java.util.ArrayList) o8).size();
                    if (i3 < i8) { block = 13; continue; }
                case 12:
                    o8 = api.androidx.recyclerview.widget.GapWorker$Task.$allocate();
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o8).$init();
                    o9 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    ((api.java.util.ArrayList) o9).add(o8);
                    block = 14; continue;
                case 13:
                    o8 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    o8 = ((api.java.util.ArrayList) o8).get(i3);
                    o8 = bridge.Runtime.cast(o8, api.androidx.recyclerview.widget.GapWorker$Task.class);
                case 14:
                    o9 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o5).mPrefetchArray;
                    i10 = i7 + 1;
                    i10 = ((int[]) o9)[i10];
                    if (i10 > i6) { block = 16; continue; }
                case 15:
                    i11 = 1;
                    block = 17; continue;
                case 16:
                    i11 = i1;
                case 17:
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o8).immediate = i11;
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o8).viewVelocity = i6;
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o8).distanceToItem = i10;
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o8).view = o4;
                    i9 = ((int[]) o9)[i7];
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o8).position = i9;
                    i3 = i3 + 1;
                    i7 = i7 + 2;
                    block = 10; continue;
                case 18:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 19:
                    o0 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    o1 = api.androidx.recyclerview.widget.GapWorker.sTaskComparator;
                    api.java.util.Collections.sort(o0, o1);
                    return;
            }
        }
    }

    /** flushTaskWithDeadline(Landroidx/recyclerview/widget/GapWorker$Task;J)V */
    public static void flushTaskWithDeadline(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.GapWorker$Task) arg1).immediate;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 9223372036854775807L;
                    block = 3; continue;
                case 2:
                    l0 = arg2;
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.GapWorker$Task) arg1).view;
                    iA1 = ((api.androidx.recyclerview.widget.GapWorker$Task) arg1).position;
                    arg1 = ((api.androidx.recyclerview.widget.GapWorker) self).prefetchPositionWithDeadline(o2, iA1, l0);
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mNestedRecyclerView;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isBound();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isInvalid();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mNestedRecyclerView;
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
                    ((api.androidx.recyclerview.widget.GapWorker) self).prefetchInnerRecyclerViewWithDeadline(arg1, arg2);
                case 8:
                    return;
            }
        }
    }

    /** flushTasksWithDeadline(J)V */
    public static void flushTasksWithDeadline(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.GapWorker) self).mTasks;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.GapWorker$Task.class);
                    o2 = ((api.androidx.recyclerview.widget.GapWorker$Task) o1).view;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.androidx.recyclerview.widget.GapWorker) self).flushTaskWithDeadline(o1, arg1);
                    ((api.androidx.recyclerview.widget.GapWorker$Task) o1).clear();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** isPrefetchPositionAttached(Landroidx/recyclerview/widget/RecyclerView;I)Z */
    public static int isPrefetchPositionAttached(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).mPosition;
                    if (i4 != arg2) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isInvalid();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    return iA0;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** prefetchInnerRecyclerViewWithDeadline(Landroidx/recyclerview/widget/RecyclerView;J)V */
    public static void prefetchInnerRecyclerViewWithDeadline(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mDataSetHasChangedAfterLayout;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).removeAndRecycleViews();
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mPrefetchRegistry;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o0).collectPrefetchPositionsFromView(arg1, i1);
                    i1 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o0).mCount;
                    if (i1 == 0) { block = 13; continue; }
                case 6:
                    try {
                        o1 = "RV Nested Prefetch";
                        api.androidx.core.os.TraceCompat.beginSection(o1);
                        o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mState;
                        o2 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                        ((api.androidx.recyclerview.widget.RecyclerView$State) o1).prepareForNestedPrefetch(o2);
                        i1 = 0;
                        o1 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o0).mCount;
                        i2 = i2 * 2;
                        if (i1 >= i2) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o0).mPrefetchArray;
                        i2 = ((int[]) o2)[i1];
                        ((api.androidx.recyclerview.widget.GapWorker) self).prefetchPositionWithDeadline(arg1, i2, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    i1 = i1 + 2;
                    block = 7; continue;
                case 10:
                    arg1 = caughtError;
                    block = 12; continue;
                case 11:
                    api.androidx.core.os.TraceCompat.endSection();
                    block = 13; continue;
                case 12:
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) arg1;
                case 13:
                    return;
            }
        }
    }

    /** prefetchPositionWithDeadline(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object prefetchPositionWithDeadline(Object self, Object arg1, int arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.recyclerview.widget.GapWorker.isPrefetchPositionAttached(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mRecycler;
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        ((api.androidx.recyclerview.widget.RecyclerView) arg1).onEnterLayoutOrScroll();
                        oA2 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).tryGetViewHolderForPositionByDeadline(arg2, i1, arg3);
                        if (oA2 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        iA3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA2).isBound();
                        if (iA3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        iA3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA2).isInvalid();
                        if (iA3 != 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        oA3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) oA2).itemView;
                        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).recycleView(oA3);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        oA2 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).addViewHolderToRecycledViewPool(oA2, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).onExitLayoutOrScroll(i1);
                    return oA2;
                case 10:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).onExitLayoutOrScroll(i1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** add(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** postFromTraversal(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void postFromTraversal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).isAttachedToWindow();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    l0 = ((api.androidx.recyclerview.widget.GapWorker) self).mPostTimeNs;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getNanoTime();
                    ((api.androidx.recyclerview.widget.GapWorker) self).mPostTimeNs = l0;
                    ((api.android.view.View) arg1).post(self);
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mPrefetchRegistry;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) arg1).setPrefetchVector(arg2, arg3);
                    return;
            }
        }
    }

    /** prefetch(J)V */
    public static void prefetch(Object self, long arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.GapWorker) self).buildTaskList();
        ((api.androidx.recyclerview.widget.GapWorker) self).flushTasksWithDeadline(arg1);
        return;
    }

    /** remove(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
        ((api.java.util.ArrayList) o0).remove(arg1);
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o2 = null, o3 = null, o6 = null;
        int i2 = 0, i3 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 0L;
                case 1:
                    try {
                        o2 = "RV Prefetch";
                        api.androidx.core.os.TraceCompat.beginSection(o2);
                        o2 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
                        i2 = ((api.java.util.ArrayList) o2).isEmpty();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.GapWorker) self).mPostTimeNs = l0;
                    api.androidx.core.os.TraceCompat.endSection();
                    return;
                case 4:
                    try {
                        o2 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
                        i2 = ((api.java.util.ArrayList) o2).size();
                        i3 = 0;
                        o3 = null;
                        l4 = l0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        if (i3 >= i2) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o6 = ((api.androidx.recyclerview.widget.GapWorker) self).mRecyclerViews;
                        o6 = ((api.java.util.ArrayList) o6).get(i3);
                        o6 = bridge.Runtime.cast(o6, api.androidx.recyclerview.widget.RecyclerView.class);
                        i7 = ((api.android.view.View) o6).getWindowVisibility();
                        if (i7 != 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        l6 = ((api.android.view.View) o6).getDrawingTime();
                        l4 = api.java.lang.Math.max(l6, l4);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o2 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        i3 = i3 + 1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i2 = Long.compare(l4, l0);
                        if (i2 != 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o2 = api.java.util.concurrent.TimeUnit.MILLISECONDS;
                        l2 = ((api.java.util.concurrent.TimeUnit) o2).toNanos(l4);
                        l4 = ((api.androidx.recyclerview.widget.GapWorker) self).mFrameIntervalNs;
                        l2 = l2 + l4;
                        ((api.androidx.recyclerview.widget.GapWorker) self).prefetch(l2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    ((api.androidx.recyclerview.widget.GapWorker) self).mPostTimeNs = l0;
                    api.androidx.core.os.TraceCompat.endSection();
                    return;
                case 14:
                    ((api.androidx.recyclerview.widget.GapWorker) self).mPostTimeNs = l0;
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) o2;
            }
        }
    }
}
