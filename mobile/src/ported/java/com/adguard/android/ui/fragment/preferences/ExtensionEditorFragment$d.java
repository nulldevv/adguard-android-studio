package com.adguard.android.ui.fragment.preferences;
import e.l;
import N8.o;

/** InputExtensions.kt */
public final class ExtensionEditorFragment$d implements android.text.TextWatcher {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public ExtensionEditorFragment$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        this.e = constructLEIT;
    }

    public void afterTextChanged(android.text.Editable editable) {
        if (editable == null) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
            int value = l.A6;
            constructLEIT.y(value, 1);
            return;
        }
        boolean flag = o.y((CharSequence) editable);
        if (!flag) {
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.e;
            constructLEIT2.v();
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = this.e;
        int value2 = l.A6;
        constructLEIT3.y(value2, 1);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
