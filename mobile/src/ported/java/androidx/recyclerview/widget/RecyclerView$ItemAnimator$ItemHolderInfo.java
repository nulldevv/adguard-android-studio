package androidx.recyclerview.widget;

/** RecyclerView.java */
public class RecyclerView$ItemAnimator$ItemHolderInfo {
    public int bottom;
    public int changeFlags;
    public int left;
    public int right;
    public int top;

    public RecyclerView$ItemAnimator$ItemHolderInfo() {}

    public androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo setFrom(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder) {
        return this.setFrom(viewHolder, 0);
    }

    public androidx.recyclerview.widget.RecyclerView$ItemAnimator$ItemHolderInfo setFrom(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, int value) {
        android.view.View view = viewHolder.itemView;
        int value2 = view.getLeft();
        this.left = value2;
        int value3 = view.getTop();
        this.top = value3;
        int value4 = view.getRight();
        this.right = value4;
        int value5 = view.getBottom();
        this.bottom = value5;
        return this;
    }
}
