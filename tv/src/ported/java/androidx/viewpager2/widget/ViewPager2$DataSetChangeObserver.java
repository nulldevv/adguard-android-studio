package androidx.viewpager2.widget;

/** ViewPager2.java */
abstract class ViewPager2$DataSetChangeObserver extends androidx.recyclerview.widget.RecyclerView$AdapterDataObserver {
    private ViewPager2$DataSetChangeObserver() {
        super();
    }

    public ViewPager2$DataSetChangeObserver(androidx.viewpager2.widget.ViewPager2$1 item) {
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
