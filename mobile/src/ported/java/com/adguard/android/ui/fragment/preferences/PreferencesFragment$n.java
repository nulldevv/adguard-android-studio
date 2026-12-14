package com.adguard.android.ui.fragment.preferences;

/** TextView.kt */
public final class PreferencesFragment$n implements android.text.TextWatcher {
    public final com.adguard.android.ui.fragment.preferences.PreferencesFragment e;

    public PreferencesFragment$n(com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment) {
        this.e = preferencesFragment;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment = this.e;
        if (charSequence == null) {
            if (0 != 0) {
                com.adguard.android.ui.fragment.preferences.PreferencesFragment.I(preferencesFragment, (String) null);
                com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment2 = this.e;
                R2.c item = com.adguard.android.ui.fragment.preferences.PreferencesFragment.C(preferencesFragment2);
                com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment3 = this.e;
                String text = com.adguard.android.ui.fragment.preferences.PreferencesFragment.B(preferencesFragment3);
                item.n(text);
                return;
            }
            com.adguard.android.ui.fragment.preferences.PreferencesFragment.I(preferencesFragment, "");
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment4 = this.e;
            R2.c item2 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.C(preferencesFragment4);
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment5 = this.e;
            String text2 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.B(preferencesFragment5);
            item2.n(text2);
            return;
        }
        String text3 = charSequence.toString();
        if (text3 != null) {
            com.adguard.android.ui.fragment.preferences.PreferencesFragment.I(preferencesFragment, text3);
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment6 = this.e;
            R2.c item3 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.C(preferencesFragment6);
            com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment7 = this.e;
            String text4 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.B(preferencesFragment7);
            item3.n(text4);
            return;
        }
        com.adguard.android.ui.fragment.preferences.PreferencesFragment.I(preferencesFragment, "");
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment8 = this.e;
        R2.c item4 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.C(preferencesFragment8);
        com.adguard.android.ui.fragment.preferences.PreferencesFragment preferencesFragment9 = this.e;
        String text5 = com.adguard.android.ui.fragment.preferences.PreferencesFragment.B(preferencesFragment9);
        item4.n(text5);
    }
}
