package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import androidx.recyclerview.widget.ThreadUtil$BackgroundCallback;
import androidx.recyclerview.widget.TileList$Tile;

/** AsyncListUtil.java */
class AsyncListUtil$2 implements ThreadUtil$BackgroundCallback {
    private int mFirstRequiredTileStart;
    private int mGeneration;
    private int mItemCount;
    private int mLastRequiredTileStart;
    final SparseBooleanArray mLoadedTiles;
    private TileList$Tile mRecycledRoot;
    final AsyncListUtil this$0;

    public AsyncListUtil$2(AsyncListUtil this$0) {
        this.this$0 = this$0;
        this.mLoadedTiles = new SparseBooleanArray();
    }

    private TileList$Tile acquireTile() {
        TileList$Tile mRecycledRoot = this.mRecycledRoot;
        if (mRecycledRoot != null) {
            this.mRecycledRoot = mRecycledRoot.mNext;
            return mRecycledRoot;
        } else {
            AsyncListUtil asyncListUtil = this.this$0;
            return new TileList$Tile(asyncListUtil.mTClass, asyncListUtil.mTileSize);
        }
    }

    private void addTile(TileList$Tile tile) {
        this.mLoadedTiles.put(tile.mStartPosition, true);
        this.this$0.mMainThreadProxy.addTile(this.mGeneration, tile);
    }

    private void flushTileCache(int number) {
        int maxCachedTiles = this.this$0.mDataCallback.getMaxCachedTiles();

        while (this.mLoadedTiles.size() >= maxCachedTiles) {
            int number2 = this.mLoadedTiles.keyAt(0);
            SparseBooleanArray mLoadedTiles = this.mLoadedTiles;
            int number3 = mLoadedTiles.keyAt(mLoadedTiles.size() - 1);
            int number4 = this.mFirstRequiredTileStart - number2;
            int number5 = number3 - this.mLastRequiredTileStart;
            if (number4 <= 0 || number4 < number5 && number != 2) {
                if (number5 <= 0 || number4 >= number5 && number != 1) {
                    break;
                }

                this.removeTile(number3);
            } else {
                this.removeTile(number2);
            }
        }
    }

    private int getTileStart(int number) {
        return number - number % this.this$0.mTileSize;
    }

    private boolean isTileLoaded(int number) {
        return this.mLoadedTiles.get(number);
    }

    private void log(String text, Object... value) {
        StringBuilder builder = new StringBuilder();
        builder.append("[BKGR] ");
        builder.append(String.format(text, value));
        Log.d("AsyncListUtil", builder.toString());
    }

    private void removeTile(int number) {
        this.mLoadedTiles.delete(number);
        this.this$0.mMainThreadProxy.removeTile(this.mGeneration, number);
    }

    private void requestTiles(int number, int number2, int number3, boolean flag) {
        int number4 = number;

        while (number4 <= number2) {
            int number5;
            if (flag) {
                number5 = number2 + number - number4;
            } else {
                number5 = number4;
            }

            this.this$0.mBackgroundProxy.loadTile(number5, number3);
            number4 += this.this$0.mTileSize;
        }
    }

    public void loadTile(int number, int number2) {
        if (!this.isTileLoaded(number)) {
            TileList$Tile tile = this.acquireTile();
            tile.mStartPosition = number;
            number = Math.min(this.this$0.mTileSize, this.mItemCount - number);
            tile.mItemCount = number;
            this.this$0.mDataCallback.fillData(tile.mItems, tile.mStartPosition, number);
            this.flushTileCache(number2);
            this.addTile(tile);
        }
    }

    public void recycleTile(TileList$Tile mRecycledRoot) {
        this.this$0.mDataCallback.recycleData(mRecycledRoot.mItems, mRecycledRoot.mItemCount);
        mRecycledRoot.mNext = this.mRecycledRoot;
        this.mRecycledRoot = mRecycledRoot;
    }

    public void refresh(int mGeneration) {
        this.mGeneration = mGeneration;
        this.mLoadedTiles.clear();
        mGeneration = this.this$0.mDataCallback.refreshData();
        this.mItemCount = mGeneration;
        this.this$0.mMainThreadProxy.updateItemCount(this.mGeneration, mGeneration);
    }

    public void updateRange(int tileStart, int tileStart2, int mLastRequiredTileStart, int number, int number2) {
        if (tileStart <= tileStart2) {
            tileStart = this.getTileStart(tileStart);
            tileStart2 = this.getTileStart(tileStart2);
            this.mFirstRequiredTileStart = this.getTileStart(mLastRequiredTileStart);
            mLastRequiredTileStart = this.getTileStart(number);
            this.mLastRequiredTileStart = mLastRequiredTileStart;
            if (number2 == 1) {
                this.requestTiles(this.mFirstRequiredTileStart, tileStart2, number2, true);
                this.requestTiles(tileStart2 + this.this$0.mTileSize, this.mLastRequiredTileStart, number2, false);
            } else {
                this.requestTiles(tileStart, mLastRequiredTileStart, number2, false);
                this.requestTiles(this.mFirstRequiredTileStart, tileStart - this.this$0.mTileSize, number2, true);
            }
        }
    }
}
