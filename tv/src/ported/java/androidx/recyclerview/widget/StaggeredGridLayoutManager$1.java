package androidx.recyclerview.widget;

/** StaggeredGridLayoutManager.java */
class StaggeredGridLayoutManager$1 implements Runnable {
    final androidx.recyclerview.widget.StaggeredGridLayoutManager this$0;

    public StaggeredGridLayoutManager$1(androidx.recyclerview.widget.StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.this$0 = staggeredGridLayoutManager;
    }

    public void run() {
        androidx.recyclerview.widget.StaggeredGridLayoutManager staggeredGridLayoutManager = this.this$0;
        staggeredGridLayoutManager.checkForGaps();
    }
}
