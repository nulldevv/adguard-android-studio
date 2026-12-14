package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
class ItemTouchHelper$1 implements Runnable {
    final androidx.recyclerview.widget.ItemTouchHelper this$0;

    public ItemTouchHelper$1(androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper) {
        this.this$0 = itemTouchHelper;
    }

    public void run() {
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = itemTouchHelper.mSelected;
        if (viewHolder == null) {
            return;
        }
        boolean flag = itemTouchHelper.scrollIfNecessary();
        if (!flag) {
            return;
        }
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper2 = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = itemTouchHelper2.mSelected;
        if (viewHolder2 == null) {
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper3 = this.this$0;
            androidx.recyclerview.widget.RecyclerView recyclerView = itemTouchHelper3.mRecyclerView;
            Runnable runnable = itemTouchHelper3.mScrollRunnable;
            ((android.view.View) recyclerView).removeCallbacks(runnable);
            androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper4 = this.this$0;
            androidx.recyclerview.widget.RecyclerView recyclerView2 = itemTouchHelper4.mRecyclerView;
            androidx.core.view.ViewCompat.postOnAnimation((android.view.View) recyclerView2, (Runnable) this);
            return;
        }
        itemTouchHelper2.moveIfNecessary(viewHolder2);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper5 = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView3 = itemTouchHelper5.mRecyclerView;
        Runnable runnable2 = itemTouchHelper5.mScrollRunnable;
        ((android.view.View) recyclerView3).removeCallbacks(runnable2);
        androidx.recyclerview.widget.ItemTouchHelper itemTouchHelper6 = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView4 = itemTouchHelper6.mRecyclerView;
        androidx.core.view.ViewCompat.postOnAnimation((android.view.View) recyclerView4, (Runnable) this);
    }
}
