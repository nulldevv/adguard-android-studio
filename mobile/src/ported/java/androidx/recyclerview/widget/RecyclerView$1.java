package androidx.recyclerview.widget;

/** RecyclerView.java */
class RecyclerView$1 implements Runnable {
    final androidx.recyclerview.widget.RecyclerView this$0;

    public RecyclerView$1(androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.this$0 = recyclerView;
    }

    public void run() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.this$0;
        boolean flag = recyclerView.mFirstLayoutComplete;
        if (!flag) {
            return;
        }
        boolean flag2 = ((android.view.View) recyclerView).isLayoutRequested();
        if (!flag2) {
            androidx.recyclerview.widget.RecyclerView recyclerView2 = this.this$0;
            boolean flag3 = recyclerView2.mIsAttached;
            if (flag3) {
                boolean flag4 = recyclerView2.mLayoutSuppressed;
                if (!flag4) {
                    recyclerView2.consumePendingUpdateOperations();
                    return;
                }
                recyclerView2.mLayoutWasDefered = true;
                return;
            }
            recyclerView2.requestLayout();
            return;
        }
    }
}
