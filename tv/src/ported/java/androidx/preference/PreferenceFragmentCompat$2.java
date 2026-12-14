package androidx.preference;

/** PreferenceFragmentCompat.java */
class PreferenceFragmentCompat$2 implements Runnable {
    final androidx.preference.PreferenceFragmentCompat this$0;

    public PreferenceFragmentCompat$2(androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat) {
        this.this$0 = preferenceFragmentCompat;
    }

    public void run() {
        androidx.preference.PreferenceFragmentCompat preferenceFragmentCompat = this.this$0;
        androidx.recyclerview.widget.RecyclerView recyclerView = preferenceFragmentCompat.mList;
        ((android.view.ViewGroup) recyclerView).focusableViewAvailable((android.view.View) recyclerView);
    }
}
