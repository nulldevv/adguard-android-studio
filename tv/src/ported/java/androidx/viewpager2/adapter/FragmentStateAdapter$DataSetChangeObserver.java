package androidx.viewpager2.adapter;

/** FragmentStateAdapter.java */
abstract class FragmentStateAdapter$DataSetChangeObserver extends androidx.recyclerview.widget.RecyclerView$AdapterDataObserver {
    private FragmentStateAdapter$DataSetChangeObserver() {
        super();
    }

    public FragmentStateAdapter$DataSetChangeObserver(androidx.viewpager2.adapter.FragmentStateAdapter$1 item) {
        this();
    }

    public abstract void onChanged();

    public final void onItemRangeChanged(int value, int value2) {
        this.onChanged();
    }

    public final void onItemRangeChanged(int value, int value2, Object object) {
        this.onChanged();
    }

    public final void onItemRangeInserted(int value, int value2) {
        this.onChanged();
    }

    public final void onItemRangeMoved(int value, int value2, int value3) {
        this.onChanged();
    }

    public final void onItemRangeRemoved(int value, int value2) {
        this.onChanged();
    }
}
