package androidx.preference;

/** PreferenceFragmentCompat.java */
class PreferenceFragmentCompat$3 implements Runnable {
    final androidx.preference.PreferenceFragmentCompat this$0;
    final String val$key;
    final androidx.preference.Preference val$preference;

    public PreferenceFragmentCompat$3(androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat, androidx.preference.Preference preference, String text) {
        this.this$0 = preferenceFragmentCompat;
        this.val$preference = preference;
        this.val$key = text;
    }

    public void run() {
        androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = preferenceFragmentCompat.mList;
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView.getAdapter();
        boolean flag = adapter instanceof androidx.preference.PreferenceGroup$PreferencePositionCallback;
        if (flag) {
            androidx.preference.Preference preference = this.val$preference;
            if (preference == null) {
                androidx.preference.PreferenceGroup$PreferencePositionCallback preferencePositionCallback = (androidx.preference.PreferenceGroup$PreferencePositionCallback) adapter;
                String text = this.val$key;
                int value = preferencePositionCallback.getPreferenceAdapterPosition(text);
                if (value == -1) {
                    androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat2 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView recyclerView2 = preferenceFragmentCompat2.mList;
                    androidx.preference.Preference preference2 = this.val$preference;
                    String text2 = this.val$key;
                    androidx.preference.PreferenceFragmentCompat$ScrollToPreferenceObserver scrollToPreferenceObserver = new androidx.preference.PreferenceFragmentCompat$ScrollToPreferenceObserver(adapter, recyclerView2, preference2, text2);
                    adapter.registerAdapterDataObserver((androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) scrollToPreferenceObserver);
                    return;
                }
                androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat3 = this.this$0;
                androidx.recyclerview.widget.RecyclerView recyclerView3 = preferenceFragmentCompat3.mList;
                recyclerView3.scrollToPosition(value);
                return;
            }
            androidx.preference.PreferenceGroup$PreferencePositionCallback preferencePositionCallback2 = (androidx.preference.PreferenceGroup$PreferencePositionCallback) adapter;
            int value2 = preferencePositionCallback2.getPreferenceAdapterPosition(preference);
            if (value2 == -1) {
                androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat4 = this.this$0;
                androidx.recyclerview.widget.RecyclerView recyclerView4 = preferenceFragmentCompat4.mList;
                androidx.preference.Preference preference3 = this.val$preference;
                String text3 = this.val$key;
                androidx.preference.PreferenceFragmentCompat$ScrollToPreferenceObserver scrollToPreferenceObserver2 = new androidx.preference.PreferenceFragmentCompat$ScrollToPreferenceObserver(adapter, recyclerView4, preference3, text3);
                adapter.registerAdapterDataObserver((androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) scrollToPreferenceObserver2);
                return;
            }
            androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat5 = this.this$0;
            androidx.recyclerview.widget.RecyclerView recyclerView5 = preferenceFragmentCompat5.mList;
            recyclerView5.scrollToPosition(value2);
            return;
        }
        if (adapter != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Adapter must implement PreferencePositionCallback");
            throw illegalStateException;
        }
    }
}
