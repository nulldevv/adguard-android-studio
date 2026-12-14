package androidx.preference;

/** MultiSelectListPreferenceDialogFragment.java */
class MultiSelectListPreferenceDialogFragment$1 implements android.content.DialogInterface.OnMultiChoiceClickListener {
    final androidx.preference.MultiSelectListPreferenceDialogFragment this$0;

    public MultiSelectListPreferenceDialogFragment$1(androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment) {
        this.this$0 = multiSelectListPreferenceDialogFragment;
    }

    public void onClick(android.content.DialogInterface dialogInterface, int value, boolean flag) {
        if (!flag) {
            androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment = this.this$0;
            boolean flag2 = multiSelectListPreferenceDialogFragment.mPreferenceChanged;
            java.util.Set set = multiSelectListPreferenceDialogFragment.mNewValues;
            CharSequence[] array = multiSelectListPreferenceDialogFragment.mEntryValues;
            CharSequence charSequence = array[value];
            String text = charSequence.toString();
            boolean flag3 = set.remove((Object) text);
            boolean flag4 = (flag3 | flag2);
            multiSelectListPreferenceDialogFragment.mPreferenceChanged = flag4;
            return;
        }
        androidx.preference.MultiSelectListPreferenceDialogFragment multiSelectListPreferenceDialogFragment2 = this.this$0;
        boolean flag5 = multiSelectListPreferenceDialogFragment2.mPreferenceChanged;
        java.util.Set set2 = multiSelectListPreferenceDialogFragment2.mNewValues;
        CharSequence[] array2 = multiSelectListPreferenceDialogFragment2.mEntryValues;
        CharSequence charSequence2 = array2[value];
        String text2 = charSequence2.toString();
        boolean flag6 = set2.add((Object) text2);
        boolean flag7 = (flag6 | flag5);
        multiSelectListPreferenceDialogFragment2.mPreferenceChanged = flag7;
    }
}
