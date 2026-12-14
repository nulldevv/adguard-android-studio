package androidx.viewpager2.widget;

/** ViewPager2.java */
class ViewPager2$SmoothScrollToPosition implements Runnable {
    private final int mPosition;
    private final androidx.recyclerview.widget.RecyclerView mRecyclerView;

    public ViewPager2$SmoothScrollToPosition(int value, androidx.recyclerview.widget.RecyclerView recyclerView) {
        this.mPosition = value;
        this.mRecyclerView = recyclerView;
    }

    public void run() {
        androidx.recyclerview.widget.RecyclerView recyclerView = this.mRecyclerView;
        int value = this.mPosition;
        recyclerView.smoothScrollToPosition(value);
    }
}
