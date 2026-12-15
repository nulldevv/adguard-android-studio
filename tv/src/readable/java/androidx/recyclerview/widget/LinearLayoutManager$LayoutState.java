package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$LayoutParams;
import androidx.recyclerview.widget.RecyclerView$Recycler;
import androidx.recyclerview.widget.RecyclerView$State;
import androidx.recyclerview.widget.RecyclerView$ViewHolder;
import java.util.List;

/** LinearLayoutManager.java */
class LinearLayoutManager$LayoutState {
    static final int INVALID_LAYOUT = Integer.MIN_VALUE;
    static final int ITEM_DIRECTION_HEAD = -1;
    static final int ITEM_DIRECTION_TAIL = 1;
    static final int LAYOUT_END = 1;
    static final int LAYOUT_START = -1;
    static final int SCROLLING_OFFSET_NaN = Integer.MIN_VALUE;
    static final String TAG = "LLM#LayoutState";
    int mAvailable;
    int mCurrentPosition;
    int mExtraFillSpace;
    boolean mInfinite;
    boolean mIsPreLayout;
    int mItemDirection;
    int mLastScrollDelta;
    int mLayoutDirection;
    int mNoRecycleSpace;
    int mOffset;
    boolean mRecycle = true;
    List mScrapList;
    int mScrollingOffset;

    public LinearLayoutManager$LayoutState() {
        this.mExtraFillSpace = 0;
        this.mNoRecycleSpace = 0;
        this.mIsPreLayout = false;
        this.mScrapList = null;
    }

    private View nextViewFromScrapList() {
        int number = this.mScrapList.size();

        for (int index = 0; index < number; index++) {
            View view = ((RecyclerView$ViewHolder)this.mScrapList.get(index)).itemView;
            RecyclerView$LayoutParams layoutParams = (RecyclerView$LayoutParams)view.getLayoutParams();
            if (!layoutParams.isItemRemoved() && this.mCurrentPosition == layoutParams.getViewLayoutPosition()) {
                this.assignPositionFromScrapList(view);
                return view;
            }
        }

        return null;
    }

    public void assignPositionFromScrapList() {
        this.assignPositionFromScrapList(null);
    }

    public void assignPositionFromScrapList(View view) {
        view = this.nextViewInLimitedList(view);
        if (view == null) {
            this.mCurrentPosition = -1;
        } else {
            this.mCurrentPosition = ((RecyclerView$LayoutParams)view.getLayoutParams()).getViewLayoutPosition();
        }
    }

    public boolean hasMore(RecyclerView$State state) {
        int mCurrentPosition = this.mCurrentPosition;
        boolean flag = mCurrentPosition >= 0 && mCurrentPosition < state.getItemCount();

        return flag;
    }

    public void log() {
        StringBuilder builder = new StringBuilder();
        builder.append("avail:");
        builder.append(this.mAvailable);
        builder.append(", ind:");
        builder.append(this.mCurrentPosition);
        builder.append(", dir:");
        builder.append(this.mItemDirection);
        builder.append(", offset:");
        builder.append(this.mOffset);
        builder.append(", layoutDir:");
        builder.append(this.mLayoutDirection);
        Log.d("LLM#LayoutState", builder.toString());
    }

    public View next(RecyclerView$Recycler recycler) {
        if (this.mScrapList != null) {
            return this.nextViewFromScrapList();
        } else {
            View viewForPosition = recycler.getViewForPosition(this.mCurrentPosition);
            this.mCurrentPosition = this.mCurrentPosition + this.mItemDirection;
            return viewForPosition;
        }
    }

    public View nextViewInLimitedList(View view) {
        int number = this.mScrapList.size();
        View view2 = null;
        int number2 = Integer.MAX_VALUE;
        int number3 = 0;

        View view3;
        while (true) {
            view3 = view2;
            if (number3 >= number) {
                break;
            }

            View view4 = ((RecyclerView$ViewHolder)this.mScrapList.get(number3)).itemView;
            RecyclerView$LayoutParams layoutParams = (RecyclerView$LayoutParams)view4.getLayoutParams();
            view3 = view2;
            int number4 = number2;
            if (view4 != view) {
                if (layoutParams.isItemRemoved()) {
                    view3 = view2;
                    number4 = number2;
                } else {
                    int number5 = (layoutParams.getViewLayoutPosition() - this.mCurrentPosition) * this.mItemDirection;
                    if (number5 < 0) {
                        view3 = view2;
                        number4 = number2;
                    } else {
                        view3 = view2;
                        number4 = number2;
                        if (number5 < number2) {
                            if (number5 == 0) {
                                view3 = view4;
                                break;
                            }

                            number4 = number5;
                            view3 = view4;
                        }
                    }
                }
            }

            number3++;
            view2 = view3;
            number2 = number4;
        }

        return view3;
    }
}
