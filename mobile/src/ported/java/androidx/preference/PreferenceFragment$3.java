package androidx.preference;

/** PreferenceFragment.java */
class PreferenceFragment$3 implements Runnable {
    final androidx.preference.PreferenceFragment this$0;
    final String val$key;
    final androidx.preference.Preference val$preference;

    public PreferenceFragment$3(androidx.preference.PreferenceFragment preferenceFragment, androidx.preference.Preference preference, String text) {
        this.this$0 = preferenceFragment;
        this.val$preference = preference;
        this.val$key = text;
    }

    public void run() {
        androidx.preference.PreferenceFragment preferenceFragment = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = preferenceFragment.mList;
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView.getAdapter();
        boolean flag = adapter instanceof androidx.preference.PreferenceGroup$PreferencePositionCallback;
        if (flag) {
            androidx.preference.Preference preference = this.val$preference;
            if (preference == null) {
                androidx.preference.PreferenceGroup$PreferencePositionCallback preferencePositionCallback = (androidx.preference.PreferenceGroup$PreferencePositionCallback) adapter;
                String text = this.val$key;
                int value = preferencePositionCallback.getPreferenceAdapterPosition(text);
                if (value == -1) {
                    androidx.preference.PreferenceFragment preferenceFragment2 = this.this$0;
                    androidx.recyclerview.widget.RecyclerView recyclerView2 = preferenceFragment2.mList;
                    androidx.preference.Preference preference2 = this.val$preference;
                    String text2 = this.val$key;
                    androidx.preference.PreferenceFragment$ScrollToPreferenceObserver scrollToPreferenceObserver = new androidx.preference.PreferenceFragment$ScrollToPreferenceObserver(adapter, recyclerView2, preference2, text2);
                    adapter.registerAdapterDataObserver((androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) scrollToPreferenceObserver);
                    return;
                }
                androidx.preference.PreferenceFragment preferenceFragment3 = this.this$0;
                androidx.recyclerview.widget.RecyclerView recyclerView3 = preferenceFragment3.mList;
                recyclerView3.scrollToPosition(value);
                return;
            }
            androidx.preference.PreferenceGroup$PreferencePositionCallback preferencePositionCallback2 = (androidx.preference.PreferenceGroup$PreferencePositionCallback) adapter;
            int value2 = preferencePositionCallback2.getPreferenceAdapterPosition(preference);
            if (value2 == -1) {
                androidx.preference.PreferenceFragment preferenceFragment4 = this.this$0;
                androidx.recyclerview.widget.RecyclerView recyclerView4 = preferenceFragment4.mList;
                androidx.preference.Preference preference3 = this.val$preference;
                String text3 = this.val$key;
                androidx.preference.PreferenceFragment$ScrollToPreferenceObserver scrollToPreferenceObserver2 = new androidx.preference.PreferenceFragment$ScrollToPreferenceObserver(adapter, recyclerView4, preference3, text3);
                adapter.registerAdapterDataObserver((androidx.recyclerview.widget.RecyclerView$AdapterDataObserver) scrollToPreferenceObserver2);
                return;
            }
            androidx.preference.PreferenceFragment preferenceFragment5 = this.this$0;
            androidx.recyclerview.widget.RecyclerView recyclerView5 = preferenceFragment5.mList;
            recyclerView5.scrollToPosition(value2);
            return;
        }
        if (adapter != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Adapter must implement PreferencePositionCallback");
            throw illegalStateException;
        }
    }
}
