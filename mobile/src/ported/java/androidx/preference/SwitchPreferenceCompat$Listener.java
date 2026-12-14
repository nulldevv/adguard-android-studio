package androidx.preference;

/** SwitchPreferenceCompat.java */
class SwitchPreferenceCompat$Listener implements android.widget.CompoundButton.OnCheckedChangeListener {
    final androidx.preference.SwitchPreferenceCompat this$0;

    public SwitchPreferenceCompat$Listener(androidx.preference.SwitchPreferenceCompat switchPreferenceCompat) {
        this.this$0 = switchPreferenceCompat;
    }

    public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean flag) {
        androidx.preference.SwitchPreferenceCompat switchPreferenceCompat = this.this$0;
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = ((androidx.preference.Preference) switchPreferenceCompat).callChangeListener((Object) item);
        if (flag2) {
            androidx.preference.SwitchPreferenceCompat switchPreferenceCompat2 = this.this$0;
            ((androidx.preference.TwoStatePreference) switchPreferenceCompat2).setChecked(flag);
            return;
        }
        boolean flag3 = (flag ^ true);
        compoundButton.setChecked(flag3);
    }
}
