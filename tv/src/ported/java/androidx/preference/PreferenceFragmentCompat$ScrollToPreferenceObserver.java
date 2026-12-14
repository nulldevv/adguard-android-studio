package androidx.preference;

/** PreferenceFragmentCompat.java */
class PreferenceFragmentCompat$ScrollToPreferenceObserver extends androidx.recyclerview.widget.RecyclerView$AdapterDataObserver {
    private final androidx.recyclerview.widget.RecyclerView$Adapter mAdapter;
    private final String mKey;
    private final androidx.recyclerview.widget.RecyclerView mList;
    private final androidx.preference.Preference mPreference;

    public PreferenceFragmentCompat$ScrollToPreferenceObserver(androidx.recyclerview.widget.RecyclerView$Adapter adapter, androidx.recyclerview.widget.RecyclerView recyclerView, androidx.preference.Preference preference, String text) {
        super();
        this.mAdapter = adapter;
        this.mList = recyclerView;
        this.mPreference = preference;
        this.mKey = text;
    }

    private void scrollToPreference() {
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = this.mAdapter;
        adapter.unregisterAdapterDataObserver((androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) this);
        androidx.preference.Preference preference = this.mPreference;
        if (preference == null) {
            androidx.recyclerview.widget.RecyclerView$Adapter adapter2 = this.mAdapter;
            androidx.preference.PreferenceGroup$PreferencePositionCallback preferencePositionCallback = (androidx.preference.PreferenceGroup$PreferencePositionCallback) adapter2;
            String text = this.mKey;
            int value = preferencePositionCallback.getPreferenceAdapterPosition(text);
            if (value == -1) {
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView = this.mList;
            recyclerView.scrollToPosition(value);
            return;
        }
        androidx.recyclerview.widget.RecyclerView$Adapter adapter3 = this.mAdapter;
        androidx.preference.PreferenceGroup$PreferencePositionCallback preferencePositionCallback2 = (androidx.preference.PreferenceGroup$PreferencePositionCallback) adapter3;
        int value2 = preferencePositionCallback2.getPreferenceAdapterPosition(preference);
        if (value2 == -1) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.mList;
        recyclerView2.scrollToPosition(value2);
    }

    public void onChanged() {
        this.scrollToPreference();
    }

    public void onItemRangeChanged(int value, int value2) {
        this.scrollToPreference();
    }

    public void onItemRangeChanged(int value, int value2, Object object) {
        this.scrollToPreference();
    }

    public void onItemRangeInserted(int value, int value2) {
        this.scrollToPreference();
    }

    public void onItemRangeMoved(int value, int value2, int value3) {
        this.scrollToPreference();
    }

    public void onItemRangeRemoved(int value, int value2) {
        this.scrollToPreference();
    }
}
