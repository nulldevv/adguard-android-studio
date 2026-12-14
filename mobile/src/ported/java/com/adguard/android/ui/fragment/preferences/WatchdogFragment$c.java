package com.adguard.android.ui.fragment.preferences;
import e7.n;
import e.l;
import a1.a;

/** InputExtensions.kt */
public final class WatchdogFragment$c implements android.text.TextWatcher {
    public final com.adguard.android.ui.fragment.preferences.WatchdogFragment e;
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT i;

    public WatchdogFragment$c(com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment, com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        this.e = watchdogFragment;
        this.i = constructLEIT;
    }

    public void afterTextChanged(android.text.Editable editable) {
        com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment = this.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.i;
        String text = constructLEIT.getTrimmedText();
        n item = com.adguard.android.ui.fragment.preferences.WatchdogFragment.E(watchdogFragment, text);
        Object object = item.a();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        Object object2 = item.b();
        Integer integer = (Integer) object2;
        if (flag) {
            com.adguard.android.ui.fragment.preferences.WatchdogFragment watchdogFragment2 = this.e;
            a item3 = com.adguard.android.ui.fragment.preferences.WatchdogFragment.C(watchdogFragment2);
            item3.c3(integer);
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.i;
        int value = l.Is;
        constructLEIT2.y(value, 1);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
