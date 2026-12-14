package androidx.preference;

/** SwitchPreference.java */
class SwitchPreference$Listener implements android.widget.CompoundButton.OnCheckedChangeListener {
    final androidx.preference.SwitchPreference this$0;

    public SwitchPreference$Listener(androidx.preference.SwitchPreference switchPreference) {
        this.this$0 = switchPreference;
    }

    public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean flag) {
        androidx.preference.SwitchPreference switchPreference = this.this$0;
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = ((androidx.preference.Preference) switchPreference).callChangeListener((Object) item);
        if (flag2) {
            androidx.preference.SwitchPreference switchPreference2 = this.this$0;
            ((androidx.preference.TwoStatePreference) switchPreference2).setChecked(flag);
            return;
        }
        boolean flag3 = (flag ^ true);
        compoundButton.setChecked(flag3);
    }
}
