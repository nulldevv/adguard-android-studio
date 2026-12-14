package androidx.preference;

/** CheckBoxPreference.java */
class CheckBoxPreference$Listener implements android.widget.CompoundButton.OnCheckedChangeListener {
    final androidx.preference.CheckBoxPreference this$0;

    public CheckBoxPreference$Listener(androidx.preference.CheckBoxPreference checkBoxPreference) {
        this.this$0 = checkBoxPreference;
    }

    public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean flag) {
        androidx.preference.CheckBoxPreference checkBoxPreference = this.this$0;
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = ((androidx.preference.Preference) checkBoxPreference).callChangeListener((Object) item);
        if (flag2) {
            androidx.preference.CheckBoxPreference checkBoxPreference2 = this.this$0;
            ((androidx.preference.TwoStatePreference) checkBoxPreference2).setChecked(flag);
            return;
        }
        boolean flag3 = (flag ^ true);
        compoundButton.setChecked(flag3);
    }
}
