package androidx.preference;

/** ListPreferenceDialogFragmentCompat.java */
class ListPreferenceDialogFragmentCompat$1 implements android.content.DialogInterface.OnClickListener {
    final androidx.preference.ListPreferenceDialogFragmentCompat this$0;

    public ListPreferenceDialogFragmentCompat$1(androidx.preference.ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat) {
        this.this$0 = listPreferenceDialogFragmentCompat;
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value) {
        androidx.preference.ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat = this.this$0;
        listPreferenceDialogFragmentCompat.mClickedDialogEntryIndex = value;
        ((androidx.preference.PreferenceDialogFragmentCompat) listPreferenceDialogFragmentCompat).onClick(dialogInterface, -1);
        dialogInterface.dismiss();
    }
}
