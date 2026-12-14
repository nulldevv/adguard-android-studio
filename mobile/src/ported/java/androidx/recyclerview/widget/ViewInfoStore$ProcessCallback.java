package androidx.recyclerview.widget;

/** ViewInfoStore.java */
interface ViewInfoStore$ProcessCallback {
    void processAppeared(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    void processDisappeared(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    void processPersistent(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo, androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo itemHolderInfo2);

    void unused(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder);
}
