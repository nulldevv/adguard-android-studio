package com.adguard.android.ui.fragment.protection;
import e.l;
import N8.o;

/** TextView.kt */
public final class TrackingProtectionFragment$K$a$a implements android.text.TextWatcher {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public TrackingProtectionFragment$K$a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        this.e = constructLEIT;
    }

    public void afterTextChanged(android.text.Editable editable) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.e;
            constructLEIT2.v();
            return;
        }
        boolean flag = o.y((CharSequence) text);
        if (!flag) {
            java.util.regex.Pattern pattern = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.G();
            java.util.regex.Matcher matcher = pattern.matcher((CharSequence) text);
            boolean flag2 = matcher.matches();
            if (!flag2) {
                com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = this.e;
                int value = l.GC;
                constructLEIT3.y(value, 1);
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = this.e;
            constructLEIT4.v();
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT5 = this.e;
        constructLEIT5.v();
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
