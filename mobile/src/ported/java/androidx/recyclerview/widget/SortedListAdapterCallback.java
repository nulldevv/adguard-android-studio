package androidx.recyclerview.widget;

/** SortedListAdapterCallback.java */
public abstract class SortedListAdapterCallback extends androidx.recyclerview.widget.SortedList$Callback {
    final androidx.recyclerview.widget.RecyclerView$Adapter mAdapter;

    public SortedListAdapterCallback(androidx.recyclerview.widget.RecyclerView$Adapter adapter) {
        super();
        this.mAdapter = adapter;
    }

    public void onChanged(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeChanged(value, value2);
    }

    public void onChanged(int value, int value2, Object object) {
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeChanged(value, value2, object);
    }

    public void onInserted(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeInserted(value, value2);
    }

    public void onMoved(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.mAdapter;
        adapter.notifyItemMoved(value, value2);
    }

    public void onRemoved(int value, int value2) {
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.mAdapter;
        adapter.notifyItemRangeRemoved(value, value2);
    }
}
