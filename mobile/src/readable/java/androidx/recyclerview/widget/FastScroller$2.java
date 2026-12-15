package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView$OnScrollListener;

/** FastScroller.java */
class FastScroller$2 extends RecyclerView$OnScrollListener {
    final FastScroller this$0;

    public FastScroller$2(FastScroller this$0) {
        this.this$0 = this$0;
    }

    public void onScrolled(RecyclerView recyclerView, int number, int number2) {
        this.this$0.updateScrollPosition(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
    }
}
