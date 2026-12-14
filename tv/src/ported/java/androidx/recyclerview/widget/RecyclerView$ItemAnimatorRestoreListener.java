package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$ItemAnimatorRestoreListener implements androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemAnimatorListener {
    final androidx.recyclerview.widget.RecyclerView this$0;

    public RecyclerView$ItemAnimatorRestoreListener(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.this$0 = recyclerView;
    }

    public void onAnimationFinished(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder) {
        viewHolder.setIsRecyclable(true);
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = viewHolder.mShadowedHolder;
        if (viewHolder2 == null) {
            viewHolder.mShadowingHolder = null;
            boolean flag = viewHolder.shouldBeKeptAsChild();
            if (flag) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
            android.view.View view = viewHolder.itemView;
            boolean flag2 = recyclerView.removeAnimatingView(view);
            if (flag2) {
                return;
            }
            boolean flag3 = viewHolder.isTmpDetached();
            if (!flag3) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
            android.view.View view2 = viewHolder.itemView;
            recyclerView2.removeDetachedView(view2, false);
            return;
        }
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder3 = viewHolder.mShadowingHolder;
        if (viewHolder3 != null) {
            viewHolder.mShadowingHolder = null;
            boolean flag4 = viewHolder.shouldBeKeptAsChild();
            if (flag4) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView3 = this.this$0;
            android.view.View view3 = viewHolder.itemView;
            boolean flag5 = recyclerView3.removeAnimatingView(view3);
            if (flag5) {
                return;
            }
            boolean flag6 = viewHolder.isTmpDetached();
            if (!flag6) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView4 = this.this$0;
            android.view.View view4 = viewHolder.itemView;
            recyclerView4.removeDetachedView(view4, false);
            return;
        }
        viewHolder.mShadowedHolder = null;
        viewHolder.mShadowingHolder = null;
        boolean flag7 = viewHolder.shouldBeKeptAsChild();
        if (flag7) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView5 = this.this$0;
        android.view.View view5 = viewHolder.itemView;
        boolean flag8 = recyclerView5.removeAnimatingView(view5);
        if (flag8) {
            return;
        }
        boolean flag9 = viewHolder.isTmpDetached();
        if (!flag9) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView6 = this.this$0;
        android.view.View view6 = viewHolder.itemView;
        recyclerView6.removeDetachedView(view6, false);
    }
}
