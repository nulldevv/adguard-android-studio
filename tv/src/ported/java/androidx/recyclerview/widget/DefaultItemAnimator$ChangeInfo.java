package androidx.recyclerview.widget;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$ChangeInfo {
    public int fromX;
    public int fromY;
    public androidx.recyclerview.widget.RecyclerView$ViewHolder newHolder;
    public androidx.recyclerview.widget.RecyclerView$ViewHolder oldHolder;
    public int toX;
    public int toY;

    private DefaultItemAnimator$ChangeInfo(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2) {
        this.oldHolder = viewHolder;
        this.newHolder = viewHolder2;
    }

    public DefaultItemAnimator$ChangeInfo(androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2, int value, int value2, int value3, int value4) {
        this(viewHolder, viewHolder2);
        this.fromX = value;
        this.fromY = value2;
        this.toX = value3;
        this.toY = value4;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChangeInfo{oldHolder=");
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder = this.oldHolder;
        stringBuilder.append((Object) viewHolder);
        stringBuilder.append(", newHolder=");
        androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder2 = this.newHolder;
        stringBuilder.append((Object) viewHolder2);
        stringBuilder.append(", fromX=");
        int value = this.fromX;
        stringBuilder.append(value);
        stringBuilder.append(", fromY=");
        int value2 = this.fromY;
        stringBuilder.append(value2);
        stringBuilder.append(", toX=");
        int value3 = this.toX;
        stringBuilder.append(value3);
        stringBuilder.append(", toY=");
        int value4 = this.toY;
        stringBuilder.append(value4);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
