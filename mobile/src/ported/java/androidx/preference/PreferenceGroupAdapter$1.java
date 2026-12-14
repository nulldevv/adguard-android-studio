package androidx.preference;

/** PreferenceGroupAdapter.java */
class PreferenceGroupAdapter$1 implements Runnable {
    final androidx.preference.PreferenceGroupAdapter this$0;

    public PreferenceGroupAdapter$1(androidx.preference.PreferenceGroupAdapter preferenceGroupAdapter) {
        this.this$0 = preferenceGroupAdapter;
    }

    public void run() {
        androidx.preference.PreferenceGroupAdapter preferenceGroupAdapter = this.this$0;
        preferenceGroupAdapter.updatePreferences();
    }
}
