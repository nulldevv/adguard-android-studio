package androidx.recyclerview.widget;

import androidx.recyclerview.widget.ThreadUtil$MainThreadCallback;
import androidx.recyclerview.widget.TileList$Tile;
import io.sentry.android.core.w0;

/** AsyncListUtil.java */
class AsyncListUtil$1 implements ThreadUtil$MainThreadCallback {
    final AsyncListUtil this$0;

    public AsyncListUtil$1(AsyncListUtil this$0) {
        this.this$0 = this$0;
    }

    private boolean isRequestedGeneration(int number) {
        boolean flag = number == this.this$0.mRequestedGeneration;

        return flag;
    }

    private void recycleAllTiles() {
        for (int index = 0; index < this.this$0.mTileList.size(); index++) {
            AsyncListUtil asyncListUtil = this.this$0;
            asyncListUtil.mBackgroundProxy.recycleTile(asyncListUtil.mTileList.getAtIndex(index));
        }

        this.this$0.mTileList.clear();
    }

    public void addTile(int number, TileList$Tile tile) {
        if (!this.isRequestedGeneration(number)) {
            this.this$0.mBackgroundProxy.recycleTile(tile);
        } else {
            TileList$Tile tile2 = this.this$0.mTileList.addOrReplace(tile);
            if (tile2 != null) {
                StringBuilder builder = new StringBuilder();
                builder.append("duplicate tile @");
                builder.append(tile2.mStartPosition);
                w0.d("AsyncListUtil", builder.toString());
                this.this$0.mBackgroundProxy.recycleTile(tile2);
            }

            int number2 = tile.mStartPosition;
            int number3 = tile.mItemCount;
            number = 0;

            while (number < this.this$0.mMissingPositions.size()) {
                int number4 = this.this$0.mMissingPositions.keyAt(number);
                if (tile.mStartPosition <= number4 && number4 < number2 + number3) {
                    this.this$0.mMissingPositions.removeAt(number);
                    this.this$0.mViewCallback.onItemLoaded(number4);
                } else {
                    number++;
                }
            }
        }
    }

    public void removeTile(int number, int number2) {
        if (this.isRequestedGeneration(number)) {
            TileList$Tile tile = this.this$0.mTileList.removeAtPos(number2);
            if (tile == null) {
                StringBuilder builder = new StringBuilder();
                builder.append("tile not found @");
                builder.append(number2);
                w0.d("AsyncListUtil", builder.toString());
            } else {
                this.this$0.mBackgroundProxy.recycleTile(tile);
            }
        }
    }

    public void updateItemCount(int number, int number2) {
        if (this.isRequestedGeneration(number)) {
            AsyncListUtil asyncListUtil = this.this$0;
            asyncListUtil.mItemCount = number2;
            asyncListUtil.mViewCallback.onDataRefresh();
            asyncListUtil = this.this$0;
            asyncListUtil.mDisplayedGeneration = asyncListUtil.mRequestedGeneration;
            this.recycleAllTiles();
            asyncListUtil = this.this$0;
            asyncListUtil.mAllowScrollHints = false;
            asyncListUtil.updateRange();
        }
    }
}
