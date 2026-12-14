package com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistAddItemFragment.kt */
public final class TvDialogAllowlistAddItemFragment$c extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT e;

    public TvDialogAllowlistAddItemFragment$c(com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT) {
        super(0);
        this.e = tVConstructLEIT;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) tVConstructLEIT).getEditTextView();
        if (constructEditText == null) {
            com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT2 = this.e;
            com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText2 = ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) tVConstructLEIT2).getEditTextView();
            if (constructEditText2 == null) {
                return;
            }
            ((android.view.View) constructEditText2).requestFocus();
            return;
        }
        com.adguard.mobile.multikit.common.ui.extension.d.a((android.widget.EditText) constructEditText);
        com.adguard.mobile.multikit.common.ui.view.construct.tv.TVConstructLEIT tVConstructLEIT3 = this.e;
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText3 = ((com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) tVConstructLEIT3).getEditTextView();
        if (constructEditText3 == null) {
            return;
        }
        ((android.view.View) constructEditText3).requestFocus();
    }
}
