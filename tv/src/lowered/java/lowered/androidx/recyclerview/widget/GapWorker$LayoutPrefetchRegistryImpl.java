package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl */
public final class GapWorker$LayoutPrefetchRegistryImpl {
    public int mCount;
    /** [I */
    public int[] mPrefetchArray;
    public int mPrefetchDx;
    public int mPrefetchDy;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addPosition(II)V */
    public static void addPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 < 0) { block = 8; continue; }
                case 1:
                    if (arg2 < 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount;
                    i1 = i0 * 2;
                    o2 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray;
                    i3 = 4;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = new int[i3];
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray = o0;
                    i2 = -1;
                    api.java.util.Arrays.fill$2(o0, i2);
                    block = 6; continue;
                case 4:
                    i4 = java.lang.reflect.Array.getLength(o2);
                    if (i1 < i4) { block = 6; continue; }
                case 5:
                    i0 = i0 * i3;
                    o0 = new int[i0];
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray = o0;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                    api.java.lang.System.arraycopy(o2, i4, o0, i4, i3);
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray;
                    ((int[]) o0)[i1] = arg1;
                    i1 = i1 + 1;
                    ((int[]) o0)[i1] = arg2;
                    arg1 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount;
                    arg1 = arg1 + 1;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount = arg1;
                    return;
                case 7:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Pixel distance must be non-negative";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 8:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Layout positions must be non-negative";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** clearPrefetchPositions()V */
    public static void clearPrefetchPositions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    api.java.util.Arrays.fill$2(o0, i1);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount = i0;
                    return;
            }
        }
    }

    /** collectPrefetchPositionsFromView(Landroidx/recyclerview/widget/RecyclerView;Z)V */
    public static void collectPrefetchPositionsFromView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount = i0;
                    o0 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = -1;
                    api.java.util.Arrays.fill$2(o0, i1);
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    if (o1 == null) { block = 12; continue; }
                case 3:
                    if (o0 == null) { block = 12; continue; }
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).isItemPrefetchEnabled();
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    if (arg2 == 0) { block = 8; continue; }
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapterHelper;
                    i1 = ((api.androidx.recyclerview.widget.AdapterHelper) o1).hasPendingUpdates();
                    if (i1 != 0) { block = 10; continue; }
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mAdapter;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).getItemCount();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).collectInitialPrefetchPositions(i1, self);
                    block = 10; continue;
                case 8:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).hasPendingAdapterUpdates();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    i1 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchDx;
                    i2 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchDy;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).collectAdjacentPrefetchPositions(i1, i2, o3, self);
                case 10:
                    i1 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxCountObserved;
                    if (i1 <= i2) { block = 12; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxCountObserved = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxObservedInInitialPrefetch = arg2;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).updateViewCacheSize();
                case 12:
                    return;
            }
        }
    }

    /** lastPrefetchIncludedPosition(I)Z */
    public static int lastPrefetchIncludedPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mCount;
                    i0 = i0 * 2;
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 6; continue; }
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchArray;
                    i3 = ((int[]) o3)[i2];
                    if (i3 != arg1) { block = 5; continue; }
                case 4:
                    arg1 = 1;
                    return arg1;
                case 5:
                    i2 = i2 + 2;
                    block = 2; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** setPrefetchVector(II)V */
    public static void setPrefetchVector(Object self, int arg1, int arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchDx = arg1;
        ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) self).mPrefetchDy = arg2;
        return;
    }
}
