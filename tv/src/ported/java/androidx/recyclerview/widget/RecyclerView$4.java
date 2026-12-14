package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$4 implements androidx.recyclerview.widget.ViewInfoStore$ProcessCallback {
    final androidx.recyclerview.widget.RecyclerView this$0;

    public RecyclerView$4(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.this$0 = recyclerView;
    }

    public void processAppeared(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        recyclerView.animateAppearance(viewHolder, itemHolderInfo, itemHolderInfo2);
    }

    public void processDisappeared(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        androidx.recyclerview.widget.RecyclerView$Recycler recycler = recyclerView.mRecycler;
        recycler.unscrapView(viewHolder);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
        recyclerView2.animateDisappearance(viewHolder, itemHolderInfo, itemHolderInfo2);
    }

    public void processPersistent(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2) {
        viewHolder.setIsRecyclable(false);
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        boolean flag = recyclerView.mDataSetHasChangedAfterLayout;
        if (!flag) {
            androidx.recyclerview.widget.RecyclerView$ItemAnimator itemAnimator = recyclerView.mItemAnimator;
            boolean flag2 = itemAnimator.animatePersistence(viewHolder, itemHolderInfo, itemHolderInfo2);
            if (!flag2) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
            recyclerView2.postAnimationRunner();
            return;
        }
        androidx.recyclerview.widget.RecyclerView$ItemAnimator itemAnimator2 = recyclerView.mItemAnimator;
        boolean flag3 = itemAnimator2.animateChange(viewHolder, viewHolder, itemHolderInfo, itemHolderInfo2);
        if (!flag3) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView3 = this.this$0;
        recyclerView3.postAnimationRunner();
    }

    public void unused(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder) {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.mLayout;
        android.view.View view = viewHolder.itemView;
        androidx.recyclerview.widget.RecyclerView$Recycler recycler = recyclerView.mRecycler;
        layoutManager.removeAndRecycleView(view, recycler);
    }
}
