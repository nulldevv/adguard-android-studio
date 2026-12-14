package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.AsyncListUtil$2 */
public final class AsyncListUtil$2 {
    public int mFirstRequiredTileStart;
    public int mGeneration;
    public int mItemCount;
    public int mLastRequiredTileStart;
    /** Landroid/util/SparseBooleanArray; */
    public Object mLoadedTiles;
    /** Landroidx/recyclerview/widget/TileList$Tile; */
    public Object mRecycledRoot;
    /** Landroidx/recyclerview/widget/AsyncListUtil; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/AsyncListUtil;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.android.util.SparseBooleanArray.$allocate();
        ((api.android.util.SparseBooleanArray) arg1).$init();
        ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles = arg1;
        return;
    }

    /** acquireTile()Landroidx/recyclerview/widget/TileList$Tile; */
    public static Object acquireTile(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mRecycledRoot;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.TileList$Tile) o0).mNext;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mRecycledRoot = o1;
                    return o0;
                case 2:
                    o0 = api.androidx.recyclerview.widget.TileList$Tile.$allocate();
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mTClass;
                    i1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mTileSize;
                    ((api.androidx.recyclerview.widget.TileList$Tile) o0).$init(o2, i1);
                    return o0;
            }
        }
    }

    /** addTile(Landroidx/recyclerview/widget/TileList$Tile;)V */
    public static void addTile(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
        i1 = ((api.androidx.recyclerview.widget.TileList$Tile) arg1).mStartPosition;
        i2 = 1;
        ((api.android.util.SparseBooleanArray) o0).put(i1, i2);
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mMainThreadProxy;
        i1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mGeneration;
        ((api.androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) o0).addTile(i1, arg1);
        return;
    }

    /** flushTileCache(I)V */
    public static void flushTileCache(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mDataCallback;
                    i0 = ((api.androidx.recyclerview.widget.AsyncListUtil$DataCallback) o0).getMaxCachedTiles();
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
                    i1 = ((api.android.util.SparseBooleanArray) o1).size();
                    if (i1 < i0) { block = 10; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.util.SparseBooleanArray) o1).keyAt(i2);
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
                    i3 = ((api.android.util.SparseBooleanArray) o2).size();
                    i4 = 1;
                    i3 = i3 - i4;
                    i2 = ((api.android.util.SparseBooleanArray) o2).keyAt(i3);
                    i3 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mFirstRequiredTileStart;
                    i3 = i3 - i1;
                    i5 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLastRequiredTileStart;
                    i5 = i2 - i5;
                    if (i3 <= 0) { block = 6; continue; }
                case 3:
                    if (i3 >= i5) { block = 5; continue; }
                case 4:
                    i6 = 2;
                    if (arg1 != i6) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).removeTile(i1);
                    block = 1; continue;
                case 6:
                    if (i5 <= 0) { block = 10; continue; }
                case 7:
                    if (i3 < i5) { block = 9; continue; }
                case 8:
                    if (arg1 != i4) { block = 10; continue; }
                case 9:
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).removeTile(i2);
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** getTileStart(I)I */
    public static int getTileStart(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
        i0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mTileSize;
        i0 = arg1 % i0;
        arg1 = arg1 - i0;
        return arg1;
    }

    /** isTileLoaded(I)Z */
    public static int isTileLoaded(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
        arg1 = ((api.android.util.SparseBooleanArray) o0).get(arg1);
        return arg1;
    }

    /** log(Ljava/lang/String;[Ljava/lang/Object;)V */
    public static void log(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[BKGR] ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        arg1 = api.java.lang.String.format(arg1, arg2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        arg2 = "AsyncListUtil";
        api.android.util.Log.d(arg2, arg1);
        return;
    }

    /** removeTile(I)V */
    public static void removeTile(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
        ((api.android.util.SparseBooleanArray) o0).delete(arg1);
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mMainThreadProxy;
        i1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mGeneration;
        ((api.androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) o0).removeTile(i1, arg1);
        return;
    }

    /** requestTiles(IIIZ)V */
    public static void requestTiles(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                case 1:
                    if (i0 > arg2) { block = 6; continue; }
                case 2:
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    i1 = arg2 + arg1;
                    i1 = i1 - i0;
                    block = 5; continue;
                case 4:
                    i1 = i0;
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    o2 = ((api.androidx.recyclerview.widget.AsyncListUtil) o2).mBackgroundProxy;
                    ((api.androidx.recyclerview.widget.ThreadUtil$BackgroundCallback) o2).loadTile(i1, arg3);
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    i1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mTileSize;
                    i0 = i0 + i1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** loadTile(II)V */
    public static void loadTile(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).isTileLoaded(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).acquireTile();
                    ((api.androidx.recyclerview.widget.TileList$Tile) o0).mStartPosition = arg1;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    i1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mTileSize;
                    i2 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mItemCount;
                    i2 = i2 - arg1;
                    arg1 = api.java.lang.Math.min(i1, i2);
                    ((api.androidx.recyclerview.widget.TileList$Tile) o0).mItemCount = arg1;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    o1 = ((api.androidx.recyclerview.widget.AsyncListUtil) o1).mDataCallback;
                    o2 = ((api.androidx.recyclerview.widget.TileList$Tile) o0).mItems;
                    i3 = ((api.androidx.recyclerview.widget.TileList$Tile) o0).mStartPosition;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$DataCallback) o1).fillData(o2, i3, arg1);
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).flushTileCache(arg2);
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).addTile(o0);
                    return;
            }
        }
    }

    /** recycleTile(Landroidx/recyclerview/widget/TileList$Tile;)V */
    public static void recycleTile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mDataCallback;
        o1 = ((api.androidx.recyclerview.widget.TileList$Tile) arg1).mItems;
        i2 = ((api.androidx.recyclerview.widget.TileList$Tile) arg1).mItemCount;
        ((api.androidx.recyclerview.widget.AsyncListUtil$DataCallback) o0).recycleData(o1, i2);
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mRecycledRoot;
        ((api.androidx.recyclerview.widget.TileList$Tile) arg1).mNext = o0;
        ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mRecycledRoot = arg1;
        return;
    }

    /** refresh(I)V */
    public static void refresh(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mGeneration = arg1;
        oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLoadedTiles;
        ((api.android.util.SparseBooleanArray) oA1).clear();
        oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
        oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mDataCallback;
        arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$DataCallback) oA1).refreshData();
        ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mItemCount = arg1;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListUtil) o0).mMainThreadProxy;
        i1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mGeneration;
        ((api.androidx.recyclerview.widget.ThreadUtil$MainThreadCallback) o0).updateItemCount(i1, arg1);
        return;
    }

    /** updateRange(IIIII)V */
    public static void updateRange(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA3 = null, oA4 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 <= arg2) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).getTileStart(arg1);
                    arg2 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).getTileStart(arg2);
                    arg3 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).getTileStart(arg3);
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mFirstRequiredTileStart = arg3;
                    arg3 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).getTileStart(arg4);
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLastRequiredTileStart = arg3;
                    arg4 = 0;
                    oA4 = null;
                    i0 = 1;
                    if (arg5 != i0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mFirstRequiredTileStart;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).requestTiles(arg1, arg2, arg5, i0);
                    oA1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA1).mTileSize;
                    arg2 = arg2 + arg1;
                    arg1 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mLastRequiredTileStart;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).requestTiles(arg2, arg1, arg5, arg4);
                    block = 5; continue;
                case 4:
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).requestTiles(arg1, arg3, arg5, arg4);
                    arg2 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).mFirstRequiredTileStart;
                    oA3 = ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).this$0;
                    arg3 = ((api.androidx.recyclerview.widget.AsyncListUtil) oA3).mTileSize;
                    arg1 = arg1 - arg3;
                    ((api.androidx.recyclerview.widget.AsyncListUtil$2) self).requestTiles(arg2, arg1, arg5, i0);
                case 5:
                    return;
            }
        }
    }
}
