package androidx.recyclerview.widget;

/** GapWorker.java */
class GapWorker$Task {
    public int distanceToItem;
    public boolean immediate;
    public int position;
    public androidx.recyclerview.widget.RecyclerView view;
    public int viewVelocity;

    public GapWorker$Task() {}

    public void clear() {
        this.immediate = false;
        this.viewVelocity = 0;
        this.distanceToItem = 0;
        this.view = null;
        this.position = 0;
    }
}
