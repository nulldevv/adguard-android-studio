package com.adguard.android.ui.fragment.statistics;

/** AddFilterRuleFragment.kt */
public final class AddFilterRuleFragment$f implements android.text.TextWatcher {
    public final com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment e;

    public AddFilterRuleFragment$f(com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment) {
        this.e = addFilterRuleFragment;
    }

    public void afterTextChanged(android.text.Editable editable) {
        com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment addFilterRuleFragment = this.e;
        I2.f item = com.adguard.android.ui.fragment.statistics.AddFilterRuleFragment.I(addFilterRuleFragment);
        if (editable == null) {
            item.E("");
            return;
        }
        String text = editable.toString();
        if (text != null) {
            item.E(text);
            return;
        }
        item.E("");
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
