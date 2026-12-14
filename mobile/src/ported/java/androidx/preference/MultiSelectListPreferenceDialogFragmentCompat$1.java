package androidx.preference;

/** MultiSelectListPreferenceDialogFragmentCompat.java */
class MultiSelectListPreferenceDialogFragmentCompat$1 implements android.content.DialogInterface.OnMultiChoiceClickListener {
    final androidx.preference.MultiSelectListPreferenceDialogFragmentCompat this$0;

    public MultiSelectListPreferenceDialogFragmentCompat$1(androidx.preference.MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat) {
        this.this$0 = multiSelectListPreferenceDialogFragmentCompat;
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value, boolean flag) {
        if (!flag) {
            androidx.preference.MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat = this.this$0;
            boolean flag2 = multiSelectListPreferenceDialogFragmentCompat.mPreferenceChanged;
            java.util.Set set = multiSelectListPreferenceDialogFragmentCompat.mNewValues;
            CharSequence[] array = multiSelectListPreferenceDialogFragmentCompat.mEntryValues;
            CharSequence charSequence = array[value];
            String text = charSequence.toString();
            boolean flag3 = set.remove((Object) text);
            boolean flag4 = (flag3 | flag2);
            multiSelectListPreferenceDialogFragmentCompat.mPreferenceChanged = flag4;
            return;
        }
        androidx.preference.MultiSelectListPreferenceDialogFragmentCompat multiSelectListPreferenceDialogFragmentCompat2 = this.this$0;
        boolean flag5 = multiSelectListPreferenceDialogFragmentCompat2.mPreferenceChanged;
        java.util.Set set2 = multiSelectListPreferenceDialogFragmentCompat2.mNewValues;
        CharSequence[] array2 = multiSelectListPreferenceDialogFragmentCompat2.mEntryValues;
        CharSequence charSequence2 = array2[value];
        String text2 = charSequence2.toString();
        boolean flag6 = set2.add((Object) text2);
        boolean flag7 = (flag6 | flag5);
        multiSelectListPreferenceDialogFragmentCompat2.mPreferenceChanged = flag7;
    }
}
