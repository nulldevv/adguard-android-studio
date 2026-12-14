package androidx.recyclerview.widget;

/** ItemTouchHelper.java */
public abstract class ItemTouchHelper$SimpleCallback extends androidx.recyclerview.widget.ItemTouchHelper$Callback {
    private int mDefaultDragDirs;
    private int mDefaultSwipeDirs;

    public ItemTouchHelper$SimpleCallback(int value, int value2) {
        super();
        this.mDefaultSwipeDirs = value2;
        this.mDefaultDragDirs = value;
    }

    public int getDragDirs(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder) {
        return this.mDefaultDragDirs;
    }

    public int getMovementFlags(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder) {
        int value = this.getDragDirs(recyclerView, viewHolder);
        int value2 = this.getSwipeDirs(recyclerView, viewHolder);
        return androidx.recyclerview.widget.ItemTouchHelper$Callback.makeMovementFlags(value, value2);
    }

    public int getSwipeDirs(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$ViewHolder viewHolder) {
        return this.mDefaultSwipeDirs;
    }

    public void setDefaultDragDirs(int value) {
        this.mDefaultDragDirs = value;
    }

    public void setDefaultSwipeDirs(int value) {
        this.mDefaultSwipeDirs = value;
    }
}
