package androidx.preference;

/** PreferenceFragment.java */
class PreferenceFragment$2 implements Runnable {
    final androidx.preference.PreferenceFragment this$0;

    public PreferenceFragment$2(androidx.preference.PreferenceFragment preferenceFragment) {
        this.this$0 = preferenceFragment;
    }

    public void run() {
        androidx.preference.PreferenceFragment preferenceFragment = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = preferenceFragment.mList;
        ((android.view.ViewGroup) recyclerView).focusableViewAvailable((android.view.View) recyclerView);
    }
}
