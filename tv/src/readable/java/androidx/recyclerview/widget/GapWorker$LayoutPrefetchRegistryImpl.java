package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView$LayoutManager;
import androidx.recyclerview.widget.RecyclerView$LayoutManager$LayoutPrefetchRegistry;
import java.util.Arrays;

/** GapWorker.java */
class GapWorker$LayoutPrefetchRegistryImpl implements RecyclerView$LayoutManager$LayoutPrefetchRegistry {
    int mCount;
    int[] mPrefetchArray;
    int mPrefetchDx;
    int mPrefetchDy;

    public GapWorker$LayoutPrefetchRegistryImpl() {
    }

    public void addPosition(int number, int number2) {
        if (number >= 0) {
            if (number2 >= 0) {
                int mCount = this.mCount;
                int number3 = mCount * 2;
                int[] mPrefetchArray = this.mPrefetchArray;
                if (mPrefetchArray == null) {
                    mPrefetchArray = new int[4];
                    this.mPrefetchArray = mPrefetchArray;
                    Arrays.fill(mPrefetchArray, -1);
                } else if (number3 >= mPrefetchArray.length) {
                    int[] indices = new int[mCount * 4];
                    this.mPrefetchArray = indices;
                    System.arraycopy(mPrefetchArray, 0, indices, 0, mPrefetchArray.length);
                }

                mPrefetchArray = this.mPrefetchArray;
                mPrefetchArray[number3] = number;
                mPrefetchArray[number3 + 1] = number2;
                this.mCount++;
            } else {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
        } else {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
    }

    public void clearPrefetchPositions() {
        int[] mPrefetchArray = this.mPrefetchArray;
        if (mPrefetchArray != null) {
            Arrays.fill(mPrefetchArray, -1);
        }

        this.mCount = 0;
    }

    public void collectPrefetchPositionsFromView(RecyclerView recyclerView, boolean flag) {
        this.mCount = 0;
        int[] mPrefetchArray = this.mPrefetchArray;
        if (mPrefetchArray != null) {
            Arrays.fill(mPrefetchArray, -1);
        }

        RecyclerView$LayoutManager layoutManager = recyclerView.mLayout;
        if (recyclerView.mAdapter != null && layoutManager != null && layoutManager.isItemPrefetchEnabled()) {
            if (flag) {
                if (!recyclerView.mAdapterHelper.hasPendingUpdates()) {
                    layoutManager.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                layoutManager.collectAdjacentPrefetchPositions(this.mPrefetchDx, this.mPrefetchDy, recyclerView.mState, this);
            }

            int mCount = this.mCount;
            if (mCount > layoutManager.mPrefetchMaxCountObserved) {
                layoutManager.mPrefetchMaxCountObserved = mCount;
                layoutManager.mPrefetchMaxObservedInInitialPrefetch = flag;
                recyclerView.mRecycler.updateViewCacheSize();
            }
        }
    }

    public boolean lastPrefetchIncludedPosition(int number) {
        if (this.mPrefetchArray != null) {
            int mCount = this.mCount;

            for (byte octet = 0; octet < mCount * 2; octet += 2) {
                if (this.mPrefetchArray[octet] == number) {
                    return true;
                }
            }
        }

        return false;
    }

    public void setPrefetchVector(int mPrefetchDx, int mPrefetchDy) {
        this.mPrefetchDx = mPrefetchDx;
        this.mPrefetchDy = mPrefetchDy;
    }
}
