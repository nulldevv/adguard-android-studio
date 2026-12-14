package androidx.recyclerview.widget;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$MoveInfo {
    public int fromX;
    public int fromY;
    public androidx.recyclerview.widget.RecyclerView$ViewHolder holder;
    public int toX;
    public int toY;

    public DefaultItemAnimator$MoveInfo(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, int value, int value2, int value3, int value4) {
        this.holder = viewHolder;
        this.fromX = value;
        this.fromY = value2;
        this.toX = value3;
        this.toY = value4;
    }
}
