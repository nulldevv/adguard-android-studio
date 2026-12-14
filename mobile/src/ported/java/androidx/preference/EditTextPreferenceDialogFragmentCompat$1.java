package androidx.preference;

/** EditTextPreferenceDialogFragmentCompat.java */
class EditTextPreferenceDialogFragmentCompat$1 implements Runnable {
    final androidx.preference.EditTextPreferenceDialogFragmentCompat this$0;

    public EditTextPreferenceDialogFragmentCompat$1(androidx.preference.EditTextPreferenceDialogFragmentCompat editTextPreferenceDialogFragmentCompat) {
        this.this$0 = editTextPreferenceDialogFragmentCompat;
    }

    public void run() {
        androidx.preference.EditTextPreferenceDialogFragmentCompat editTextPreferenceDialogFragmentCompat = this.this$0;
        editTextPreferenceDialogFragmentCompat.scheduleShowSoftInputInner();
    }
}
