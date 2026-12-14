package com.adguard.mobile.multikit.common.ui.view.collapsing;

/** CollapsingViewOrchestrator.kt */
public final class a$d implements android.text.TextWatcher {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;

    public a$d(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT) {
        this.e = constructLEIT;
    }

    public void afterTextChanged(android.text.Editable s) {
        kotlin.jvm.internal.p.g((Object) s, "s");
    }

    public void beforeTextChanged(CharSequence s, int value, int value2, int value3) {
        kotlin.jvm.internal.p.g((Object) s, "s");
    }

    public void onTextChanged(CharSequence s, int value, int value2, int value3) {
        kotlin.jvm.internal.p.g((Object) s, "s");
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        if (constructLEIT == null) {
            return;
        }
        String text = s.toString();
        constructLEIT.setText((CharSequence) text);
    }
}
