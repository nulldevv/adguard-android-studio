package androidx.preference;

/** DropDownPreference.java */
class DropDownPreference$1 implements android.widget.AdapterView.OnItemSelectedListener {
    final androidx.preference.DropDownPreference this$0;

    public DropDownPreference$1(androidx.preference.DropDownPreference dropDownPreference) {
        this.this$0 = dropDownPreference;
    }

    public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int value, long value2) {
        if (value < 0) {
            return;
        }
        androidx.preference.DropDownPreference dropDownPreference = this.this$0;
        CharSequence[] array = ((androidx.preference.ListPreference) dropDownPreference).getEntryValues();
        CharSequence charSequence = array[value];
        String text = charSequence.toString();
        androidx.preference.DropDownPreference dropDownPreference2 = this.this$0;
        String text2 = ((androidx.preference.ListPreference) dropDownPreference2).getValue();
        boolean flag = text.equals((Object) text2);
        if (flag) {
            return;
        }
        androidx.preference.DropDownPreference dropDownPreference3 = this.this$0;
        boolean flag2 = ((androidx.preference.Preference) dropDownPreference3).callChangeListener((Object) text);
        if (!flag2) {
            return;
        }
        androidx.preference.DropDownPreference dropDownPreference4 = this.this$0;
        ((androidx.preference.ListPreference) dropDownPreference4).setValue(text);
    }

    public void onNothingSelected(android.widget.AdapterView adapterView) {

    }
}
