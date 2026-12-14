package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.AsyncListUtil$1 */
public final class AsyncListUtil$1 {
    /** Landroidx/recyclerview/widget/AsyncListUtil; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/AsyncListUtil;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isRequestedGeneration(I)Z */
    public static int isRequestedGeneration(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    i0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mRequestedGeneration;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** recycleAllTiles()V */
    public static void recycleAllTiles(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mTileList;
                    i1 = ((api.androidx.recyclerview.widget.TileList) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mBackgroundProxy;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mTileList;
                    o1 = ((api.androidx.recyclerview.widget.TileList) o1).getAtIndex(i0);
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o2).recycleTile(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mTileList;
                    ((api.androidx.recyclerview.widget.TileList) o0).clear();
                    return;
            }
        }
    }

    /** addTile(ILandroidx/recyclerview/widget/TileList$Tile;)V */
    public static void addTile(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).isRequestedGeneration(arg1);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mBackgroundProxy;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) oA1).recycleTile(arg2);
                    return;
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mTileList;
                    oA1 = ((api.androidx.recyclerview.widget.TileList) oA1).addOrReplace(arg2);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "duplicate tile @";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.recyclerview.widget.TileList$Tile) oA1).mStartPosition;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "AsyncListUtil";
                    api.io.sentry.android.core.w0.d(o1, o0);
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mBackgroundProxy;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o0).recycleTile(oA1);
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.TileList$Tile) arg2).mStartPosition;
                    i0 = ((api.androidx.recyclerview.widget.TileList$Tile) arg2).mItemCount;
                    arg1 = arg1 + i0;
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mMissingPositions;
                    i1 = ((api.android.util.SparseIntArray) o1).size();
                    if (i0 >= i1) { block = 10; continue; }
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mMissingPositions;
                    i1 = ((api.android.util.SparseIntArray) o1).keyAt(i0);
                    i2 = ((api.androidx.recyclerview.widget.TileList$Tile) arg2).mStartPosition;
                    if (i2 > i1) { block = 9; continue; }
                case 7:
                    if (i1 >= arg1) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil) o2).mMissingPositions;
                    ((api.android.util.SparseIntArray) o2).removeAt(i0);
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil) o2).mViewCallback;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$ViewCallback) o2).onItemLoaded(i1);
                    block = 5; continue;
                case 9:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 10:
                    return;
            }
        }
    }

    /** removeTile(II)V */
    public static void removeTile(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).isRequestedGeneration(arg1);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mTileList;
                    oA1 = ((api.androidx.recyclerview.widget.TileList) oA1).removeAtPos(arg2);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = "tile not found @";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA2 = "AsyncListUtil";
                    api.io.sentry.android.core.w0.d(oA2, oA1);
                    return;
                case 4:
                    oA2 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    oA2 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA2).mBackgroundProxy;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) oA2).recycleTile(oA1);
                    return;
            }
        }
    }

    /** updateItemCount(II)V */
    public static void updateItemCount(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).isRequestedGeneration(arg1);
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mItemCount = arg2;
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mViewCallback;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$ViewCallback) oA1).onDataRefresh();
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    arg2 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mRequestedGeneration;
                    ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mDisplayedGeneration = arg2;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).recycleAllTiles();
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$1) self).this$0;
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mAllowScrollHints = arg2;
                    ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).updateRange();
                    return;
            }
        }
    }
}
