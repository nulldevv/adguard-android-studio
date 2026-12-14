package androidx.preference;

/** ListPreferenceDialogFragment.java */
class ListPreferenceDialogFragment$1 implements android.content.DialogInterface.OnClickListener {
    final androidx.preference.ListPreferenceDialogFragment this$0;

    public ListPreferenceDialogFragment$1(androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment) {
        this.this$0 = listPreferenceDialogFragment;
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value) {
        androidx.preference.ListPreferenceDialogFragment listPreferenceDialogFragment = this.this$0;
        listPreferenceDialogFragment.mClickedDialogEntryIndex = value;
        ((androidx.preference.PreferenceDialogFragment) listPreferenceDialogFragment).onClick(dialogInterface, -1);
        dialogInterface.dismiss();
    }
}
