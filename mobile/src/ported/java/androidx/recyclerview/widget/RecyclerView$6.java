package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$6 implements androidx.recyclerview.widget.AdapterHelper$Callback {
    final androidx.recyclerview.widget.RecyclerView this$0;

    public RecyclerView$6(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.this$0 = recyclerView;
    }

    public void dispatchUpdate(androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp) {
        int value = updateOp.cmd;
        if (value == 1) {
            androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.mLayout;
            int value2 = updateOp.positionStart;
            int value3 = updateOp.itemCount;
            layoutManager.onItemsAdded(recyclerView, value2, value3);
            return;
        }
        if (value == 2) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager2 = recyclerView2.mLayout;
            int value4 = updateOp.positionStart;
            int value5 = updateOp.itemCount;
            layoutManager2.onItemsRemoved(recyclerView2, value4, value5);
            return;
        }
        if (value == 4) {
            androidx.recyclerview.widget.RecyclerView recyclerView3 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager3 = recyclerView3.mLayout;
            int value6 = updateOp.positionStart;
            int value7 = updateOp.itemCount;
            Object object = updateOp.payload;
            layoutManager3.onItemsUpdated(recyclerView3, value6, value7, object);
            return;
        }
        if (value == 8) {
            androidx.recyclerview.widget.RecyclerView recyclerView4 = this.this$0;
            androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager4 = recyclerView4.mLayout;
            int value8 = updateOp.positionStart;
            int value9 = updateOp.itemCount;
            layoutManager4.onItemsMoved(recyclerView4, value8, value9, 1);
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder findViewHolder(int value) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = recyclerView.findViewHolderForPosition(value, true);
        if (viewHolder != null) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
            androidx.recyclerview.widget.ChildHelper childHelper = recyclerView2.mChildHelper;
            android.view.View view = viewHolder.itemView;
            boolean flag = childHelper.isHidden(view);
            if (!flag) {
                return viewHolder;
            }
            return null;
        }
        return null;
    }

    public void markViewHoldersUpdated(int value, int value2, Object object) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        recyclerView.viewRangeUpdate(value, value2, object);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
        recyclerView2.mItemsChanged = true;
    }

    public void offsetPositionsForAdd(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        recyclerView.offsetPositionRecordsForInsert(value, value2);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
        recyclerView2.mItemsAddedOrRemoved = true;
    }

    public void offsetPositionsForMove(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        recyclerView.offsetPositionRecordsForMove(value, value2);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
        recyclerView2.mItemsAddedOrRemoved = true;
    }

    public void offsetPositionsForRemovingInvisible(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        recyclerView.offsetPositionRecordsForRemove(value, value2, true);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
        recyclerView2.mItemsAddedOrRemoved = true;
        androidx.recyclerview.widget.RecyclerView$State state = recyclerView2.mState;
        int value3 = state.mDeletedInvisibleItemCountSincePreviousLayout;
        int value4 = (value3 + value2);
        state.mDeletedInvisibleItemCountSincePreviousLayout = value4;
    }

    public void offsetPositionsForRemovingLaidOutOrNewView(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        recyclerView.offsetPositionRecordsForRemove(value, value2, false);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
        recyclerView2.mItemsAddedOrRemoved = true;
    }

    public void onDispatchFirstPass(androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp) {
        this.dispatchUpdate(updateOp);
    }

    public void onDispatchSecondPass(androidx.recyclerview.widget.AdapterHelper$UpdateOp updateOp) {
        this.dispatchUpdate(updateOp);
    }
}
