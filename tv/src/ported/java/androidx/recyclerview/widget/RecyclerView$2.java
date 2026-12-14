package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$2 implements Runnable {
    final androidx.recyclerview.widget.RecyclerView this$0;

    public RecyclerView$2(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.this$0 = recyclerView;
    }

    public void run() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        androidx.recyclerview.widget.RecyclerView$ItemAnimator itemAnimator = recyclerView.mItemAnimator;
        if (itemAnimator == null) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
            recyclerView2.mPostedAnimatorRunner = false;
            return;
        }
        itemAnimator.runPendingAnimations();
        androidx.recyclerview.widget.RecyclerView recyclerView3 = this.this$0;
        recyclerView3.mPostedAnimatorRunner = false;
    }
}
